package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import androidx.core.view.MotionEventCompat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AtomicReference<t> f7851a = new AtomicReference<>();

    public static long a(long j10) {
        Calendar calendarI = i();
        calendarI.setTimeInMillis(j10);
        return c(calendarI).getTimeInMillis();
    }

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static DateFormat b(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(h());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    public static Calendar c(Calendar calendar) {
        Calendar calendarJ = j(calendar);
        Calendar calendarI = i();
        calendarI.set(calendarJ.get(1), calendarJ.get(2), calendarJ.get(5));
        return calendarI;
    }

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static DateFormat d(Locale locale) {
        return b("MMMMEEEEd", locale);
    }

    public static t e() {
        t tVar = f7851a.get();
        return tVar == null ? t.c() : tVar;
    }

    public static TimeZone f() {
        return TimeZone.getTimeZone("UTC");
    }

    public static Calendar g() {
        Calendar calendarA = e().a();
        calendarA.set(11, 0);
        calendarA.set(12, 0);
        calendarA.set(13, 0);
        calendarA.set(14, 0);
        calendarA.setTimeZone(f());
        return calendarA;
    }

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static android.icu.util.TimeZone h() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    public static Calendar i() {
        return j(null);
    }

    public static Calendar j(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(f());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static DateFormat k(Locale locale) {
        return b("yMMMM", locale);
    }

    @TargetApi(MotionEventCompat.AXIS_DISTANCE)
    public static DateFormat l(Locale locale) {
        return b("yMMMMEEEEd", locale);
    }
}
