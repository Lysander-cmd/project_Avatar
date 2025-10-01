package com.example.composeprojectlearning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeprojectlearning.components.LabeledCheckbox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreenMrHead() {
    var showHead by remember { mutableStateOf(true) }
    var showHair by remember { mutableStateOf(true) }
    var showMoustache by remember { mutableStateOf(true) }
    var showEyes by remember { mutableStateOf(true) }
    var showEyebrow by remember { mutableStateOf(true) }
    var showBeard by remember { mutableStateOf(true) }

    Scaffold(
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                "Hello Mr.Head",
                fontSize = 28.sp,
                color = Color(0xFFE53935),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            // Avatar area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentAlignment = Alignment.Center,


            ) {
                if (showHead) {
                    Image(
                        painter = painterResource(id = R.drawable.body),
                        contentDescription = "Body",
                        modifier = Modifier.fillMaxWidth(0.5f),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showHair) {
                    Image(
                        painter = painterResource(id = R.drawable.hair),
                        contentDescription = "Hair",
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .offset(x = (-5).dp, y = (-120).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showEyes) {
                    Image(
                        painter = painterResource(id = R.drawable.eyes),
                        contentDescription = "Eyes",
                        modifier = Modifier
                            .fillMaxWidth(0.3f)
                            .offset(y = (-40).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showEyebrow) {
                    Image(
                        painter = painterResource(id = R.drawable.eyebrow),
                        contentDescription = "Eyebrow",
                        modifier = Modifier
                            .fillMaxWidth(0.35f)
                            .offset(y = (-80).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showMoustache) {
                    Image(
                        painter = painterResource(id = R.drawable.moustache),
                        contentDescription = "Moustache",
                        modifier = Modifier
                            .fillMaxWidth(0.4f)
                            .offset(y = (40).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showBeard) {
                    Image(
                        painter = painterResource(id = R.drawable.beard),
                        contentDescription = "Beard",
                        modifier = Modifier
                            .fillMaxWidth(0.37f)
                            .offset(y = (120).dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Spacer(modifier = Modifier.height(65.dp))

            // Checkbox list
            Column(
                horizontalAlignment = Alignment.CenterHorizontally, // semua row center di layar
                verticalArrangement = Arrangement.spacedBy(1.dp),
                modifier = Modifier.fillMaxWidth(),


            ) {
                CustomCheckbox("Head", showHead) { showHead = it }
                CustomCheckbox("Hair", showHair) { showHair = it }
                CustomCheckbox("Moustache", showMoustache) { showMoustache = it }
                CustomCheckbox("Eyes", showEyes) { showEyes = it }
                CustomCheckbox("Eyebrow", showEyebrow) { showEyebrow = it }
                CustomCheckbox("Beard", showBeard) { showBeard = it }
            }
        }
    }
}

@Composable
fun CustomCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth(0.5f)   // semua checkbox punya lebar konsisten (setengah layar)
            .padding(vertical = 0.dp),

        horizontalArrangement = Arrangement.Start // isi tetap rata kiri di dalam box
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF26A69A),
                uncheckedColor = Color.Gray,
                checkmarkColor = Color.White
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            fontSize = 16.sp,
            color = Color.Black
        )
    }
}



@Preview(showBackground = true)
@Composable
fun AvatarScreenMrHeadPreview() {
    AvatarScreenMrHead()
}