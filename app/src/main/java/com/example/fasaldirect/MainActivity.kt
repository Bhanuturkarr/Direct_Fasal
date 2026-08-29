package com.example.fasaldirect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.fasaldirect.auth.LanguageScreen
import com.example.fasaldirect.auth.LoginScreen
import com.example.fasaldirect.auth.RegisterScreen
import com.example.fasaldirect.auth.RoleScreen
import com.example.fasaldirect.auth.UserDetailsScreen
import com.example.fasaldirect.consumer.CartScreen
import com.example.fasaldirect.consumer.CategoryProductsScreen
import com.example.fasaldirect.consumer.CheckoutScreen
import com.example.fasaldirect.consumer.ConsumerHomeScreen
import com.example.fasaldirect.consumer.OrderConfirmationScreen
import com.example.fasaldirect.consumer.ProductDetailsScreen
import com.example.fasaldirect.consumer.SearchScreen
import com.example.fasaldirect.consumer.TrackingScreen
import com.example.fasaldirect.farmer.DeliveryScreen
import com.example.fasaldirect.farmer.EarningsScreen
import com.example.fasaldirect.farmer.FarmerDashboard
import com.example.fasaldirect.farmer.MarketAdviceScreen
import com.example.fasaldirect.farmer.OrderDetailsScreen
import com.example.fasaldirect.farmer.OrdersScreen
import com.example.fasaldirect.farmer.SellCropScreen
import com.example.fasaldirect.bulkbuyer.BulkBuyerHomeScreen
import com.example.fasaldirect.bulkbuyer.BulkRequestScreen
import com.example.fasaldirect.bulkbuyer.BulkRequestsScreen
import com.example.fasaldirect.farmer.FarmerBulkRequestsScreen
import com.example.fasaldirect.farmer.CounterOfferScreen
import com.example.fasaldirect.bulkbuyer.BulkOrderConfirmationScreen
import com.example.fasaldirect.bulkbuyer.BulkCounterOfferScreen
import com.example.fasaldirect.bulkbuyer.BulkDeliveryTrackingScreen
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext



class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseApp.initializeApp(this)

        setContent {
            AgriConnectApp()
        }
    }
}

@Composable
fun AgriConnectApp() {

    val auth = FirebaseAuth.getInstance()
    val firestore = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    var currentScreen by remember {
        mutableStateOf("language")
    }
    var selectedLanguage by remember {
        mutableStateOf("")
    }
    var selectedRole by remember {
        mutableStateOf("")
    }
    var registeredName by remember {
        mutableStateOf("")
    }

    var registeredEmail by remember {
        mutableStateOf("")
    }

    var registeredPassword by remember {
        mutableStateOf("")
    }
    var selectedCategory by remember {
        mutableStateOf("vegetables")
    }

    when (currentScreen) {

        "language" -> {
            LanguageScreen(
                onContinue = { language ->
                    selectedLanguage = language
                    currentScreen = "role"
                }
            )
        }

        "role" -> {
                RoleScreen(
                language = selectedLanguage,

        onFarmerSelected = {
            selectedRole = "farmer"
            currentScreen = "login"
        },

        onConsumerSelected = {
            selectedRole = "consumer"
            currentScreen = "login"
        },

        onBulkBuyerSelected = {
            selectedRole = "bulk"
            currentScreen = "login"
        }
            )
    }
        "login" -> {
            LoginScreen(
                language = selectedLanguage,
                role = selectedRole,
                onLogin = {
                    currentScreen = selectedRole
                },
                onRegister = {
                    currentScreen = "register"
                }
            )
        }
        "register" -> {
            RegisterScreen(
                language = selectedLanguage,
                role = selectedRole,
                onRegister = { name, email, password ->

                    registeredName = name
                    registeredEmail = email
                    registeredPassword = password

                    currentScreen = "userDetails"
                },
                onBackToLogin = {
                    currentScreen = "login"
                }
            )
        }
        "userDetails" -> {

            UserDetailsScreen(
                language = selectedLanguage,
                role = selectedRole,

                onContinue = {
                        fullName,
                        mobileNumber,
                        city,
                        district,
                        state,
                        address,
                        pinCode,
                        organizationName,
                        farmSize,
                        businessType ->

                    auth.createUserWithEmailAndPassword(
                        registeredEmail.trim(),
                        registeredPassword
                    )
                        .addOnSuccessListener { result ->

                            val uid = result.user?.uid

                            if (uid == null) {

                                Toast.makeText(
                                    context,
                                    "Registration failed: UID not found",
                                    Toast.LENGTH_LONG
                                ).show()

                                return@addOnSuccessListener
                            }

                            Toast.makeText(
                                context,
                                "Account created! Saving profile...",
                                Toast.LENGTH_SHORT
                            ).show()

                            val userData = hashMapOf(
                                "uid" to uid,
                                "name" to registeredName.trim(),
                                "email" to registeredEmail.trim(),
                                "role" to selectedRole,
                                "mobileNumber" to mobileNumber.trim(),
                                "city" to city.trim(),
                                "district" to district.trim(),
                                "state" to state.trim(),
                                "address" to address.trim(),
                                "pinCode" to pinCode.trim(),
                                "organizationName" to organizationName.trim(),
                                "farmSize" to farmSize.trim(),
                                "businessType" to businessType.trim()
                            )

                            firestore
                                .collection("users")
                                .document(uid)
                                .set(userData)
                                .addOnSuccessListener {

                                    Toast.makeText(
                                        context,
                                        "Profile saved successfully!",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    currentScreen = selectedRole
                                }
                                .addOnFailureListener { exception ->

                                    Toast.makeText(
                                        context,
                                        "Firestore failed: ${exception.message}",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    android.util.Log.e(
                                        "FASAL_DIRECT_FIREBASE",
                                        "Firestore profile save failed",
                                        exception
                                    )
                                }
                        }
                        .addOnFailureListener { exception ->

                            Toast.makeText(
                                context,
                                "Registration failed: ${exception.message}",
                                Toast.LENGTH_LONG
                            ).show()

                            android.util.Log.e(
                                "FASAL_DIRECT_FIREBASE",
                                "Firebase Authentication failed",
                                exception
                            )
                        }
                }
            )
        }
        "farmer" -> {
            FarmerDashboard(
                language = selectedLanguage,
                onSellCrop = {
                    currentScreen = "sellCrop"
                },
                onOrders = {
                    currentScreen = "orders"
                },
                onEarnings = {
                    currentScreen = "earnings"
                },
                onMarketAdvice = {
                    currentScreen = "marketAdvice"
                },
                onBulkRequests = {
                    currentScreen = "farmerBulkRequests"
                }
            )
        }
        "sellCrop" -> {
            SellCropScreen(
                language = selectedLanguage,
                onCropListed = {
                    currentScreen = "farmer"
                }
            )
        }
        "orders" -> {
            OrdersScreen(
                language = selectedLanguage,
                onOrderSelected = {
                    currentScreen = "orderDetails"
                }
            )
        }
        "orderDetails" -> {
            OrderDetailsScreen(
                language = selectedLanguage,
                onOrderAccepted = {
                    currentScreen = "delivery"
                }
            )
        }
        "delivery" -> {
            DeliveryScreen(
                language = selectedLanguage,
                onDeliveryStarted = {
                    currentScreen = "farmer"
                }
            )
        }
        "earnings" -> {
            EarningsScreen(
                language = selectedLanguage
            )
        }
        "marketAdvice" -> {
            MarketAdviceScreen(
                language = selectedLanguage
            )
        }
        "farmerBulkRequests" -> {
            FarmerBulkRequestsScreen(
                language = selectedLanguage,
                onCounterOffer = {
                    currentScreen = "counterOffer"
                }
            )
        }
        "counterOffer" -> {
            CounterOfferScreen(
                language = selectedLanguage,
                onOfferSent = {
                    currentScreen = "bulkCounterOffer"
                }
            )
        }

        "consumer" -> {
            ConsumerHomeScreen(
                language = selectedLanguage,

                onProductSelected = {
                    currentScreen = "productDetails"
                },

                onCategorySelected = { category ->
                    selectedCategory = category
                    currentScreen = "categoryProducts"
                },

                onSearch = {
                    currentScreen = "search"
                }
            )
        }
        "search" -> {
            SearchScreen(
                language = selectedLanguage,
                onProductSelected = {
                    currentScreen = "productDetails"
                }
            )
        }
        "categoryProducts" -> {
            CategoryProductsScreen(
                language = selectedLanguage,
                category = selectedCategory,
                onProductSelected = {
                    currentScreen = "productDetails"
                }
            )
        }

        "productDetails" -> {
            ProductDetailsScreen(
                language = selectedLanguage,
                onAddToCart = {
                    currentScreen = "cart"
                }
            )
        }
        "cart" -> {
            CartScreen(
                language = selectedLanguage,
                onCheckout = {
                    currentScreen = "checkout"
                }
            )
        }
        "checkout" -> {
            CheckoutScreen(
                language = selectedLanguage,
                onOrderPlaced = {
                    currentScreen = "orderConfirmation"
                }
            )
        }
        "orderConfirmation" -> {
            OrderConfirmationScreen(
                language = selectedLanguage,
                onTrackOrder = {
                    currentScreen = "tracking"
                }
            )
        }
        "tracking" -> {
            TrackingScreen(
                language = selectedLanguage
            )
        }
        "bulk" -> {
            BulkBuyerHomeScreen(
                language = selectedLanguage,

                onProductSelected = {
                    currentScreen = "bulkRequest"
                },

                onRequests = {
                    currentScreen = "bulkRequests"
                }
            )
        }
        "bulkRequests" -> {
            BulkRequestsScreen(
                language = selectedLanguage
            )
        }
        "bulkRequest" -> {
            BulkRequestScreen(
                language = selectedLanguage,
                onRequestSent = {
                    currentScreen = "bulkRequests"
                }
            )
        }
        "bulkOrderConfirmation" -> {
            BulkOrderConfirmationScreen(
                language = selectedLanguage,
                onTrackDelivery = {
                    currentScreen = "bulkDelivery"
                }
            )
        }
        "bulkDelivery" -> {
            BulkDeliveryTrackingScreen(
                language = selectedLanguage
            )
        }
        "bulkCounterOffer" -> {
            BulkCounterOfferScreen(
                language = selectedLanguage,

                onAccept = {
                    currentScreen = "bulkOrderConfirmation"
                },

                onReject = {
                    currentScreen = "bulkRequests"
                }
            )
        }
    }
}