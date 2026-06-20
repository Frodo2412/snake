ThisBuild / scalaVersion := "3.8.4"

lazy val root = (project in file("."))
  .enablePlugins(ScalaNativePlugin)
  .settings(
    name             := "snake",
    idePackagePrefix := Some("com.brunolemus.snake"),
    libraryDependencies ++= Seq(
      "org.typelevel"     %%% "cats-effect"     % "3.7.0",
      "io.github.finochiom" % "s2d_native0.5_3" % "1.0.1"
    ),
    nativeConfig ~= { c =>
      c.withLinkingOptions(
        c.linkingOptions ++ Seq(
          "-lSDL2",
          "-lGLEW",
          "-framework", "OpenGL"
        )
      )
    }
  )
