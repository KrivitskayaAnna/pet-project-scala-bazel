package ru.krivitskaya.anna

import zio._

object Main extends ZIOAppDefault {
  override def run = ZIO.logInfo("Hello world!")
}
