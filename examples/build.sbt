name := "scala-smfsb-examples"

version := "1.0"

scalacOptions ++= Seq(
  "-unchecked",
  "-deprecation",
  "-feature"
)

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.scalanlp" %% "breeze" % "2.1.0",
  "org.scalanlp" %% "breeze-viz" % "2.1.0",
  "com.github.darrenjw" %% "scala-smfsb" % "1.2-SNAPSHOT"
)

resolvers += "Sonatype Central Snapshots" at
  "https://central.sonatype.com/repository/maven-snapshots/"

scalaVersion := "3.3.9"
