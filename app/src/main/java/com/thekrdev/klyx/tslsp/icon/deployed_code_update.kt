package com.thekrdev.klyx.tslsp.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val deployed_code_update: ImageVector
    get() {
        if (_deployed_code_update != null) {
            return _deployed_code_update!!
        }
        _deployed_code_update =
            ImageVector.Builder(
                name = "deployed_code_update",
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
                        moveTo(18f, 22f)
                        lineToRelative(3f, -3f)
                        lineTo(20.3f, 18.3f)
                        lineToRelative(-1.8f, 1.8f)
                        verticalLineTo(16f)
                        horizontalLineToRelative(-1f)
                        verticalLineToRelative(4.1f)
                        lineTo(15.7f, 18.3f)
                        lineTo(15f, 19f)
                        lineToRelative(3f, 3f)
                        close()
                        moveTo(12f, 4f)
                        lineTo(6.08f, 7.43f)
                        lineTo(12f, 10.85f)
                        lineTo(17.93f, 7.43f)
                        lineTo(12f, 4f)
                        close()
                        moveTo(3f, 15.98f)
                        verticalLineTo(8.02f)
                        quadToRelative(0f, -0.55f, 0.26f, -1f)
                        reflectiveQuadTo(4f, 6.3f)
                        lineTo(11f, 2.27f)
                        quadToRelative(0.25f, -0.13f, 0.49f, -0.2f)
                        reflectiveQuadTo(12f, 2f)
                        quadToRelative(0.28f, 0f, 0.53f, 0.07f)
                        reflectiveQuadTo(13f, 2.27f)
                        lineTo(20f, 6.3f)
                        quadToRelative(0.48f, 0.27f, 0.74f, 0.72f)
                        reflectiveQuadToRelative(0.26f, 1f)
                        verticalLineTo(12f)
                        quadToRelative(-0.45f, 0f, -1f, 0f)
                        reflectiveQuadToRelative(-1f, 0f)
                        verticalLineTo(9.1f)
                        lineToRelative(-7.02f, 4.05f)
                        lineTo(5f, 9.1f)
                        verticalLineToRelative(6.85f)
                        lineToRelative(6f, 3.48f)
                        quadToRelative(0f, 0.52f, 0f, 1.15f)
                        reflectiveQuadToRelative(0f, 1.15f)
                        lineTo(4f, 17.7f)
                        quadTo(3.53f, 17.43f, 3.26f, 16.98f)
                        quadTo(3f, 16.52f, 3f, 15.98f)
                        close()
                        moveToRelative(11.46f, 6.56f)
                        quadTo(13f, 21.08f, 13f, 19f)
                        reflectiveQuadToRelative(1.46f, -3.54f)
                        reflectiveQuadTo(18f, 14f)
                        reflectiveQuadToRelative(3.54f, 1.46f)
                        reflectiveQuadTo(23f, 19f)
                        reflectiveQuadToRelative(-1.46f, 3.54f)
                        reflectiveQuadTo(18f, 24f)
                        quadToRelative(-2.07f, 0f, -3.54f, -1.46f)
                        close()
                        moveTo(12f, 11.73f)
                        close()
                    }
                }
                .build()
        return _deployed_code_update!!
    }

private var _deployed_code_update: ImageVector? = null