package com.typesafe.scalalogging

import org.mockito.Mockito.*
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import org.slf4j.{Logger as Underlying}

class InlineVarargsSpec extends AnyWordSpec with Matchers with MockitoSugar {
  "Inline varargs wrappers" should {
    "retain bindings and evaluate each argument once" in {
      val underlying = mock[Underlying]
      when(underlying.isInfoEnabled).thenReturn(true)
      val logger = Logger(underlying)
      var evaluations = 0
      inline def wrapper(inline args: Any*): Unit = logger.info("message", args*)
      inline def argument: Int = { evaluations += 1; evaluations }
      wrapper(argument, argument)
      evaluations shouldBe 2
      verify(underlying).info("message", Seq[AnyRef](Int.box(1), Int.box(2))*)
    }

    "keep inline argument bindings lazy when disabled" in {
      val underlying = mock[Underlying]
      val logger = Logger(underlying)
      var evaluations = 0
      inline def wrapper(inline args: Any*): Unit = logger.info("message", args*)
      inline def argument: Int = { evaluations += 1; evaluations }
      wrapper(argument, argument)
      evaluations shouldBe 0
      verify(underlying).isInfoEnabled
      verifyNoMoreInteractions(underlying)
    }
  }
}
