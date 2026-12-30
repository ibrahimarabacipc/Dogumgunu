package com.bebek.sayac

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class BebekWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val sat = LocalDate.of(2026, 9, 28)
        val bugun = LocalDate.now()
        val toplamGun = ChronoUnit.DAYS.between(sat, bugun).toInt().coerceAtLeast(0)
        val hafta = toplamGun / 7
        val gun = toplamGun % 7
        val kalan40 = (280 - toplamGun).coerceAtLeast(0)

        for (id in ids) {
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            views.setTextViewText(R.id.tv_hafta, "$hafta hafta $gun gün")
            views.setTextViewText(R.id.tv_detay, "$toplamGun. gün • Doğuma $kalan40 gün")
            manager.updateAppWidget(id, views)
        }
    }
}
