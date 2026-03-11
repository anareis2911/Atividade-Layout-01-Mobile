package com.senac.atividade02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.senac.atividade02.ui.theme.Atividade02Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Atividade02Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    MyLab()
                }
            }
        }
    }
}

@Composable
fun MyLab() {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
        //TITLE
        Text(text = "Title", color = Color.White, fontSize = 24.sp)

        //ENTER TITLE
        TextField(value = "", onValueChange = {},
            placeholder = { Text(text = "Enter Title", color = Color.DarkGray, fontSize = 20.sp) })

        //STATUS
        Text(text = "Status", color = Color.White, fontSize = 24.sp)

        Row(verticalAlignment = Alignment.CenterVertically) {
            //DONE
            RadioButton(
                selected = true,
                onClick = { },
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF33B5E5))
            )
            Text(text = "Done:", color = Color.LightGray, fontSize = 18.sp)

            //NOT DONE
            RadioButton(
                selected = false,
                onClick = { },
                colors = RadioButtonDefaults.colors(unselectedColor = Color.DarkGray)
            )
            Text(text = "Not Done", color = Color.LightGray, fontSize = 18.sp)
        }

        //PRIORITY
        Text(text = "Priority:", color = Color.White, fontSize = 24.sp)

        Row(verticalAlignment = Alignment.CenterVertically) {

            //LOW
            RadioButton(
                selected = true,
                onClick = { },
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF33B5E5))
            )
            Text(text = "Low", color = Color.LightGray, fontSize = 18.sp)

            //MEDIUM
            RadioButton(
                selected = false,
                onClick = { },
                colors = RadioButtonDefaults.colors(unselectedColor = Color.DarkGray)
            )
            Text(text = "Medium", color = Color.LightGray, fontSize = 18.sp)

            //HIGH
            RadioButton(
                selected = false,
                onClick = { },
                colors = RadioButtonDefaults.colors(unselectedColor = Color.DarkGray)
            )
            Text(text = "High", color = Color.LightGray, fontSize = 18.sp)
        }

        //TIME AND DATE
        Text(text = "Time and Date", color = Color.White, fontSize = 24.sp)

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){

            //CHOOSE DATE
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF444444))) {
                Text(text = "Choose Date", color = Color.White, fontSize = 18.sp)
            }

            //CHOOSE TIME
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF444444))) {
                Text(text = "Choose Time", color = Color.White, fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            //CANCEL
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF444444))) {
                Text(text = "Cancel", color = Color.White, fontSize = 18.sp)
            }

            //RESET
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF444444))) {
                Text(text = "Reset", color = Color.White, fontSize = 18.sp)
            }

            //SUBMIT
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF444444))) {
                Text(text = "Submit", color = Color.White, fontSize = 18.sp)
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Atividade02Theme {
        MyLab()
    }
}