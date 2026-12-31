package fleetmonitoring.agent.services

import oshi.SystemInfo
import scala.jdk.CollectionConverters._
import scala.sys.process._
import scala.util.control.NonFatal
import org.slf4j.LoggerFactory

class SystemMetricCollector extends MetricCollector {

  private val logger = LoggerFactory.getLogger(getClass)

  def osInfo(): OsInformation = {
    val hostname = new SystemInfo().getOperatingSystem.getNetworkParams.getHostName
    val os = Option(System.getProperty("os.name"))
      .getOrElse("unknown")
    val arch = Option(System.getProperty("os.arch"))
      .getOrElse("unknown")
    val version = Option(System.getProperty("os.version"))
      .getOrElse("unknown")

    OsInformation(hostname, os, arch, version)
  }

  def aptUpdates(): Option[Int] = {
    try {
      val output = Process(Seq("apt-get", "-s", "upgrade")).!!
      Some(output.linesIterator.count(_.startsWith("Inst ")))
    } catch {
      case NonFatal(e) =>
        logger.atError()
          .setMessage("Failed to get APT package updates")
          .addKeyValue("hostname", osInfo().hostname)
          .setCause(e)
          .log()
        None
    }
  }

  def hostMetrics(): HostMetrics = {
    val systemInfo = new SystemInfo()
    val hardware = systemInfo.getHardware

    // CPU usage over roughly one second
    val processor = hardware.getProcessor
    val previousTicks = processor.getSystemCpuLoadTicks
    Thread.sleep(1000)
    val cpuUsage = processor.getSystemCpuLoadBetweenTicks(previousTicks)

    // Physical memory
    val memory = hardware.getMemory
    val totalRam = memory.getTotal
    val availableRam = memory.getAvailable
    val usedRam = totalRam - availableRam
    val ramUsage = usedRam.toDouble / totalRam

    // Mounted filesystems: one entry per OSHI-reported file store
    val fileStores = systemInfo.getOperatingSystem.getFileSystem.getFileStores()
    val usageByName: Map[String, Double] =
      fileStores.asScala.iterator.map { store =>
        val total = store.getTotalSpace
        val usable = store.getUsableSpace
        val usage = if (total > 0) (total - usable).toDouble / total else 0.0

        (store.getName, usage)
      }.toMap

    HostMetrics(cpuUsage, ramUsage, usageByName)
  }
}
