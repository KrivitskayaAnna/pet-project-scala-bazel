package ru.krivitskaya.anna.server

import echoservice.Echo.{EchoRequest, EchoResponse, EchoServiceGrpc}
import io.grpc.ServerBuilder
import ru.krivitskaya.anna.common.Logger
import scala.concurrent.{ExecutionContext, Future}

object GrpcEchoServer extends App {
  implicit val ec: ExecutionContext = ExecutionContext.global

  val impl = new EchoServiceGrpc.EchoService {
    override def echo(request: EchoRequest): Future[EchoResponse] =
      Future.successful(EchoResponse(message = s"Echo: ${request.message}"))
  }

  val server = ServerBuilder
    .forPort(50051)
    .addService(EchoServiceGrpc.bindService(impl, ec))
    .build()
    .start()

  Logger.log("EchoService listening on port 50051")
  sys.addShutdownHook { server.shutdown() }
  server.awaitTermination()
}
