load("@rules_scala//scala:scala.bzl", "scala_binary")

scala_binary(
    name = "client",
    srcs = ["GrpcEchoClient.scala"],
    main_class = "ru.krivitskaya.anna.client.GrpcEchoClient",
    deps = [
        "//src/main/protobuf:echo_grpc",
        "//src/main/scala/ru/krivitskaya/anna/common:common_logger",
        "@maven//:io_grpc_grpc_netty_shaded",
    ],
)
