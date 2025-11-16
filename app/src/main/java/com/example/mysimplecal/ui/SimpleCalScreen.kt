package com.example.mysimplecal.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.getString
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mysimplecal.R

/**
 * This screen uses the row buttons to create the screen for the calculator app
 * Due to the unique design for the first row, the first row is created separately here
 */
@Composable
fun CalculatorScreen(
    modifier: Modifier = Modifier,
    viewModel: SimpleCalViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Column(
        modifier.fillMaxSize()
            .padding(8.dp)
    ) {
        // The display section for inputs and result
        Column(
            Modifier.weight(4f).fillMaxSize()
        ) {
            Text(
                uiState.inputs, Modifier.fillMaxWidth().weight(2f)
                    .wrapContentHeight(Alignment.CenterVertically),
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.displayMedium
            )

            Text(
                uiState.result, Modifier.fillMaxWidth().weight(1f),
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.displaySmall
            )
        }

        HorizontalDivider(Modifier.fillMaxWidth(), 1.dp)

        // The input keypads for the calculator
        Column(
            Modifier.weight(6f)
                .padding(vertical = 8.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalButton(
                    viewModel::clear, Modifier.size(76.dp),
                    shape = CircleShape
                ) { Text(
                    stringResource(R.string.clear), color = Color.Red,
                    style = MaterialTheme.typography.titleLarge
                ) }

                FilledTonalButton(
                    {}, Modifier.size(76.dp),
                    shape = CircleShape
                ) { Text(
                    stringResource(R.string.brackets),
                    style = MaterialTheme.typography.titleLarge
                ) }

                FilledTonalButton(
                    { val string = getString(context, R.string.minus)
                        viewModel.onButtonClick(string) },
                    Modifier.size(76.dp),
                    shape = CircleShape
                ) { Text(
                    stringResource(R.string.minus),
                    style = MaterialTheme.typography.titleLarge
                ) }

                FilledTonalButton(
                    viewModel::backspace, Modifier.size(76.dp),
                    shape = CircleShape
                ) { Icon(
                        painter = painterResource(R.drawable.baseline_backspace_24),
                        "backspace"
                    ) }
            }

            RowButtons(
                R.string.seven, R.string.eight,
                R.string.nine, R.string.divide,
                { val string = getString(context, R.string.seven)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.eight)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.nine)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.divide)
                    viewModel.onButtonClick(string) }
            )

            RowButtons(
                R.string.four, R.string.five,
                R.string.six, R.string.multiply,
                { val string = getString(context, R.string.four)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.five)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.six)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.multiply)
                    viewModel.onButtonClick(string) }
            )

            RowButtons(
                R.string.one, R.string.two,
                R.string.three, R.string.plus,
                { val string = getString(context, R.string.one)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.two)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.three)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.plus)
                    viewModel.onButtonClick(string) }
            )

            RowButtons(
                R.string.decimal, R.string.zero,
                R.string.inverse, R.string.equals,
                { val string = getString(context, R.string.decimal)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.zero)
                    viewModel.onButtonClick(string) },
                { val string = getString(context, R.string.inverse)
                    viewModel.onButtonClick(string) },
                {}
            )
        }
    }
}

/**
 * A row composable that arranges four similar buttons in a row
 */
@Composable
fun RowButtons(
    @StringRes text1: Int,
    @StringRes text2: Int,
    @StringRes text3: Int,
    @StringRes text4: Int,
    onClickButton1: () -> Unit,
    onClickButton2: () -> Unit,
    onClickButton3: () -> Unit,
    onClickButton4: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilledTonalButton(
            onClickButton1, Modifier.size(76.dp),
            shape = CircleShape
        ) { Text(
            stringResource(text1),
            style = MaterialTheme.typography.titleLarge
        ) }

        FilledTonalButton(
            onClickButton2, Modifier.size(76.dp),
            shape = CircleShape
        ) { Text(
            stringResource(text2),
            style = MaterialTheme.typography.titleLarge
        ) }

        FilledTonalButton(
            onClickButton3, Modifier.size(76.dp),
            shape = CircleShape
        ) { Text(
            stringResource(text3),
            style = MaterialTheme.typography.titleLarge
        ) }

        FilledTonalButton(
            onClickButton4, Modifier.size(76.dp),
            shape = CircleShape
        ) { Text(
            stringResource(text4),
            style = MaterialTheme.typography.titleLarge
        ) }
    }
}

@Preview
@Composable
fun MyPreview() {
    RowButtons(
        R.string.decimal, R.string.zero,
        R.string.inverse, R.string.equals,
        {  },
        {  },
        {  },
        {}
    )

    CalculatorScreen()
}