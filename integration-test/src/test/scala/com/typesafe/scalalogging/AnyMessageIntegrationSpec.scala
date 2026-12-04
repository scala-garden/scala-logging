package com.typesafe.scalalogging

import org.mockito.Mockito._
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import org.slf4j.{Logger => Underlying, MarkerFactory}

class AnyMessageIntegrationSpec extends AnyWordSpec with Matchers with MockitoSugar {
  "Non-string message overloads" should {
    "support values, markers and causes through the Scala 3 artifact" in {
      val underlying = mock[Underlying]
      val marker = MarkerFactory.getMarker("any-message")
      val cause = new RuntimeException("cause")
      when(underlying.isInfoEnabled).thenReturn(true)
      when(underlying.isInfoEnabled(marker)).thenReturn(true)
      val logger = Logger(underlying)
      logger.info(42)
      logger.info(true, cause)
      logger.info(marker, 42)
      logger.info(marker, true, cause)
      verify(underlying).info("42")
      verify(underlying).info("true", cause)
      verify(underlying).info(marker, "42")
      verify(underlying).info(marker, "true", cause)
    }

    "preserve laziness and contextual formatting through the Scala 3 artifact" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled).thenReturn(enabled)
        var evaluations = 0
        var conversions = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = s"$context: $message"
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        logger.info(message)
        evaluations shouldBe (if (enabled) 1 else 0)
        conversions shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) verify(underlying).info("7: object message")
      }
    }
  }
}
