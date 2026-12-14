name := "demo-scala-jaxb-over"

version := "0.1.0"

scalaVersion := "2.13.14"

libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.18" % Test

// Owner's mistake: the `.*` also catches the hand-written adapter package,
// so its uncovered lines leave the coverage denominator and the number reads too high.
coverageExcludedPackages := "com.acme.jaxb.*"
