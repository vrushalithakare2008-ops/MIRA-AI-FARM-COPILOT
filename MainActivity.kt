package com.aifarmcopilot.app

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Agriculture
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material.icons.outlined.Opacity
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.ArrowUpward
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.StopCircle
import androidx.compose.material.icons.outlined.Emergency
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material.icons.outlined.TrendingDown
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.runtime.*
import androidx.compose.animation.core.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.auth.FirebaseAuth
import java.util.Locale
import androidx.compose.foundation.border
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL


// ============================================================
// APP LANGUAGE
// ============================================================

enum class AppLanguage(
    val code: String,
    val displayName: String
) {
    ENGLISH("en", "English"),
    MARATHI("mr", "मराठी"),
    HINDI("hi", "हिन्दी"),
    GUJARATI("gu", "ગુજરાતી"),
    TAMIL("ta", "தமிழ்")
}


// ============================================================
// TEXT KEYS
// ============================================================

enum class AppTextKey {
    LOGIN_WELCOME,
    LOGIN_SUBTITLE,
    REMEMBER_ME,
    FORGOT_PASSWORD,
    SIGN_IN,
    NO_ACCOUNT,
    REGISTER_HERE,
    EMAIL,
    PASSWORD,
    SHOW_PASSWORD,
    HIDE_PASSWORD,
    LOGIN_ERROR_EMPTY,
    LOGIN_ERROR_FAILED,
    GROW_SMARTER,
    LOGIN_FOOTER,

    LANGUAGE_TITLE,
    LANGUAGE_SUBTITLE,
    CONTINUE,

    HOME_TAGLINE,
    MIRA_LIVE,
    MIRA_OFFLINE,
    BATTERY,
    FARM_PULSE,
    LIVE,
    WAITING,
    SOIL_MOISTURE,
    AIR_TEMPERATURE,
    HUMIDITY,
    ROBOT,
    AI_FARM_INSIGHT,
    DATA_UNAVAILABLE,
    QUICK_ACTIONS,
    MIRA_CONTROL,
    CROP_SCAN,
    VOICE_ASSIST,
    FARM_FINANCE,
    READ_REAL_ROBOT_DATA,
    SIGN_OUT,

    FARM_TITLE,
    FARM_SUBTITLE,

    ROBOT_TITLE,
    ROBOT_SUBTITLE,

    AI_TITLE,
    AI_SUBTITLE,

    FINANCE_TITLE,
    FINANCE_SUBTITLE
}


// ============================================================
// TRANSLATIONS
// ============================================================

fun appText(
    key: AppTextKey,
    language: AppLanguage
): String {

    return when (language) {

        AppLanguage.ENGLISH -> when (key) {
            AppTextKey.LOGIN_WELCOME -> "Welcome back"
            AppTextKey.LOGIN_SUBTITLE -> "Sign in to continue to your smart farm"
            AppTextKey.REMEMBER_ME -> "Remember me"
            AppTextKey.FORGOT_PASSWORD -> "Forgot password?"
            AppTextKey.SIGN_IN -> "SIGN IN"
            AppTextKey.NO_ACCOUNT -> "Don't have an account?"
            AppTextKey.REGISTER_HERE -> "Register here"
            AppTextKey.EMAIL -> "Email"
            AppTextKey.PASSWORD -> "Password"
            AppTextKey.SHOW_PASSWORD -> "Show password"
            AppTextKey.HIDE_PASSWORD -> "Hide password"
            AppTextKey.LOGIN_ERROR_EMPTY -> "Please enter email and password."
            AppTextKey.LOGIN_ERROR_FAILED -> "Login failed. Please check your details."
            AppTextKey.GROW_SMARTER -> "Grow smarter. Live calmer."
            AppTextKey.LOGIN_FOOTER -> "Smart farming • Real data"

            AppTextKey.LANGUAGE_TITLE -> "Choose your language"
            AppTextKey.LANGUAGE_SUBTITLE -> "Select your preferred language"
            AppTextKey.CONTINUE -> "CONTINUE"

            AppTextKey.HOME_TAGLINE -> "Smart decisions. Real farm data."
            AppTextKey.MIRA_LIVE -> "MIRA LIVE"
            AppTextKey.MIRA_OFFLINE -> "MIRA OFFLINE"
            AppTextKey.BATTERY -> "BATTERY"
            AppTextKey.FARM_PULSE -> "FARM PULSE"
            AppTextKey.LIVE -> "LIVE"
            AppTextKey.WAITING -> "WAITING"
            AppTextKey.SOIL_MOISTURE -> "SOIL MOISTURE"
            AppTextKey.AIR_TEMPERATURE -> "AIR TEMP"
            AppTextKey.HUMIDITY -> "HUMIDITY"
            AppTextKey.ROBOT -> "ROBOT"
            AppTextKey.AI_FARM_INSIGHT -> "AI FARM INSIGHT"
            AppTextKey.DATA_UNAVAILABLE -> "DATA UNAVAILABLE"
            AppTextKey.QUICK_ACTIONS -> "QUICK ACTIONS"
            AppTextKey.MIRA_CONTROL -> "MIRA CONTROL"
            AppTextKey.CROP_SCAN -> "CROP SCAN"
            AppTextKey.VOICE_ASSIST -> "VOICE ASSIST"
            AppTextKey.FARM_FINANCE -> "FARM FINANCE"
            AppTextKey.READ_REAL_ROBOT_DATA -> "READ REAL ROBOT DATA"
            AppTextKey.SIGN_OUT -> "SIGN OUT"

            AppTextKey.FARM_TITLE -> "MY FARM"
            AppTextKey.FARM_SUBTITLE -> "Your farm data and crop records"

            AppTextKey.ROBOT_TITLE -> "MIRA ROBOT"
            AppTextKey.ROBOT_SUBTITLE -> "Control and monitor your robot"

            AppTextKey.AI_TITLE -> "ASK AI"
            AppTextKey.AI_SUBTITLE -> "Your intelligent farm assistant"

            AppTextKey.FINANCE_TITLE -> "FARM FINANCE"
            AppTextKey.FINANCE_SUBTITLE -> "Track your farm finances"
        }


        AppLanguage.MARATHI -> when (key) {
            AppTextKey.LOGIN_WELCOME -> "पुन्हा स्वागत आहे"
            AppTextKey.LOGIN_SUBTITLE -> "तुमच्या स्मार्ट फार्ममध्ये पुढे जाण्यासाठी लॉगिन करा"
            AppTextKey.REMEMBER_ME -> "मला लक्षात ठेवा"
            AppTextKey.FORGOT_PASSWORD -> "पासवर्ड विसरलात?"
            AppTextKey.SIGN_IN -> "लॉगिन करा"
            AppTextKey.NO_ACCOUNT -> "खाते नाही?"
            AppTextKey.REGISTER_HERE -> "येथे नोंदणी करा"
            AppTextKey.EMAIL -> "ईमेल"
            AppTextKey.PASSWORD -> "पासवर्ड"
            AppTextKey.SHOW_PASSWORD -> "पासवर्ड दाखवा"
            AppTextKey.HIDE_PASSWORD -> "पासवर्ड लपवा"
            AppTextKey.LOGIN_ERROR_EMPTY -> "कृपया ईमेल आणि पासवर्ड भरा."
            AppTextKey.LOGIN_ERROR_FAILED -> "लॉगिन अयशस्वी. माहिती तपासा."
            AppTextKey.GROW_SMARTER -> "हुशारीने शेती करा. शांतपणे जगा."
            AppTextKey.LOGIN_FOOTER -> "स्मार्ट शेती • वास्तविक डेटा"

            AppTextKey.LANGUAGE_TITLE -> "तुमची भाषा निवडा"
            AppTextKey.LANGUAGE_SUBTITLE -> "तुमची आवडती भाषा निवडा"
            AppTextKey.CONTINUE -> "पुढे जा"

            AppTextKey.HOME_TAGLINE -> "स्मार्ट निर्णय. वास्तविक शेती डेटा."
            AppTextKey.MIRA_LIVE -> "MIRA लाईव्ह"
            AppTextKey.MIRA_OFFLINE -> "MIRA ऑफलाइन"
            AppTextKey.BATTERY -> "बॅटरी"
            AppTextKey.FARM_PULSE -> "फार्म पल्स"
            AppTextKey.LIVE -> "लाईव्ह"
            AppTextKey.WAITING -> "प्रतीक्षा"
            AppTextKey.SOIL_MOISTURE -> "मातीतील ओलावा"
            AppTextKey.AIR_TEMPERATURE -> "हवेचे तापमान"
            AppTextKey.HUMIDITY -> "आर्द्रता"
            AppTextKey.ROBOT -> "रोबोट"
            AppTextKey.AI_FARM_INSIGHT -> "AI फार्म इनसाइट"
            AppTextKey.DATA_UNAVAILABLE -> "डेटा उपलब्ध नाही"
            AppTextKey.QUICK_ACTIONS -> "क्विक ॲक्शन्स"
            AppTextKey.MIRA_CONTROL -> "MIRA कंट्रोल"
            AppTextKey.CROP_SCAN -> "पीक स्कॅन"
            AppTextKey.VOICE_ASSIST -> "व्हॉइस असिस्ट"
            AppTextKey.FARM_FINANCE -> "फार्म फायनान्स"
            AppTextKey.READ_REAL_ROBOT_DATA -> "वास्तविक रोबोट डेटा वाचा"
            AppTextKey.SIGN_OUT -> "साइन आउट"

            AppTextKey.FARM_TITLE -> "माझे शेत"
            AppTextKey.FARM_SUBTITLE -> "शेतीचा डेटा आणि पीक रेकॉर्ड"

            AppTextKey.ROBOT_TITLE -> "MIRA रोबोट"
            AppTextKey.ROBOT_SUBTITLE -> "रोबोट नियंत्रित आणि मॉनिटर करा"

            AppTextKey.AI_TITLE -> "AI ला विचारा"
            AppTextKey.AI_SUBTITLE -> "तुमचा स्मार्ट शेती सहाय्यक"

            AppTextKey.FINANCE_TITLE -> "फार्म फायनान्स"
            AppTextKey.FINANCE_SUBTITLE -> "शेतीचा आर्थिक डेटा ट्रॅक करा"
        }


        AppLanguage.HINDI -> when (key) {
            AppTextKey.LOGIN_WELCOME -> "वापस स्वागत है"
            AppTextKey.LOGIN_SUBTITLE -> "अपने स्मार्ट फार्म में जाने के लिए लॉगिन करें"
            AppTextKey.REMEMBER_ME -> "मुझे याद रखें"
            AppTextKey.FORGOT_PASSWORD -> "पासवर्ड भूल गए?"
            AppTextKey.SIGN_IN -> "साइन इन"
            AppTextKey.NO_ACCOUNT -> "खाता नहीं है?"
            AppTextKey.REGISTER_HERE -> "यहाँ रजिस्टर करें"
            AppTextKey.EMAIL -> "ईमेल"
            AppTextKey.PASSWORD -> "पासवर्ड"
            AppTextKey.SHOW_PASSWORD -> "पासवर्ड दिखाएँ"
            AppTextKey.HIDE_PASSWORD -> "पासवर्ड छिपाएँ"
            AppTextKey.LOGIN_ERROR_EMPTY -> "कृपया ईमेल और पासवर्ड डालें।"
            AppTextKey.LOGIN_ERROR_FAILED -> "लॉगिन असफल। जानकारी जाँचें।"
            AppTextKey.GROW_SMARTER -> "स्मार्ट तरीके से उगाएँ। शांत रहें।"
            AppTextKey.LOGIN_FOOTER -> "स्मार्ट खेती • वास्तविक डेटा"

            AppTextKey.LANGUAGE_TITLE -> "अपनी भाषा चुनें"
            AppTextKey.LANGUAGE_SUBTITLE -> "अपनी पसंदीदा भाषा चुनें"
            AppTextKey.CONTINUE -> "आगे बढ़ें"

            AppTextKey.HOME_TAGLINE -> "स्मार्ट निर्णय। वास्तविक फार्म डेटा।"
            AppTextKey.MIRA_LIVE -> "MIRA लाइव"
            AppTextKey.MIRA_OFFLINE -> "MIRA ऑफलाइन"
            AppTextKey.BATTERY -> "बैटरी"
            AppTextKey.FARM_PULSE -> "फार्म पल्स"
            AppTextKey.LIVE -> "लाइव"
            AppTextKey.WAITING -> "प्रतीक्षा"
            AppTextKey.SOIL_MOISTURE -> "मिट्टी की नमी"
            AppTextKey.AIR_TEMPERATURE -> "हवा का तापमान"
            AppTextKey.HUMIDITY -> "नमी"
            AppTextKey.ROBOT -> "रोबोट"
            AppTextKey.AI_FARM_INSIGHT -> "AI फार्म इनसाइट"
            AppTextKey.DATA_UNAVAILABLE -> "डेटा उपलब्ध नहीं"
            AppTextKey.QUICK_ACTIONS -> "क्विक एक्शन्स"
            AppTextKey.MIRA_CONTROL -> "MIRA कंट्रोल"
            AppTextKey.CROP_SCAN -> "क्रॉप स्कैन"
            AppTextKey.VOICE_ASSIST -> "वॉइस असिस्ट"
            AppTextKey.FARM_FINANCE -> "फार्म फाइनेंस"
            AppTextKey.READ_REAL_ROBOT_DATA -> "वास्तविक रोबोट डेटा पढ़ें"
            AppTextKey.SIGN_OUT -> "साइन आउट"

            AppTextKey.FARM_TITLE -> "मेरा फार्म"
            AppTextKey.FARM_SUBTITLE -> "फार्म डेटा और फसल रिकॉर्ड"

            AppTextKey.ROBOT_TITLE -> "MIRA रोबोट"
            AppTextKey.ROBOT_SUBTITLE -> "रोबोट को नियंत्रित और मॉनिटर करें"

            AppTextKey.AI_TITLE -> "AI से पूछें"
            AppTextKey.AI_SUBTITLE -> "आपका स्मार्ट फार्म सहायक"

            AppTextKey.FINANCE_TITLE -> "फार्म फाइनेंस"
            AppTextKey.FINANCE_SUBTITLE -> "फार्म की वित्तीय जानकारी ट्रैक करें"
        }


        AppLanguage.GUJARATI -> when (key) {
            AppTextKey.LOGIN_WELCOME -> "ફરી સ્વાગત છે"
            AppTextKey.LOGIN_SUBTITLE -> "તમારા સ્માર્ટ ફાર્મમાં જવા માટે લોગિન કરો"
            AppTextKey.REMEMBER_ME -> "મને યાદ રાખો"
            AppTextKey.FORGOT_PASSWORD -> "પાસવર્ડ ભૂલી ગયા?"
            AppTextKey.SIGN_IN -> "સાઇન ઇન"
            AppTextKey.NO_ACCOUNT -> "એકાઉન્ટ નથી?"
            AppTextKey.REGISTER_HERE -> "અહીં રજીસ્ટર કરો"
            AppTextKey.EMAIL -> "ઇમેઇલ"
            AppTextKey.PASSWORD -> "પાસવર્ડ"
            AppTextKey.SHOW_PASSWORD -> "પાસવર્ડ બતાવો"
            AppTextKey.HIDE_PASSWORD -> "પાસવર્ડ છુપાવો"
            AppTextKey.LOGIN_ERROR_EMPTY -> "કૃપા કરીને ઇમેઇલ અને પાસવર્ડ દાખલ કરો."
            AppTextKey.LOGIN_ERROR_FAILED -> "લોગિન નિષ્ફળ. માહિતી તપાસો."
            AppTextKey.GROW_SMARTER -> "સ્માર્ટ રીતે ઉગાડો. શાંતિથી જીવો."
            AppTextKey.LOGIN_FOOTER -> "સ્માર્ટ ખેતી • વાસ્તવિક ડેટા"

            AppTextKey.LANGUAGE_TITLE -> "તમારી ભાષા પસંદ કરો"
            AppTextKey.LANGUAGE_SUBTITLE -> "તમારી પસંદગીની ભાષા પસંદ કરો"
            AppTextKey.CONTINUE -> "આગળ વધો"

            AppTextKey.HOME_TAGLINE -> "સ્માર્ટ નિર્ણયો. વાસ્તવિક ફાર્મ ડેટા."
            AppTextKey.MIRA_LIVE -> "MIRA લાઇવ"
            AppTextKey.MIRA_OFFLINE -> "MIRA ઑફલાઇન"
            AppTextKey.BATTERY -> "બેટરી"
            AppTextKey.FARM_PULSE -> "ફાર્મ પલ્સ"
            AppTextKey.LIVE -> "લાઇવ"
            AppTextKey.WAITING -> "રાહ જોઈ રહ્યું છે"
            AppTextKey.SOIL_MOISTURE -> "માટીનો ભેજ"
            AppTextKey.AIR_TEMPERATURE -> "હવાનું તાપમાન"
            AppTextKey.HUMIDITY -> "ભેજ"
            AppTextKey.ROBOT -> "રોબોટ"
            AppTextKey.AI_FARM_INSIGHT -> "AI ફાર્મ ઇનસાઇટ"
            AppTextKey.DATA_UNAVAILABLE -> "ડેટા ઉપલબ્ધ નથી"
            AppTextKey.QUICK_ACTIONS -> "ક્વિક એક્શન્સ"
            AppTextKey.MIRA_CONTROL -> "MIRA કંટ્રોલ"
            AppTextKey.CROP_SCAN -> "ક્રોપ સ્કેન"
            AppTextKey.VOICE_ASSIST -> "વોઇસ આસિસ્ટ"
            AppTextKey.FARM_FINANCE -> "ફાર્મ ફાઇનાન્સ"
            AppTextKey.READ_REAL_ROBOT_DATA -> "વાસ્તવિક રોબોટ ડેટા વાંચો"
            AppTextKey.SIGN_OUT -> "સાઇન આઉટ"

            AppTextKey.FARM_TITLE -> "મારું ફાર્મ"
            AppTextKey.FARM_SUBTITLE -> "ફાર્મ ડેટા અને પાક રેકોર્ડ"

            AppTextKey.ROBOT_TITLE -> "MIRA રોબોટ"
            AppTextKey.ROBOT_SUBTITLE -> "રોબોટને નિયંત્રિત અને મોનિટર કરો"

            AppTextKey.AI_TITLE -> "AI ને પૂછો"
            AppTextKey.AI_SUBTITLE -> "તમારો સ્માર્ટ ફાર્મ સહાયક"

            AppTextKey.FINANCE_TITLE -> "ફાર્મ ફાઇનાન્સ"
            AppTextKey.FINANCE_SUBTITLE -> "ફાર્મની નાણાકીય માહિતી ટ્રૅક કરો"
        }


        AppLanguage.TAMIL -> when (key) {
            AppTextKey.LOGIN_WELCOME -> "மீண்டும் வரவேற்கிறோம்"
            AppTextKey.LOGIN_SUBTITLE -> "உங்கள் ஸ்மார்ட் பண்ணையைத் தொடர உள்நுழையவும்"
            AppTextKey.REMEMBER_ME -> "என்னை நினைவில் வைத்துக்கொள்"
            AppTextKey.FORGOT_PASSWORD -> "கடவுச்சொல் மறந்துவிட்டதா?"
            AppTextKey.SIGN_IN -> "உள்நுழை"
            AppTextKey.NO_ACCOUNT -> "கணக்கு இல்லையா?"
            AppTextKey.REGISTER_HERE -> "இங்கே பதிவு செய்யவும்"
            AppTextKey.EMAIL -> "மின்னஞ்சல்"
            AppTextKey.PASSWORD -> "கடவுச்சொல்"
            AppTextKey.SHOW_PASSWORD -> "கடவுச்சொல்லைக் காட்டு"
            AppTextKey.HIDE_PASSWORD -> "கடவுச்சொல்லை மறை"
            AppTextKey.LOGIN_ERROR_EMPTY -> "மின்னஞ்சல் மற்றும் கடவுச்சொல்லை உள்ளிடவும்."
            AppTextKey.LOGIN_ERROR_FAILED -> "உள்நுழைவு தோல்வி. தகவலை சரிபார்க்கவும்."
            AppTextKey.GROW_SMARTER -> "ஸ்மார்ட்டாக வளர்க்கவும். அமைதியாக வாழவும்."
            AppTextKey.LOGIN_FOOTER -> "ஸ்மார்ட் விவசாயம் • உண்மையான தரவு"

            AppTextKey.LANGUAGE_TITLE -> "உங்கள் மொழியைத் தேர்ந்தெடுக்கவும்"
            AppTextKey.LANGUAGE_SUBTITLE -> "உங்களுக்கு விருப்பமான மொழியைத் தேர்ந்தெடுக்கவும்"
            AppTextKey.CONTINUE -> "தொடரவும்"

            AppTextKey.HOME_TAGLINE -> "ஸ்மார்ட் முடிவுகள். உண்மையான பண்ணை தரவு."
            AppTextKey.MIRA_LIVE -> "MIRA நேரலை"
            AppTextKey.MIRA_OFFLINE -> "MIRA ஆஃப்லைன்"
            AppTextKey.BATTERY -> "பேட்டரி"
            AppTextKey.FARM_PULSE -> "பண்ணை நிலை"
            AppTextKey.LIVE -> "நேரலை"
            AppTextKey.WAITING -> "காத்திருக்கிறது"
            AppTextKey.SOIL_MOISTURE -> "மண் ஈரப்பதம்"
            AppTextKey.AIR_TEMPERATURE -> "காற்று வெப்பநிலை"
            AppTextKey.HUMIDITY -> "ஈரப்பதம்"
            AppTextKey.ROBOT -> "ரோபோ"
            AppTextKey.AI_FARM_INSIGHT -> "AI பண்ணை தகவல்"
            AppTextKey.DATA_UNAVAILABLE -> "தரவு கிடைக்கவில்லை"
            AppTextKey.QUICK_ACTIONS -> "விரைவு செயல்கள்"
            AppTextKey.MIRA_CONTROL -> "MIRA கட்டுப்பாடு"
            AppTextKey.CROP_SCAN -> "பயிர் ஸ்கேன்"
            AppTextKey.VOICE_ASSIST -> "குரல் உதவி"
            AppTextKey.FARM_FINANCE -> "பண்ணை நிதி"
            AppTextKey.READ_REAL_ROBOT_DATA -> "உண்மையான ரோபோ தரவைப் படிக்கவும்"
            AppTextKey.SIGN_OUT -> "வெளியேறு"

            AppTextKey.FARM_TITLE -> "என் பண்ணை"
            AppTextKey.FARM_SUBTITLE -> "பண்ணை தரவு மற்றும் பயிர் பதிவுகள்"

            AppTextKey.ROBOT_TITLE -> "MIRA ரோபோ"
            AppTextKey.ROBOT_SUBTITLE -> "ரோபோவை கட்டுப்படுத்தி கண்காணிக்கவும்"

            AppTextKey.AI_TITLE -> "AI-யிடம் கேளுங்கள்"
            AppTextKey.AI_SUBTITLE -> "உங்கள் ஸ்மார்ட் பண்ணை உதவியாளர்"

            AppTextKey.FINANCE_TITLE -> "பண்ணை நிதி"
            AppTextKey.FINANCE_SUBTITLE -> "பண்ணை நிதி தகவலை கண்காணிக்கவும்"
        }
    }
}


// ============================================================
// INITIAL LANGUAGE
// ============================================================

fun getInitialAppLanguage(context: Context): AppLanguage {

    val prefs = context.getSharedPreferences(
        "app_settings",
        Context.MODE_PRIVATE
    )

    val saved = prefs.getString("language", null)

    if (saved != null) {
        return when (saved) {
            "mr" -> AppLanguage.MARATHI
            "hi" -> AppLanguage.HINDI
            "gu" -> AppLanguage.GUJARATI
            "ta" -> AppLanguage.TAMIL
            else -> AppLanguage.ENGLISH
        }
    }

    val phoneLanguage = Locale.getDefault().language

    return when (phoneLanguage) {
        "mr" -> AppLanguage.MARATHI
        "hi" -> AppLanguage.HINDI
        "gu" -> AppLanguage.GUJARATI
        "ta" -> AppLanguage.TAMIL
        else -> AppLanguage.ENGLISH
    }
}


// ============================================================
// THEME MODE (DARK / LIGHT)
// ============================================================

fun getInitialDarkTheme(context: Context): Boolean {
    return context
        .getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        .getBoolean("dark_theme", true) // default = dark (the original look)
}

fun saveDarkTheme(context: Context, dark: Boolean) {
    context
        .getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        .edit()
        .putBoolean("dark_theme", dark)
        .apply()
}

@Composable
fun ThemeToggleCard(
    darkTheme: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Glass)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(15.dp))
                .background(Color(0x2410B981)),
            contentAlignment = Alignment.Center
        ) {
            Text(if (darkTheme) "🌙" else "☀️", fontSize = 23.sp)
        }

        Spacer(Modifier.width(14.dp))

        Column(Modifier.weight(1f)) {
            Text(
                text = if (darkTheme) "DARK MODE" else "LIGHT MODE",
                color = TextMain,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Switch between dark and bright appearance",
                color = TextMuted,
                fontSize = 11.sp
            )
        }

        Switch(
            checked = darkTheme,
            onCheckedChange = onChange
        )
    }
}


// ============================================================
// MIRA ESP32 ROBOT SERVICE
// ============================================================

class MiraRobotService {

    companion object {
        private const val BASE_URL = "http://192.168.4.1"
        private const val TIMEOUT_MS = 1500
    }

    suspend fun connect(): Boolean = withContext(Dispatchers.IO) {
        request("/")
    }

    suspend fun sendCommand(command: String): Boolean = withContext(Dispatchers.IO) {
        val path = when (command.lowercase()) {
            "forward" -> "/forward"
            "reverse", "backward" -> "/backward"
            "left" -> "/left"
            "right" -> "/right"
            "stop" -> "/stop"
            "auto", "auto_demo" -> "/auto"
            else -> return@withContext false
        }
        request(path)
    }

    private fun request(path: String): Boolean {
        var connection: HttpURLConnection? = null
        return try {
            connection = (URL(BASE_URL + path).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = TIMEOUT_MS
                readTimeout = TIMEOUT_MS
                useCaches = false
            }
            connection.connect()
            connection.responseCode in 200..399
        } catch (_: Exception) {
            false
        } finally {
            connection?.disconnect()
        }
    }
}


// ============================================================
// MAIN ACTIVITY
// ============================================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        FirebaseApp.initializeApp(this)

        FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
            DebugAppCheckProviderFactory.getInstance()
        )

        setContent {
            FarmApp()
        }
    }
}


// ============================================================
// MAIN APP
// ============================================================

@Composable
fun FarmApp() {

    val context = LocalContext.current

    var appLanguage by remember {
        mutableStateOf(getInitialAppLanguage(context))
    }

    var darkTheme by remember {
        mutableStateOf(getInitialDarkTheme(context))
    }

    val nav = rememberNavController()

    val vm: AppViewModel = viewModel()

    val startDestination = remember {
        if (FirebaseAuth.getInstance().currentUser != null) {
            "home"
        } else {
            "login"
        }
    }

    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    MaterialTheme(
        colorScheme = if (darkTheme) {
            darkColorScheme(
                primary = Emerald,
                onPrimary = Color.White,
                background = Color(0xFF020804),
                onBackground = Color.White,
                surface = Color(0xFF0F2317),
                onSurface = Color(0xFFE2E8F0),
                surfaceVariant = Color(0xFF15261D),
                onSurfaceVariant = Color(0xFF94A3B8),
                error = Color(0xFFEF4444)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF3F8F5B),
                onPrimary = Color.White,
                background = Color(0xFFF2F7F3),
                onBackground = Color(0xFF123B2A),
                surface = Color(0xFFFFFFFF),
                onSurface = Color(0xFF17221C),
                surfaceVariant = Color(0xFFE4F0E7),
                onSurfaceVariant = Color(0xFF5E6B63),
                error = Color(0xFFDC2626)
            )
        }
    ) {
        Scaffold(
            bottomBar = {

                if (
                    currentRoute != "login" &&
                    currentRoute != "language"
                ) {

                    NavigationBar(
                        modifier = Modifier.border(1.dp, Color(0x1AFFFFFF)),
                        containerColor = if (darkTheme) Color(0xC806120A) else Color(0xEEFFFFFF),
                        tonalElevation = 0.dp
                    ) {

                        NavigationBarItem(
                            selected = currentRoute == "home",
                            onClick = {
                                nav.navigate("home") {
                                    popUpTo("home")
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.Home, currentRoute == "home") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("HOME")
                            }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "farm",
                            onClick = {
                                nav.navigate("farm") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.Agriculture, currentRoute == "farm") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("FARM")
                            }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "robot",
                            onClick = {
                                nav.navigate("robot") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.SmartToy, currentRoute == "robot") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("ROBOT")
                            }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "ai",
                            onClick = {
                                nav.navigate("ai") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.Psychology, currentRoute == "ai") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("AI")
                            }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "finance",
                            onClick = {
                                nav.navigate("finance") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.AccountBalanceWallet, currentRoute == "finance") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("FINANCE")
                            }
                        )

                        NavigationBarItem(
                            selected = currentRoute == "menu",
                            onClick = {
                                nav.navigate("menu") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { NavIcon(Icons.Outlined.Menu, currentRoute == "menu") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = NavSelected, selectedTextColor = NavSelected, unselectedIconColor = Color(0xFF64748B), unselectedTextColor = Color(0xFF64748B), indicatorColor = Color(0x3310B981)),
                            label = {
                                Text("MENU")
                            }
                        )
                    }
                }
            }
        ) { paddingValues ->

            Box(Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(R.drawable.farrm_background),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    Modifier.fillMaxSize().background(
                        Brush.verticalGradient(
                            if (darkTheme)
                                listOf(Color(0xD9040F08), Color(0xF2020804))
                            else
                                listOf(Color(0xCCF2F7F3), Color(0xEFE4F0E7))
                        )
                    )
                )
                NavHost(
                    navController = nav,
                    startDestination = startDestination,
                    modifier = Modifier.padding(paddingValues)
                ) {

                    // ------------------------------------------------
                    // LOGIN
                    // ------------------------------------------------

                    composable("login") {

                        LoginScreen(
                            appLanguage = appLanguage,
                            onLoginSuccess = {

                                appLanguage = getInitialAppLanguage(context)

                                nav.navigate("language") {

                                    popUpTo("login") {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }


                    // ------------------------------------------------
                    // LANGUAGE
                    // ------------------------------------------------

                    composable("language") {

                        LanguageScreen(
                            onLanguageSelected = { selectedLanguage ->

                                appLanguage = selectedLanguage

                                context
                                    .getSharedPreferences(
                                        "app_settings",
                                        Context.MODE_PRIVATE
                                    )
                                    .edit()
                                    .putString(
                                        "language",
                                        selectedLanguage.code
                                    )
                                    .apply()

                                nav.navigate("home") {

                                    popUpTo("language") {
                                        inclusive = true
                                    }
                                }
                            }
                        )
                    }


                    // ------------------------------------------------
                    // HOME
                    // ------------------------------------------------

                    composable("home") {

                        HomeScreen(
                            vm = vm,
                            appLanguage = appLanguage,

                            onProfile = {
                                nav.navigate("profile") {
                                    launchSingleTop = true
                                }
                            },

                            onRobot = {
                                nav.navigate("robot") {
                                    launchSingleTop = true
                                }
                            },

                            onFarm = {
                                nav.navigate("farm") {
                                    launchSingleTop = true
                                }
                            },

                            onAI = {
                                nav.navigate("ai") {
                                    launchSingleTop = true
                                }
                            },

                            onFinance = {
                                nav.navigate("finance") {
                                    launchSingleTop = true
                                }
                            }
                        )
                    }


                    // ------------------------------------------------
                    // PROFILE
                    // ------------------------------------------------

                    composable("profile") {

                        ProfileScreen(
                            appLanguage = appLanguage,
                            darkTheme = darkTheme,
                            onDarkThemeChange = {
                                darkTheme = it
                                saveDarkTheme(context, it)
                            },
                            onBack = { nav.popBackStack() },
                            onSignOut = {
                                FirebaseAuth.getInstance().signOut()
                                appLanguage = getInitialAppLanguage(context)
                                nav.navigate("login") {
                                    popUpTo(0)
                                }
                            },
                            onConnectMira = {
                                nav.navigate("mira_connection")
                            }
                        )
                    }


                    // ------------------------------------------------
                    // MIRA CONNECTION
                    // ------------------------------------------------

                    composable("mira_connection") {
                        MiraConnectionScreen(
                            onBack = { nav.popBackStack() }
                        )
                    }


                    // ------------------------------------------------
                    // MENU
                    // ------------------------------------------------

                    composable("menu") {

                        MenuScreen(
                            appLanguage = appLanguage,
                            onLanguage = { nav.navigate("language") },
                            onNotifications = { nav.navigate("notifications") },
                            onAppSettings = { nav.navigate("app_settings") },
                            onHelp = { nav.navigate("help") },
                            onAbout = { nav.navigate("about") }
                        )
                    }


                    // ------------------------------------------------
                    // MENU SUB-PAGES
                    // ------------------------------------------------

                    composable("notifications") {
                        MenuDetailScreen(
                            title = "NOTIFICATIONS",
                            icon = "🔔",
                            subtitle = "Manage alerts and farm updates.",
                            items = listOf(
                                "Robot connection alerts",
                                "Crop scan results",
                                "AI recommendations",
                                "Farm activity updates"
                            ),
                            onBack = { nav.popBackStack() }
                        )
                    }

                    composable("app_settings") {
                        AppSettingsScreen(
                            darkTheme = darkTheme,
                            onDarkThemeChange = {
                                darkTheme = it
                                saveDarkTheme(context, it)
                            },
                            onBack = { nav.popBackStack() }
                        )
                    }

                    composable("help") {
                        MenuDetailScreen(
                            title = "HELP & SUPPORT",
                            icon = "❓",
                            subtitle = "Get help using AI Farm Copilot.",
                            items = listOf(
                                "How to connect MIRA",
                                "How to use Crop Scan",
                                "How to ask Farm AI",
                                "Contact support"
                            ),
                            onBack = { nav.popBackStack() }
                        )
                    }

                    composable("about") {
                        MenuDetailScreen(
                            title = "ABOUT",
                            icon = "✦",
                            subtitle = "AI Farm Copilot",
                            items = listOf(
                                "Smart agriculture decision support",
                                "MIRA robot integration",
                                "AI-powered farm assistance",
                                "Real farm data when connected"
                            ),
                            onBack = { nav.popBackStack() }
                        )
                    }


                    // ------------------------------------------------
                    // FARM
                    // ------------------------------------------------

                    composable("farm") {

                        FarmScreen(
                            vm = vm,
                            appLanguage = appLanguage
                        )
                    }


                    // ------------------------------------------------
                    // ROBOT
                    // ------------------------------------------------

                    composable("robot") {

                        RobotScreen(
                            vm,
                            appLanguage
                        )
                    }


                    // ------------------------------------------------
                    // AI
                    // ------------------------------------------------

                    composable("ai") {

                        AiScreen(
                            vm,
                            appLanguage
                        )
                    }


                    // ------------------------------------------------
                    // FINANCE
                    // ------------------------------------------------

                    composable("finance") {

                        FinanceScreen(
                            appLanguage
                        )
                    }
                }
            }
        }
    }
}


// ============================================================
// LOGIN SCREEN
// ============================================================

@Composable
fun LoginScreen(
    appLanguage: AppLanguage,
    onLoginSuccess: () -> Unit
) {

    val context = LocalContext.current

    val loginPrefs = context.getSharedPreferences(
        "login_details",
        Context.MODE_PRIVATE
    )

    var email by remember {
        mutableStateOf(
            loginPrefs.getString("email", "") ?: ""
        )
    }

    var password by remember {
        mutableStateOf(
            loginPrefs.getString("password", "") ?: ""
        )
    }

    var rememberMe by remember {
        mutableStateOf(
            loginPrefs.getBoolean(
                "remember_me",
                false
            )
        )
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF123B2A))
    ) {

        Image(
            painter = painterResource(
                id = R.drawable.farrm_background
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color(0xFF123B2A).copy(
                        alpha = 0.38f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(
                    horizontal = 16.dp,
                    vertical = 28.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "AI FARM",
                color = Color(0xFF123B2A),
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )

            Text(
                text = "COPILOT",
                color = Color(0xFF58B879),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 4.sp
            )

            Text(
                text = appText(
                    AppTextKey.GROW_SMARTER,
                    appLanguage
                ),
                color = Color(0xFFE3EBD9),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .clip(
                        RoundedCornerShape(28.dp)
                    )
            ) {

                Image(
                    painter = painterResource(
                        R.drawable.farrm_background_blur
                    ),
                    contentDescription = null,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Color.White.copy(
                                alpha = 0.22f
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp,
                            vertical = 22.dp
                        )
                ) {

                    Text(
                        text = appText(
                            AppTextKey.LOGIN_WELCOME,
                            appLanguage
                        ),
                        color = Color(0xFF123B2A),
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = appText(
                            AppTextKey.LOGIN_SUBTITLE,
                            appLanguage
                        ),
                        color = Color(0xFFE3EBD9),
                        fontSize = 13.sp
                    )

                    Spacer(
                        modifier = Modifier.height(22.dp)
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(
                                appText(
                                    AppTextKey.EMAIL,
                                    appLanguage
                                )
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor =
                                Color(0xFF3F8F5B),
                            unfocusedBorderColor =
                                Color(0xFF31533F),
                            focusedLabelColor =
                                Color(0xFF123B2A),
                            unfocusedLabelColor =
                                Color(0xFF31533F)
                        )
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(
                                appText(
                                    AppTextKey.PASSWORD,
                                    appLanguage
                                )
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        visualTransformation =
                            if (passwordVisible) {
                                VisualTransformation.None
                            } else {
                                PasswordVisualTransformation()
                            },
                        trailingIcon = {

                            IconButton(
                                onClick = {
                                    passwordVisible =
                                        !passwordVisible
                                }
                            ) {

                                Icon(
                                    imageVector =
                                        if (passwordVisible) {
                                            Icons.Outlined.VisibilityOff
                                        } else {
                                            Icons.Outlined.Visibility
                                        },
                                    contentDescription =
                                        null
                                )
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor =
                                Color(0xFF3F8F5B),
                            unfocusedBorderColor =
                                Color(0xFF31533F),
                            focusedLabelColor =
                                Color(0xFF123B2A),
                            unfocusedLabelColor =
                                Color(0xFF31533F)
                        )
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Checkbox(
                            checked = rememberMe,
                            onCheckedChange = {
                                rememberMe = it
                            },
                            colors =
                                CheckboxDefaults.colors(
                                    checkedColor =
                                        Color(0xFF4FAE72),
                                    uncheckedColor =
                                        Color.White
                                )
                        )

                        Text(
                            text = appText(
                                AppTextKey.REMEMBER_ME,
                                appLanguage
                            ),
                            color = Color(0xFFE3EBD9),
                            fontSize = 13.sp
                        )

                        Spacer(
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = appText(
                                AppTextKey.FORGOT_PASSWORD,
                                appLanguage
                            ),
                            color = Color(0xFFE3EBD9),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    if (errorMessage.isNotEmpty()) {

                        Text(
                            text = errorMessage,
                            color = Color(0xFF8B1E1E),
                            fontSize = 13.sp,
                            modifier = Modifier.padding(
                                top = 4.dp
                            )
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Button(
                        onClick = {

                            if (
                                email.isBlank() ||
                                password.isBlank()
                            ) {

                                errorMessage =
                                    appText(
                                        AppTextKey.LOGIN_ERROR_EMPTY,
                                        appLanguage
                                    )

                                return@Button
                            }

                            FirebaseAuth
                                .getInstance()
                                .signInWithEmailAndPassword(
                                    email.trim(),
                                    password
                                )
                                .addOnSuccessListener {

                                    val editor =
                                        loginPrefs.edit()

                                    if (rememberMe) {

                                        editor
                                            .putString(
                                                "email",
                                                email.trim()
                                            )
                                            .putString(
                                                "password",
                                                password
                                            )

                                    } else {

                                        editor
                                            .remove("email")
                                            .remove("password")
                                    }

                                    editor
                                        .putBoolean(
                                            "remember_me",
                                            rememberMe
                                        )
                                        .apply()

                                    onLoginSuccess()
                                }
                                .addOnFailureListener {

                                    errorMessage =
                                        appText(
                                            AppTextKey.LOGIN_ERROR_FAILED,
                                            appLanguage
                                        )
                                }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFF3F8F5B),
                            contentColor =
                                Color(0xFFE3EBD9)
                        )
                    ) {

                        Text(
                            text = appText(
                                AppTextKey.SIGN_IN,
                                appLanguage
                            ),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Row(
                        horizontalArrangement =
                            Arrangement.Center,
                        verticalAlignment =
                            Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Text(
                            text = appText(
                                AppTextKey.NO_ACCOUNT,
                                appLanguage
                            ),
                            color = Color(0xFFE3EBD9),
                            fontSize = 13.sp
                        )

                        Spacer(
                            modifier = Modifier.width(4.dp)
                        )

                        Text(
                            text = appText(
                                AppTextKey.REGISTER_HERE,
                                appLanguage
                            ),
                            color = Color(0xFF123B2A),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = appText(
                    AppTextKey.LOGIN_FOOTER,
                    appLanguage
                ),
                color = Color(0xFFE3EBD9),
                fontSize = 12.sp
            )
        }
    }
}


// ============================================================
// LANGUAGE SCREEN
// ============================================================

@Composable
fun LanguageScreen(
    onLanguageSelected: (AppLanguage) -> Unit
) {

    var selectedLanguage by remember {
        mutableStateOf<AppLanguage?>(null)
    }

    val languages = listOf(
        AppLanguage.ENGLISH,
        AppLanguage.MARATHI,
        AppLanguage.HINDI,
        AppLanguage.GUJARATI,
        AppLanguage.TAMIL
    )

    val titleLanguage =
        selectedLanguage ?: AppLanguage.ENGLISH

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFCFDFD3)
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(22.dp)
                .verticalScroll(
                    rememberScrollState()
                ),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Text(
                text = "🌿",
                fontSize = 42.sp
            )

            Text(
                text = "AI FARM",
                color = Color(0xFF123B2A),
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )

            Text(
                text = "COPILOT",
                color = Color(0xFF58B879),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp
            )

            Spacer(
                modifier = Modifier.height(22.dp)
            )

            Text(
                text = appText(
                    AppTextKey.LANGUAGE_TITLE,
                    titleLanguage
                ),
                color = Color(0xFF123B2A),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = appText(
                    AppTextKey.LANGUAGE_SUBTITLE,
                    titleLanguage
                ),
                color = Color(0xFF31533F),
                fontSize = 14.sp
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            languages.forEach { language ->

                val selected =
                    selectedLanguage == language

                Button(
                    onClick = {
                        selectedLanguage = language
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(62.dp)
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor =
                                if (selected) {
                                    Color(0xFF3F8F5B)
                                } else {
                                    Color.White
                                },
                            contentColor =
                                if (selected) {
                                    Color.White
                                } else {
                                    Color(0xFF123B2A)
                                }
                        )
                ) {

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(
                            text = language.displayName,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(
                            modifier =
                                Modifier.weight(1f)
                        )

                        if (selected) {
                            Text(
                                text = "✓",
                                fontSize = 22.sp,
                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Button(
                onClick = {

                    selectedLanguage?.let {
                        onLanguageSelected(it)
                    }

                },
                enabled = selectedLanguage != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFF123B2A),
                        contentColor =
                            Color.White
                    )
            ) {

                Text(
                    text = appText(
                        AppTextKey.CONTINUE,
                        titleLanguage
                    ),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "Smart farming • Real data",
                color = Color(0xFF31533F),
                fontSize = 12.sp
            )
        }
    }
}


// ============================================================
// PREMIUM HOME SCREEN
// ============================================================

@Composable
fun HomeScreen(
    vm: AppViewModel,
    appLanguage: AppLanguage,
    onProfile: () -> Unit,
    onRobot: () -> Unit,
    onFarm: () -> Unit,
    onAI: () -> Unit,
    onFinance: () -> Unit
) {
    val s by vm.state.collectAsState()
    val connected = s.robotConnected
    val dark = Color(0xFF17221C)
    val green = Color(0xFF0B1E13)
    val sage = Color(0xFFE8F5E9)
    val bg = Color.Transparent
    val muted = Color(0xFF5E6B63)
    val amber = Color(0x33F59E0B)

    val battery = s.robotStatus?.batteryPercent ?: s.sensors?.batteryPercentage
    val soil = s.sensors?.soilMoisture
    val temp = s.sensors?.airTemperature
    val humidity = s.sensors?.humidity

    LazyColumn(
        modifier = Modifier.fillMaxSize().premiumBackground(),
        contentPadding = PaddingValues(16.dp, 18.dp, 16.dp, 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("AI FARM", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                    Text("COPILOT", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(appText(AppTextKey.HOME_TAGLINE, appLanguage), color = TextMain, fontSize = 12.sp)
                }
                IconButton(onClick = onProfile, modifier = Modifier.size(46.dp).clip(RoundedCornerShape(15.dp)).background(Glass)) {
                    Icon(Icons.Outlined.Person, "Profile", tint = TextMain)
                }
            }
        }

        item {
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(8.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SoftIcon(Icons.Outlined.SmartToy, TextMain.copy(alpha = .14f), TextMain)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("MIRA", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                            StatusBadge(if (connected) "CONNECTED" else "WAITING FOR MIRA", connected)
                        }
                        if (battery != null) {
                            Column(horizontalAlignment = Alignment.End) {
                                Icon(Icons.Outlined.BatteryStd, null, tint = TextMain)
                                Text("$battery%", color = TextMain, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MiniMetric("SOIL", soil?.let { "${formatSensor(it)}%" } ?: "—", Modifier.weight(1f))
                        MiniMetric("TEMP", temp?.let { "${formatSensor(it)}°" } ?: "—", Modifier.weight(1f))
                        MiniMetric("HUMIDITY", humidity?.let { "${formatSensor(it)}%" } ?: "—", Modifier.weight(1f))
                    }
                }
            }
        }

        item {
            SectionHeader("FARM PULSE", Icons.Outlined.Sensors, "${if (connected) "LIVE" else "WAITING"}")
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                GaugeCard("SOIL MOISTURE", soil?.toFloat(), "%", Icons.Outlined.WaterDrop, Modifier.weight(1f))
                GaugeCard("AIR TEMP", temp?.toFloat(), "°C", Icons.Outlined.Thermostat, Modifier.weight(1f))
            }
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                GaugeCard("HUMIDITY", humidity?.toFloat(), "%", Icons.Outlined.Opacity, Modifier.weight(1f))
                GaugeCard("BATTERY", battery?.toFloat(), "%", Icons.Outlined.BatteryStd, Modifier.weight(1f))
            }
        }

        item {
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = if (connected) Glass else Color(0x33F59E0B)), border = BorderStroke(1.dp, if (connected) Border else Color(0x66F59E0B)), elevation = CardDefaults.cardElevation(6.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    SoftIcon(if (connected) Icons.Outlined.CheckCircle else Icons.Outlined.CloudOff, Color.White.copy(alpha = .10f), if (connected) TextMain else AmberText)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(if (connected) "LIVE FARM INSIGHT" else "FARM DATA IS WAITING", color = if (connected) TextMain else AmberText, fontWeight = FontWeight.Bold)
                        Text(if (connected) "Real sensor data is available. Open AI for an assessment." else "Connect MIRA or sync sensors to unlock live insights.", color = if (connected) TextMain else AmberText, fontSize = 12.sp, lineHeight = 18.sp)
                    }
                    if (!connected) TextButton(onClick = onRobot) { Text("SYNC MIRA", color = AmberText, fontWeight = FontWeight.Bold) }
                }
            }
        }

        item {
            Text("QUICK ACTIONS", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
        }
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickIconAction(Icons.Outlined.SmartToy, "MIRA", onRobot, Modifier.weight(1f))
                QuickIconAction(Icons.Outlined.CameraAlt, "SCAN", onFarm, Modifier.weight(1f))
                QuickIconAction(Icons.Outlined.Mic, "VOICE", onAI, Modifier.weight(1f))
                QuickIconAction(Icons.Outlined.AccountBalanceWallet, "FINANCE", onFinance, Modifier.weight(1f))
            }
        }

        item {
            OutlinedButton(onClick = { vm.refreshRobot() }, Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(17.dp)) {
                Icon(Icons.Outlined.Sensors, null, tint = TextMain)
                Spacer(Modifier.width(8.dp))
                Text("SYNC LIVE DATA", color = TextMain, fontWeight = FontWeight.Bold)
            }
        }
    }
}

private val Forest = Color(0xFF0D2818)
private val Emerald = Color(0xFF10B981)
private val Mint = Color(0xFF34D399)
private val Sage = Color(0x2410B981)
private val Sky = Color(0xFF3B82F6)
private val Amber = Color(0xFFF59E0B)
private val Terracotta = Color(0xFFEF4444)

// ---- Theme-aware colors (switch automatically between dark and light mode) ----
private val isLightTheme: Boolean
    @Composable get() = MaterialTheme.colorScheme.background.luminance() > 0.5f

private val Glass: Color
    @Composable get() = if (isLightTheme) Color(0xCCFFFFFF) else Color(0x1FFFFFFF)

private val Border: Color
    @Composable get() = if (isLightTheme) Color(0x33123B2A) else Color(0x33FFFFFF)

private val TextMain: Color
    @Composable get() = MaterialTheme.colorScheme.onBackground

private val TextSoft: Color
    @Composable get() = if (isLightTheme) Color(0xFF3D4B43) else Color(0xFFE2E8F0)

private val TextMuted: Color
    @Composable get() = if (isLightTheme) Color(0xFF5E6B63) else Color(0xFF94A3B8)

private val AmberText: Color
    @Composable get() = if (isLightTheme) Color(0xFF92400E) else Color(0xFFFDE68A)

private val WarnText: Color
    @Composable get() = if (isLightTheme) Color(0xFFB45309) else Color(0xFFFBBF24)

private val IncomeText: Color
    @Composable get() = if (isLightTheme) Color(0xFF166534) else Mint

private val NavSelected: Color
    @Composable get() = if (isLightTheme) Color(0xFF047857) else Mint

private val Charcoal: Color
    @Composable get() = TextMain

private fun Modifier.premiumBackground() = this
    .background(Color.Transparent)
    .drawBehind {
        drawCircle(Color(0xFF34D399).copy(alpha = 0.035f), radius = 190.dp.toPx(), center = androidx.compose.ui.geometry.Offset(size.width * 0.90f, 90.dp.toPx()))
        drawCircle(Color(0xFF3B82F6).copy(alpha = 0.022f), radius = 150.dp.toPx(), center = androidx.compose.ui.geometry.Offset(size.width * 0.04f, size.height * 0.76f))
    }

// ============================================================
// SHARED PREMIUM UI HELPERS
// ============================================================

@Composable
private fun NavIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean) {
    Box(Modifier.size(44.dp).clip(RoundedCornerShape(15.dp)).background(if (selected) Color(0x3310B981) else Color.Transparent), contentAlignment = Alignment.Center) {
        Icon(icon, null, tint = if (selected) NavSelected else Color(0xFF64748B))
    }
}

@Composable
private fun SoftIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, background: Color = Color(0x2410B981), tint: Color = Mint) {
    Box(Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(background), contentAlignment = Alignment.Center) {
        Icon(icon, null, tint = tint)
    }
}

@Composable
private fun StatusBadge(text: String, connected: Boolean) {
    val pulse = rememberInfiniteTransition(label = "statusPulse").animateFloat(
        initialValue = 0.72f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "pulse"
    ).value
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(9.dp).clip(RoundedCornerShape(50.dp)).background((if (connected) Mint else Terracotta).copy(alpha = if (connected) pulse else 0.9f)))
        Spacer(Modifier.width(6.dp))
        Text(text, color = TextMain.copy(alpha = .92f), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = .7.sp)
    }
}

@Composable
private fun MiniMetric(label: String, value: String, modifier: Modifier) {
    Column(modifier.clip(RoundedCornerShape(15.dp)).background(Glass).border(1.dp, Border, RoundedCornerShape(15.dp)).padding(11.dp)) {
        Text(label, color = TextMain, fontSize = 8.sp, fontWeight = FontWeight.Bold)
        Text(value, color = TextMain, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun SectionHeader(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, badge: String? = null) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = TextMain)
        Spacer(Modifier.width(8.dp))
        Text(title, color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
        badge?.let { Text(it, color = TextMain, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(50.dp)).background(Color(0x2410B981)).padding(horizontal = 10.dp, vertical = 5.dp)) }
    }
}

@Composable
private fun QuickIconAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit, modifier: Modifier) {
    val tint = when (label) {
        "MIRA" -> Emerald
        "SCAN" -> Sky
        "VOICE" -> Amber
        else -> Color(0xFF8B5CF6)
    }
    Card(modifier.clickable(onClick = onClick), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(5.dp)) {
        Column(Modifier.padding(vertical = 13.dp, horizontal = 7.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            SoftIcon(icon, tint.copy(alpha = 0.14f), tint)
            Spacer(Modifier.height(7.dp))
            Text(label, color = TextMain, fontSize = 9.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun GaugeCard(label: String, rawValue: Float?, unit: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    val value = rawValue?.coerceIn(0f, 100f)
    val trackColor = if (isLightTheme) Color(0xFFCBDCCF) else Color(0xFFDDE8E0)
    val pulse = rememberInfiniteTransition(label = "gaugePulse").animateFloat(
        initialValue = 0.45f, targetValue = 0.85f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse), label = "gaugeAlpha"
    ).value
    val ringBrush = when (label) {
        "SOIL MOISTURE", "SOIL" -> Brush.sweepGradient(listOf(Sky, Emerald, Sky))
        "AIR TEMP", "TEMP" -> Brush.sweepGradient(listOf(Amber, Terracotta, Amber))
        "BATTERY" -> Brush.sweepGradient(listOf(Mint, Emerald, Mint))
        else -> Brush.sweepGradient(listOf(Emerald, Sky, Emerald))
    }
    val iconTint = when (label) {
        "SOIL MOISTURE", "SOIL" -> Sky
        "AIR TEMP", "TEMP" -> Amber
        "BATTERY" -> Mint
        else -> Emerald
    }
    Card(modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(8.dp)) {
        Column(Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(92.dp), contentAlignment = Alignment.Center) {
                Canvas(Modifier.fillMaxSize()) {
                    drawArc(trackColor.copy(alpha = if (value == null) pulse else 1f), -90f, 360f, false, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 10.dp.toPx()))
                    if (value != null) {
                        drawArc(ringBrush, -90f, value * 3.6f, false, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 10.dp.toPx()))
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(icon, null, tint = iconTint, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.height(2.dp))
                    Text(value?.let { if (unit == "°C") "${formatSensor(it)}°" else "${formatSensor(it)}%" } ?: "—", color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(label, color = TextMain, fontSize = 9.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}

// ============================================================
// LANGUAGE / AI HELPERS
// ============================================================

private fun languageName(language: AppLanguage): String = when (language) {
    AppLanguage.ENGLISH -> "English"
    AppLanguage.MARATHI -> "मराठी"
    AppLanguage.HINDI -> "हिन्दी"
    AppLanguage.GUJARATI -> "ગુજરાતી"
    AppLanguage.TAMIL -> "தமிழ்"
}

private fun localizedAiQuestion(question: String, language: AppLanguage): String {
    return """
        Farmer language: ${languageName(language)}.
        Answer the farmer entirely in ${languageName(language)}.
        Keep the explanation simple and practical for a farmer.
        Farmer question: $question
    """.trimIndent()
}

// ============================================================
// FARM SCREEN
// ============================================================

@Composable
fun FarmScreen(vm: AppViewModel, appLanguage: AppLanguage) {
    val context = LocalContext.current
    val s by vm.state.collectAsState()
    val connected = s.robotConnected
    val soil = s.sensors?.soilMoisture
    val temp = s.sensors?.airTemperature
    val humidity = s.sensors?.humidity
    var selectedZone by rememberSaveable { mutableStateOf(0) }
    var capturedImage by remember { mutableStateOf<Bitmap?>(null) }
    var cameraMessage by remember { mutableStateOf("") }
    val speak = rememberAppSpeaker(appLanguage)
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        capturedImage = bitmap
        cameraMessage = if (bitmap != null) "Crop image captured. Image analysis can be connected to the AI model next." else "Camera capture cancelled."
    }
    val cameraPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) cameraLauncher.launch(null) else cameraMessage = "Camera permission is required for Crop Scan."
    }
    fun openCamera() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) cameraLauncher.launch(null)
        else cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
    }

    val zones = listOf("ZONE 01", "ZONE 02", "ZONE 03", "ZONE 04")
    Column(Modifier.fillMaxSize().premiumBackground().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Text(appText(AppTextKey.FARM_TITLE, appLanguage), color = TextMain, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
        Text(appText(AppTextKey.FARM_SUBTITLE, appLanguage), color = TextSoft, fontSize = 13.sp)

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SoftIcon(Icons.Outlined.Agriculture)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("FARM OVERVIEW", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                    Text(if (connected) "MIRA is supplying live farm readings." else "Your farm is ready for crop and sensor records.", color = TextSoft, fontSize = 12.sp)
                }
                StatusBadge(if (connected) "LIVE" else "WAITING", connected)
            }
        }

        SectionHeader("FARM ZONES", Icons.Outlined.Agriculture, "4 ZONES")
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(5.dp)) {
            Column(Modifier.padding(16.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    zones.take(2).forEachIndexed { local, zone -> ZoneTile(zone, local, selectedZone, Modifier.weight(1f)) { selectedZone = local } }
                }
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    zones.drop(2).forEachIndexed { local, zone -> val index = local + 2; ZoneTile(zone, index, selectedZone, Modifier.weight(1f)) { selectedZone = index } }
                }
                Spacer(Modifier.height(14.dp))
                Text("SELECTED ${zones[selectedZone]}", color = TextMain, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                Text("Crop: DATA UNAVAILABLE  •  Growth: DATA UNAVAILABLE", color = TextSoft, fontSize = 11.sp)
            }
        }

        SectionHeader("FARM HEALTH", Icons.Outlined.Sensors, if (connected) "LIVE" else "WAITING")
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GaugeCard("SOIL MOISTURE", soil?.toFloat(), "%", Icons.Outlined.WaterDrop, Modifier.weight(1f))
            GaugeCard("TEMPERATURE", temp?.toFloat(), "°C", Icons.Outlined.Thermostat, Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GaugeCard("HUMIDITY", humidity?.toFloat(), "%", Icons.Outlined.Opacity, Modifier.weight(1f))
            EmptyDataCard(Modifier.weight(1f), Icons.Outlined.CloudOff, "CROP RECORDS", "Waiting for farm records")
        }

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SoftIcon(Icons.Outlined.CameraAlt)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("CROP SCAN", color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Capture a plant image for crop analysis.", color = TextSoft, fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(14.dp))
            Button(onClick = { openCamera() }, Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Emerald)) {
                Icon(Icons.Outlined.CameraAlt, null)
                Spacer(Modifier.width(8.dp))
                Text("OPEN CAMERA", fontWeight = FontWeight.Bold)
            }
            capturedImage?.let {
                Spacer(Modifier.height(12.dp))
                Image(it.asImageBitmap(), "Captured crop", Modifier.fillMaxWidth().height(210.dp).clip(RoundedCornerShape(18.dp)), contentScale = ContentScale.Crop)
                Text("IMAGE CAPTURED", color = TextMain, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            }
            if (cameraMessage.isNotBlank()) Text(cameraMessage, color = TextSoft, fontSize = 11.sp, lineHeight = 16.sp, modifier = Modifier.padding(top = 6.dp))
        }

        EmptyDataCard(Modifier.fillMaxWidth(), Icons.Outlined.CloudQueue, "RECENT FARM ACTIVITY", "Activity will appear when farm records and MIRA events are available.")

        OutlinedButton(onClick = { speak(if (connected) "${appText(AppTextKey.FARM_TITLE, appLanguage)}. MIRA is connected. Soil moisture is ${soil ?: "data unavailable"}. Temperature is ${temp ?: "data unavailable"}. Humidity is ${humidity ?: "data unavailable"}." else "${appText(AppTextKey.FARM_TITLE, appLanguage)}. ${appText(AppTextKey.DATA_UNAVAILABLE, appLanguage)}") }, Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(16.dp)) {
            Icon(Icons.Outlined.VolumeUp, null); Spacer(Modifier.width(8.dp)); Text("READ FARM INFO")
        }
    }
}

@Composable
private fun ZoneTile(zone: String, index: Int, selected: Int, modifier: Modifier, onClick: () -> Unit) {
    val active = selected == index
    Card(modifier.clickable(onClick = onClick), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = if (active) Color(0x3310B981) else Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(if (active) 3.dp else 1.dp)) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            SoftIcon(Icons.Outlined.Agriculture, if (active) Color(0xFF0B1E13) else Color(0xFFE8F5E9), if (active) Color.White else Color(0xFF0B1E13))
            Spacer(Modifier.height(8.dp))
            Text(zone, color = TextMain, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(if (active) "SELECTED" else "READY", color = if (active) TextMain else TextMuted, fontSize = 9.sp)
        }
    }
}

@Composable
private fun PremiumCard(content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(8.dp)) { Column(Modifier.padding(18.dp), content = content) }
}

@Composable
private fun EmptyDataCard(modifier: Modifier, icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, message: String, actionText: String? = null, onAction: (() -> Unit)? = null) {
    Card(modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(8.dp)) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            SoftIcon(icon)
            Spacer(Modifier.height(9.dp))
            Text(title, color = TextMain, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(message, color = TextSoft, fontSize = 11.sp, textAlign = TextAlign.Center, lineHeight = 16.sp)
            if (actionText != null && onAction != null) TextButton(onClick = onAction) { Text(actionText, color = TextMain, fontWeight = FontWeight.Bold) }
        }
    }
}

// ============================================================
// ROBOT SCREEN
// ============================================================

@Composable
fun RobotScreen(vm: AppViewModel, appLanguage: AppLanguage) {
    val s by vm.state.collectAsState()
    val scope = rememberCoroutineScope()
    val robotService = remember { MiraRobotService() }
    val speak = rememberAppSpeaker(appLanguage)

    var connected by rememberSaveable { mutableStateOf(false) }
    var busy by rememberSaveable { mutableStateOf(false) }

    val battery = s.robotStatus?.batteryPercent ?: s.sensors?.batteryPercentage
    val robotId = s.robotStatus?.robotId

    fun connectMira() {
        scope.launch {
            busy = true
            connected = robotService.connect()
            busy = false
        }
    }

    fun send(command: String) {
        if (!connected || busy) return
        scope.launch {
            busy = true
            val ok = robotService.sendCommand(command)
            if (!ok) connected = false
            busy = false
        }
    }

    fun emergencyStop() {
        scope.launch {
            robotService.sendCommand("stop")
            connected = true
            busy = false
        }
    }

    fun startAutoDemo() {
        if (!connected || busy) return
        scope.launch {
            busy = true
            val ok = robotService.sendCommand("auto")
            if (!ok) connected = false
            busy = false
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .premiumBackground()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Text(appText(AppTextKey.ROBOT_TITLE, appLanguage), color = TextMain, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
        Text(appText(AppTextKey.ROBOT_SUBTITLE, appLanguage), color = TextSoft, fontSize = 13.sp)

        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Emerald), elevation = CardDefaults.cardElevation(8.dp)) {
            Column(Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SoftIcon(Icons.Outlined.SmartToy, TextMain.copy(alpha = .14f), TextMain)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("MIRA", color = TextMain, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                        StatusBadge(if (connected) "CONNECTED" else "OFFLINE", connected)
                    }
                    battery?.let { Text("$it%", color = TextMain, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold) }
                }
                Spacer(Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MiniMetric("ROBOT ID", robotId ?: "MIRA", Modifier.weight(1f))
                    MiniMetric("BATTERY", battery?.let { "$it%" } ?: "—", Modifier.weight(1f))
                    MiniMetric("LINK", if (connected) "LIVE" else "OFF", Modifier.weight(1f))
                }
            }
        }

        Button(
            onClick = { if (connected) { connected = false; emergencyStop() } else connectMira() },
            enabled = !busy,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(17.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (connected) Color(0xFF334155) else Color(0xFF3F8F5B),
                contentColor = Color.White
            )
        ) {
            Text(if (busy) "CONNECTING..." else if (connected) "DISCONNECT MIRA" else "CONNECT MIRA", fontWeight = FontWeight.ExtraBold)
        }

        SectionHeader("MANUAL CONTROL", Icons.Outlined.SmartToy, if (connected) "READY" else "OFFLINE")
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(6.dp)) {
            Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                DPadButton(Icons.Outlined.ArrowUpward, "FORWARD") { send("forward") }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    DPadButton(Icons.Outlined.ArrowBack, "LEFT") { send("left") }
                    DPadButton(Icons.Outlined.StopCircle, "STOP") { send("stop") }
                    DPadButton(Icons.Outlined.ArrowForward, "RIGHT") { send("right") }
                }
                DPadButton(Icons.Outlined.ArrowDownward, "REVERSE") { send("reverse") }
                Spacer(Modifier.height(8.dp))
                Text(
                    if (connected) "Commands go directly to ESP32 at 192.168.4.1." else "Connect MIRA before sending movement commands.",
                    color = TextSoft,
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Card(
            Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Glass),
            border = BorderStroke(1.dp, Border),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SoftIcon(Icons.Outlined.SmartToy, Color(0x2434D399), Mint)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("AUTO DEMO", color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
                        Text(
                            "Timed demo: forward, reverse, turns, then stop.",
                            color = TextSoft,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Button(
                    onClick = { startAutoDemo() },
                    enabled = connected && !busy,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Emerald,
                        contentColor = Color.White,
                        disabledContainerColor = Color(0xFF334155),
                        disabledContentColor = Color(0xFF94A3B8)
                    )
                ) {
                    Text("▶")
                    Spacer(Modifier.width(8.dp))
                    Text(if (busy) "RUNNING..." else "START AUTO DEMO", fontWeight = FontWeight.ExtraBold)
                }
            }
        }

        Button(onClick = { emergencyStop() }, Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(17.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626), contentColor = Color.White)) {
            Icon(Icons.Outlined.Emergency, null)
            Spacer(Modifier.width(8.dp))
            Text("EMERGENCY STOP", fontWeight = FontWeight.ExtraBold)
        }

        SectionHeader("LIVE TELEMETRY", Icons.Outlined.Sensors, if (connected) "LIVE" else "WAITING")
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GaugeCard("SOIL", s.sensors?.soilMoisture?.toFloat(), "%", Icons.Outlined.WaterDrop, Modifier.weight(1f))
            GaugeCard("TEMP", s.sensors?.airTemperature?.toFloat(), "°C", Icons.Outlined.Thermostat, Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            GaugeCard("HUMIDITY", s.sensors?.humidity?.toFloat(), "%", Icons.Outlined.Opacity, Modifier.weight(1f))
            if (!connected) EmptyDataCard(Modifier.weight(1f), Icons.Outlined.CloudOff, "MIRA LINK", "Connect MIRA to receive telemetry.", "SYNC MIRA") else GaugeCard("BATTERY", battery?.toFloat(), "%", Icons.Outlined.BatteryStd, Modifier.weight(1f))
        }

        OutlinedButton(
            onClick = { speak("MIRA. ${if (connected) "Connected" else "Offline"}. Battery is ${battery ?: "data unavailable"}. Soil moisture is ${s.sensors?.soilMoisture ?: "data unavailable"}. Temperature is ${s.sensors?.airTemperature ?: "data unavailable"}. Humidity is ${s.sensors?.humidity ?: "data unavailable"}.") },
            Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Outlined.VolumeUp, null)
            Spacer(Modifier.width(8.dp))
            Text("READ MIRA INFO")
        }
    }
}

@Composable
private fun DPadButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(78.dp)
            .clip(RoundedCornerShape(50))
            .background(if (isLightTheme) Color(0xFFE4F0E7) else Color(0xCC08160E))
            .border(1.dp, if (isLightTheme) Color(0x33123B2A) else Color(0x2AFFFFFF), RoundedCornerShape(50))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, null, tint = Mint, modifier = Modifier.size(22.dp))
            Text(label, color = TextSoft, fontSize = 7.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

// ============================================================
// AI SCREEN
// ============================================================

@Composable
fun AiScreen(vm: AppViewModel, appLanguage: AppLanguage) {
    val context = LocalContext.current
    val s by vm.state.collectAsState()
    var question by rememberSaveable { mutableStateOf("") }
    var voiceListening by rememberSaveable { mutableStateOf(false) }
    var voiceMessage by rememberSaveable { mutableStateOf("") }
    val speak = rememberAppSpeaker(appLanguage)

    val speechLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        voiceListening = false
        val spoken = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull().orEmpty()
        if (spoken.isNotBlank()) { question = spoken; voiceMessage = "Voice question received."; vm.askAI(localizedAiQuestion(spoken, appLanguage)) }
        else voiceMessage = "No speech was detected. Please try again."
    }
    fun launchSpeechRecognition() {
        voiceListening = true
        voiceMessage = "Listening…"
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, appLocale(appLanguage).toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, appLocale(appLanguage).toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak your farm question")
        }
        if (SpeechRecognizer.isRecognitionAvailable(context)) speechLauncher.launch(intent) else { voiceListening = false; voiceMessage = "Voice recognition is not available on this device." }
    }
    val microphonePermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted -> if (granted) launchSpeechRecognition() else voiceMessage = "Microphone permission is required for Voice Assistant." }
    fun startVoiceAssistant() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) launchSpeechRecognition()
        else microphonePermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }
    LaunchedEffect(s.aiAnswer) { if (s.aiAnswer.isNotBlank() && !s.busy) speak(s.aiAnswer) }

    val chips = listOf("How is Zone 1 doing?", "Check soil moisture", "Show weekly spend")
    Column(Modifier.fillMaxSize().premiumBackground().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SoftIcon(Icons.Outlined.Psychology)
            Spacer(Modifier.width(12.dp))
            Column {
                Text(appText(AppTextKey.AI_TITLE, appLanguage), color = TextMain, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
                Text("${appText(AppTextKey.AI_SUBTITLE, appLanguage)} • ${languageName(appLanguage)}", color = TextSoft, fontSize = 12.sp)
            }
        }

        PremiumCard {
            Text("YOUR FARM ASSISTANT", color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(5.dp))
            Text("Ask questions about real farm, crop, sensor and MIRA data. The response is read aloud in the selected language.", color = TextSoft, fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${languageName(appLanguage)}", color = TextMain, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(50.dp)).background(Color(0x2410B981)).padding(horizontal = 10.dp, vertical = 6.dp))
                Text("VOICE READY", color = TextMain, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(50.dp)).background(Color(0x2410B981)).padding(horizontal = 10.dp, vertical = 6.dp))
            }
        }

        Text("QUICK QUESTIONS", color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            chips.forEach { chip -> SuggestionChip(onClick = { question = chip }, label = { Text(chip, fontSize = 11.sp) }) }
        }

        OutlinedTextField(value = question, onValueChange = { question = it }, Modifier.fillMaxWidth(), label = { Text("Ask your farm assistant") }, placeholder = { Text("Type or use your voice…") }, minLines = 3, maxLines = 6, shape = RoundedCornerShape(20.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0B1E13), unfocusedBorderColor = Color(0xFFB8C9BE), focusedLabelColor = Color(0xFF0B1E13)))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { if (question.isNotBlank()) vm.askAI(localizedAiQuestion(question.trim(), appLanguage)) }, enabled = question.isNotBlank() && !s.busy, modifier = Modifier.weight(1f).height(54.dp), shape = RoundedCornerShape(17.dp), colors = ButtonDefaults.buttonColors(containerColor = Emerald)) { Text(if (s.busy) "THINKING…" else "ASK AI", fontWeight = FontWeight.Bold) }
            FilledTonalButton(onClick = { startVoiceAssistant() }, Modifier.size(58.dp), shape = RoundedCornerShape(17.dp), colors = ButtonDefaults.filledTonalButtonColors(containerColor = if (voiceListening) Color(0x33F59E0B) else Color(0xFFE8F5E9), contentColor = Color(0xFF0B1E13))) { Icon(Icons.Outlined.Mic, "Voice Assistant") }
        }
        if (voiceMessage.isNotBlank()) Text(voiceMessage, color = TextMain, fontSize = 11.sp, fontWeight = FontWeight.Bold)

        if (s.aiAnswer.isNotBlank()) {
            PremiumCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SoftIcon(Icons.Outlined.Psychology)
                    Spacer(Modifier.width(10.dp))
                    Text("AI RESPONSE", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
                    IconButton(onClick = { speak(s.aiAnswer) }) { Icon(Icons.Outlined.VolumeUp, "Read aloud", tint = TextMain) }
                }
                Spacer(Modifier.height(8.dp))
                Text(s.aiAnswer, color = TextMain, fontSize = 14.sp, lineHeight = 22.sp)
            }
        }

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) { SoftIcon(Icons.Outlined.CameraAlt); Spacer(Modifier.width(10.dp)); Column { Text("CROP INTELLIGENCE", color = TextMain, fontWeight = FontWeight.ExtraBold); Text("Open Crop Scan from Farm to capture a plant image.", color = TextSoft, fontSize = 11.sp) } }
        }
    }
}

// ============================================================
// FINANCE SCREEN
// ============================================================

@Composable
fun FinanceScreen(appLanguage: AppLanguage) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("farm_finance", Context.MODE_PRIVATE)
    var refreshKey by remember { mutableIntStateOf(0) }
    var showAdd by remember { mutableStateOf(false) }
    var type by remember { mutableStateOf("Expense") }
    var category by remember { mutableStateOf("Fertilizer") }
    var item by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    val records = remember(refreshKey) { prefs.getStringSet("records", emptySet())?.mapNotNull { raw -> val parts = raw.split("|", limit = 4); if (parts.size == 4) FinanceRecord(parts[0], parts[1], parts[2], parts[3].toDoubleOrNull() ?: return@mapNotNull null) else null }?.sortedByDescending { it.amount } ?: emptyList() }
    val income = records.filter { it.type == "Income" }.sumOf { it.amount }
    val expense = records.filter { it.type == "Expense" }.sumOf { it.amount }
    val net = income - expense
    val speak = rememberAppSpeaker(appLanguage)
    val fertilizer = records.filter { it.category.equals("Fertilizer", true) }.sumOf { it.amount }
    val seeds = records.filter { it.category.equals("Seeds", true) }.sumOf { it.amount }
    val labour = records.filter { it.category.equals("Labour", true) }.sumOf { it.amount }
    val other = (expense - fertilizer - seeds - labour).coerceAtLeast(0.0)
    val maxCategory = maxOf(fertilizer, seeds, labour, other, 1.0)

    Column(Modifier.fillMaxSize().premiumBackground().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Text(appText(AppTextKey.FINANCE_TITLE, appLanguage), color = TextMain, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
        Text(appText(AppTextKey.FINANCE_SUBTITLE, appLanguage), color = TextSoft, fontSize = 13.sp)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FinanceSummary("INCOME", "₹${"%.0f".format(income)}", Icons.Outlined.TrendingUp, Modifier.weight(1f))
            FinanceSummary("SPENT", "₹${"%.0f".format(expense)}", Icons.Outlined.TrendingDown, Modifier.weight(1f))
            FinanceSummary("NET", "₹${"%.0f".format(net)}", Icons.Outlined.AccountBalanceWallet, Modifier.weight(1f))
        }

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) { Text("SPENDING SNAPSHOT", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold); Text("Expense categories from your saved transactions", color = TextSoft, fontSize = 11.sp) }
                SoftIcon(Icons.Outlined.PieChart)
            }
            Spacer(Modifier.height(14.dp))
            FinanceBar("Fertilizer", fertilizer, maxCategory)
            FinanceBar("Seeds", seeds, maxCategory)
            FinanceBar("Labour", labour, maxCategory)
            FinanceBar("Other", other, maxCategory)
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { showAdd = true }, Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(17.dp), colors = ButtonDefaults.buttonColors(containerColor = Emerald)) { Icon(Icons.Outlined.Add, null); Spacer(Modifier.width(5.dp)); Text("ADD TRANSACTION", fontWeight = FontWeight.Bold) }
            OutlinedButton(onClick = { speak("${appText(AppTextKey.FINANCE_TITLE, appLanguage)}. Income ${"%.0f".format(income)} rupees. Expenses ${"%.0f".format(expense)} rupees. Net ${"%.0f".format(net)} rupees.") }, Modifier.size(54.dp), shape = RoundedCornerShape(17.dp)) { Icon(Icons.Outlined.VolumeUp, "Read finance") }
        }

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) { SoftIcon(Icons.Outlined.AccountBalanceWallet); Spacer(Modifier.width(10.dp)); Text("TRANSACTION HISTORY", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f)) }
            Spacer(Modifier.height(10.dp))
            if (records.isEmpty()) EmptyDataCard(Modifier.fillMaxWidth(), Icons.Outlined.CloudOff, "NO TRANSACTIONS YET", "Add actual fertilizer, seed, labour or crop-sale records here.")
            else records.take(20).forEach { record ->
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    SoftIcon(if (record.type == "Income") Icons.Outlined.TrendingUp else Icons.Outlined.TrendingDown, if (record.type == "Income") Color(0xFFE8F5E9) else Color(0x33F59E0B), if (record.type == "Income") Color(0xFF0B1E13) else WarnText)
                    Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { Text(record.item.ifBlank { record.category }, color = TextMain, fontWeight = FontWeight.Bold, fontSize = 12.sp); Text(record.category, color = TextSoft, fontSize = 10.sp) }; Text(if (record.type == "Income") "+₹${record.amount}" else "−₹${record.amount}", color = if (record.type == "Income") IncomeText else WarnText, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                }
                HorizontalDivider(color = Border)
            }
        }

        PremiumCard {
            Row(verticalAlignment = Alignment.CenterVertically) { SoftIcon(Icons.Outlined.CloudQueue); Spacer(Modifier.width(10.dp)); Column { Text("ONLINE MARKET REFERENCE", color = TextMain, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold); Text("Mandi/reference prices can be connected through a reliable API. No prices are invented.", color = TextSoft, fontSize = 11.sp, lineHeight = 17.sp) } }
            Spacer(Modifier.height(10.dp)); Text("MARKET DATA  •  DATA UNAVAILABLE", color = WarnText, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clip(RoundedCornerShape(50.dp)).background(Color(0x33F59E0B)).padding(horizontal = 9.dp, vertical = 6.dp))
        }
    }

    if (showAdd) {
        AlertDialog(onDismissRequest = { showAdd = false }, title = { Text("ADD TRANSACTION", color = TextMain, fontWeight = FontWeight.Bold) }, text = { Column(verticalArrangement = Arrangement.spacedBy(10.dp)) { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { FilterChip(selected = type == "Expense", onClick = { type = "Expense" }, label = { Text("Expense") }); FilterChip(selected = type == "Income", onClick = { type = "Income" }, label = { Text("Income") }) }; OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") }, singleLine = true); OutlinedTextField(value = item, onValueChange = { item = it }, label = { Text("Item / crop sale") }, singleLine = true); OutlinedTextField(value = amount, onValueChange = { amount = it.filter { c -> c.isDigit() || c == '.' } }, label = { Text("Amount ₹") }, singleLine = true) } }, confirmButton = { TextButton(onClick = { val value = amount.toDoubleOrNull(); if (value != null && value > 0) { val set = prefs.getStringSet("records", emptySet())?.toMutableSet() ?: mutableSetOf(); set.add("$type|${category.replace("|", " ")}|${item.replace("|", " ")}|$value"); prefs.edit().putStringSet("records", set).apply(); refreshKey++; amount = ""; item = ""; showAdd = false } }) { Text("SAVE", color = TextMain, fontWeight = FontWeight.Bold) } }, dismissButton = { TextButton(onClick = { showAdd = false }) { Text("CANCEL") } })
    }
}

data class FinanceRecord(val type: String, val category: String, val item: String, val amount: Double)

@Composable
private fun FinanceSummary(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Card(modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Glass), border = BorderStroke(1.dp, Border), elevation = CardDefaults.cardElevation(5.dp)) { Column(Modifier.padding(12.dp)) { SoftIcon(icon); Spacer(Modifier.height(7.dp)); Text(label, color = TextMain, fontSize = 9.sp, fontWeight = FontWeight.Bold); Text(value, color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold) } }
}

@Composable
private fun FinanceBar(label: String, value: Double, max: Double) {
    val barColor = when (label) {
        "Fertilizer" -> Emerald
        "Seeds" -> Amber
        "Labour" -> Sky
        else -> Color(0xFF8B5CF6)
    }
    val percent = (value / max).toFloat().coerceIn(0f, 1f)
    Column(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = Charcoal, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("₹${"%.0f".format(value)}  ${(percent * 100).toInt()}%", color = barColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(progress = { percent }, Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50)), color = barColor, trackColor = barColor.copy(alpha = 0.12f))
    }
}
private fun formatSensor(value: Number): String {
    val number = value.toDouble()
    return if (number % 1.0 == 0.0) {
        number.toInt().toString()
    } else {
        String.format(Locale.US, "%.1f", number)
    }
}

private fun appLocale(language: AppLanguage): Locale = when (language) {
    AppLanguage.ENGLISH -> Locale.ENGLISH
    AppLanguage.MARATHI -> Locale("mr", "IN")
    AppLanguage.HINDI -> Locale("hi", "IN")
    AppLanguage.GUJARATI -> Locale("gu", "IN")
    AppLanguage.TAMIL -> Locale("ta", "IN")
}


// ============================================================
// MIRA MINI STAT
// ============================================================



@Composable
private fun rememberAppSpeaker(appLanguage: AppLanguage): (String) -> Unit {
    val context = LocalContext.current
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    val locale = remember(appLanguage) {
        when (appLanguage) {
            AppLanguage.ENGLISH -> Locale.ENGLISH
            AppLanguage.MARATHI -> Locale("mr", "IN")
            AppLanguage.HINDI -> Locale("hi", "IN")
            AppLanguage.GUJARATI -> Locale("gu", "IN")
            AppLanguage.TAMIL -> Locale("ta", "IN")
        }
    }

    DisposableEffect(locale) {
        lateinit var engine: TextToSpeech
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                engine.language = locale
            }
        }
        tts = engine
        engine.language = locale

        onDispose {
            engine.stop()
            engine.shutdown()
            if (tts === engine) tts = null
        }
    }

    return remember(tts, locale) {
        { text ->
            tts?.let { engine ->
                engine.language = locale
                engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "farm_copilot_readout")
            }
        }
    }
}

@Composable
fun ProfileScreen(
    appLanguage: AppLanguage,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onBack: () -> Unit,
    onSignOut: () -> Unit,
    onConnectMira: () -> Unit
) {
    val context = LocalContext.current

    val user = FirebaseAuth.getInstance().currentUser

    val profilePrefs = remember {
        context.getSharedPreferences(
            "user_profile",
            Context.MODE_PRIVATE
        )
    }

    var phoneNumber by remember {
        mutableStateOf(
            profilePrefs.getString("phone_number", "") ?: ""
        )
    }

    var phoneSaved by remember {
        mutableStateOf(
            profilePrefs.getString("phone_number", "")?.isNotBlank() == true
        )
    }

    val email = user?.email ?: "EMAIL UNAVAILABLE"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "‹",
                    fontSize = 34.sp,
                    color = TextMain
                )
            }

            Column {
                Text(
                    text = "PROFILE",
                    color = TextMain,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "Account, contact and MIRA access",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // ACCOUNT
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(Glass)
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0x2410B981)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👤", fontSize = 28.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column {
                        Text(
                            text = "FARMER ACCOUNT",
                            color = TextMain,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "AI Farm Copilot user",
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "EMAIL",
                    color = TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = email,
                    color = TextMain,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(17.dp))

                Text(
                    text = "PASSWORD",
                    color = TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "••••••••",
                    color = TextMain,
                    fontSize = 16.sp,
                    letterSpacing = 2.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // PHONE NUMBER — FARMER CONTACT PURPOSE
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(Glass)
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color(0xFFEAF3EC)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📱", fontSize = 21.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = "PHONE NUMBER",
                            color = TextMain,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Used for important farm alerts and account communication.",
                            color = TextMuted,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = {
                        phoneNumber = it
                        phoneSaved = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("Farmer contact number")
                    },
                    placeholder = {
                        Text("+91 XXXXX XXXXX")
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF3F8F5B),
                        unfocusedBorderColor = Color(0xFFB8C9BE),
                        focusedLabelColor = Color(0xFF123B2A)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        profilePrefs
                            .edit()
                            .putString(
                                "phone_number",
                                phoneNumber.trim()
                            )
                            .apply()

                        phoneSaved = phoneNumber.trim().isNotBlank()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(15.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE4F0E7),
                        contentColor = Color(0xFF123B2A)
                    )
                ) {
                    Text(
                        text = if (phoneSaved) {
                            "✓ PHONE NUMBER SAVED"
                        } else {
                            "SAVE PHONE NUMBER"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // DARK / LIGHT MODE
        ThemeToggleCard(
            darkTheme = darkTheme,
            onChange = onDarkThemeChange
        )

        Spacer(modifier = Modifier.height(14.dp))

        // MIRA IS SEPARATE FROM PHONE NUMBER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(26.dp))
                .background(
                    Brush.linearGradient(
                        if (isLightTheme) {
                            listOf(Color(0xFFCFE8D8), Color(0xFFA7D7B8))
                        } else {
                            listOf(Color(0xFF123B2A), Color(0xFF3F8F5B))
                        }
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Color.White.copy(alpha = 0.14f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🤖", fontSize = 25.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = "MIRA CONNECTION",
                            color = TextMain,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Connect MIRA separately to receive live robot and sensor data.",
                            color = TextMain.copy(alpha = 0.72f),
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .clip(
                                androidx.compose.foundation.shape.CircleShape
                            )
                            .background(Color(0xFFFFC857))
                    )

                    Spacer(modifier = Modifier.width(7.dp))

                    Text(
                        text = "NOT CONNECTED",
                        color = TextMain,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = onConnectMira,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Glass,
                        contentColor = Color(0xFF123B2A)
                    )
                ) {
                    Text(
                        text = "CONNECT MIRA",
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onSignOut,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF8B1E1E)
            )
        ) {
            Text(
                text = appText(
                    AppTextKey.SIGN_OUT,
                    appLanguage
                ),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}


// ============================================================
// MIRA CONNECTION SCREEN
// ============================================================

@Composable
private fun MiraConnectionScreen(
    onBack: () -> Unit
) {
    var connected by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "‹",
                    fontSize = 34.sp,
                    color = TextMain
                )
            }

            Column {
                Text(
                    text = "CONNECT MIRA",
                    color = TextMain,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "Dedicated MIRA robot connection",
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.linearGradient(
                        if (isLightTheme) {
                            listOf(Color(0xFFCFE8D8), Color(0xFFA7D7B8))
                        } else {
                            listOf(Color(0xFF123B2A), Color(0xFF3F8F5B))
                        }
                    )
                )
                .padding(22.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🤖",
                    fontSize = 52.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (connected) {
                        "MIRA CONNECTED"
                    } else {
                        "MIRA NOT CONNECTED"
                    },
                    color = TextMain,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = if (connected) {
                        "Connection state is ready. Real robot data will appear when the MIRA service supplies it."
                    } else {
                        "Use this dedicated connection flow to connect MIRA to AI Farm Copilot."
                    },
                    color = TextMain.copy(alpha = 0.75f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        // Placeholder UI state only.
                        // The real ESP32/MIRA connection call should be wired here.
                        connected = !connected
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(17.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Glass,
                        contentColor = Color(0xFF123B2A)
                    )
                ) {
                    Text(
                        text = if (connected) {
                            "DISCONNECT MIRA"
                        } else {
                            "START MIRA CONNECTION"
                        },
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Glass)
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "HOW MIRA CONNECTION WORKS",
                    color = TextMain,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "1  •  Power on MIRA",
                    color = TextSoft,
                    fontSize = 13.sp
                )

                Text(
                    text = "2  •  Make the robot communication service available",
                    color = TextSoft,
                    fontSize = 13.sp
                )

                Text(
                    text = "3  •  Start the connection from this page",
                    color = TextSoft,
                    fontSize = 13.sp
                )

                Text(
                    text = "4  •  Once connected, Home can display live robot and sensor data",
                    color = TextSoft,
                    fontSize = 13.sp
                )
            }
        }
    }
}


// ============================================================
// MENU SCREEN
// ============================================================

// ============================================================
// MENU SCREEN
// ============================================================

@Composable
fun MenuScreen(
    appLanguage: AppLanguage,
    onLanguage: () -> Unit,
    onNotifications: () -> Unit,
    onAppSettings: () -> Unit,
    onHelp: () -> Unit,
    onAbout: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "MENU",
            color = TextMain,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = "More tools and app options",
            color = TextMuted,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        MenuOptionCard(
            icon = "🌐",
            title = "LANGUAGE",
            subtitle = "Change your app language",
            onClick = onLanguage
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuOptionCard(
            icon = "🔔",
            title = "NOTIFICATIONS",
            subtitle = "Manage farm and robot alerts",
            onClick = onNotifications
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuOptionCard(
            icon = "⚙️",
            title = "APP SETTINGS",
            subtitle = "General app preferences",
            onClick = onAppSettings
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuOptionCard(
            icon = "❓",
            title = "HELP & SUPPORT",
            subtitle = "Guides and support",
            onClick = onHelp
        )

        Spacer(modifier = Modifier.height(12.dp))

        MenuOptionCard(
            icon = "✦",
            title = "ABOUT",
            subtitle = "About AI Farm Copilot",
            onClick = onAbout
        )
    }
}

@Composable
private fun MenuOptionCard(
    icon: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Glass)
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(15.dp))
                .background(Color(0x2410B981)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 23.sp)
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextMain,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                color = TextMuted,
                fontSize = 11.sp
            )
        }

        Text(
            text = "›",
            color = Color(0xFF3F8F5B),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun NotificationsScreen(
    onBack: () -> Unit
) {
    var robotAlerts by remember { mutableStateOf(true) }
    var cropAlerts by remember { mutableStateOf(true) }
    var aiAlerts by remember { mutableStateOf(true) }
    var farmAlerts by remember { mutableStateOf(false) }

    SettingsPageShell(
        title = "NOTIFICATIONS",
        icon = "🔔",
        subtitle = "Choose which farm events can notify you.",
        onBack = onBack
    ) {
        PreferenceSwitch(
            title = "Robot connection alerts",
            subtitle = "Alert when MIRA connects or disconnects.",
            checked = robotAlerts,
            onCheckedChange = { robotAlerts = it }
        )

        PreferenceSwitch(
            title = "Crop scan results",
            subtitle = "Notify when a crop scan result is ready.",
            checked = cropAlerts,
            onCheckedChange = { cropAlerts = it }
        )

        PreferenceSwitch(
            title = "AI recommendations",
            subtitle = "Notify when an AI farm assessment is available.",
            checked = aiAlerts,
            onCheckedChange = { aiAlerts = it }
        )

        PreferenceSwitch(
            title = "Farm activity",
            subtitle = "Receive important farm activity updates.",
            checked = farmAlerts,
            onCheckedChange = { farmAlerts = it }
        )
    }
}

@Composable
private fun AppSettingsScreen(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    var voiceAssistant by remember { mutableStateOf(true) }
    var compactData by remember { mutableStateOf(false) }
    var confirmRobotActions by remember { mutableStateOf(true) }

    SettingsPageShell(
        title = "APP SETTINGS",
        icon = "⚙️",
        subtitle = "Control how AI Farm Copilot behaves.",
        onBack = onBack
    ) {
        PreferenceSwitch(
            title = "Dark mode",
            subtitle = "Turn off for the bright light theme.",
            checked = darkTheme,
            onCheckedChange = onDarkThemeChange
        )

        PreferenceSwitch(
            title = "Voice assistant",
            subtitle = "Allow voice-based farm questions when the feature is available.",
            checked = voiceAssistant,
            onCheckedChange = { voiceAssistant = it }
        )

        PreferenceSwitch(
            title = "Compact data display",
            subtitle = "Use a tighter layout for sensor information.",
            checked = compactData,
            onCheckedChange = { compactData = it }
        )

        PreferenceSwitch(
            title = "Confirm robot actions",
            subtitle = "Require confirmation before physical robot commands.",
            checked = confirmRobotActions,
            onCheckedChange = { confirmRobotActions = it }
        )
    }
}

@Composable
private fun HelpSupportScreen(
    onBack: () -> Unit
) {
    SettingsPageShell(
        title = "HELP & SUPPORT",
        icon = "❓",
        subtitle = "Information for using AI Farm Copilot.",
        onBack = onBack
    ) {
        InfoSection(
            title = "How to connect MIRA",
            body = "Open Profile, enter the phone or connection details you use for MIRA, then connect the robot when its ESP32 service is available."
        )

        InfoSection(
            title = "How to use Robot Control",
            body = "Open ROBOT from the bottom navigation or MIRA CONTROL from Home. Physical commands should only be sent when MIRA is connected."
        )

        InfoSection(
            title = "How to use Crop Scan",
            body = "Open FARM from the bottom navigation or CROP SCAN from Home. Scan results should be based on actual camera or crop data."
        )

        InfoSection(
            title = "How to ask AI",
            body = "Open ASK AI, type a question about the farm, and tap ASK GEMINI. The assistant uses the farm context currently available to the app."
        )

        InfoSection(
            title = "Troubleshooting",
            body = "If the robot shows DATA UNAVAILABLE, check that MIRA is powered, connected to the expected network, and its service is reachable."
        )
    }
}

@Composable
private fun AboutScreen(
    onBack: () -> Unit
) {
    SettingsPageShell(
        title = "ABOUT",
        icon = "✦",
        subtitle = "AI Farm Copilot",
        onBack = onBack
    ) {
        InfoSection(
            title = "Purpose",
            body = "AI Farm Copilot is designed as an agriculture decision-support app combining farm information, sensor readings, robot data and AI assistance."
        )

        InfoSection(
            title = "MIRA integration",
            body = "MIRA is the agriculture robot interface for receiving robot status, sensor readings and supported control actions."
        )

        InfoSection(
            title = "AI assistance",
            body = "Gemini is used for farm questions and assessments. AI responses should be treated as assistance based on the data supplied to the model."
        )

        InfoSection(
            title = "Real data principle",
            body = "The app does not invent sensor or robot readings. When real data is missing, it displays DATA UNAVAILABLE."
        )

        InfoSection(
            title = "Version",
            body = "AI Farm Copilot • Student Capstone Project"
        )
    }
}

@Composable
private fun SettingsPageShell(
    title: String,
    icon: String,
    subtitle: String,
    onBack: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "‹",
                    fontSize = 34.sp,
                    color = TextMain
                )
            }

            Column {
                Text(
                    text = title,
                    color = TextMain,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = subtitle,
                    color = TextMuted,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Glass)
                .padding(18.dp)
        ) {
            Column(content = content)
        }
    }
}

@Composable
private fun PreferenceSwitch(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextMain,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = subtitle,
                color = TextMuted,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun InfoSection(
    title: String,
    body: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 9.dp)
    ) {
        Text(
            text = title,
            color = TextMain,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = body,
            color = TextMuted,
            fontSize = 12.sp,
            lineHeight = 18.sp
        )
    }
}

@Composable
private fun MenuDetailScreen(
    title: String,
    icon: String,
    subtitle: String,
    items: List<String>,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "‹",
                    fontSize = 34.sp,
                    color = TextMain
                )
            }

            Text(
                text = title,
                color = TextMain,
                fontSize = 25.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Glass)
                .padding(20.dp)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0x2410B981)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(icon, fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = subtitle,
                    color = TextMuted,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                items.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "•",
                            color = Color(0xFF3F8F5B),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = item,
                            color = TextMain,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}


// ============================================================
// FARM SCREEN
// ============================================================