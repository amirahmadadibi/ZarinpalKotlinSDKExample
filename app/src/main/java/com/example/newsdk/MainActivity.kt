package com.example.newsdk

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.navigation.NavController
import com.example.newsdk.ui.theme.NewSdkTheme
//import com.example.newsdk.utils.NavigationStack
import com.example.zarinpal.ZarinPal
import com.example.zarinpal.data.remote.dto.Config
import com.example.zarinpal.data.remote.dto.create.CreatePaymentRequest
import com.example.zarinpal.data.remote.dto.fee.PaymentFeeRequest
import com.example.zarinpal.data.remote.dto.inquiry.PaymentInquiryRequest
import com.example.zarinpal.data.remote.dto.reverse.PaymentReverseRequest
import com.example.zarinpal.data.remote.dto.transaction.TransactionRequest
import com.example.zarinpal.data.remote.dto.unVerified.PaymentUnVerifiedRequest
import com.example.zarinpal.data.remote.dto.verification.PaymentVerifyRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val zarinPal = ZarinPal(
                Config(
                    merchantId = "a738fc08-1e83-4928-bf90-08936ea6e1ed",
                    packageName = "com.test.test2",
                    sandBox = false
                )
            )

            val request = CreatePaymentRequest(
                amount = 20000,
                callbackUrl = "https://yourwebsite.com/callback",
                description = "test"
            )

            NewSdkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize().systemBarsPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                   Column {
                       ElevatedButton(onClick = {
                           CoroutineScope(Dispatchers.IO).launch {
                               try{
                                   val response =
                                       zarinPal.createPayment(request, redirectUrl = {  paymentGatewayUri, status ->
                                           if (status == 100){
                                               Log.v("ZP_Log",paymentGatewayUri)
                                               // Inside your coroutine scope
                                               runOnUiThread {
                                                   val intent = Intent(Intent.ACTION_VIEW,
                                                       paymentGatewayUri.toUri())
                                                   intent.setPackage("com.android.chrome")
                                                   startActivity(intent)
                                               }
                                           }
                                       })
                                   Log.v("ZP_Log","$response")
                               } catch (ex: Exception) {
                                   ex.printStackTrace()
                               }
                           }
                       }) {

                           Text("click")
                       }
                   }
                }
            }
        }
    }
}