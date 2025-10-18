//package com.example.newsdk.screen
//
//import android.content.ClipData
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.Switch
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.ClipEntry
//import androidx.compose.ui.platform.LocalClipboardManager
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.newsdk.utils.Screen
//import com.example.newsdk.utils.openLink
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.create.CreatePaymentDataResponse
//import com.example.zarinpal.data.remote.dto.create.CreatePaymentRequest
//import com.example.zarinpal.data.remote.dto.create.WagesPaymentRequest
//
//@Composable
//fun CreatePaymentScreen(navController: NavController, zarinPal: ZarinPal) {
//    val context = LocalContext.current
//    val clipboardManager = LocalClipboardManager.current
//    var response by remember { mutableStateOf<CreatePaymentDataResponse?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//    var textFieldAmount by remember { mutableStateOf(TextFieldValue("10000")) }
//    var textFieldMerchantId by remember { mutableStateOf(TextFieldValue("")) }
//    var sandbox by remember { mutableStateOf(true) }
//
//    Column(Modifier.padding(all = 16.dp)) {
//        TextField(
//            value = textFieldMerchantId,
//            onValueChange = { newText ->
//                textFieldMerchantId = newText
//            },
//            label = {
//                Text(text = "your merchant id")
//            }
//        )
//        Spacer(Modifier.padding(top = 8.dp))
//        TextField(
//            value = textFieldAmount,
//            onValueChange = { newText ->
//                textFieldAmount = newText
//            },
//            label = {
//                Text(text = "amount")
//            }
//        )
//        Spacer(Modifier.padding(top = 8.dp))
//        Row {
//            Text(text = "sandBox ")
//            Switch(
//                checked = sandbox,
//                onCheckedChange = {
//                    sandbox = it
//                }
//            )
//        }
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        Button(onClick = {
//            val request = CreatePaymentRequest(
//                merchantId = textFieldMerchantId.text,
//                amount = getAmount(textFieldAmount.text.toIntOrNull()),
//                callbackUrl = "https://google.com",
//                description = "test",
//                sandBox = sandbox
//            )
//
//
//            try {
//                response =
//                    zarinPal.createPayment(request, redirectUrl = { paymentGatewayUri, status ->
//                        if (status == 100)
//                            openLink(paymentGatewayUri, context)
//                    })
//                errorMessage = null
//            } catch (e: Exception) {
//                errorMessage = e.message
//            }
//
//        }) {
//            Text(text = "create payment ")
//        }
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        Text(text = "authority : ${response?.authority}", modifier = Modifier.clickable {
//            val clipData = ClipData.newPlainText("authority", response?.authority ?: "")
//            val clipEntry = ClipEntry(clipData)
//            clipboardManager.setClip(clipEntry)
//        })
//
//
//        if (errorMessage.isNullOrEmpty()) {
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "amount: ${getAmount(textFieldAmount.text.toIntOrNull())}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "code (status): ${response?.code}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "fee : ${response?.fee}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "feeType : ${response?.feeType}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "message : ${response?.message}")
//
//            Spacer(modifier = Modifier.padding(top = 16.dp))
//
//            if (response != null) {
//                Row {
//                    /// Verify
//                    Button(onClick = {
//                        navController.navigate(
//                            Screen.PaymentVerify.route + "?authority=${response?.authority},amount=${
//                                getAmount(
//                                    textFieldAmount.text.toIntOrNull()
//                                )
//                            },sandbox=${sandbox}"
//                        )
//                    }) {
//                        Text(text = "vrify")
//                    }
//                    Spacer(modifier = Modifier.padding(start = 8.dp))
//                    /// Inquiry
//                    Button(onClick = {
//                        navController.navigate(
//                            Screen.PaymentInquiry.route + "?authority=${response?.authority},sandbox=${sandbox}"
//                        )
//                    }) {
//                        Text(text = "inquiry")
//                    }
//                    Spacer(modifier = Modifier.padding(start = 8.dp))
//                    /// Reverse
//                    Button(onClick = {
//                        navController.navigate(Screen.PaymentReverse.route + "?authority=${response?.authority},sandbox=${sandbox}")
//                    }) {
//                        Text(text = "Reverse")
//                    }
//                }
//            }
//        } else {
//            Text(text = errorMessage ?: "error", color = Color.Red)
//        }
//    }
//}
//
//fun getAmount(amount: Int?): Int {
//    if (amount == 0 || amount == null) return 10000
//    return amount;
//}
