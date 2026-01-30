ThisBuild / scalaVersion := "3.3.7"

lazy val risc_v = (project in file("."))
    .settings(
        name := "sim"
    )