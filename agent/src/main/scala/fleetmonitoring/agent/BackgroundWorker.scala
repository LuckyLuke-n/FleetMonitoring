package fleetmonitoring.agent

import cats.effect.IO
import fleetmonitoring.agent.services.{HostMetrics, MetricCollector, OsInformation}
import org.slf4j.LoggerFactory

import scala.concurrent.duration._

final class BackgroundWorker(metricCollector: MetricCollector) {

  private val logger = LoggerFactory.getLogger(getClass)

  def runOsAndHostMetrics: IO[Unit] = {
    val scrape =  for {
      hostMetrics <- IO.blocking(metricCollector.hostMetrics())
      _           <- sendMetrics(hostMetrics)
      osInfo      <- IO.blocking(metricCollector.osInfo())
      _           <- sendOsInfo(osInfo)
      _           <- IO.sleep(30.seconds)
    } yield ()

    scrape.foreverM
      .onCancel(onCancellation)
  }

  def runAptCheck: IO[Unit] = {
    val scrape = for {
      updates <- IO.blocking(metricCollector.aptUpdates())
      _ <- updates match {
        case Some(n) => sendAptUpdates(n)
        case None    => IO.blocking(logger.warn("No apt updates found"))
      }
      _       <- IO.sleep(10.minutes)
    } yield ()

    scrape.foreverM
      .onCancel(onCancellation)
  }

  private def onCancellation: IO[Unit] = IO(logger.info("Background worker cancelled"))

  private def sendMetrics(metrics: HostMetrics): IO[Unit] = {
    println("Sending metrics")
    println(s"cpu usage: ${metrics.cpuUsage}")
    IO.unit
  }

  private def sendOsInfo(osInfo: OsInformation): IO[Unit] = {
    println("Sending metrics")
    println(s"hostname: ${osInfo.hostname}")
    IO.unit
  }

  private def sendAptUpdates(numberOfUpdates: Int): IO[Unit] = {
    println("Sending apt updates")
    println(s"updates: $numberOfUpdates")
    IO.unit
  }
}
