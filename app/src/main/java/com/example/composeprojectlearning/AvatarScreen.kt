package com.example.composeprojectlearning

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeprojectlearning.components.LabeledCheckbox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var showAlis by remember { mutableStateOf(true) }
    var showMata by remember { mutableStateOf(true) }
    var showHidung by remember { mutableStateOf(true) }
    var showMulut by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63)
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.wajah),
                    contentDescription = "Avatar Wajah",
                    modifier = Modifier.fillMaxWidth(1f),
                    contentScale = ContentScale.Fit
                )
                if (showAlis) {
                    Image(
                        painter = painterResource(id = R.drawable.alis),
                        contentDescription = "Avatar Brow",
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .offset(y = (-60).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showMata) {
                    Image(
                        painter = painterResource(id = R.drawable.mata),
                        contentDescription = "Avatar Eye",
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .offset(y = (-20).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showHidung) {
                    Image(
                        painter = painterResource(id = R.drawable.hidung),
                        contentDescription = "Avatar Nose",
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .offset(y = (20).dp),
                        contentScale = ContentScale.Fit
                    )
                }
                if (showMulut) {
                    Image(
                        painter = painterResource(id = R.drawable.mulut),
                        contentDescription = "Avatar Mouth",
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                            .offset(y = (80).dp),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LabeledCheckbox("Alis", showAlis) { showAlis = it }
                LabeledCheckbox("Mata", showMata) { showMata = it }
                LabeledCheckbox("Hidung", showHidung) { showHidung = it }
                LabeledCheckbox("Mulut", showMulut) { showMulut = it }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AvatarPreview() {
    AvatarScreen()
}
