package com.example.template.app

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.rememberNavController
import com.example.template.app.navigation.NavGraph
import com.example.template.navigation.Navigator
import com.example.template.presentation.resources.ui.theme.AndroidTemplateTheme
import com.example.template.presentation.utilities.compose.LifecycleAwareFlowCollector
import com.example.template.presentation.utilities.compose.SnackbarController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var navigator: Navigator

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val snackbarHostState = remember {
                SnackbarHostState()
            }

            SnackbarEventHandler(snackbarHostState = snackbarHostState)

            AndroidTemplateTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        SnackbarHost(
                            hostState = snackbarHostState
                        )
                    }
                ) { @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter") // Inner padding is handled in screens
                (NavGraph(
                    navController = navController,
                    navigator = navigator
                ))
                }
            }
        }
    }
}

@Composable
fun SnackbarEventHandler(
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    LifecycleAwareFlowCollector(
        flow = SnackbarController.onShowSnackbar,
    ) { event ->
        scope.launch {
            val result = snackbarHostState.showSnackbar(
                message = context.getString(event.message.value),
                actionLabel = event.action?.label?.let { context.getString(it.value) },
                duration = event.duration
            )

            if (result == SnackbarResult.ActionPerformed) {
                event.action?.action?.invoke()
            }
        }
    }
}