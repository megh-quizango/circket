package androidx.localbroadcastmanager.content

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import java.util.concurrent.CopyOnWriteArrayList

class LocalBroadcastManager private constructor(private val appContext: Context) {
    private val receivers = CopyOnWriteArrayList<Pair<BroadcastReceiver, IntentFilter>>()

    fun registerReceiver(receiver: BroadcastReceiver, filter: IntentFilter) {
        receivers += receiver to filter
    }

    fun unregisterReceiver(receiver: BroadcastReceiver) {
        receivers.removeAll { it.first == receiver }
    }

    fun sendBroadcast(intent: Intent): Boolean {
        val action = intent.action ?: return false
        var delivered = false
        receivers.forEach { (receiver, filter) ->
            if (filter.hasAction(action)) {
                delivered = true
                receiver.onReceive(appContext, intent)
            }
        }
        return delivered
    }

    companion object {
        @Volatile private var instance: LocalBroadcastManager? = null

        @JvmStatic
        fun getInstance(context: Context): LocalBroadcastManager =
            instance ?: synchronized(this) {
                instance ?: LocalBroadcastManager(context.applicationContext).also { instance = it }
            }
    }
}
