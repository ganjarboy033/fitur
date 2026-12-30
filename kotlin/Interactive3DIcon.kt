package dev.bagja.gzmanager.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun Interactive3DAppIcon(
    iconResId: Int,
    contentDescription: String = "GZ Manager 3D Icon",
    modifier: Modifier = Modifier
) {
    var targetRotX by remember { mutableFloatStateOf(0f) }
    var targetRotY by remember { mutableFloatStateOf(0f) }

    val rotX by animateFloatAsState(
        targetValue = targetRotX,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "rotX"
    )
    val rotY by animateFloatAsState(
        targetValue = targetRotY,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "rotY"
    )

    Image(
        painter = painterResource(id = iconResId),
        contentDescription = contentDescription,
        modifier = modifier
            .size(110.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        targetRotX = 0f
                        targetRotY = 0f
                    },
                    onDragCancel = {
                        targetRotX = 0f
                        targetRotY = 0f
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        targetRotY = (targetRotY + dragAmount.x * 0.35f).coerceIn(-35f, 35f)
                        targetRotX = (targetRotX - dragAmount.y * 0.35f).coerceIn(-35f, 35f)
                    }
                )
            }
            .graphicsLayer {
                rotationX = rotX
                rotationY = rotY
                cameraDistance = 12f * density
            }
    )
}
