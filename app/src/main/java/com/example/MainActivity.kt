package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = BgLight
                ) { innerPadding ->
                    SalonApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SalonApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val dialIntent = {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:8123027785")
        }
        context.startActivity(intent)
    }
    
    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            item { HeroSection(onCall = dialIntent) }
            item { AboutSection() }
            item { ServicesSection() }
            item { PricingSection() }
            item { ValuesSection() }
            item { ContactSection(onCall = dialIntent) }
            item { FooterSection() }
        }
        
        Header(onCall = dialIntent)
    }
}

@Composable
fun Header(onCall: () -> Unit) {
    Surface(
        color = BgLight.copy(alpha = 0.9f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "BANGALORE • INDIRANAGAR",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, fontSize = 10.sp),
                    color = Gold
                )
                Row {
                    Text("AVV ", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold), color = TextMain)
                    Text("Salon", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold), color = Gold)
                }
            }
            
            IconButton(
                onClick = onCall,
                modifier = Modifier
                    .size(48.dp)
                    .background(BorderLight.copy(alpha = 0.5f), shape = androidx.compose.foundation.shape.CircleShape)
                    .border(1.dp, BorderDark, androidx.compose.foundation.shape.CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Call",
                    tint = TextMain
                )
            }
        }
    }
}

@Composable
fun HeroSection(onCall: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 100.dp, bottom = 80.dp)
    ) {
        // Glow effect
        Box(
            modifier = Modifier
                .size(400.dp)
                .align(Alignment.Center)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFF1E3A8A).copy(alpha = 0.2f), Color.Transparent),
                        radius = 400f
                    )
                )
        )
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "REFINED GROOMING STANDARDS",
                color = Gold,
                style = MaterialTheme.typography.labelSmall.copy(
                    letterSpacing = 3.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            Text(
                text = "AVV Men's\nBeauty Salon",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontStyle = FontStyle.Italic
                ),
                color = TextMain,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            Text(
                text = "Where precision meets luxury. We provide a sanctuary for those who appreciate exceptional care and master craftsmanship.",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 32.dp).widthIn(max = 600.dp)
            )
            
            Button(
                onClick = onCall,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold,
                    contentColor = TextMain
                ),
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 32.dp, vertical = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CALL NOW",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f/9f)
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, BorderLight.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                    .background(SurfaceVariant)
            ) {
                AsyncImage(
                    model = "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/19b9bf4f-5ae4-4ca8-82ba-a42ba4d223dc_800w.jpg",
                    contentDescription = "Salon Interior",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(BgLight, Color.Transparent, Color.Black.copy(alpha = 0.2f)),
                                startY = 0f,
                                endY = Float.POSITIVE_INFINITY
                            )
                        )
                )
            }
        }
    }
}

@Composable
fun AboutSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgLight)
            .padding(horizontal = 24.dp, vertical = 80.dp)
    ) {
        Box(
            modifier = Modifier
                .width(64.dp)
                .height(2.dp)
                .background(Gold)
                .padding(bottom = 32.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "Elevating the Standard of",
            style = MaterialTheme.typography.headlineLarge,
            color = TextMain
        )
        Text(
            text = "Personal Care",
            style = MaterialTheme.typography.headlineLarge.copy(fontStyle = FontStyle.Italic),
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Text(
            text = "Established with a vision to redefine the men's salon experience, AVV Men's Salon bridges the gap between traditional barbering and modern styling. We believe that grooming is not just a routine, but a ritual of self-respect.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = "Our professionals are chosen not just for their technical skill, but for their dedication to hygiene and their ability to listen. We use premium, skin-friendly products to ensure your safety and comfort are never compromised.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 48.dp)
        )
        
        Divider(color = BorderLight)
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        text = "20",
                        style = MaterialTheme.typography.displayMedium,
                        color = TextMain
                    )
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Gold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Text(
                    text = "YEARS OF EXPERIENCE",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
                    color = TextMuted
                )
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        text = "10L",
                        style = MaterialTheme.typography.displayMedium,
                        color = TextMain
                    )
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Gold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Text(
                    text = "HAPPY CLIENTS",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
                    color = TextMuted
                )
            }
        }
    }
}

data class ServiceItem(val title: String, val desc: String, val img: String)

@Composable
fun ServicesSection() {
    val services = listOf(
        ServiceItem("Precision Haircuts", "Consultation followed by a tailored cut that suits your face shape and lifestyle.", "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/4f489033-4107-4507-9e6b-9a03894b302f_800w.jpg"),
        ServiceItem("Beard Sculpting", "Expert trimming and shaping to define your jawline, accompanied by premium oils.", "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/afcbdc91-83d7-4381-ac60-5e6342194c51_800w.jpg"),
        ServiceItem("Advanced Facials", "Deep cleansing and rejuvenating treatments using premium organic products.", "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/6a28d872-d6a7-4d22-afc8-19c3d99aad56_800w.jpg"),
        ServiceItem("Hair Spa & Treatment", "Intensive repair therapies for damaged hair, dandruff control, and scalp health.", "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/1c1a7280-9126-4230-8988-73341e53023c_800w.jpg"),
        ServiceItem("Color Studio", "Ammonia-free global coloring, highlights, and root touch-ups.", "https://hoirqrkdgbmvpwutwuwj.supabase.co/storage/v1/object/public/assets/assets/3bdcdd5a-81a4-46dc-a59a-342421adc53f_800w.jpg")
    )
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceLight)
            .padding(vertical = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Curated Services",
            style = MaterialTheme.typography.headlineMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "DESIGNED FOR THE MODERN MAN",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
            color = TextMuted,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Bridal and Groom Packages Available.",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = Gold,
            modifier = Modifier.padding(bottom = 48.dp)
        )
        
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            services.forEach { service ->
                ServiceCard(service)
            }
        }
    }
}

@Composable
fun ServiceCard(service: ServiceItem) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, BorderLight, RoundedCornerShape(24.dp))
            .background(SurfaceVariant.copy(alpha = 0.4f))
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceVariant)
        ) {
            AsyncImage(
                model = service.img,
                contentDescription = service.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.2f)))
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = service.title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium),
            color = TextMain,
            modifier = Modifier.padding(horizontal = 8.dp).padding(bottom = 4.dp)
        )
        Text(
            text = service.desc,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = 8.dp).padding(bottom = 8.dp)
        )
    }
}

@Composable
fun PricingSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgLight)
            .padding(horizontal = 24.dp, vertical = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Transparent Pricing",
            style = MaterialTheme.typography.headlineMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "NO HIDDEN CHARGES. TAXES INCLUSIVE.",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp),
            color = TextMuted,
            modifier = Modifier.padding(bottom = 48.dp)
        )
        
        PricingCategory(
            title = "HAIR SERVICES",
            items = listOf(
                "Hair Cut" to "₹149",
                "Beard Trim / Shave" to "₹99",
                "Head Massage" to "₹199",
                "Hair Wash & Styling" to "₹99",
                "Keratin Mask + Steam" to "₹599",
                "Hair Straightening" to "₹1499"
            )
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        PricingCategory(
            title = "SKIN & WELLNESS",
            items = listOf(
                "D-Tan" to "₹499",
                "Facial" to "₹999",
                "Hair Spa" to "₹999",
                "Pedicure" to "₹699",
                "Manicure" to "₹499"
            )
        )
        
        Spacer(modifier = Modifier.height(64.dp))
        
        Text(
            text = "Value Packages",
            style = MaterialTheme.typography.headlineSmall,
            color = TextMain,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            ComboCard("Combo 1", "₹250", "Hair Cut + Beard")
            ComboCard("Combo 2", "₹899", "Hair Cut + Beard + D-Tan + Head Massage")
            ComboCard("Combo 3", "₹1499", "Hair Cut + Beard + D-Tan + Facial + Head Massage")
            ComboCard("Combo 4", "₹1999", "Hair Cut + Beard + D-Tan + Facial + Hair Spa", isBestseller = true)
            ComboCard("Combo 5", "₹2499", "Hair Cut + Beard + Advance D-Tan + Advance Facial + Hydrating Hair Spa")
            ComboCard("Combo 6", "₹3999", "Hair Cut + Beard + Premium D-Tan + Premium Facial + Hydrating Hair Spa + Pedicure/Manicure")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "* Prices may vary based on hair length and stylist seniority.",
            style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
            color = TextMuted
        )
    }
}

@Composable
fun PricingCategory(title: String, items: List<Pair<String, String>>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp),
            color = Gold,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        items.forEach { (name, price) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(end = 8.dp)
                )
                
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(1.dp)
                        .padding(bottom = 4.dp)
                        .drawBehind {
                            drawLine(
                                color = BorderLight,
                                start = Offset(0f, 0f),
                                end = Offset(size.width, 0f),
                                strokeWidth = 2f,
                                pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
                            )
                        }
                )
                
                Text(
                    text = price,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = TextMain,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
fun ComboCard(title: String, price: String, desc: String, isBestseller: Boolean = false) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        if (isBestseller) Gold.copy(alpha = 0.2f) else BorderLight.copy(alpha = 0.2f),
                        Color.Transparent
                    )
                )
            )
            .drawBehind { 
                drawLine(
                    color = if (isBestseller) Gold else TextMuted,
                    start = Offset(0f, 0f),
                    end = Offset(0f, size.height),
                    strokeWidth = 8f
                )
            }
            .padding(16.dp)
    ) {
        Column {
            if (isBestseller) {
                Text(
                    text = "BEST VALUE",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold),
                    color = Gold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, color = TextMain)
                Text(text = price, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Gold)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = desc, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
    }
}

@Composable
fun ValuesSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgLight)
            .padding(horizontal = 24.dp, vertical = 80.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp)
    ) {
        ValueItem(
            icon = Icons.Outlined.VerifiedUser,
            title = "Uncompromised Hygiene",
            desc = "We adhere to medical-grade sterilization protocols. Your safety is the foundation of our service."
        )
        ValueItem(
            icon = Icons.Outlined.WorkspacePremium,
            title = "Master Stylists",
            desc = "Our team undergoes regular training to stay ahead of global trends while mastering classic techniques."
        )
        ValueItem(
            icon = Icons.Outlined.Schedule,
            title = "Respect for Time",
            desc = "We value your schedule. Appointments start on time, every time, ensuring a stress-free experience."
        )
    }
}

@Composable
fun ValueItem(icon: ImageVector, title: String, desc: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Gold,
            modifier = Modifier.size(32.dp).padding(bottom = 16.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = desc,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactSection(onCall: () -> Unit) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var service by remember { mutableStateOf("") }
    
    var formState by remember { mutableStateOf<FormState>(FormState.Idle) }
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceLight)
            .padding(horizontal = 24.dp, vertical = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Book an Appointment",
            style = MaterialTheme.typography.headlineMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Text(
            text = "Experience the difference of a true premium salon. Walk-ins welcome, appointments recommended.",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 40.dp)
        )
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(SurfaceVariant.copy(alpha = 0.4f))
                .border(1.dp, BorderLight, RoundedCornerShape(24.dp))
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (formState is FormState.Success) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(64.dp).padding(bottom = 16.dp))
                    Text("Request Sent!", style = MaterialTheme.typography.titleLarge, color = TextMain, modifier = Modifier.padding(bottom = 8.dp))
                    Text("We'll contact you shortly to confirm your appointment.", style = MaterialTheme.typography.bodyMedium, color = TextSecondary, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { formState = FormState.Idle },
                        colors = ButtonDefaults.buttonColors(containerColor = BorderLight, contentColor = TextMain)
                    ) {
                        Text("Book Another")
                    }
                }
            } else {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Full Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = BorderDark,
                        focusedLabelColor = Gold,
                        unfocusedLabelColor = TextMuted,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )
                
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = BorderDark,
                        focusedLabelColor = Gold,
                        unfocusedLabelColor = TextMuted,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )
                
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = BorderDark,
                        focusedLabelColor = Gold,
                        unfocusedLabelColor = TextMuted,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )
                
                OutlinedTextField(
                    value = service,
                    onValueChange = { service = it },
                    label = { Text("Preferred Service / Combo") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = BorderDark,
                        focusedLabelColor = Gold,
                        unfocusedLabelColor = TextMuted,
                        focusedTextColor = TextMain,
                        unfocusedTextColor = TextMain
                    ),
                    singleLine = true
                )
                
                if (formState is FormState.Error) {
                    Text(
                        text = (formState as FormState.Error).message,
                        color = Color.Red,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
                
                Button(
                    onClick = {
                        if (name.isBlank() || phone.isBlank()) {
                            formState = FormState.Error("Name and phone are required.")
                            return@Button
                        }
                        formState = FormState.Loading
                        
                        coroutineScope.launch {
                            try {
                                val success = submitFormToFormspree(name, phone, email, service)
                                if (success) {
                                    formState = FormState.Success
                                    name = ""
                                    phone = ""
                                    email = ""
                                    service = ""
                                } else {
                                    formState = FormState.Error("Failed to submit. Please try again.")
                                }
                            } catch (e: Exception) {
                                formState = FormState.Error("An error occurred. Please check your connection.")
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp).padding(top = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = TextMain),
                    shape = RoundedCornerShape(16.dp),
                    enabled = formState !is FormState.Loading
                ) {
                    if (formState is FormState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = BgLight)
                    } else {
                        Text("SUBMIT REQUEST", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = onCall,
                colors = ButtonDefaults.buttonColors(containerColor = BorderLight, contentColor = TextMain),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.weight(1f).height(56.dp)
            ) {
                Icon(imageVector = Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("CALL SALON", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold))
            }
            
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/918123027785"))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF059669).copy(alpha = 0.1f),
                    contentColor = Color(0xFF10B981)
                ),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF10B981).copy(alpha = 0.3f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.size(56.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(imageVector = Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(24.dp))
            }
        }
    }
}

sealed class FormState {
    object Idle : FormState()
    object Loading : FormState()
    object Success : FormState()
    data class Error(val message: String) : FormState()
}

suspend fun submitFormToFormspree(name: String, phone: String, email: String, service: String): Boolean {
    return withContext(Dispatchers.IO) {
        try {
            val jsonObject = JSONObject().apply {
                put("name", name)
                put("phone", phone)
                put("email", email)
                put("service", service)
            }
            
            val client = OkHttpClient()
            val requestBody = jsonObject.toString().toRequestBody("application/json".toMediaType())
            
            val request = Request.Builder()
                .url("https://formspree.io/f/mwvdypwa")
                .post(requestBody)
                .addHeader("Accept", "application/json")
                .build()
                
            val response = client.newCall(request).execute()
            response.isSuccessful
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}

@Composable
fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceVariant)
            .border(1.dp, SurfaceVariant)
            .padding(24.dp)
    ) {
        Text(
            text = "AVV Men's Salon",
            style = MaterialTheme.typography.titleLarge,
            color = TextMain,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Text(
            text = "A premium men's salon dedicated to precision, hygiene, and the art of grooming.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Text(
            text = "Contact",
            style = MaterialTheme.typography.titleMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Row(modifier = Modifier.padding(bottom = 16.dp)) {
            Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = Gold, modifier = Modifier.size(16.dp).padding(top = 4.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "39/1 3rd Cross, 6th Main Road, Appareddy Palya, Indiranagar, Bangalore – 38", style = MaterialTheme.typography.bodyMedium, color = TextMuted)
        }
        Row(modifier = Modifier.padding(bottom = 32.dp)) {
            Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = Gold, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "8123027785", style = MaterialTheme.typography.bodyMedium, color = TextMuted)
        }
        
        Text(
            text = "Hours",
            style = MaterialTheme.typography.titleMedium,
            color = TextMain,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        val hours = listOf(
            "Monday" to "8:00 AM - 11:00 PM",
            "Tuesday" to "9:00 AM - 10:00 PM",
            "Wednesday" to "8:00 AM - 11:00 PM",
            "Thursday" to "8:00 AM - 11:00 PM",
            "Friday" to "8:00 AM - 11:00 PM",
            "Saturday" to "8:00 AM - 11:00 PM",
            "Sunday" to "8:00 AM - 11:00 PM"
        )
        hours.forEach { (day, time) ->
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = day, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
                Text(text = time, style = MaterialTheme.typography.bodyMedium, color = TextMuted)
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        val context = LocalContext.current
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(SurfaceVariant.copy(alpha = 0.4f))
                .border(1.dp, BorderLight, RoundedCornerShape(24.dp))
                .clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://share.google/MywHj0X6a23hEoaH3"))
                    context.startActivity(intent)
                },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(imageVector = Icons.Default.LocationOn, contentDescription = null, tint = TextMuted, modifier = Modifier.size(24.dp).padding(bottom = 8.dp))
                Text(text = "OPEN MAPS", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp), color = TextMuted)
            }
        }
        
        Divider(color = SurfaceVariant, modifier = Modifier.padding(vertical = 32.dp))
        
        Text(
            text = "© 2024 AVV Men's Salon. All rights reserved.",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            modifier = Modifier.padding(bottom = 16.dp)
        )
    }
}
