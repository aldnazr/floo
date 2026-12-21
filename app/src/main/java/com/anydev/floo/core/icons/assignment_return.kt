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
val assignment_return: ImageVector
  get() {
    if (_assignment_return != null) {
      return _assignment_return!!
    }
    _assignment_return =
      ImageVector.Builder(
          name = "assignment_return",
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
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(12f, 16f)
            lineToRelative(1.4f, -1.4f)
            lineTo(11.83f, 13f)
            horizontalLineTo(16f)
            verticalLineTo(11f)
            horizontalLineTo(11.83f)
            lineTo(13.4f, 9.4f)
            lineTo(12f, 8f)
            lineTo(8f, 12f)
            lineToRelative(4f, 4f)
            close()
            moveTo(5f, 21f)
            quadTo(4.18f, 21f, 3.59f, 20.41f)
            reflectiveQuadTo(3f, 19f)
            verticalLineTo(5f)
            quadTo(3f, 4.17f, 3.59f, 3.59f)
            reflectiveQuadTo(5f, 3f)
            horizontalLineTo(9.2f)
            quadTo(9.53f, 2.1f, 10.29f, 1.55f)
            reflectiveQuadTo(12f, 1f)
            reflectiveQuadToRelative(1.71f, 0.55f)
            reflectiveQuadTo(14.8f, 3f)
            horizontalLineTo(19f)
            quadToRelative(0.83f, 0f, 1.41f, 0.59f)
            reflectiveQuadTo(21f, 5f)
            verticalLineTo(19f)
            quadToRelative(0f, 0.82f, -0.59f, 1.41f)
            reflectiveQuadTo(19f, 21f)
            horizontalLineTo(5f)
            close()
            moveTo(5f, 19f)
            horizontalLineTo(19f)
            verticalLineTo(5f)
            horizontalLineTo(5f)
            verticalLineTo(19f)
            close()
            moveTo(12.54f, 4.04f)
            quadTo(12.75f, 3.82f, 12.75f, 3.5f)
            quadToRelative(0f, -0.33f, -0.21f, -0.54f)
            reflectiveQuadTo(12f, 2.75f)
            reflectiveQuadTo(11.46f, 2.96f)
            reflectiveQuadTo(11.25f, 3.5f)
            quadToRelative(0f, 0.32f, 0.21f, 0.54f)
            reflectiveQuadTo(12f, 4.25f)
            reflectiveQuadTo(12.54f, 4.04f)
            close()
            moveTo(5f, 19f)
            verticalLineTo(5f)
            verticalLineTo(19f)
            close()
          }
        }
        .build()
    return _assignment_return!!
  }

private var _assignment_return: ImageVector? = null
