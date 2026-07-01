load("@rules_scala//scala:scala_toolchain.bzl", "scala_toolchain")

scala_toolchain(
    name = "transitive_scala_toolchain_impl",
    dependency_mode = "transitive",
    strict_deps_mode = "off",
    unused_dependency_checker_mode = "off",
    visibility = ["//visibility:public"],
)

toolchain(
    name = "transitive_scala_toolchain",
    toolchain = ":transitive_scala_toolchain_impl",
    toolchain_type = "@rules_scala//scala:toolchain_type",
    visibility = ["//visibility:public"],
)
