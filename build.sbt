import IdeSettings.packagePrefix
import sbt._
import sbt.Keys._
import sbtunidoc.BaseUnidocPlugin.autoImport.*
import sbtunidoc.ScalaUnidocPlugin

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
