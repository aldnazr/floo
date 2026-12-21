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
val report: ImageVector
    get() {
        if (_report != null) {
            return _report!!
        }
        _report = ImageVector.Builder(
            name = "report",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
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
                moveTo(12f, 17f)
                quadToRelative(0.43f, 0f, 0.71f, -0.29f)
                quadTo(13f, 16.43f, 13f, 16f)
                reflectiveQuadTo(12.71f, 15.29f)
                reflectiveQuadTo(12f, 15f)
                reflectiveQuadToRelative(-0.71f, 0.29f)
                reflectiveQuadTo(11f, 16f)
                reflectiveQuadToRelative(0.29f, 0.71f)
                reflectiveQuadTo(12f, 17f)
                close()
                moveTo(11f, 13f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                close()
                moveTo(8.25f, 21f)
                lineTo(3f, 15.75f)
                verticalLineTo(8.25f)
                lineTo(8.25f, 3f)
                horizontalLineToRelative(7.5f)
                lineTo(21f, 8.25f)
                verticalLineToRelative(7.5f)
                lineTo(15.75f, 21f)
                horizontalLineTo(8.25f)
                close()
                moveTo(9.1f, 19f)
                horizontalLineToRelative(5.8f)
                lineTo(19f, 14.9f)
                verticalLineTo(9.1f)
                lineTo(14.9f, 5f)
                horizontalLineTo(9.1f)
                lineTo(5f, 9.1f)
                verticalLineToRelative(5.8f)
                lineTo(9.1f, 19f)
                close()
                moveTo(12f, 12f)
                close()
            }
        }.build()
        return _report!!
    }

private var _report: ImageVector? = null
