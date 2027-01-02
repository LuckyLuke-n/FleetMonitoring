package fleetmonitoring.agent

import com.softwaremill.macwire.wire
import fleetmonitoring.agent.services.{MetricCollector, SystemMetricCollector}

class AppModule {
  // lazy val or val => singleton
  // def => transient

  lazy val metricCollector: MetricCollector = wire[SystemMetricCollector]
  lazy val backgroundWorker: BackgroundWorker = wire[BackgroundWorker]
}
