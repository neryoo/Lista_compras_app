package com.example.lista

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lista.ui.theme.ListaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingList(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ShoppingList(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {

        Text(
            text = "LISTA DE COMPRAS"
        )

        Text(text = "Arroz")
        Text(text = "Feijão")
        Text(text = "Óleo")
        Text(text = "Sabão")
        Text(text = "Açúcar")
        Text(text = "Café")
        Text(text = "Macarrão")
        Text(text = "Sal")
        Text(text = "Detergente")
        Text(text = "Papel higiênico")
    }
}

@Preview(showBackground = true)
@Composable
fun ShoppingListPreview() {
    ListaTheme {
        ShoppingList()
    }
}