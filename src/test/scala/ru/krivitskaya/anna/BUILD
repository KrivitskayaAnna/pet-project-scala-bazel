load("@rules_scala//scala:scala.bzl", "scala_junit_test")

scala_junit_test(
    name = "counter_test",
    srcs = glob(["**/*.scala"]),
    suffixes = ["Spec"],
    deps = [
        "@maven//:dev_zio_zio_2_13",
        "@maven//:dev_zio_zio_test_2_13",
        "@maven//:dev_zio_zio_test_junit_2_13",
    ],
)
