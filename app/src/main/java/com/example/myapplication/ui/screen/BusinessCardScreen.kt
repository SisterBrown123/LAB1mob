package com.example.myapplication.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import com.example.myapplication.R
import com.example.myapplication.ui.theme.MyApplicationTheme

@Composable
fun BusinessCardScreen(modifier: Modifier = Modifier) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isTablet = configuration.screenWidthDp >= 600
    
    val backgroundColor = colorResource(id = R.color.background_primary)
    val cardColor = colorResource(id = R.color.background_card)
    val textPrimary = colorResource(id = R.color.text_primary)
    val textSecondary = colorResource(id = R.color.text_secondary)
    
    val spacingSmall = dimensionResource(id = R.dimen.spacing_small)
    val spacingMedium = dimensionResource(id = R.dimen.spacing_medium)
    val spacingLarge = dimensionResource(id = R.dimen.spacing_large)
    val spacingXLarge = dimensionResource(id = R.dimen.spacing_xlarge)
    
    val textSizeName = if (isTablet) {
        dimensionResource(id = R.dimen.text_size_name_tablet).value.sp
    } else {
        dimensionResource(id = R.dimen.text_size_name).value.sp
    }
    val textSizeLarge = if (isTablet) {
        dimensionResource(id = R.dimen.text_size_large_tablet).value.sp
    } else {
        dimensionResource(id = R.dimen.text_size_large).value.sp
    }
    val textSizeMedium = if (isTablet) {
        dimensionResource(id = R.dimen.text_size_medium_tablet).value.sp
    } else {
        dimensionResource(id = R.dimen.text_size_medium).value.sp
    }
    
    val logoSize = when {
        isTablet -> dimensionResource(id = R.dimen.logo_size_tablet)
        isLandscape -> dimensionResource(id = R.dimen.logo_size_landscape)
        else -> dimensionResource(id = R.dimen.logo_size_portrait)
    }
    
    val cardElevation = dimensionResource(id = R.dimen.card_elevation)
    val logoBackgroundColor = colorResource(id = R.color.logo_background)
    val logoDescription = stringResource(id = R.string.android_logo_description)
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(spacingMedium),
            shape = RoundedCornerShape(spacingLarge),
            colors = CardDefaults.cardColors(
                containerColor = cardColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = cardElevation)
        ) {
            when {
                isLandscape -> {
                    // Landscape layout (phones and tablets)
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(spacingXLarge),
                        horizontalArrangement = Arrangement.spacedBy(spacingXLarge),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Logo
                        Box(
                            modifier = Modifier
                                .size(logoSize)
                                .padding(spacingSmall),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(logoBackgroundColor)
                            )
                            Image(
                                painter = painterResource(id = R.drawable.android_logo),
                                contentDescription = logoDescription,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                        
                        // Content
                        Column(
                            modifier = Modifier
                                .weight(1f),
                            horizontalAlignment = if (isTablet) Alignment.CenterHorizontally else Alignment.Start,
                            verticalArrangement = Arrangement.Center
                        ) {
                            BusinessCardContent(
                                textPrimary = textPrimary,
                                textSecondary = textSecondary,
                                textSizeName = textSizeName,
                                textSizeLarge = textSizeLarge,
                                textSizeMedium = textSizeMedium,
                                spacingSmall = spacingSmall,
                                spacingMedium = spacingMedium,
                                spacingLarge = spacingLarge
                            )
                        }
                    }
                }
                else -> {
                    // Portrait layout (phones and tablets)
                    val scrollState = rememberScrollState()
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                            .padding(spacingXLarge),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = if (isTablet) Arrangement.Center else Arrangement.Center
                    ) {
                        // Logo
                        Box(
                            modifier = Modifier
                                .size(logoSize)
                                .padding(spacingSmall),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(logoBackgroundColor)
                            )
                            Image(
                                painter = painterResource(id = R.drawable.android_logo),
                                contentDescription = logoDescription,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(spacingLarge))
                        
                        // Content
                        BusinessCardContent(
                            textPrimary = textPrimary,
                            textSecondary = textSecondary,
                            textSizeName = textSizeName,
                            textSizeLarge = textSizeLarge,
                            textSizeMedium = textSizeMedium,
                            spacingSmall = spacingSmall,
                            spacingMedium = spacingMedium,
                            spacingLarge = spacingLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BusinessCardContent(
    textPrimary: Color,
    textSecondary: Color,
    textSizeName: androidx.compose.ui.unit.TextUnit,
    textSizeLarge: androidx.compose.ui.unit.TextUnit,
    textSizeMedium: androidx.compose.ui.unit.TextUnit,
    spacingSmall: androidx.compose.ui.unit.Dp,
    spacingMedium: androidx.compose.ui.unit.Dp,
    spacingLarge: androidx.compose.ui.unit.Dp
) {
    val firstName = stringResource(id = R.string.first_name)
    val lastName = stringResource(id = R.string.last_name)
    val group = stringResource(id = R.string.group)
    val email = stringResource(id = R.string.email)
    val phone = stringResource(id = R.string.phone)
    val telegram = stringResource(id = R.string.telegram)
    
    // Name
    Text(
        text = "$firstName $lastName",
        fontSize = textSizeName,
        fontWeight = FontWeight.Bold,
        color = textPrimary,
        textAlign = TextAlign.Center,
        lineHeight = textSizeName * 1.2f,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacingMedium, vertical = spacingSmall)
    )
    
    Spacer(modifier = Modifier.height(spacingLarge))
    
    // Group
    Text(
        text = group,
        fontSize = textSizeLarge,
        color = textPrimary,
        textAlign = TextAlign.Center,
        lineHeight = textSizeLarge * 1.2f,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacingMedium, vertical = spacingSmall)
    )
    
    Spacer(modifier = Modifier.height(spacingLarge))
    
    // Contact Information
    Text(
        text = email,
        fontSize = textSizeMedium,
        color = textSecondary,
        textAlign = TextAlign.Center,
        lineHeight = textSizeMedium * 1.3f,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacingMedium, vertical = spacingSmall)
    )
    
    Text(
        text = phone,
        fontSize = textSizeMedium,
        color = textSecondary,
        textAlign = TextAlign.Center,
        lineHeight = textSizeMedium * 1.3f,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacingMedium, vertical = spacingSmall)
    )
    
    Text(
        text = telegram,
        fontSize = textSizeMedium,
        color = textSecondary,
        textAlign = TextAlign.Center,
        lineHeight = textSizeMedium * 1.3f,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = spacingMedium, vertical = spacingSmall)
    )
}

@Preview(showBackground = true, name = "Portrait Phone", device = "spec:width=411dp,height=891dp")
@Preview(
    showBackground = true,
    name = "Landscape Phone",
    device = "spec:width=891dp,height=411dp"
)
@Preview(
    showBackground = true,
    name = "Portrait Tablet",
    device = "spec:width=600dp,height=960dp"
)
@Preview(
    showBackground = true,
    name = "Landscape Tablet",
    device = "spec:width=960dp,height=600dp"
)
@Composable
fun BusinessCardPreview() {
    MyApplicationTheme {
        BusinessCardScreen()
    }
}
