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
val iconContractOutlined: ImageVector
  get() {
    if (_contractOutlined != null) {
      return _contractOutlined!!
    }
    _contractOutlined =
      ImageVector.Builder(
          name = "contract",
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
            moveTo(6f, 22f)
            quadTo(4.75f, 22f, 3.88f, 21.13f)
            reflectiveQuadTo(3f, 19f)
            verticalLineTo(16f)
            horizontalLineTo(6f)
            verticalLineTo(2f)
            horizontalLineTo(21f)
            verticalLineTo(19f)
            quadToRelative(0f, 1.25f, -0.88f, 2.13f)
            reflectiveQuadTo(18f, 22f)
            horizontalLineTo(6f)
            close()
            moveTo(18f, 20f)
            quadToRelative(0.43f, 0f, 0.71f, -0.29f)
            quadTo(19f, 19.43f, 19f, 19f)
            verticalLineTo(4f)
            horizontalLineTo(8f)
            verticalLineTo(16f)
            horizontalLineToRelative(9f)
            verticalLineToRelative(3f)
            quadToRelative(0f, 0.43f, 0.29f, 0.71f)
            reflectiveQuadTo(18f, 20f)
            close()
            moveTo(9f, 9f)
            verticalLineTo(7f)
            horizontalLineToRelative(9f)
            verticalLineTo(9f)
            horizontalLineTo(9f)
            close()
            moveToRelative(0f, 3f)
            verticalLineTo(10f)
            horizontalLineToRelative(9f)
            verticalLineToRelative(2f)
            horizontalLineTo(9f)
            close()
            moveTo(6f, 20f)
            horizontalLineToRelative(9f)
            verticalLineTo(18f)
            horizontalLineTo(5f)
            verticalLineToRelative(1f)
            quadToRelative(0f, 0.43f, 0.29f, 0.71f)
            reflectiveQuadTo(6f, 20f)
            close()
            moveToRelative(0f, 0f)
            quadTo(5.58f, 20f, 5.29f, 20f)
            reflectiveQuadTo(5f, 20f)
            horizontalLineTo(15f)
            horizontalLineTo(6f)
            close()
          }
        }
        .build()
    return _contractOutlined!!
  }

private var _contractOutlined: ImageVector? = null
