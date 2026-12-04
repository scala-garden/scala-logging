package com.typesafe.scalalogging

import org.mockito.Mockito._
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import org.slf4j.{Logger => Underlying, MarkerFactory}

class AnyMessageSpec extends AnyWordSpec with Matchers with MockitoSugar {
  private val marker = MarkerFactory.getMarker("any-message")

  "error with a non-string message" should {
    "support primitives, Unit, null and objects" in {
      val objectMessage = new Object { override def toString: String = "object message" }
      scala
        .Seq[(Any, String)]((42, "42"), (true, "true"), ((), "()"), (null, "null"), (objectMessage, "object message"))
        .foreach { case (message, expected) =>
          val underlying = mock[Underlying]
          when(underlying.isErrorEnabled).thenReturn(true)
          val logger = Logger(underlying)
          logger.error(message)
          verify(underlying).error(expected)
        }
    }

    "evaluate and stringify messages and causes only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isErrorEnabled).thenReturn(enabled)
        when(underlying.isErrorEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        var conversions = 0
        var causes = 0
        val error = new RuntimeException("cause")
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        def cause: Throwable = { causes += 1; error }
        logger.error(message)
        logger.error(message, cause)
        logger.error(marker, message)
        logger.error(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        conversions shouldBe evaluations
        causes shouldBe (if (enabled) 2 else 0)
        if (enabled) {
          verify(underlying).error("object message")
          verify(underlying).error("object message", error)
          verify(underlying).error(marker, "object message")
          verify(underlying).error(marker, "object message", error)
        }
      }
    }

    "apply CanLog and cleanup for all contextual overloads" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isErrorEnabled).thenReturn(enabled)
        when(underlying.isErrorEnabled(marker)).thenReturn(enabled)
        var evaluations = 0
        var formatted = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = { formatted += 1; s"$context: $message" }
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = { evaluations += 1; 42 }
        val cause = new RuntimeException("cause")
        logger.error(message)
        logger.error(message, cause)
        logger.error(marker, message)
        logger.error(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        formatted shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).error("7: 42")
          verify(underlying).error("7: 42", cause)
          verify(underlying).error(marker, "7: 42")
          verify(underlying).error(marker, "7: 42", cause)
        }
      }
    }
  }

  "warn with a non-string message" should {
    "support primitives, Unit, null and objects" in {
      val objectMessage = new Object { override def toString: String = "object message" }
      scala
        .Seq[(Any, String)]((42, "42"), (true, "true"), ((), "()"), (null, "null"), (objectMessage, "object message"))
        .foreach { case (message, expected) =>
          val underlying = mock[Underlying]
          when(underlying.isWarnEnabled).thenReturn(true)
          val logger = Logger(underlying)
          logger.warn(message)
          verify(underlying).warn(expected)
        }
    }

    "evaluate and stringify messages and causes only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isWarnEnabled).thenReturn(enabled)
        when(underlying.isWarnEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        var conversions = 0
        var causes = 0
        val error = new RuntimeException("cause")
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        def cause: Throwable = { causes += 1; error }
        logger.warn(message)
        logger.warn(message, cause)
        logger.warn(marker, message)
        logger.warn(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        conversions shouldBe evaluations
        causes shouldBe (if (enabled) 2 else 0)
        if (enabled) {
          verify(underlying).warn("object message")
          verify(underlying).warn("object message", error)
          verify(underlying).warn(marker, "object message")
          verify(underlying).warn(marker, "object message", error)
        }
      }
    }

    "apply CanLog and cleanup for all contextual overloads" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isWarnEnabled).thenReturn(enabled)
        when(underlying.isWarnEnabled(marker)).thenReturn(enabled)
        var evaluations = 0
        var formatted = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = { formatted += 1; s"$context: $message" }
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = { evaluations += 1; 42 }
        val cause = new RuntimeException("cause")
        logger.warn(message)
        logger.warn(message, cause)
        logger.warn(marker, message)
        logger.warn(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        formatted shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).warn("7: 42")
          verify(underlying).warn("7: 42", cause)
          verify(underlying).warn(marker, "7: 42")
          verify(underlying).warn(marker, "7: 42", cause)
        }
      }
    }
  }

  "info with a non-string message" should {
    "support primitives, Unit, null and objects" in {
      val objectMessage = new Object { override def toString: String = "object message" }
      scala
        .Seq[(Any, String)]((42, "42"), (true, "true"), ((), "()"), (null, "null"), (objectMessage, "object message"))
        .foreach { case (message, expected) =>
          val underlying = mock[Underlying]
          when(underlying.isInfoEnabled).thenReturn(true)
          val logger = Logger(underlying)
          logger.info(message)
          verify(underlying).info(expected)
        }
    }

    "evaluate and stringify messages and causes only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled).thenReturn(enabled)
        when(underlying.isInfoEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        var conversions = 0
        var causes = 0
        val error = new RuntimeException("cause")
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        def cause: Throwable = { causes += 1; error }
        logger.info(message)
        logger.info(message, cause)
        logger.info(marker, message)
        logger.info(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        conversions shouldBe evaluations
        causes shouldBe (if (enabled) 2 else 0)
        if (enabled) {
          verify(underlying).info("object message")
          verify(underlying).info("object message", error)
          verify(underlying).info(marker, "object message")
          verify(underlying).info(marker, "object message", error)
        }
      }
    }

    "apply CanLog and cleanup for all contextual overloads" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled).thenReturn(enabled)
        when(underlying.isInfoEnabled(marker)).thenReturn(enabled)
        var evaluations = 0
        var formatted = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = { formatted += 1; s"$context: $message" }
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = { evaluations += 1; 42 }
        val cause = new RuntimeException("cause")
        logger.info(message)
        logger.info(message, cause)
        logger.info(marker, message)
        logger.info(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        formatted shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).info("7: 42")
          verify(underlying).info("7: 42", cause)
          verify(underlying).info(marker, "7: 42")
          verify(underlying).info(marker, "7: 42", cause)
        }
      }
    }
  }

  "debug with a non-string message" should {
    "support primitives, Unit, null and objects" in {
      val objectMessage = new Object { override def toString: String = "object message" }
      scala
        .Seq[(Any, String)]((42, "42"), (true, "true"), ((), "()"), (null, "null"), (objectMessage, "object message"))
        .foreach { case (message, expected) =>
          val underlying = mock[Underlying]
          when(underlying.isDebugEnabled).thenReturn(true)
          val logger = Logger(underlying)
          logger.debug(message)
          verify(underlying).debug(expected)
        }
    }

    "evaluate and stringify messages and causes only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isDebugEnabled).thenReturn(enabled)
        when(underlying.isDebugEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        var conversions = 0
        var causes = 0
        val error = new RuntimeException("cause")
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        def cause: Throwable = { causes += 1; error }
        logger.debug(message)
        logger.debug(message, cause)
        logger.debug(marker, message)
        logger.debug(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        conversions shouldBe evaluations
        causes shouldBe (if (enabled) 2 else 0)
        if (enabled) {
          verify(underlying).debug("object message")
          verify(underlying).debug("object message", error)
          verify(underlying).debug(marker, "object message")
          verify(underlying).debug(marker, "object message", error)
        }
      }
    }

    "apply CanLog and cleanup for all contextual overloads" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isDebugEnabled).thenReturn(enabled)
        when(underlying.isDebugEnabled(marker)).thenReturn(enabled)
        var evaluations = 0
        var formatted = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = { formatted += 1; s"$context: $message" }
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = { evaluations += 1; 42 }
        val cause = new RuntimeException("cause")
        logger.debug(message)
        logger.debug(message, cause)
        logger.debug(marker, message)
        logger.debug(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        formatted shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).debug("7: 42")
          verify(underlying).debug("7: 42", cause)
          verify(underlying).debug(marker, "7: 42")
          verify(underlying).debug(marker, "7: 42", cause)
        }
      }
    }
  }

  "trace with a non-string message" should {
    "support primitives, Unit, null and objects" in {
      val objectMessage = new Object { override def toString: String = "object message" }
      scala
        .Seq[(Any, String)]((42, "42"), (true, "true"), ((), "()"), (null, "null"), (objectMessage, "object message"))
        .foreach { case (message, expected) =>
          val underlying = mock[Underlying]
          when(underlying.isTraceEnabled).thenReturn(true)
          val logger = Logger(underlying)
          logger.trace(message)
          verify(underlying).trace(expected)
        }
    }

    "evaluate and stringify messages and causes only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isTraceEnabled).thenReturn(enabled)
        when(underlying.isTraceEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        var conversions = 0
        var causes = 0
        val error = new RuntimeException("cause")
        def message: Any = {
          evaluations += 1
          new Object { override def toString: String = { conversions += 1; "object message" } }
        }
        def cause: Throwable = { causes += 1; error }
        logger.trace(message)
        logger.trace(message, cause)
        logger.trace(marker, message)
        logger.trace(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        conversions shouldBe evaluations
        causes shouldBe (if (enabled) 2 else 0)
        if (enabled) {
          verify(underlying).trace("object message")
          verify(underlying).trace("object message", error)
          verify(underlying).trace(marker, "object message")
          verify(underlying).trace(marker, "object message", error)
        }
      }
    }

    "apply CanLog and cleanup for all contextual overloads" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isTraceEnabled).thenReturn(enabled)
        when(underlying.isTraceEnabled(marker)).thenReturn(enabled)
        var evaluations = 0
        var formatted = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, context: Int): String = { formatted += 1; s"$context: $message" }
          override def afterLog(context: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        def message: Any = { evaluations += 1; 42 }
        val cause = new RuntimeException("cause")
        logger.trace(message)
        logger.trace(message, cause)
        logger.trace(marker, message)
        logger.trace(marker, message, cause)
        evaluations shouldBe (if (enabled) 4 else 0)
        formatted shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).trace("7: 42")
          verify(underlying).trace("7: 42", cause)
          verify(underlying).trace(marker, "7: 42")
          verify(underlying).trace(marker, "7: 42", cause)
        }
      }
    }
  }

  "Existing String overloads" should {
    "preserve interpolation and null String semantics" in {
      val underlying = mock[Underlying]
      when(underlying.isInfoEnabled).thenReturn(true)
      val logger = Logger(underlying)
      val value = 42
      logger.info(s"value $value")
      logger.info(null: String)
      verify(underlying).info("value {}", Int.box(42))
      verify(underlying).info(null: String)
    }
  }
}
