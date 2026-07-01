package ru.krivitskaya.anna.client

import ru.krivitskaya.anna.common.Logger
import echoservice.Echo.{EchoRequest, EchoServiceGrpc}
import io.grpc.ManagedChannelBuilder

object GrpcEchoClient extends App {
  val channel = ManagedChannelBuilder
    .forAddress("localhost", 50051)
    .usePlaintext()
    .build()

  val stub = EchoServiceGrpc.blockingStub(channel)

  val response = stub.echo(EchoRequest(message = "Hello from ServiceB"))
  Logger.log(s"Got response: ${response.message}")

  channel.shutdown()
}
