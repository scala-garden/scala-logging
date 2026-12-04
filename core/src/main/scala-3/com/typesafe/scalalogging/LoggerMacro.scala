package com.typesafe.scalalogging

import org.slf4j.Marker
import scala.quoted.*
import org.slf4j.{Logger as Underlying}

private[scalalogging] object LoggerMacro {

  // Error

  def errorMessage(underlying: Expr[Underlying], message: Expr[String])(using Quotes): Expr[Unit] = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    errorMessageArgs(underlying, messageFormat, Expr.ofSeq(args))
  }

  def errorMessageCause(underlying: Expr[Underlying], message: Expr[String], cause: Expr[Throwable])(using Quotes) =
    '{ if ($underlying.isErrorEnabled) $underlying.error($message, $cause) }

  def errorMessageArgs(underlying: Expr[Underlying], message: Expr[String], args: Expr[Seq[Any]])(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isErrorEnabled) $underlying.error($message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{ if ($underlying.isErrorEnabled) $underlying.error($message, ${ anyRefArgs.singleArgument.get }) }
    else
      '{ if ($underlying.isErrorEnabled) $underlying.error($message, ${ anyRefArgs.arguments }*) }
  }

  def errorMessageMarker(underlying: Expr[Underlying], marker: Expr[Marker], message: Expr[String])(using Quotes) = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    errorMessageArgsMarker(underlying, marker, messageFormat, Expr.ofSeq(args))
  }

  def errorMessageCauseMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      cause: Expr[Throwable]
  )(using Quotes) =
    '{ if ($underlying.isErrorEnabled($marker)) $underlying.error($marker, $message, $cause) }

  def errorMessageArgsMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      args: Expr[Seq[Any]]
  )(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isErrorEnabled($marker)) $underlying.error($marker, $message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{
        if ($underlying.isErrorEnabled($marker))
          $underlying.error($marker, $message, ${ anyRefArgs.singleArgument.get })
      }
    else
      '{ if ($underlying.isErrorEnabled($marker)) $underlying.error($marker, $message, ${ anyRefArgs.arguments }*) }
  }

  def errorCode(underlying: Expr[Underlying], body: Expr[Unit])(using Quotes) =
    '{ if ($underlying.isErrorEnabled) $body }

  // Warn

  def warnMessage(underlying: Expr[Underlying], message: Expr[String])(using Quotes): Expr[Unit] = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    warnMessageArgs(underlying, messageFormat, Expr.ofSeq(args))
  }

  def warnMessageCause(underlying: Expr[Underlying], message: Expr[String], cause: Expr[Throwable])(using Quotes) =
    '{ if ($underlying.isWarnEnabled) $underlying.warn($message, $cause) }

  def warnMessageArgs(underlying: Expr[Underlying], message: Expr[String], args: Expr[Seq[Any]])(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isWarnEnabled) $underlying.warn($message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{ if ($underlying.isWarnEnabled) $underlying.warn($message, ${ anyRefArgs.singleArgument.get }) }
    else
      '{ if ($underlying.isWarnEnabled) $underlying.warn($message, ${ anyRefArgs.arguments }*) }
  }

  def warnMessageMarker(underlying: Expr[Underlying], marker: Expr[Marker], message: Expr[String])(using Quotes) = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    warnMessageArgsMarker(underlying, marker, messageFormat, Expr.ofSeq(args))
  }

  def warnMessageCauseMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      cause: Expr[Throwable]
  )(using Quotes) =
    '{ if ($underlying.isWarnEnabled($marker)) $underlying.warn($marker, $message, $cause) }

  def warnMessageArgsMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      args: Expr[Seq[Any]]
  )(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isWarnEnabled($marker)) $underlying.warn($marker, $message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{
        if ($underlying.isWarnEnabled($marker)) $underlying.warn($marker, $message, ${ anyRefArgs.singleArgument.get })
      }
    else
      '{ if ($underlying.isWarnEnabled($marker)) $underlying.warn($marker, $message, ${ anyRefArgs.arguments }*) }
  }

  def warnCode(underlying: Expr[Underlying], body: Expr[Unit])(using Quotes) =
    '{ if ($underlying.isWarnEnabled) $body }

  // Info

  def infoMessage(underlying: Expr[Underlying], message: Expr[String])(using Quotes): Expr[Unit] = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    infoMessageArgs(underlying, messageFormat, Expr.ofSeq(args))
  }

  def infoMessageCause(underlying: Expr[Underlying], message: Expr[String], cause: Expr[Throwable])(using Quotes) =
    '{ if ($underlying.isInfoEnabled) $underlying.info($message, $cause) }

  def infoMessageArgs(underlying: Expr[Underlying], message: Expr[String], args: Expr[Seq[Any]])(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isInfoEnabled) $underlying.info($message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{ if ($underlying.isInfoEnabled) $underlying.info($message, ${ anyRefArgs.singleArgument.get }) }
    else
      '{ if ($underlying.isInfoEnabled) $underlying.info($message, ${ anyRefArgs.arguments }*) }
  }

  def infoMessageMarker(underlying: Expr[Underlying], marker: Expr[Marker], message: Expr[String])(using Quotes) = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    infoMessageArgsMarker(underlying, marker, messageFormat, Expr.ofSeq(args))
  }

  def infoMessageCauseMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      cause: Expr[Throwable]
  )(using Quotes) =
    '{ if ($underlying.isInfoEnabled($marker)) $underlying.info($marker, $message, $cause) }

  def infoMessageArgsMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      args: Expr[Seq[Any]]
  )(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isInfoEnabled($marker)) $underlying.info($marker, $message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{
        if ($underlying.isInfoEnabled($marker)) $underlying.info($marker, $message, ${ anyRefArgs.singleArgument.get })
      }
    else
      '{ if ($underlying.isInfoEnabled($marker)) $underlying.info($marker, $message, ${ anyRefArgs.arguments }*) }
  }

  def infoCode(underlying: Expr[Underlying], body: Expr[Unit])(using Quotes) =
    '{ if ($underlying.isInfoEnabled) $body }

  // Debug

  def debugMessage(underlying: Expr[Underlying], message: Expr[String])(using Quotes): Expr[Unit] = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    debugMessageArgs(underlying, messageFormat, Expr.ofSeq(args))
  }

  def debugMessageCause(underlying: Expr[Underlying], message: Expr[String], cause: Expr[Throwable])(using Quotes) =
    '{ if ($underlying.isDebugEnabled) $underlying.debug($message, $cause) }

  def debugMessageArgs(underlying: Expr[Underlying], message: Expr[String], args: Expr[Seq[Any]])(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isDebugEnabled) $underlying.debug($message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{ if ($underlying.isDebugEnabled) $underlying.debug($message, ${ anyRefArgs.singleArgument.get }) }
    else
      '{ if ($underlying.isDebugEnabled) $underlying.debug($message, ${ anyRefArgs.arguments }*) }
  }

  def debugMessageMarker(underlying: Expr[Underlying], marker: Expr[Marker], message: Expr[String])(using Quotes) = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    debugMessageArgsMarker(underlying, marker, messageFormat, Expr.ofSeq(args))
  }

  def debugMessageCauseMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      cause: Expr[Throwable]
  )(using Quotes) =
    '{ if ($underlying.isDebugEnabled($marker)) $underlying.debug($marker, $message, $cause) }

  def debugMessageArgsMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      args: Expr[Seq[Any]]
  )(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isDebugEnabled($marker)) $underlying.debug($marker, $message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{
        if ($underlying.isDebugEnabled($marker))
          $underlying.debug($marker, $message, ${ anyRefArgs.singleArgument.get })
      }
    else
      '{ if ($underlying.isDebugEnabled($marker)) $underlying.debug($marker, $message, ${ anyRefArgs.arguments }*) }
  }

  def debugCode(underlying: Expr[Underlying], body: Expr[Unit])(using Quotes) =
    '{ if ($underlying.isDebugEnabled) $body }

  // Trace

  def traceMessage(underlying: Expr[Underlying], message: Expr[String])(using Quotes): Expr[Unit] = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    traceMessageArgs(underlying, messageFormat, Expr.ofSeq(args))
  }

  def traceMessageCause(underlying: Expr[Underlying], message: Expr[String], cause: Expr[Throwable])(using Quotes) =
    '{ if ($underlying.isTraceEnabled) $underlying.trace($message, $cause) }

  def traceMessageArgs(underlying: Expr[Underlying], message: Expr[String], args: Expr[Seq[Any]])(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isTraceEnabled) $underlying.trace($message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{ if ($underlying.isTraceEnabled) $underlying.trace($message, ${ anyRefArgs.singleArgument.get }) }
    else
      '{ if ($underlying.isTraceEnabled) $underlying.trace($message, ${ anyRefArgs.arguments }*) }
  }

  def traceMessageMarker(underlying: Expr[Underlying], marker: Expr[Marker], message: Expr[String])(using Quotes) = {
    val (messageFormat, args) = deconstructInterpolatedMessage(message)
    traceMessageArgsMarker(underlying, marker, messageFormat, Expr.ofSeq(args))
  }

  def traceMessageCauseMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      cause: Expr[Throwable]
  )(using Quotes) =
    '{ if ($underlying.isTraceEnabled($marker)) $underlying.trace($marker, $message, $cause) }

  def traceMessageArgsMarker(
      underlying: Expr[Underlying],
      marker: Expr[Marker],
      message: Expr[String],
      args: Expr[Seq[Any]]
  )(using Quotes) = {
    val anyRefArgs = formatArgs(args)
    if (anyRefArgs.isEmpty)
      '{ if ($underlying.isTraceEnabled($marker)) $underlying.trace($marker, $message) }
    else if (anyRefArgs.singleArgument.isDefined)
      '{
        if ($underlying.isTraceEnabled($marker))
          $underlying.trace($marker, $message, ${ anyRefArgs.singleArgument.get })
      }
    else
      '{ if ($underlying.isTraceEnabled($marker)) $underlying.trace($marker, $message, ${ anyRefArgs.arguments }*) }
  }

  def traceCode(underlying: Expr[Underlying], body: Expr[Unit])(using Quotes) =
    '{ if ($underlying.isTraceEnabled) $body }

  /** Checks whether `message` is an interpolated string and transforms it into SLF4J string interpolation. */
  private def deconstructInterpolatedMessage(message: Expr[String])(using Quotes): (Expr[String], Seq[Expr[Any]]) = {
    import quotes.reflect.*
    import util.*

    message.asTerm match {
      case Inlined(_, _, Apply(Select(Apply(Select(Select(_, "StringContext"), _), messageNode), _), argumentsNode)) =>
        val messageTextPartsOpt: Option[List[String]] =
          messageNode.collectFirst { case Typed(Repeated(ls, _), _) =>
            ls.collect { case Literal(StringConstant(s)) => s }
          }
        val argsOpt: Option[List[Term]] =
          argumentsNode.collectFirst { case Typed(Repeated(ls, _), _) =>
            ls
          }

        (messageTextPartsOpt, argsOpt) match {
          case (Some(messageTextParts), Some(args)) =>
            val format = messageTextParts.iterator
              // Emulate standard interpolator escaping
              .map(StringContext.processEscapes)
              // Escape literal slf4j format anchors if the resulting call will require a format string
              .map(str => if (args.nonEmpty) str.replace("{}", "\\{}") else str)
              .mkString("{}")

            val formatArgs = args.map(_.asExpr)

            (Expr(format), formatArgs)
          case _ =>
            (message, Seq.empty)
        }
      case _ => (message, Seq.empty)
    }
  }
  final case class FormattedArgs(
      arguments: Expr[Seq[AnyRef]],
      singleArgument: Option[Expr[AnyRef]],
      isEmpty: Boolean
  )

  def formatArgs(args: Expr[Seq[Any]])(using Quotes): FormattedArgs = args match {
    case Varargs(values) =>
      val refs = values.map(value => '{ $value.asInstanceOf[AnyRef] })
      FormattedArgs(Expr.ofSeq(refs), if (refs.size == 1) refs.headOption else None, refs.isEmpty)
    case _ =>
      // Keep runtime sequences intact; their elements and size need not be known to the compiler.
      FormattedArgs('{ $args.map(_.asInstanceOf[AnyRef]) }, None, false)
  }
}
