package eu.pkgsoftware.babybuddywidgets.timers

import android.content.Context
import android.text.format.DateUtils
import eu.pkgsoftware.babybuddywidgets.R
import java.util.Calendar
import java.util.Date

/**
 * "since 2:15 PM" for a running timer, in the device's 12/24 h format. A timer started on an
 * earlier day gets its weekday too ("since Mon 11:40 PM") so a forgotten timer isn't misread.
 */
fun timerStartedText(context: Context, start: Date, now: Date = Date()): String {
    val startCal = Calendar.getInstance().apply { time = start }
    val nowCal = Calendar.getInstance().apply { time = now }
    val sameDay = startCal.get(Calendar.YEAR) == nowCal.get(Calendar.YEAR) &&
        startCal.get(Calendar.DAY_OF_YEAR) == nowCal.get(Calendar.DAY_OF_YEAR)

    var flags = DateUtils.FORMAT_SHOW_TIME
    if (!sameDay) {
        flags = flags or DateUtils.FORMAT_SHOW_WEEKDAY or DateUtils.FORMAT_ABBREV_WEEKDAY
    }
    val time = DateUtils.formatDateTime(context, start.time, flags)
    return context.getString(R.string.timer_started_at, time)
}
