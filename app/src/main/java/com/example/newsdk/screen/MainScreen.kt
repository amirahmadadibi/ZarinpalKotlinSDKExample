//package com.example.newsdk.screen
//
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.newsdk.utils.Screen
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.refund.PaymentRefundRequest
//import com.example.zarinpal.data.remote.dto.transaction.TransactionRequest
//import com.example.zarinpal.data.remote.enum.FilterEnum
//import com.example.zarinpal.data.remote.enum.MethodEnum
//import com.example.zarinpal.data.remote.enum.ReasonEnum
//
//@Composable
//fun MainScreen(navController: NavController, zarinPal: ZarinPal) {
////-----------------------create payment---------------------------------------
//    Column(
//        modifier = Modifier
//            .padding(all = 16.dp)
//            .verticalScroll(rememberScrollState())
//    ) {
//        Button(onClick = {
//            navController.navigate(Screen.CreatePayment.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "create payment")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
//
/////----------------------------Payment Verify---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentVerify.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "verify payment")
//        }
//
//        Spacer(Modifier.padding(top = 8.dp))
/////----------------------------Payment Inquiry---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentInquiry.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "Inquiry payment")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
/////----------------------------Payment unVerified---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentUnVerified.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "unVerified payment")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
/////----------------------------Payment Reverse---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentReverse.route)
//
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "Reverse payment")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
/////----------------------------Payment Transaction---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentTransaction.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "get Transactions")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
/////----------------------------Payment Refund---------------------------
//        Button(onClick = {
//            navController.navigate(Screen.PaymentRefund.route)
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "Refund")
//        }
//        Spacer(Modifier.padding(top = 8.dp))
//    }
//
//}