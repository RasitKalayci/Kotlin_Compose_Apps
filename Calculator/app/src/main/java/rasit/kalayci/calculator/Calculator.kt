package rasit.kalayci.calculator

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import rasit.kalayci.calculator.ui.theme.CalculatorViewModel


val buttonList = listOf(
     "C", "(", ")", "/",
     "7", "8", "9", "*",
     "4", "5", "6", "-",
     "1", "2", "3", "+",
     "AC","0", ".", "=",
 )


@Composable
fun Calculator(modifier: Modifier = Modifier,viewModel: CalculatorViewModel ) {
    val equationText = viewModel.equationText.observeAsState()
    val resultText = viewModel.resultText.observeAsState()
    Box(modifier = modifier){
        Text(text = "Calculator")
        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.End
        ) {
            Text(text = equationText.value?:"",
                style = TextStyle(
                fontSize = 25.sp,
                textAlign = TextAlign.End),
                maxLines = 5,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(text = resultText.value?:"",
                style = TextStyle(
                    fontSize = 60.sp,
                    textAlign = TextAlign.End),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),

            ){
               items(buttonList){
                   CalculatorButton(btn = it,onButtonClick = {viewModel.onButtonPress(it)})
               }
            }

        }


    }

}
@Composable
fun CalculatorButton(btn: String,onButtonClick: () -> Unit = {}){
    Box(modifier = Modifier.padding(5.dp)){
        FloatingActionButton(onClick = { onButtonClick()},
            containerColor = ButtonColor(btn)
        )

        {
            Text(text = btn,
                color = Color.White,
            )

        }

    }
}
@Composable
fun ButtonColor(btn: String,) : Color{
    if (btn== "1"|| btn== "2"|| btn== "3"|| btn== "4"|| btn== "5"|| btn== "6"|| btn== "7"|| btn== "8"|| btn== "9"|| btn== "0")
        return Color.Black
    return colorResource(R.color.my_color)





}