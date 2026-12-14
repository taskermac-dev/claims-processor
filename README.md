# demo-scala-jaxb-over

An sbt + scoverage project where a **too-broad build-side exclusion over-reports coverage**:

- `src/main/scala/com/acme/jaxb/generated/` — JAXB-generated models (should be excluded)
- `src/main/scala/com/acme/jaxb/adapter/` — hand-written adapters (~50% covered)
- `src/main/scala/com/acme/core/` — real business code (~90% covered)

`build.sbt` sets `coverageExcludedPackages := "com.acme.jaxb.*"`, which also excludes the
`adapter` package, so its uncovered lines leave the denominator and coverage reads too high.
