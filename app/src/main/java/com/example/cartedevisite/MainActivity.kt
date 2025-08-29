package com.example.cartedevisite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartedevisite.ui.theme.CarteDeVisiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarteDeVisiteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingText(
                        nomcomplet = stringResource(R.string.non_complet_text),
                        phone = stringResource(R.string.numéro_text),
                        partage = stringResource(R.string.partage_text),
                        mail = stringResource(R.string.Email_text),
                        profession = stringResource(R.string.Profession_text)
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(
    nomcomplet: String,
    profession: String,
    partage: String,
    phone: String,
    mail: String,
    fontSize: Int = 30,

) {
    val image = painterResource(R.drawable.android_logo)

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color.Cyan, Color.Black, Color.Blue)
                )
            )
            .padding(16.dp)
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxHeight(0.7f)
        ) {
            Image(
                painter = image,
                contentDescription = "Logo Android",
                modifier = Modifier
                    .size(190.dp)
                    .padding(bottom = 16.dp)
                    .border(
                        width = 3.dp,
                        color = Color(0xFFFFD700),
                        shape = RoundedCornerShape(30.dp)

                    )
            )

            Text(
                text = nomcomplet,
                textAlign = TextAlign.Center,
                fontSize = fontSize.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                lineHeight = 32.sp,
                modifier = Modifier
                    .background(Color.Magenta, shape = RoundedCornerShape(60.dp))
                    .padding(6.dp)
                    .border(
                        width = 1.dp,
                        color = Color(0xFF4482FF),
                        shape = RoundedCornerShape(50.dp)

                    )
            )

            Text(
                text = profession,
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                modifier = Modifier.padding(top = 14.dp)
            )
        }


        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, bottom = 25.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Call, contentDescription = "Phone", tint = Color.White, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = phone, fontSize = 20.sp, color = Color.White)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Share, contentDescription = "Share", tint = Color.White, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = partage, fontSize = 20.sp, color = Color.White)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Email, contentDescription = "Email", tint = Color.White, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = mail, fontSize = 20.sp, color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CartePreview() {
    CarteDeVisiteTheme {
        GreetingText(
            stringResource(R.string.non_complet_text),
            phone = stringResource(R.string.numéro_text),
            partage = stringResource(R.string.partage_text),
            mail = stringResource(R.string.Email_text),
            profession = stringResource(R.string.Profession_text)
        )
    }
}
