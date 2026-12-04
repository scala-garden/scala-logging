package com.typesafe.scalalogging

import org.slf4j.Marker
import scala.reflect.macros.blackbox

private[scalalogging] object Scala2LoggerTakingImplicitMacro {

  type LoggerContext[A] = blackbox.Context

  // Error

  def errorMessage[A](c: LoggerContext[A])(message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isErrorEnabled) {
          $underlying.error($canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def errorMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isErrorEnabled) {
          $underlying.error($canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def errorMessageArgs[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isErrorEnabled) {
            $underlying.error($canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
            $canLogEv.afterLog($a)
          }"""
    } else {
      q"""if ($underlying.isErrorEnabled) {
            $underlying.error($canLogEv.logMessage($message, $a), ..$args)
            $canLogEv.afterLog($a)
          }"""
    }
  }

  def errorMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isErrorEnabled($marker)) {
          $underlying.error($marker, $canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def errorMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isErrorEnabled($marker)) {
          $underlying.error($marker, $canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def errorMessageArgsMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isErrorEnabled($marker)) {
          $underlying.error($marker, $canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
          $canLogEv.afterLog($a)
        }"""
    } else {
      q"""if ($underlying.isErrorEnabled($marker)) {
          $underlying.error($marker, $canLogEv.logMessage($message, $a), ..$args)
          $canLogEv.afterLog($a)
        }"""
    }
  }

  def errorCode[A](c: LoggerContext[A])(body: c.Expr[Unit])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isErrorEnabled) {
          $underlying.error($canLogEv.logMessage($body))
          $canLogEv.afterLog($a)
        }"""
  }

  // Warn

  def warnMessage[A](c: LoggerContext[A])(message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isWarnEnabled) {
          $underlying.warn($canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def warnMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isWarnEnabled) {
          $underlying.warn($canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def warnMessageArgs[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isWarnEnabled) {
            $underlying.warn($canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
            $canLogEv.afterLog($a)
          }"""
    } else {
      q"""if ($underlying.isWarnEnabled) {
            $underlying.warn($canLogEv.logMessage($message, $a), ..$args)
            $canLogEv.afterLog($a)
          }"""
    }
  }

  def warnMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isWarnEnabled($marker)) {
          $underlying.warn($marker, $canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def warnMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isWarnEnabled($marker)) {
          $underlying.warn($marker, $canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def warnMessageArgsMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isWarnEnabled($marker)) {
          $underlying.warn($marker, $canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
          $canLogEv.afterLog($a)
        }"""
    } else {
      q"""if ($underlying.isWarnEnabled($marker)) {
          $underlying.warn($marker, $canLogEv.logMessage($message, $a), ..$args)
          $canLogEv.afterLog($a)
        }"""
    }
  }

  def warnCode[A](c: LoggerContext[A])(body: c.Expr[Unit])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isWarnEnabled) {
          $underlying.warn($canLogEv.logMessage($body))
          $canLogEv.afterLog($a)
        }"""
  }

  // Info

  def infoMessage[A](c: LoggerContext[A])(message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isInfoEnabled) {
          $underlying.info($canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def infoMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isInfoEnabled) {
          $underlying.info($canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def infoMessageArgs[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isInfoEnabled) {
            $underlying.info($canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
            $canLogEv.afterLog($a)
          }"""
    } else {
      q"""if ($underlying.isInfoEnabled) {
            $underlying.info($canLogEv.logMessage($message, $a), ..$args)
            $canLogEv.afterLog($a)
          }"""
    }
  }

  def infoMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isInfoEnabled($marker)) {
          $underlying.info($marker, $canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def infoMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isInfoEnabled($marker)) {
          $underlying.info($marker, $canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def infoMessageArgsMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isInfoEnabled($marker)) {
          $underlying.info($marker, $canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
          $canLogEv.afterLog($a)
        }"""
    } else {
      q"""if ($underlying.isInfoEnabled($marker)) {
          $underlying.info($marker, $canLogEv.logMessage($message, $a), ..$args)
          $canLogEv.afterLog($a)
        }"""
    }
  }

  def infoCode[A](c: LoggerContext[A])(body: c.Expr[Unit])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isInfoEnabled) {
          $underlying.info($canLogEv.logMessage($body))
          $canLogEv.afterLog($a)
        }"""
  }

  // Debug

  def debugMessage[A](c: LoggerContext[A])(message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isDebugEnabled) {
          $underlying.debug($canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def debugMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isDebugEnabled) {
          $underlying.debug($canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def debugMessageArgs[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isDebugEnabled) {
            $underlying.debug($canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
            $canLogEv.afterLog($a)
          }"""
    } else {
      q"""if ($underlying.isDebugEnabled) {
            $underlying.debug($canLogEv.logMessage($message, $a), ..$args)
            $canLogEv.afterLog($a)
          }"""
    }
  }

  def debugMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isDebugEnabled($marker)) {
          $underlying.debug($marker, $canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def debugMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isDebugEnabled($marker)) {
          $underlying.debug($marker, $canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def debugMessageArgsMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isDebugEnabled($marker)) {
          $underlying.debug($marker, $canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
          $canLogEv.afterLog($a)
        }"""
    } else {
      q"""if ($underlying.isDebugEnabled($marker)) {
          $underlying.debug($marker, $canLogEv.logMessage($message, $a), ..$args)
          $canLogEv.afterLog($a)
        }"""
    }
  }

  def debugCode[A](c: LoggerContext[A])(body: c.Expr[Unit])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isDebugEnabled) {
          $underlying.debug($canLogEv.logMessage($body))
          $canLogEv.afterLog($a)
        }"""
  }

  // Trace

  def traceMessage[A](c: LoggerContext[A])(message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isTraceEnabled) {
          $underlying.trace($canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def traceMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isTraceEnabled) {
          $underlying.trace($canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def traceMessageArgs[A](
      c: LoggerContext[A]
  )(message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isTraceEnabled) {
            $underlying.trace($canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
            $canLogEv.afterLog($a)
          }"""
    } else {
      q"""if ($underlying.isTraceEnabled) {
            $underlying.trace($canLogEv.logMessage($message, $a), ..$args)
            $canLogEv.afterLog($a)
          }"""
    }
  }

  def traceMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isTraceEnabled($marker)) {
          $underlying.trace($marker, $canLogEv.logMessage($message, $a))
          $canLogEv.afterLog($a)
        }"""
  }

  def traceMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isTraceEnabled($marker)) {
          $underlying.trace($marker, $canLogEv.logMessage($message, $a), $cause)
          $canLogEv.afterLog($a)
        }"""
  }

  def traceMessageArgsMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[String], args: c.Expr[Any]*)(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    if (args.length == 2) {
      q"""if ($underlying.isTraceEnabled($marker)) {
          $underlying.trace($marker, $canLogEv.logMessage($message, $a), List(${args(0)}, ${args(1)}): _*)
          $canLogEv.afterLog($a)
        }"""
    } else {
      q"""if ($underlying.isTraceEnabled($marker)) {
          $underlying.trace($marker, $canLogEv.logMessage($message, $a), ..$args)
          $canLogEv.afterLog($a)
        }"""
    }
  }

  def traceCode[A](c: LoggerContext[A])(body: c.Expr[Unit])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val underlying = q"${c.prefix}.underlying"
    val canLogEv = q"${c.prefix}.canLogEv"
    q"""if ($underlying.isTraceEnabled) {
          $underlying.trace($canLogEv.logMessage($body))
          $canLogEv.afterLog($a)
        }"""
  }

  def errorAnyMessage[A](c: LoggerContext[A])(message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    errorMessage[A](c)(converted)(a)
  }

  def errorAnyMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    errorMessageCause[A](c)(converted, cause)(a)
  }

  def errorAnyMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    errorMessageMarker[A](c)(marker, converted)(a)
  }

  def errorAnyMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    errorMessageCauseMarker[A](c)(marker, converted, cause)(a)
  }

  def warnAnyMessage[A](c: LoggerContext[A])(message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    warnMessage[A](c)(converted)(a)
  }

  def warnAnyMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    warnMessageCause[A](c)(converted, cause)(a)
  }

  def warnAnyMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    warnMessageMarker[A](c)(marker, converted)(a)
  }

  def warnAnyMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    warnMessageCauseMarker[A](c)(marker, converted, cause)(a)
  }

  def infoAnyMessage[A](c: LoggerContext[A])(message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    infoMessage[A](c)(converted)(a)
  }

  def infoAnyMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    infoMessageCause[A](c)(converted, cause)(a)
  }

  def infoAnyMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    infoMessageMarker[A](c)(marker, converted)(a)
  }

  def infoAnyMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    infoMessageCauseMarker[A](c)(marker, converted, cause)(a)
  }

  def debugAnyMessage[A](c: LoggerContext[A])(message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    debugMessage[A](c)(converted)(a)
  }

  def debugAnyMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    debugMessageCause[A](c)(converted, cause)(a)
  }

  def debugAnyMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    debugMessageMarker[A](c)(marker, converted)(a)
  }

  def debugAnyMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    debugMessageCauseMarker[A](c)(marker, converted, cause)(a)
  }

  def traceAnyMessage[A](c: LoggerContext[A])(message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    traceMessage[A](c)(converted)(a)
  }

  def traceAnyMessageCause[A](
      c: LoggerContext[A]
  )(message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    traceMessageCause[A](c)(converted, cause)(a)
  }

  def traceAnyMessageMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    traceMessageMarker[A](c)(marker, converted)(a)
  }

  def traceAnyMessageCauseMarker[A](
      c: LoggerContext[A]
  )(marker: c.Expr[Marker], message: c.Expr[Any], cause: c.Expr[Throwable])(a: c.Expr[A]): c.universe.Tree = {
    import c.universe._
    val converted = c.Expr[String](q"_root_.java.lang.String.valueOf($message.asInstanceOf[_root_.scala.AnyRef])")
    traceMessageCauseMarker[A](c)(marker, converted, cause)(a)
  }
}
