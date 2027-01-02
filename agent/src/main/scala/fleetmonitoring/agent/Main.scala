package fleetmonitoring.agent

import cats.effect.{IO, IOApp}

object Main extends IOApp.Simple {
  override def run: IO[Unit] =
    new AppModule().backgroundWorker.runOsAndHostMetrics
}
