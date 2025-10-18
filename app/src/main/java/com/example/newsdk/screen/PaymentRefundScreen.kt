//package com.example.newsdk.screen
//
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Button
//import androidx.compose.material3.DropdownMenu
//import androidx.compose.material3.DropdownMenuItem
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
//import androidx.compose.ui.util.fastForEachIndexed
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.refund.PaymentRefundRequest
//import com.example.zarinpal.data.remote.dto.refund.PaymentRefundResponse
//import com.example.zarinpal.data.remote.dto.verification.PaymentVerificationDataResponse
//import com.example.zarinpal.data.remote.enum.MethodEnum
//import com.example.zarinpal.data.remote.enum.ReasonEnum
//
//@Composable
//fun PaymentRefundScreen(
//    amount: String?,
//    sessionId:String?,
//    zarinPal: ZarinPal
//) {
//    var textFieldAmount by remember { mutableStateOf(TextFieldValue(amount ?: "")) }
//    var textFieldDescription by remember { mutableStateOf(TextFieldValue("")) }
//    var textFieldSessionId by remember { mutableStateOf(TextFieldValue(sessionId?:"")) }
//    var textFieldToken by remember { mutableStateOf(TextFieldValue("")) }
//
//    var response by remember { mutableStateOf<PaymentRefundResponse?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//
//    var expandedMethodEnum by remember { mutableStateOf(false) }
//    var selectedItemMethodEnum by remember { mutableStateOf<MethodEnum>(MethodEnum.PAYA) }
//    val methodEnum = listOf(
//        MethodEnum.PAYA,
//        MethodEnum.CARD
//    )
//
//    var expandedReasonEnum by remember { mutableStateOf(false) }
//    var selectedItemReasonEnum by remember { mutableStateOf<ReasonEnum>(ReasonEnum.OTHER) }
//    val reasonEnum = listOf(
//        ReasonEnum.CUSTOMER_REQUEST,
//        ReasonEnum.DUPLICATE_TRANSACTION,
//        ReasonEnum.OTHER,
//        ReasonEnum.SUSPICIOUS_TRANSACTION
//    )
//
//    val scrollState = rememberScrollState()
//
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .verticalScroll(scrollState)
//            .padding(16.dp)
//    ) {
//
//        TextField(
//            value = textFieldToken,
//            onValueChange = { newText ->
//                textFieldToken = newText
//            },
//            label = {
//                Text(text = "your token")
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
//        Spacer(modifier = Modifier.padding(top = 8.dp))
//        TextField(
//            value = textFieldSessionId,
//            onValueChange = { newText ->
//                textFieldSessionId = newText
//            },
//            label = {
//                Text(text = "session id")
//            }
//        )
//        Spacer(modifier = Modifier.padding(top = 8.dp))
//        TextField(
//            value = textFieldDescription,
//            onValueChange = { newText ->
//                textFieldDescription = newText
//            },
//            label = {
//                Text(text = "description")
//            }
//        )
//        Spacer(modifier = Modifier.padding(top = 8.dp))
//        Box {
//            Button(onClick = { expandedMethodEnum = !expandedMethodEnum }) {
//                Text(text = "filter = $selectedItemMethodEnum")
//            }
//            DropdownMenu(
//                expanded = expandedMethodEnum,
//                onDismissRequest = { expandedMethodEnum = false }
//            ) {
//                methodEnum.fastForEachIndexed { i, item ->
//                    DropdownMenuItem(text = { Text(text = item.toString()) }, onClick = {
//                        selectedItemMethodEnum = item
//                        expandedMethodEnum = false
//                    })
//                }
//            }
//        }
//        Spacer(modifier = Modifier.padding(top = 8.dp))
//        Box {
//            Button(onClick = { expandedReasonEnum = !expandedReasonEnum }) {
//                Text(text = "filter = $selectedItemReasonEnum")
//            }
//            DropdownMenu(
//                expanded = expandedReasonEnum,
//                onDismissRequest = { expandedReasonEnum = false }
//            ) {
//                reasonEnum.fastForEachIndexed { i, item ->
//                    DropdownMenuItem(text = { Text(text = item.toString()) }, onClick = {
//                        selectedItemReasonEnum = item
//                        expandedMethodEnum = false
//                    })
//                }
//            }
//        }
//
//
//        Spacer(modifier = Modifier.padding(top = 16.dp))
//
//        Button(onClick = {
//            try {
//                val request = PaymentRefundRequest(
//                    amount = (textFieldAmount.text.ifEmpty { "0" }).toInt(),
//                    description = textFieldDescription.text,
//                    sessionId = textFieldSessionId.text,
//                    method = selectedItemMethodEnum,
//                    reason = selectedItemReasonEnum,
//                    token = textFieldToken.text
//                )
//                response = zarinPal.paymentRefund(request)
//                errorMessage = null
//            } catch (ex: Exception) {
//                errorMessage = ex.message ?: "error Refund"
//            }
//        }) {
//            Text(text = "request refund")
//        }
//
//        if(errorMessage != null){
//            Text(text = errorMessage?:"error", color = Color.Red)
//        }else{
//            Text(text = "id : ${response?.id}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "amount : ${response?.amount}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "refundTime : ${response?.timeline?.refundTime}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "refundAmount : ${response?.timeline?.refundAmount}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "refundStatus : ${response?.timeline?.refundStatus}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//            Text(text = "terminalId : ${response?.terminalId}")
//            Spacer(modifier = Modifier.padding(top = 8.dp))
//        }
//    }
//
//}