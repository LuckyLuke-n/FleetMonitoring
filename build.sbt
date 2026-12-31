ThisBuild / scalaVersion := "2.13.18"

ThisBuild / libraryDependencies += "com.google.inject" % "guice" % "7.0.0"

lazy val root = (project in file("."))
  .aggregate(agent, monitor)
  .settings(name := "FleetMonitoring", publish / skip := true)

lazy val agent = project.in(file("agent"))
lazy val monitor = project.in(file("monitor"))
