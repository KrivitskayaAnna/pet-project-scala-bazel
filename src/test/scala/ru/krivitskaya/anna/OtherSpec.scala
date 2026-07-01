package ru.krivitskaya.anna

import org.junit.runner.RunWith
import zio.test._
@RunWith(classOf[ZTestJUnitRunnerPlain])
class OtherSpec extends ZIOSpecDefault {
  def spec = suite("Other")(
    test("works1") {
      assertTrue(1 + 1 == 2)
    },
    test("not works2") {
      assertTrue(1 + 2 == 2)
    }
  )
}
