package br.com.sophia.appiadas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sophia.appiadas.ui.theme.AppiadasTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() { //":" significa extends ou implements
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppiadasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppiadasScreen()
                }
            }
        }
    }
}
//"Composable" = componentes do app (caixas, botões, labels)
@Composable //só digitar "comp" para gerar auto
fun AppiadasScreen(modifier: Modifier = Modifier) {

    //valores imutáveis
    val jokes = listOf("Por que o computador foi ao médico?\nPorque estava com vírus.",
                        "O que o zero disse para o oito?\nBelo cinto.",
                        "O que o nadador faz para bater o recorde?\nNada.")

    //valores mutáveis
    var jokerSelected by remember { mutableStateOf("Qual é o rei dos queijos?\nÉ o reiqueijão.") }
    //var jokerSelected = "Aqui será exibida a piada"

    fun tellJoker() {
        //para selecionar aleatóriamente as piadas na lista
        val numberSelected = Random.nextInt(jokes.size)
        jokerSelected = jokes[numberSelected]
    }
    //Box é como um container, os componentes ficam empilhados dentro dele
    //modifier = Modifier.fillMaxSize() para a box ocupar toda a tela do celular
    Box (modifier = Modifier.fillMaxSize()){
        Image(
            //é R."nome da pasta"."nome da imagem"
            painterResource(R.drawable.background_joker),
            contentDescription = "Imagem de fundo do app", //para acessibilidade
            modifier = Modifier.fillMaxSize(), //para a imagem ocupar toda a box
            contentScale = ContentScale.Crop //escala da imagem
        )

        //para colocar os componentes um abaixo do outro
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),//dp é a medida
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = jokerSelected,
                fontSize = 24.sp, //só text usa .sp
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFA726),
                textAlign = TextAlign.Center
            )

            //espaçamento entre o texto e o botão
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { tellJoker() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Nova Piada")
            }
        }
    }
}

//para vizualizar o site em tempo real
@Preview
@Composable
fun AppiadasScreenPreview() {
    AppiadasTheme {
        AppiadasScreen()
    }
}

