package com.fundevs.mathviewer.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.fundevs.mathviewer.MathViewer

private val examples = listOf(
    "\$\$e=mc^2\$\$",
    "x={-b±√{b^2-4ac}}/{2a}",
    "∑↙{i=1}↖n i^2",
    "a<b",
    "\\text\"speed\"=d/t",
)

private val colors = listOf("#000000", "#1E88E5", "#E53935")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) { Demo() }
            }
        }
    }
}

@Composable
private fun Demo() {
    var example by rememberSaveable { mutableIntStateOf(0) }
    var formula by rememberSaveable { mutableStateOf(examples[0]) }
    var size by rememberSaveable { mutableFloatStateOf(24f) }
    var color by rememberSaveable { mutableIntStateOf(0) }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = formula,
            onValueChange = { formula = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.formula_hint)) },
            singleLine = true,
        )

        val sizeLabel = stringResource(R.string.text_size)
        Slider(
            value = size,
            onValueChange = { size = it },
            modifier = Modifier.semantics { contentDescription = sizeLabel },
            valueRange = 12f..48f,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    example = (example + 1) % examples.size
                    formula = examples[example]
                },
                modifier = Modifier.weight(1f),
            ) { Text(stringResource(R.string.next_example)) }

            Button(
                onClick = { color = (color + 1) % colors.size },
                modifier = Modifier.weight(1f),
            ) { Text(stringResource(R.string.change_color)) }
        }

        AndroidView(
            factory = { MathViewer(it) },
            modifier = Modifier.fillMaxWidth(),
            update = {
                it.setFormula(formula)
                it.setTextSize(size.toInt())
                it.setTextColor(colors[color])
            },
        )
    }
}
