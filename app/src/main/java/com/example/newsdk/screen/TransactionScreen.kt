//package com.example.newsdk.screen
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Button
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.DropdownMenu
//import androidx.compose.material3.DropdownMenuItem
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableIntStateOf
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.ui.util.fastForEachIndexed
//import androidx.navigation.NavController
//import com.example.newsdk.utils.Screen
//import com.example.zarinpal.ZarinPal
//import com.example.zarinpal.data.remote.dto.transaction.Session
//import com.example.zarinpal.data.remote.dto.transaction.TransactionRequest
//import com.example.zarinpal.data.remote.enum.FilterEnum
//import kotlinx.coroutines.GlobalScope
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//@Composable
//fun TransactionScreen(
//    navController: NavController,
//    zarinPal: ZarinPal
//) {
//    var items by remember { mutableStateOf<List<Session>?>(null) }
//    var errorMessage by remember { mutableStateOf<String?>(null) }
//    var isLoading by remember { mutableStateOf<Boolean>(false) }
//    var hasMoreData by remember { mutableStateOf<Boolean>(true) }
//    var textFieldToken by remember { mutableStateOf(TextFieldValue("")) }
//    var offset by remember { mutableIntStateOf(0) }
//    val limit = 25
//
//    val scrollState = rememberScrollState()
//
//    var textFieldTerminalId by remember { mutableStateOf(TextFieldValue("487539")) }
//
//    var expanded by remember { mutableStateOf(false) }
//    var selectedItem by remember { mutableStateOf<FilterEnum>(FilterEnum.ALL) }
//
//    val filters = listOf(
//        FilterEnum.ALL,
//        FilterEnum.ACTIVE,
//        FilterEnum.TRASH,
//        FilterEnum.PAID,
//        FilterEnum.REFUNDED,
//        FilterEnum.VERIFIED
//    )
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .verticalScroll(scrollState)
//            .padding(16.dp)
//    ) {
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
//            value = textFieldTerminalId,
//            onValueChange = { newText ->
//                textFieldTerminalId = newText
//                items = null
//                hasMoreData = true
//                offset = 0
//            },
//            label = {
//                Text(text = "terminal id")
//            }
//        )
//        Spacer(Modifier.padding(top = 8.dp))
//        Box {
//            Button(onClick = { expanded = !expanded }) {
//                Text(text = "filter = $selectedItem")
//            }
//            DropdownMenu(
//                expanded = expanded,
//                onDismissRequest = { expanded = false }
//            ) {
//                filters.fastForEachIndexed { i, filterEnum ->
//                    DropdownMenuItem(text = { Text(text = filterEnum.toString()) }, onClick = {
//                        selectedItem = filterEnum
//                        expanded = false
//                        items = null
//                        hasMoreData = true
//                        offset = 0
//                    })
//                }
//            }
//        }
//        Spacer(Modifier.padding(top = 16.dp))
//
//
//        if (items != null) {
//            items!!.fastForEachIndexed { index, item ->
//                Spacer(modifier = Modifier.padding(top = 12.dp))
//                Text(
//                    text = "Item ${index+1}",
//                    color = Color.Blue,
//                    fontWeight = FontWeight.Medium,
//                    fontSize = 18.sp
//                )
//                Text(text = "id : ${item.id}")
//                Text(text = "status : ${item.status}")
//                Text(text = "amount : ${item.amount}")
//                Text(text = "description : ${item.description}")
//                Text(text = "createdAt : ${item.createdAt}")
//                Button(onClick = {
//                    navController.navigate(Screen.PaymentRefund.route+"?amount=${item.amount},session_id=${item.id}")
//                }, modifier = Modifier.fillMaxWidth()) {
//                    Text(text = "Refund item ${index+1}")
//                }
//            }
//        }
//
//        if (hasMoreData && !isLoading) {
//            Button(onClick = {
//                isLoading = true
//                GlobalScope.launch {
//                    delay(1000)
//                    try {
//                        val request = TransactionRequest(
//                            terminalId = textFieldTerminalId.text,
//                            filter = selectedItem,
//                            limit = limit,
//                            offset = offset,
//                            token = textFieldToken.text
//                        )
//                        val response = zarinPal.getTransactions(request)
//                        if (!response.isNullOrEmpty()) {
//                            items = (items ?: emptyList()) + response
//                            offset += limit
//                            if (response.size < limit)
//                                hasMoreData = false
//                        } else {
//                            hasMoreData = false
//                        }
//                        errorMessage = null
//                    } catch (e: Exception) {
//                        errorMessage = e.message
//                    }
//                    isLoading = false
//                }
////                runBlocking {
////                    delay(1000)
////                    isLoading = false
//
////                }
//
//            }) {
//                Text(text = if (offset == 0) "load items" else "load more items")
//            }
//        }
//
//        if (isLoading) {
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.Center
//            ) {
//                CircularProgressIndicator(
//                    modifier = Modifier.padding(16.dp)
//                )
//            }
//        }
//        Spacer(modifier = Modifier.padding(bottom = 32.dp))
//
//        if (!errorMessage.isNullOrEmpty()) {
//            Spacer(modifier = Modifier.padding(top = 16.dp))
//            Text(text = errorMessage ?: "error", color = Color.Red)
//        }
//    }
//
//}