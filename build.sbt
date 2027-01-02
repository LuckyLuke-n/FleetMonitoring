ThisBuild / scalaVersion := "2.13.18"

lazy val root = (project in file("."))
  .aggregate(agent, monitor)
  .settings(name := "FleetMonitoring", publish / skip := true)

lazy val agent = project.in(file("agent"))
  .settings(
    libraryDependencies ++= Seq(
      "com.softwaremill.macwire" %% "macros" % "2.6.7" % Provided,
      "com.github.oshi" % "oshi-core" % "7.9.1",
      "org.slf4j" % "slf4j-api" % "2.0.20",
      "ch.qos.logback" % "logback-classic" % "1.6.10",
      "org.typelevel" %% "cats-effect" % "3.7.2"
    )
  )

lazy val monitor = project.in(file("monitor"))
  .settings(
    libraryDependencies ++= Seq(
      "com.softwaremill.macwire" %% "macros" % "2.6.7" % Provided,
      "org.slf4j" % "slf4j-api" % "2.0.20",
      "ch.qos.logback" % "logback-classic" % "1.6.10"
    )
  )