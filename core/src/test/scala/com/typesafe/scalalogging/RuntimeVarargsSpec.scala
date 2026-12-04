package com.typesafe.scalalogging

import org.mockito.Mockito._
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import org.scalatestplus.mockito.MockitoSugar
import org.slf4j.{Logger => Underlying, MarkerFactory}

class RuntimeVarargsSpec extends AnyWordSpec with Matchers with MockitoSugar {
  private val marker = MarkerFactory.getMarker("runtime")

  "error with runtime varargs" should {
    "forward empty, primitive, reference, null and throwable arguments" in {
      val cause = new RuntimeException("argument")
      val sequences = scala.Seq(
        scala.Seq.empty[Any],
        scala.Seq[Any](1),
        scala.Seq[Any](cause),
        scala.Seq[Any]("a", true),
        scala.Seq[Any](1, null, cause)
      )
      sequences.foreach { values =>
        val underlying = mock[Underlying]
        when(underlying.isErrorEnabled).thenReturn(true)
        val logger = Logger(underlying)
        def arguments: scala.Seq[Any] = values
        logger.error("message", arguments: _*)
        verify(underlying).error("message", values.map(_.asInstanceOf[AnyRef]): _*)
      }
    }

    "evaluate a sequence once with a marker, and only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isErrorEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.error(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 1 else 0)
        verify(underlying).isErrorEnabled(marker)
        if (enabled) verify(underlying).error(marker, "message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        else verifyNoMoreInteractions(underlying)
      }
    }

    "retain contextual formatting and cleanup for runtime arguments" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isErrorEnabled).thenReturn(enabled)
        when(underlying.isErrorEnabled(marker)).thenReturn(enabled)
        var messages = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, value: Int): String = { messages += 1; s"$value: $message" }
          override def afterLog(value: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.error("message", arguments: _*)
        logger.error(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 2 else 0)
        messages shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).error("7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
          verify(underlying).error(marker, "7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        }
      }
    }
  }

  "warn with runtime varargs" should {
    "forward empty, primitive, reference, null and throwable arguments" in {
      val cause = new RuntimeException("argument")
      val sequences = scala.Seq(
        scala.Seq.empty[Any],
        scala.Seq[Any](1),
        scala.Seq[Any](cause),
        scala.Seq[Any]("a", true),
        scala.Seq[Any](1, null, cause)
      )
      sequences.foreach { values =>
        val underlying = mock[Underlying]
        when(underlying.isWarnEnabled).thenReturn(true)
        val logger = Logger(underlying)
        def arguments: scala.Seq[Any] = values
        logger.warn("message", arguments: _*)
        verify(underlying).warn("message", values.map(_.asInstanceOf[AnyRef]): _*)
      }
    }

    "evaluate a sequence once with a marker, and only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isWarnEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.warn(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 1 else 0)
        verify(underlying).isWarnEnabled(marker)
        if (enabled) verify(underlying).warn(marker, "message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        else verifyNoMoreInteractions(underlying)
      }
    }

    "retain contextual formatting and cleanup for runtime arguments" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isWarnEnabled).thenReturn(enabled)
        when(underlying.isWarnEnabled(marker)).thenReturn(enabled)
        var messages = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, value: Int): String = { messages += 1; s"$value: $message" }
          override def afterLog(value: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.warn("message", arguments: _*)
        logger.warn(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 2 else 0)
        messages shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).warn("7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
          verify(underlying).warn(marker, "7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        }
      }
    }
  }

  "info with runtime varargs" should {
    "forward empty, primitive, reference, null and throwable arguments" in {
      val cause = new RuntimeException("argument")
      val sequences = scala.Seq(
        scala.Seq.empty[Any],
        scala.Seq[Any](1),
        scala.Seq[Any](cause),
        scala.Seq[Any]("a", true),
        scala.Seq[Any](1, null, cause)
      )
      sequences.foreach { values =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled).thenReturn(true)
        val logger = Logger(underlying)
        def arguments: scala.Seq[Any] = values
        logger.info("message", arguments: _*)
        verify(underlying).info("message", values.map(_.asInstanceOf[AnyRef]): _*)
      }
    }

    "evaluate a sequence once with a marker, and only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.info(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 1 else 0)
        verify(underlying).isInfoEnabled(marker)
        if (enabled) verify(underlying).info(marker, "message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        else verifyNoMoreInteractions(underlying)
      }
    }

    "retain contextual formatting and cleanup for runtime arguments" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isInfoEnabled).thenReturn(enabled)
        when(underlying.isInfoEnabled(marker)).thenReturn(enabled)
        var messages = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, value: Int): String = { messages += 1; s"$value: $message" }
          override def afterLog(value: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.info("message", arguments: _*)
        logger.info(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 2 else 0)
        messages shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).info("7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
          verify(underlying).info(marker, "7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        }
      }
    }
  }

  "debug with runtime varargs" should {
    "forward empty, primitive, reference, null and throwable arguments" in {
      val cause = new RuntimeException("argument")
      val sequences = scala.Seq(
        scala.Seq.empty[Any],
        scala.Seq[Any](1),
        scala.Seq[Any](cause),
        scala.Seq[Any]("a", true),
        scala.Seq[Any](1, null, cause)
      )
      sequences.foreach { values =>
        val underlying = mock[Underlying]
        when(underlying.isDebugEnabled).thenReturn(true)
        val logger = Logger(underlying)
        def arguments: scala.Seq[Any] = values
        logger.debug("message", arguments: _*)
        verify(underlying).debug("message", values.map(_.asInstanceOf[AnyRef]): _*)
      }
    }

    "evaluate a sequence once with a marker, and only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isDebugEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.debug(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 1 else 0)
        verify(underlying).isDebugEnabled(marker)
        if (enabled) verify(underlying).debug(marker, "message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        else verifyNoMoreInteractions(underlying)
      }
    }

    "retain contextual formatting and cleanup for runtime arguments" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isDebugEnabled).thenReturn(enabled)
        when(underlying.isDebugEnabled(marker)).thenReturn(enabled)
        var messages = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, value: Int): String = { messages += 1; s"$value: $message" }
          override def afterLog(value: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.debug("message", arguments: _*)
        logger.debug(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 2 else 0)
        messages shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).debug("7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
          verify(underlying).debug(marker, "7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        }
      }
    }
  }

  "trace with runtime varargs" should {
    "forward empty, primitive, reference, null and throwable arguments" in {
      val cause = new RuntimeException("argument")
      val sequences = scala.Seq(
        scala.Seq.empty[Any],
        scala.Seq[Any](1),
        scala.Seq[Any](cause),
        scala.Seq[Any]("a", true),
        scala.Seq[Any](1, null, cause)
      )
      sequences.foreach { values =>
        val underlying = mock[Underlying]
        when(underlying.isTraceEnabled).thenReturn(true)
        val logger = Logger(underlying)
        def arguments: scala.Seq[Any] = values
        logger.trace("message", arguments: _*)
        verify(underlying).trace("message", values.map(_.asInstanceOf[AnyRef]): _*)
      }
    }

    "evaluate a sequence once with a marker, and only when enabled" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isTraceEnabled(marker)).thenReturn(enabled)
        val logger = Logger(underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.trace(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 1 else 0)
        verify(underlying).isTraceEnabled(marker)
        if (enabled) verify(underlying).trace(marker, "message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        else verifyNoMoreInteractions(underlying)
      }
    }

    "retain contextual formatting and cleanup for runtime arguments" in {
      scala.Seq(false, true).foreach { enabled =>
        val underlying = mock[Underlying]
        when(underlying.isTraceEnabled).thenReturn(enabled)
        when(underlying.isTraceEnabled(marker)).thenReturn(enabled)
        var messages = 0
        var cleanups = 0
        implicit val context: Int = 7
        implicit val canLog: CanLog[Int] = new CanLog[Int] {
          def logMessage(message: String, value: Int): String = { messages += 1; s"$value: $message" }
          override def afterLog(value: Int): Unit = { cleanups += 1 }
        }
        val logger = Logger.takingImplicit[Int](underlying)
        var evaluations = 0
        def arguments: scala.Seq[Any] = { evaluations += 1; scala.Seq(1, true) }
        logger.trace("message", arguments: _*)
        logger.trace(marker, "message", arguments: _*)
        evaluations shouldBe (if (enabled) 2 else 0)
        messages shouldBe evaluations
        cleanups shouldBe evaluations
        if (enabled) {
          verify(underlying).trace("7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
          verify(underlying).trace(marker, "7: message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
        }
      }
    }
  }

  "Runtime argument bindings" should {
    "read a val without re-evaluating its initializer" in {
      val underlying = mock[Underlying]
      when(underlying.isInfoEnabled).thenReturn(true)
      val logger = Logger(underlying)
      var evaluations = 0
      val args = { evaluations += 1; scala.Seq[Any](1, true) }
      logger.info("message", args: _*)
      evaluations shouldBe 1
      verify(underlying).info("message", scala.Seq[AnyRef](Int.box(1), Boolean.box(true)): _*)
    }

    "read the current value of a mutable sequence" in {
      val underlying = mock[Underlying]
      when(underlying.isInfoEnabled).thenReturn(true)
      val logger = Logger(underlying)
      var args: scala.Seq[Any] = scala.Seq("old")
      args = scala.Seq("new", 2)
      logger.info("message", args: _*)
      verify(underlying).info("message", scala.Seq[AnyRef]("new", Int.box(2)): _*)
    }
  }

  "A non-inline logging wrapper" should {
    "forward an AnyRef varargs parameter" in {
      val underlying = mock[Underlying]
      when(underlying.isInfoEnabled).thenReturn(true)
      val logger = Logger(underlying)
      def wrapper(message: String, args: AnyRef*): Unit = logger.info(message, args: _*)
      wrapper("message", "a", Int.box(1))
      verify(underlying).info("message", scala.Seq[AnyRef]("a", Int.box(1)): _*)
    }
  }
}
