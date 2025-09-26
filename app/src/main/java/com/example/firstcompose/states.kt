package com.example.firstcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun statellessExample (count : Int ,inCreament: ()->Unit, Decreament: ()->Unit){




        Column (modifier = Modifier.padding(50.dp)){

            Text("Counter =$count ")

            Button(inCreament) { // the button text
                Text("increment")

            }
            Button(Decreament) {
                Text("decrement")
            }
        }


}

@Composable
@Preview(showSystemUi = true)
fun StatefulParentlPreview (){
    var Count by rememberSaveable { mutableStateOf(0) }
    statellessExample(Count, {Count++},{Count--})
}

