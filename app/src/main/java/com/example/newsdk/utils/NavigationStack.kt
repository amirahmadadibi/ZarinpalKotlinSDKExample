//package com.example.newsdk.utils
//
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavType
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import androidx.navigation.navArgument
////import com.example.newsdk.screen.CreatePaymentScreen
////import com.example.newsdk.screen.InquiryPaymentScreen
////import com.example.newsdk.screen.MainScreen
////import com.example.newsdk.screen.PaymentRefundScreen
////import com.example.newsdk.screen.PaymentReverseScreen
////import com.example.newsdk.screen.PaymentUnVerifiedScreen
////import com.example.newsdk.screen.PaymentVerifyScreen
////import com.example.newsdk.screen.TransactionScreen
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.Config
//
//@Composable
//fun NavigationStack() {
//    val navController = rememberNavController()
//    val zarinPal = ZarinPal(
//        Config(
//            merchantId = "your_merchant_id",
//            token = "your_token",
//            sandBox = true
//        )
//    )
//
//    NavHost(navController = navController, startDestination = Screen.Main.route) {
//        composable(route = Screen.Main.route) {
//            MainScreen(navController = navController, zarinPal = zarinPal)
//        }
//        composable(
//            route = Screen.CreatePayment.route,
//            /* + "?text={text}"*/
////            arguments = listOf(
////                navArgument("text") {
////                    type = NavType.StringType
////                    nullable = true
////                }
////            )
//        ) {
//            CreatePaymentScreen(
//                navController = navController,
//                zarinPal = zarinPal/*text = it.arguments?.getString("text")*/
//            )
//        }
//        composable(
//            route = Screen.PaymentVerify.route + "?authority={authority},amount={amount},sandbox={sandbox}",
//            arguments = listOf(
//                navArgument("authority") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//                navArgument("amount") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//                navArgument("sandbox") {
//                    type = NavType.BoolType
//                    defaultValue = true
//                }
//            )
//
//        ) {
//            PaymentVerifyScreen(
//                zarinPal = zarinPal,
//                authority = it.arguments?.getString("authority"),
//                amount = it.arguments?.getString("amount"),
//                sandBox = it.arguments?.getBoolean("sandbox", true)
//            )
//        }
//        composable(
//            route = Screen.PaymentInquiry.route + "?authority={authority},sandbox={sandbox}",
//            arguments = listOf(
//                navArgument("authority") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//                navArgument("sandbox") {
//                    type = NavType.BoolType
//                    defaultValue = true
//                }
//            )
//
//        ) {
//            InquiryPaymentScreen(
//                zarinPal = zarinPal,
//                authority = it.arguments?.getString("authority"),
//                sandBox = it.arguments?.getBoolean("sandbox", true)
//            )
//        }
//        composable(
//            route = Screen.PaymentUnVerified.route + "?sandbox={sandbox}",
//            arguments = listOf(
//                navArgument("sandbox") {
//                    type = NavType.BoolType
//                    defaultValue = true
//                }
//            )
//
//        ) {
//            PaymentUnVerifiedScreen(
//                zarinPal = zarinPal,
//                sandBox = it.arguments?.getBoolean("sandbox", true)
//            )
//        }
//        composable(
//            route = Screen.PaymentReverse.route + "?authority={authority},sandbox={sandbox}",
//            arguments = listOf(
//                navArgument("authority") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//                navArgument("sandbox") {
//                    type = NavType.BoolType
//                    defaultValue = true
//                }
//            )
//
//        ) {
//            PaymentReverseScreen(
//                zarinPal = zarinPal,
//                authority = it.arguments?.getString("authority"),
//                sandBox = it.arguments?.getBoolean("sandbox", true)
//            )
//        }
//        composable(
//            route = Screen.PaymentTransaction.route,
//        ) {
//            TransactionScreen(navController,zarinPal = zarinPal)
//        }
//        composable(
//            route = Screen.PaymentRefund.route + "?amount={amount},session_id={session_id}",
//            arguments = listOf(
//                navArgument("amount") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//                navArgument("session_id") {
//                    type = NavType.StringType
//                    nullable = true
//                },
//            )
//
//        ) {
//            PaymentRefundScreen(
//                zarinPal = zarinPal,
//                amount = it.arguments?.getString("amount"),
//                sessionId = it.arguments?.getString("session_id"),
//            )
//        }
//
//    }
//}