scalaVersion := "3.9.0"

lazy val root = rootProject
  .settings(
    name := "DynamicProgrammingCoGen",

    libraryDependencies ++= Seq(
      "org.typelevel" %% "cats-core" % "2.13.0",
      "org.typelevel" %% "cats-free" % "2.13.0",

      "org.typelevel" %% "cats-effect" % "3.7.1",
      "org.combinators" %% "expression-problem-cogen" % "1.0.7",
      "org.combinators" %% "expression-problem-language-java" % "1.0.7",
      "org.combinators" %% "expression-problem-language-newScala" % "1.0.7"
    )
  )
