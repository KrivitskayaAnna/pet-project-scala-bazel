load("@rules_scala//scala:scala.bzl", "scala_binary")

scala_binary(
    name = "server",
    srcs = ["GrpcEchoServer.scala"],
    main_class = "ru.krivitskaya.anna.server.GrpcEchoServer",
    deps = [
        "//src/main/protobuf:echo_grpc",
        "//src/main/scala/ru/krivitskaya/anna/common:common_logger",
        "@maven//:io_grpc_grpc_netty_shaded",
    ],
)
