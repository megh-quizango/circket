package com.onesignal.common;

import ba.a0;
import d9.m;
import e9.m0;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final h INSTANCE = new h();
    private static final d9.l sdkVersion$delegate = m.b(a.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.a {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // s9.a
        public final String invoke() {
            return h.INSTANCE.formatVersion$com_onesignal_core("5.4.2");
        }
    }

    private h() {
    }

    public final String formatVersion$com_onesignal_core(String version) {
        String strF;
        String strF2;
        String strF3;
        s.g(version, "version");
        List listM = a0.M(version, new String[]{"-"}, 2);
        List listM2 = a0.M((CharSequence) listM.get(0), new String[]{"."}, 6);
        String str = (String) m0.D(listM2, 0);
        String str2 = "00";
        if (str == null || (strF = a0.F(2, str)) == null) {
            strF = "00";
        }
        String str3 = (String) m0.D(listM2, 1);
        if (str3 == null || (strF2 = a0.F(2, str3)) == null) {
            strF2 = "00";
        }
        String str4 = (String) m0.D(listM2, 2);
        if (str4 != null && (strF3 = a0.F(2, str4)) != null) {
            str2 = strF3;
        }
        String strT = androidx.compose.foundation.b.t(strF, strF2, str2);
        if (listM.size() <= 1) {
            return strT;
        }
        return strT + '-' + ((String) listM.get(1));
    }

    public final String getSdkVersion() {
        return (String) sdkVersion$delegate.getValue();
    }

    public final boolean isValidEmail(String email) {
        s.g(email, "email");
        if (email.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
        s.f(patternCompile, "compile(...)");
        return patternCompile.matcher(email).matches();
    }

    public final boolean isValidPhoneNumber(String number) {
        s.g(number, "number");
        if (number.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
        s.f(patternCompile, "compile(...)");
        return patternCompile.matcher(number).matches();
    }
}
