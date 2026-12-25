import IdeSettings.packagePrefix
import sbtunidoc.ScalaUnidocPlugin

// What is published about this library, to Maven Central.

ThisBuild / description := "A reusable template for Scala libraries."

ThisBuild / homepage :=
  Some(uri("https://alecdorrington.com/scala-library-template"))

ThisBuild / organization         := "com.alecdorrington"
ThisBuild / organizationName     := "Alec Dorrington"
ThisBuild / organizationHomepage := Some(uri("https://alecdorrington.com"))

ThisBuild / versionScheme := Some("strict")

ThisBuild / licenses :=
  List("MIT" -> uri("https://opensource.org/licenses/MIT"))

ThisBuild / developers := List(Developer(
  id = "SgtSwagrid",
  name = "Alec Dorrington",
  email = "alecdorrington@gmail.com",
  url = uri("https://github.com/SgtSwagrid"),
))

// How this library is built.

ThisBuild / scalaVersion := "3.9.0"

scalacOptions ++= Seq(
  "-explain",
  "-explain-types",
  "-explain-cyclic",
)

lazy val `scala-library-template` = project
  .in(file("."))
  .enablePlugins(ScalaUnidocPlugin)
  .settings(
    packagePrefix                          := "com.alecdorrington",
    libraryDependencies += "org.scalameta" %% "munit" % "1.3.7" % Test,

    // Workaround for an sbt 2.0.x classloader bug where in-process test runs
    // can't see Test-scoped dependencies (NoClassDefFoundError: munit/FunSuite).
    Test / fork := true,
    // sbt already names the project to Scaladoc, after its artifact, so that
    // name is replaced: an option given twice is warned of.
    ScalaUnidoc / unidoc / scalacOptions ~= { options =>
      val (before, after) = options.span(_ != "-project")
      before ++ Seq("-project", "Scala Library Template") ++ after.drop(2)
    },
  )
