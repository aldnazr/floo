package com.anydev.floo.core.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
val iconChatFilled: ImageVector
  get() {
    if (_chatFilled != null) {
      return _chatFilled!!
    }
    _chatFilled =
      ImageVector.Builder(
        name = "chat",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
      )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.NonZero,
          ) {
            moveTo(2f, 22f)
            verticalLineTo(4f)
            quadTo(2f, 3.17f, 2.59f, 2.59f)
            reflectiveQuadTo(4f, 2f)
            horizontalLineTo(20f)
            quadToRelative(0.83f, 0f, 1.41f, 0.59f)
            reflectiveQuadTo(22f, 4f)
            verticalLineTo(16f)
            quadToRelative(0f, 0.82f, -0.59f, 1.41f)
            reflectiveQuadTo(20f, 18f)
            horizontalLineTo(6f)
            lineTo(2f, 22f)
            close()
            moveTo(6f, 14f)
            horizontalLineToRelative(8f)
            verticalLineTo(12f)
            horizontalLineTo(6f)
            verticalLineToRelative(2f)
            close()
            moveTo(6f, 11f)
            horizontalLineTo(18f)
            verticalLineTo(9f)
            horizontalLineTo(6f)
            verticalLineToRelative(2f)
            close()
            moveTo(6f, 8f)
            horizontalLineTo(18f)
            verticalLineTo(6f)
            horizontalLineTo(6f)
            verticalLineTo(8f)
            close()
          }
        }
        .build()
    return _chatFilled!!
  }

private var _chatFilled: ImageVector? = null
