package com.sjy.learningcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sjy.learningcompose.ui.theme.LearningComposeTheme

@Composable
fun RobotEye(color: Color) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color)
    )
}

@Composable
fun RobotMouth() {
    Box(
        modifier = Modifier
            .size(width = 80.dp, height = 15.dp)
            .background(Color.Red)
    )
}

@Composable
fun RobotBody() {
    Box(
        modifier = Modifier
            .size(width = 150.dp, height = 180.dp)
            .background(Color.Gray)
    )
}

@Composable
fun RobotArm() {
    Box(
        modifier = Modifier
            .size(width = 20.dp, height = 100.dp)
            .background(Color.DarkGray)
    )
}

@Composable
fun RobotLeg() {
    Box(
        modifier = Modifier
            .size(width = 30.dp, height = 80.dp)
            .background(Color.DarkGray)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RobotScreen(onNavigateBack: () -> Unit) {
    var isAwake by remember { mutableStateOf(false) }
    val eyeColor = if (isAwake) Color.Cyan else Color.Black

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Build the Robot") },
                navigationIcon = {
                    TextButton(onClick = onNavigateBack) {
                        Text("← Back", fontSize = 18.sp)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .background(Color.LightGray)
                    .clickable { isAwake = !isAwake },
                contentAlignment = Alignment.Center
            ) {
                Row {
                    RobotEye(eyeColor)
                    Spacer(Modifier.width(20.dp))
                    RobotEye(eyeColor)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            RobotMouth()

            Spacer(modifier = Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                RobotArm()
                Spacer(Modifier.width(10.dp))
                RobotBody()
                Spacer(Modifier.width(10.dp))
                RobotArm()
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row {
                RobotLeg()
                Spacer(Modifier.width(30.dp))
                RobotLeg()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RobotEyePreview() {
    LearningComposeTheme {
        Row(modifier = Modifier.padding(16.dp)) {
            RobotEye(Color.Black)
            Spacer(Modifier.width(20.dp))
            RobotEye(Color.Cyan)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RobotMouthPreview() {
    LearningComposeTheme {
        RobotMouth()
    }
}

@Preview(showBackground = true)
@Composable
fun RobotBodyPreview() {
    LearningComposeTheme {
        RobotBody()
    }
}

@Preview(showBackground = true)
@Composable
fun RobotArmPreview() {
    LearningComposeTheme {
        Row(modifier = Modifier.padding(16.dp)) {
            RobotArm()
            Spacer(Modifier.width(20.dp))
            RobotArm()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RobotLegPreview() {
    LearningComposeTheme {
        Row(modifier = Modifier.padding(16.dp)) {
            RobotLeg()
            Spacer(Modifier.width(30.dp))
            RobotLeg()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RobotScreenPreview() {
    LearningComposeTheme {
        RobotScreen(onNavigateBack = {})
    }
}
