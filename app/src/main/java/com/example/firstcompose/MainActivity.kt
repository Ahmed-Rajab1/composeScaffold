package com.example.firstcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    var items : List<String> = listOf("Home","Profile","Sittings")


    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        var selectedItem by rememberSaveable { mutableStateOf(0) }
            Scaffold (
                modifier = Modifier,
                topBar = {
                    TopAppBar(
                        title= {
                            Text("Gym list")
                        }

                    )
                }, floatingActionButton = {
                    FloatingActionButton(onClick ={} ) {

                        Icon(
                            Icons.Default.Add,
                            contentDescription = ""
                            )
                    }
                }, bottomBar = {
                    NavigationBar {
                        items.forEachIndexed { index, item->
                            NavigationBarItem(
                                icon = {
                                    when(item){
                                        "Home" -> Icon(Icons.Default.Home, contentDescription = "1")
                                        "Profile" -> Icon(Icons.Default.Person,contentDescription = "2")
                                        "Sittings" -> Icon(Icons.Default.Settings,contentDescription = "3")
                                    }

                                }, label ={
                                    Text(item)
                                }, selected = (selectedItem == index),
                                onClick = {selectedItem == index}
                            )
                        }




                    }
                }
            ){innerPadding ->

                GumListScreen(modifier = Modifier, Modifier.padding(innerPadding))
            }


        }
        }
    }

@Composable
fun SayHello (text: String){
    Text(
        text = text
    )
}

@Preview(showSystemUi = true, device = "spec:width=1080px,height=2340px,dpi=320")
@Composable
fun UIPreview (){
    SayHello("android")
}
