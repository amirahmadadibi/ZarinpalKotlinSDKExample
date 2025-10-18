//package com.example.newsdk.screen
//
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
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.reverse.PaymentReverseDataResponse
//import com.example.zarinpal.data.remote.dto.reverse.PaymentReverseRequest
//
//@Composable
//fun PaymentReverseScreen(
//    authority: String?,
//    sandBox: Boolean?,
//    zarinPal: ZarinPal
//) {
//    var response by remember { mutableStateOf<PaymentReverseDataResponse?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//    var sandbox by remember { mutableStateOf(sandBox ?: true) }
//    var textFieldAuthority by remember { mutableStateOf(TextFieldValue(authority ?: "")) }
//    var textFieldMerchantId by remember { mutableStateOf(TextFieldValue("")) }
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
//        Spacer(modifier = Modifier.padding(top = 8.dp))
//        TextField(
//            value = textFieldAuthority,
//            onValueChange = { newText ->
//                textFieldAuthority = newText
//            },
//            label = {
//                Text(text = "authority")
//            }
//        )
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        Button(onClick = {
//
//            try {
//                val request = PaymentReverseRequest(
//                    authority = authority ?: textFieldAuthority.text,
//                    merchantId = textFieldMerchantId.text,
//                    sandBox = sandbox
//                )
//                response = zarinPal.paymentReverse(request)
//                errorMessage = null
//            } catch (ex: Exception) {
//                errorMessage = ex.message ?: "error"
//            }
//
//        }, modifier = Modifier.fillMaxWidth()) {
//            Text(text = "Reverse payment")
//        }
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        if (errorMessage.isNullOrEmpty()) {
//            Text(text = "message : ${response?.message}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "code : ${response?.code}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//        } else {
//            Text(text = errorMessage ?: "erroe", color = Color.Red)
//        }
//
//    }
//}
//
