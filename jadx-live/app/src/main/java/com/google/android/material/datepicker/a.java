package com.google.android.material.datepicker;

import com.facebook.ads.AdError;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f1234a;

    static {
        long j10 = r.a(1900, 0).o;
        Calendar calendarC = b0.c(null);
        calendarC.setTimeInMillis(j10);
        b0.a(calendarC).getTimeInMillis();
        long j11 = r.a(AdError.BROKEN_MEDIA_ERROR_CODE, 11).o;
        Calendar calendarC2 = b0.c(null);
        calendarC2.setTimeInMillis(j11);
        b0.a(calendarC2).getTimeInMillis();
    }
}
