package ru.krivitskaya.anna

import org.junit.runner.Description
import org.junit.runner.notification.{Failure, RunListener, RunNotifier}
import zio.test.junit.ZTestJUnitRunner

class ZTestJUnitRunnerPlain(klass: Class[_]) extends ZTestJUnitRunner(klass) {
  override def run(notifier: RunNotifier): Unit =
    super.run(new AnsiStrippingNotifier(notifier))
}

private class AnsiStrippingNotifier(delegate: RunNotifier) extends RunNotifier {
  private val ansi = "\\[[0-9;]*m".r
  private def strip(s: String): String = if (s == null) null else ansi.replaceAllIn(s, "")

  override def addListener(listener: RunListener): Unit    = delegate.addListener(listener)
  override def removeListener(listener: RunListener): Unit = delegate.removeListener(listener)
  override def fireTestRunStarted(d: Description): Unit    = delegate.fireTestRunStarted(d)
  override def fireTestRunFinished(r: org.junit.runner.Result): Unit = delegate.fireTestRunFinished(r)
  override def fireTestStarted(d: Description): Unit       = delegate.fireTestStarted(d)
  override def fireTestFinished(d: Description): Unit      = delegate.fireTestFinished(d)
  override def fireTestIgnored(d: Description): Unit       = delegate.fireTestIgnored(d)
  override def pleaseStop(): Unit                          = delegate.pleaseStop()

  override def fireTestAssumptionFailed(failure: Failure): Unit =
    delegate.fireTestAssumptionFailed(stripped(failure))

  override def fireTestFailure(failure: Failure): Unit =
    delegate.fireTestFailure(stripped(failure))

  private def stripped(failure: Failure): Failure = {
    val original = failure.getException
    val message  = strip(original.getMessage)
    val wrapped: Throwable = try {
      val e = original.getClass
        .getConstructor(classOf[String], classOf[Throwable])
        .newInstance(message, null.asInstanceOf[Throwable])
        .asInstanceOf[Throwable]
      e.setStackTrace(original.getStackTrace)
      e
    } catch {
      case _: Exception =>
        new Exception(message) {
          override def getStackTrace: Array[StackTraceElement] = original.getStackTrace
        }
    }
    new Failure(failure.getDescription, wrapped)
  }
}
