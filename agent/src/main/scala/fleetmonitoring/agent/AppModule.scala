package fleetmonitoring.agent

import com.google.inject.{AbstractModule, Scopes}
import fleetmonitoring.agent.services.{MetricCollector, SystemMetricCollector}

class AppModule extends AbstractModule {

  override def configure(): Unit = {
    bind(classOf[MetricCollector])
      .to(classOf[SystemMetricCollector])
      .in(Scopes.SINGLETON)
  }
}


