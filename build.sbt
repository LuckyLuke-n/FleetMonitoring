ThisBuild / scalaVersion := "2.13.18"

lazy val root = (project in file("."))
  .aggregate(agent, monitor)
  .settings(name := "FleetMonitoring", publish / skip := true)

lazy val agent = project.in(file("agent"))
  .settings(
    libraryDependencies ++= Seq(
      "com.google.inject" % "guice" % "7.0.0",
      "com.github.oshi" % "oshi-core" % "7.9.1",
      "org.slf4j" % "slf4j-api" % "2.0.20",
      "ch.qos.logback" % "logback-classic" % "1.6.10"
    )
  )

lazy val monitor = project.in(file("monitor"))
  .settings(
    libraryDependencies ++= Seq(
      "com.google.inject" % "guice" % "7.0.0",
      "org.slf4j" % "slf4j-api" % "2.0.20",
      "ch.qos.logback" % "logback-classic" % "1.6.10"
    )
  )