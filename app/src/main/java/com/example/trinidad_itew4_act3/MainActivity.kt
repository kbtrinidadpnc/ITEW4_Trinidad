package com.example.trinidad_itew4_act3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.trinidad_itew4_act3.ui.showcase.ComponentShowcaseScreen
import com.example.trinidad_itew4_act3.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var useDynamic by rememberSaveable { mutableStateOf(true) }
            AppTheme(dynamicColor = useDynamic) {
                ComponentShowcaseScreen(
                    useDynamic = useDynamic,
                    onDynamicChange = { useDynamic = it },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
