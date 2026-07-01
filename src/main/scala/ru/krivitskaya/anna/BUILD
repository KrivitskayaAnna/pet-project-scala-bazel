load("@rules_scala//scala:scala.bzl", "scala_binary")

scala_binary(
    name = "hello",
    srcs = ["Main.scala"],
    main_class = "ru.krivitskaya.anna.Main",
    deps = [
           "@maven//:dev_zio_zio_2_13",
    ],
)