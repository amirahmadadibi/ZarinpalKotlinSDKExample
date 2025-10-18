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
//import androidx.compose.ui.platform.LocalClipboardManager
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.verification.PaymentVerificationDataResponse
//import com.example.zarinpal.data.remote.dto.verification.PaymentVerifyRequest
//
//@Composable
//fun PaymentVerifyScreen(
//    authority: String?,
//    amount: String?,
//    sandBox: Boolean?,
//    zarinPal: ZarinPal
//) {
//    val clipboardManager = LocalClipboardManager.current
//    var textFieldAuthority by remember { mutableStateOf(TextFieldValue(authority ?: "")) }
//    var textFieldAmount by remember { mutableStateOf(TextFieldValue(amount?:"")) }
//    var response by remember { mutableStateOf<PaymentVerificationDataResponse?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//    var sandbox by remember { mutableStateOf(sandBox ?: true) }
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
//        Spacer(Modifier.padding(top = 8.dp))
//            TextField(
//                value = textFieldAuthority,
//                onValueChange = { newText ->
//                    textFieldAuthority = newText
//                },
//                label = {
//                    Text(text = "authority")
//                }
//            )
//            Spacer(Modifier.padding(top = 8.dp))
//            TextField(
//                value = textFieldAmount,
//                onValueChange = { newText ->
//                    textFieldAmount = newText
//                },
//                label = {
//                    Text(text = "amount")
//                }
//            )
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        val authorityValue = textFieldAuthority.text
//        val amountValue = textFieldAmount.text
//
//        if (authorityValue.isNotEmpty() && amountValue.isNotEmpty()) {
//            Button(onClick = {
//
//                val request = PaymentVerifyRequest(
//                    amount = amountValue.toInt(),
//                    authority = authorityValue,
//                    sandBox = sandbox,
//                    merchantId = textFieldMerchantId.text
//                )
//                try {
//                    response = zarinPal.paymentVerify(request)
//                    errorMessage = null
//                } catch (e: Exception) {
//                    errorMessage = e.message
//                }
//
//            }, modifier = Modifier.fillMaxWidth()) {
//                Text(text = "verify payment")
//            }
//        }
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        if (errorMessage.isNullOrEmpty()) {
//            Text(text = "message : ${response?.message}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "code : ${response?.code}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "cardPan : ${response?.cardPan}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "refId : ${response?.refId}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "fee : ${response?.fee}")
//
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "feeType : ${response?.feeType}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "shaparakFee : ${response?.shaparakFee}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "wages : ${response?.wages}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "cardHash : ${response?.cardHash}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "orderId : ${response?.orderId}")
//        }else{
//            Text(text = errorMessage?:"erroe", color = Color.Red)
//        }
//
//    }
//
//}