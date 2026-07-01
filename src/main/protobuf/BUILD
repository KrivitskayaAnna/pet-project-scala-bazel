load("@rules_proto//proto:defs.bzl", "proto_library")
load("@rules_proto_grpc_scala//:defs.bzl", "scala_grpc_library")

proto_library(
    name = "echo_proto",
    srcs = ["Echo.proto"],
    visibility = ["//visibility:public"],
)

scala_grpc_library(
    name = "echo_grpc",
    protos = [":echo_proto"],
    visibility = ["//visibility:public"],
)
