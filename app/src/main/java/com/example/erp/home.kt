package com.example.erp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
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
fun HomeScreen(
    modifier: Modifier = Modifier,
    navProfile: () -> Unit,
    navLeader: () -> Unit,
    navETender: () -> Unit,
    navVIM: () -> Unit,
    navTender: () -> Unit,
    navFinRep: () -> Unit,
    navVendor: () -> Unit,
    navCSR: () -> Unit,
    navContact: () -> Unit,
    navPolicy: () -> Unit,
    navAbout: () -> Unit,
    navLogin: () -> Unit
){
    data class MenuItem(val title: String, val icon: Int, val navType: String, val route: String)
    val menuItems = listOf(
        MenuItem("Company Profile", R.drawable.corporate_fare_24px, "page", "/company"),
        MenuItem("Our Leaders", R.drawable.groups_24px, "page", "/leadership"),
        MenuItem("e-tender", R.drawable.shopping_cart_24px, "etender", "https://etender.srm.oilindia.in/irj/portal"),
        MenuItem("Vendor Invoice Portal", R.drawable.receipt_long_24px, "url", "https://vim.oilindia.in/velocious-portal-app/"),
        MenuItem("Tender Notifications", R.drawable.contract_24px, "url", "https://www.oil-india.com/tender-list/63"),
        MenuItem("Annual Report", R.drawable.request_page_24px, "url", "https://www.oil-india.com/financial-results"),
        MenuItem("Vendor Zone", R.drawable.contacts_product_24px, "page", "/vendor"),
        MenuItem("Corporate Social Responsibility", R.drawable.diversity_2_24px, "static_html", "csr.html"),
        MenuItem("Contact Us", R.drawable.contact_mail_24px, "static_html", "contact.html"),
        MenuItem("Privacy Policy", R.drawable.policy_24px, "static_html", "privacy.html"),
        MenuItem("About the App", R.drawable.mobile_info_24px, "static_html", "about.html"),
    )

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
                ExtendedFloatingActionButton(
                    onClick = { navLogin() },
                    icon = { Icon(Icons.Outlined.Lock, "Secured Services") },
                    text = { Text(text = "Secured Services") },
                    modifier = Modifier
                        .height(40.dp)
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    containerColor = Color(0xFFD5DADD),
                    contentColor = Color.Black,
                )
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
        Column ( modifier = modifier.fillMaxSize().padding(innerPadding),horizontalAlignment = Alignment.CenterHorizontally ){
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
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(10.dp),
            ) {
                items(menuItems) {
                        item -> HomePageCard(item.title,item.icon,item.navType,item.route)
                }
            }

        }
    }
}

@Composable
fun HomePageCard(title: String, icon: Int, navType: String, route: String) {
    ElevatedCard(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE5E5E5),
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        modifier = Modifier
            .size(width = 240.dp, height = 100.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                tint = Color(0xFFE31E24),
                modifier = Modifier.size(30.dp)
            )
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
        }
    }
}
