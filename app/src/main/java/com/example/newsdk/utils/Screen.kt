package com.example.newsdk.utils

// Screen.kt
sealed class Screen(val route: String) {
    object Main: Screen("main_screen")
    object CreatePayment: Screen("create_payment")
    object PaymentVerify: Screen("payment_verify")
    object PaymentInquiry: Screen("payment_inquiry")
    object PaymentUnVerified: Screen("payment_un_verified")
    object PaymentReverse: Screen("payment_reverse")
    object PaymentTransaction: Screen("payment_transaction")
    object PaymentRefund: Screen("payment_refund")
}
