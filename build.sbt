ThisBuild / scalaVersion := "2.13.18"

lazy val root = (project in file("."))
  .aggregate(agent, monitor)
  .settings(name := "FleetMonitoring", publish / skip := true)

lazy val agent = project.in(file("agent"))
lazy val monitor = project.in(file("monitor"))
