lazy val root = (project in file("."))
  .settings(
    name := "leetcode-scala",
    version := "1.0.0",

    maintainer := "haykox12@gmail.com",

    inThisBuild(List(
      organization := "org.hayk",
      scalaVersion := "2.12.7"
    )),

    libraryDependencies ++= Seq(
      "org.scalatest" %% "scalatest" % "3.2.19"
    )
  )

enablePlugins(JavaAppPackaging)
