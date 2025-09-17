load("@rules_scala//scala:scala.bzl", "scala_test")

scala_test(
    name = "example",
    srcs = ["ExampleTest.scala"],
    deps = [
        "@maven//:org_scalatest_scalatest_2_12",
        "@maven//:org_scalatest_scalatest_flatspec_2_12",
        "@maven//:org_scalatest_scalatest_matchers_core_2_12",
        "@maven//:org_scalatest_scalatest_mustmatchers_2_12",
    ],
)
