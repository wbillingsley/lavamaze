enablePlugins(ScalaJSPlugin)

name := "lavamaze"
organization := "com.wbillingsley"

// Scala 3.9 is the current Long Term Support release line
scalaVersion := "3.9.0"

// Don't automatically call main
scalaJSUseMainModuleInitializer := false

// Needed while we depend on a -SNAPSHOT version of Veautiful
resolvers += Resolver.sonatypeCentralSnapshots

val veautifulVersion = "0.4.0-SNAPSHOT"

libraryDependencies ++= Seq(
  "com.wbillingsley" %% "doctacular" % veautifulVersion,
  "com.wbillingsley" %% "scatter" % veautifulVersion
)

val deployScript = taskKey[Unit]("Copies the fullOptJS script to deployscripts/")
val fastDeploy = taskKey[Unit]("Copies the fastOptJS script to deployscripts/")

// Used by GitHub Actions to get the script out from the .gitignored target directory
// Don't run it locally, or you'll find the script gets loaded twice in index.html!
// These mustn't be cached (sbt 2 caches tasks by default), or the file might not be copied.
deployScript := Def.uncached {
  val opt = (Compile / fullOptJS).value
  IO.copyFile(opt.data, new java.io.File("deployscripts/compiled.js"))
}

fastDeploy := Def.uncached {
  val opt = (Compile / fastOptJS).value
  IO.copyFile(opt.data, new java.io.File("deployscripts/compiled.js"))
}
