package com.example.erp

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.getDrawable
import com.google.accompanist.drawablepainter.rememberDrawablePainter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(modifier: Modifier = Modifier,onNavigateToWebView: (String) -> Unit) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE5E5E5),
                    scrolledContainerColor = Color(0xFFE5E5E5),
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Image(
                        painter = painterResource(id = R.drawable.oil_logo_with_background),
                        modifier = Modifier
                            .height(55.dp),
                        contentDescription = null
                    )
                },
            )
        },
        bottomBar = {
            Column( horizontalAlignment = Alignment.CenterHorizontally ){
                Text(
                    "© 2025 Oil India Limited. All rights reserved",
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.7f))
                        .padding(0.dp),
                    color = Color.Black
                )
            }
        }
    ) { innerPadding ->
        Column ( modifier = modifier
            .fillMaxSize()
            .padding(innerPadding),horizontalAlignment = Alignment.CenterHorizontally ){
            Text(
                text = "OIL ERP Mobile",
                fontSize = 25.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.2.sp,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE5E5E5))
            )
            Image(
                painter = rememberDrawablePainter(
                    drawable = getDrawable(LocalContext.current, R.drawable.banner)
                ),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
            )
            Spacer(modifier.height(20.dp))
            Text(
                text = "Login to ERP Services",
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.2.sp,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
            )
            Spacer(modifier.height(20.dp))
            ElevatedCard(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5E5E5),
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                modifier = Modifier
                    .size(width = 300.dp, height = 170.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    ElevatedButton(onClick = { onNavigateToWebView("${Uri.encode("https://btp-production-f0dzcdvq.launchpad.cfapps.in30.hana.ondemand.com/site?siteId=9a83e36a-4df2-4cda-89e1-750582e0e8a7")}") }) {
                        Text("Executive Login")
                    }
                    ElevatedButton(onClick = { onNavigateToWebView("${Uri.encode("https://ess.oilindia.in/")}") }) {
                        Text("Unionized Employee Login")
                    }
                }
            }

        }
    }
}