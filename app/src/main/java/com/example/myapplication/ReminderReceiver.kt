package com.example.myapplication

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val contentText = intent.getStringExtra("REMINDER_TEXT") ?: "Время напомнить о себе"
        val notification = NotificationCompat.Builder(
            context,
            "shopping_channel"
        ).setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Напоминания")
            .setContentText(contentText)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        manager.notify(1, notification)
    }

}