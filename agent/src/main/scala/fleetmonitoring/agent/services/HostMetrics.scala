package fleetmonitoring.agent.services

case class HostMetrics(cpuUsage: Double, ramUsage: Double, fileStores: Map[String, Double])
