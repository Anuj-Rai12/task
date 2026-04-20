package com.example.prac.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.prac.datamodel.ProductResponseItem
import com.example.prac.viewmodel.ProductViewModel
import kotlin.random.Random


@Composable
fun myMainScreen(viewModel: ProductViewModel) {
    val productList by viewModel.productList.collectAsStateWithLifecycle()
    val productSelection by viewModel.productSelectedList.collectAsStateWithLifecycle()


    Scaffold(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(it),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Check Box Task",
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    color = Color.Black,
                    fontSize = 16.sp
                )
            )


            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                items(items = productSelection, key = { it.id ?: Random.nextInt() }) { product ->
                    listItem(
                        isSelected = true,
                        data = product,
                        onCheckedChange = { flg ->
                            val index = productSelection.indexOf(product)
                            if (index != -1) viewModel.onItemSelected(index = index, isSelected = flg)
                        }
                    )
                }

                items(items = productList, key = { it.id ?: Random.nextInt() }) { product ->
                    listItem(
                        isSelected = false,
                        data = product,
                        onCheckedChange = { flg ->
                            val index = productList.indexOf(product)
                            if (index != -1) viewModel.onItemSelected(index = index, isSelected = flg)
                        }
                    )
                }

            }

        }

    }
}


@Composable
fun listItem(isSelected: Boolean, data: ProductResponseItem, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Checkbox(
            checked = isSelected,
            onCheckedChange = onCheckedChange
        )

        Text(text = data.title ?: "---", color = Color.Black)
    }
}


@Composable
@Preview(name = "Light Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
private fun _myScreen() {
    myMainScreen(viewModel = viewModel())
}
