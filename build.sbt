name := "scala-smfsb"
organization := "com.github.darrenjw"
version := "1.2-SNAPSHOT"
ThisBuild / versionScheme := Some("early-semver")

mdocIn := file("mdoc/")
mdocOut := file("docs/")
enablePlugins(MdocPlugin)

scalacOptions ++= Seq(
  "-unchecked",
  "-deprecation",
  "-feature",
  "-language:higherKinds"
)

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.scala-lang.modules" %% "scala-parallel-collections" % "1.3.0",
  "org.scalanlp" %% "breeze" % "2.1.0",
  "org.scalanlp" %% "breeze-viz" % "2.1.0"
)

scalaVersion := "3.3.9"

crossScalaVersions := Seq("3.3.9", "2.13.18")

// eof
