package ru.krivitskaya.anna

import org.junit.runner.RunWith
import zio.test._
@RunWith(classOf[ZTestJUnitRunnerPlain])
class CounterSpec extends ZIOSpecDefault {
  def spec = suite("Counter")(
    test("works") {
      assertTrue(1 + 1 == 2)
    },
    test("not works") {
      assertTrue(1 + 2 == 2)
    }
  )
}
