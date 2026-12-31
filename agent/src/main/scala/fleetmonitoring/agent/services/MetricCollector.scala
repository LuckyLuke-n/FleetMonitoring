package fleetmonitoring.agent.services

trait MetricCollector {

  /**
   * Get the system information.
   * @return A case class representing the system information.
   */
  def osInfo(): OsInformation

  /**
   * Get the system metrics.
   * @return A case class representing the system metrics for cpu, memory and disk usage.
   */
  def hostMetrics(): HostMetrics

  /**
   * Get the number of packages that can be updated
   * @return An optional integer representing number of possible updates.
   */
  def aptUpdates(): Option[Int]
}
