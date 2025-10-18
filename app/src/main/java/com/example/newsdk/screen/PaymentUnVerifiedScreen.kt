//package com.example.newsdk.screen
//
//import android.content.ClipData
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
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
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.unVerified.PaymentUnVerifiedDataResponse
//import com.example.zarinpal.data.remote.dto.unVerified.PaymentUnVerifiedRequest
//
//@Composable
//fun PaymentUnVerifiedScreen(
//    sandBox: Boolean?,
//    zarinPal: ZarinPal
//) {
//    var response by remember { mutableStateOf<PaymentUnVerifiedDataResponse?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//    var sandbox by remember { mutableStateOf(sandBox ?: true) }
//    var textFieldMerchantId by remember { mutableStateOf(TextFieldValue("")) }
//    val clipboardManager = LocalClipboardManager.current
//
//    Column(
//        modifier = Modifier
//            .padding(all = 16.dp)
//            .verticalScroll(rememberScrollState())
//    ) {
//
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
//        Row {
//            Text(text = "sandBox ")
//            Switch(
//                checked = sandbox,
//                onCheckedChange = {
//                    sandbox = it
//                }
//            )
//        }
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        Button(onClick = {
//
//            try {
//                val request = PaymentUnVerifiedRequest(
//                    merchantId = textFieldMerchantId.text,
//                    sandBox = sandbox,
//                )
//                response = zarinPal.paymentUnVerified(request)
//                errorMessage = null
//            } catch (ex: Exception) {
//                errorMessage = ex.message ?: "error unVerified"
//            }
//
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "verify payment")
//        }
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        if (errorMessage.isNullOrEmpty()) {
//            Text(text = "message : ${response?.message}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "code : ${response?.code}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            response?.authorities?.forEachIndexed { index:Int, it ->
//                Spacer(modifier = Modifier.padding(top = 16.dp))
//                Text(text = "Item $index", color = Color.Blue, fontSize = 18.sp, fontWeight = FontWeight.Medium)
//                Text(text = "authority : ${it.authority}", modifier = Modifier.clickable {
//                    val clipData = ClipData.newPlainText("authority", it.authority ?: "")
//                    val clipEntry = ClipEntry(clipData)
//                    clipboardManager.setClip(clipEntry)
//                })
//                Spacer(modifier = Modifier.padding(top = 8.dp))
//                Text(text = "amount : ${it.amount}")
//                Spacer(modifier = Modifier.padding(top = 8.dp))
//                Text(text = "callbackUrl : ${it.callbackUrl}", modifier = Modifier.clickable {
//                    val clipData = ClipData.newPlainText("authority", it.callbackUrl ?: "")
//                    val clipEntry = ClipEntry(clipData)
//                    clipboardManager.setClip(clipEntry)
//                })
//                Spacer(modifier = Modifier.padding(top = 8.dp))
//                Text(text = "date : ${it.date}", modifier = Modifier.clickable {
//                    val clipData = ClipData.newPlainText("authority", it.date ?: "")
//                    val clipEntry = ClipEntry(clipData)
//                    clipboardManager.setClip(clipEntry)
//                })
//                Spacer(modifier = Modifier.padding(top = 8.dp))
//                Text(text = "referer : ${it.referer}", modifier = Modifier.clickable {
//                    val clipData = ClipData.newPlainText("authority", it.referer ?: "")
//                    val clipEntry = ClipEntry(clipData)
//                    clipboardManager.setClip(clipEntry)
//                })
//            }
//        } else {
//            Text(text = errorMessage ?: "erroe", color = Color.Red)
//        }
//
//    }
//    }
//
