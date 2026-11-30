package com.minthanhtike.testinggit.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TestingOne(modifier: Modifier = Modifier) {
    var firstState by remember { mutableStateOf(true) }
    Column(
        modifier = modifier
            .safeContentPadding()
            .padding(top = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Red)
                    .border(
                        shape = RoundedCornerShape( 2.dp),
                        border = BorderStroke(width = 1.dp, color = Color.Cyan)
                    )
                    .clickable(onClick = {
                        firstState = !firstState
                    })
            )
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Green)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Green)
            )
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Blue)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Magenta)
            )
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Black)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Red)
            )
            Box(
                modifier = modifier
                    .width(50.dp)
                    .height(50.dp)
                    .background(color = Color.Gray)
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun TestingOnePrev() {
    TestingOne()
}