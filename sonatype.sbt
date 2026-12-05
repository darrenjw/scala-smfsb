// Sonatype Central Portal publishing (built in to sbt >= 1.11)
// Releases are staged locally by publishSigned, then bundled and uploaded by sonaUpload/sonaRelease

publishTo := {
  val centralSnapshots =
    "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}

pomIncludeRepository := { _ => false }

licenses := Seq("GPL-3.0" -> uri("https://opensource.org/licenses/GPL-3.0"))

homepage := Some(
  uri("https://github.com/darrenjw/scala-smfsb/blob/master/README.md")
)

scmInfo := Some(
  ScmInfo(
    uri("https://github.com/darrenjw/scala-smfsb"),
    "scm:git@github.com:darrenjw/scala-smfsb.git"
  )
)

developers := List(
  Developer(
    id = "darrenjw",
    name = "Darren J Wilkinson",
    email = "darrenjwilkinson@btinternet.com",
    url = uri("https://github.com/darrenjw")
  )
)

publishMavenStyle := true

Test / publishArtifact := false

// eof
