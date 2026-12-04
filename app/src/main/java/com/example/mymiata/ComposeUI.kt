package com.example.mymiata

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.sceneview.SceneView
import io.github.sceneview.SurfaceType
import io.github.sceneview.math.Position
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader

@Composable
fun CarViewer(modelPath: String, modifier: Modifier) {
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val model = rememberModelInstance(modelLoader, modelPath)

    SceneView(
        isOpaque = false,
        surfaceType = SurfaceType.TextureSurface,
        modifier = modifier,
        engine = engine,
        modelLoader = modelLoader
    ) {
        model?.let {
            ModelNode(
                modelInstance = it,
                scaleToUnits = 2.5f,
                centerOrigin = Position(0F, 0F, 0F),
                rotation = io.github.sceneview.math.Rotation(y = 180f)
            )
        }
    }
}