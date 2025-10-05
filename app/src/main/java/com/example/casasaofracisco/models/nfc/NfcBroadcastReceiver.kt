package com.example.casasaofracisco.models.nfc

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

const val INTENT_ACTION_NFC_READ = "com.alparslanguney.example.nfc.util.INTENT_ACTION_NFC_READ"

@Composable
fun NfcBroadcastReceiver(
    onSuccess: (Tag) -> Unit,
) {
    val context = LocalContext.current
    val currentOnSystemEvent by rememberUpdatedState(onSuccess)


    DisposableEffect(context) {
        val intentFilter = IntentFilter(INTENT_ACTION_NFC_READ)
        val broadcast = object : BroadcastReceiver() {
            @RequiresApi(Build.VERSION_CODES.TIRAMISU)
            override fun onReceive(
                context: Context?,
                intent: Intent?,
            ) {
                intent?.getParcelableExtra(NfcAdapter.EXTRA_TAG, Tag::class.java)
                    ?.let { tag ->
                        currentOnSystemEvent(tag)
                    }
            }
        }


        ContextCompat.registerReceiver(
            context,
            broadcast,
            intentFilter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )


        onDispose {
            context.unregisterReceiver(broadcast)
        }
    }
}