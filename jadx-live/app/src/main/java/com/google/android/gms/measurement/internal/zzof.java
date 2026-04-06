package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.util.Map;
import p3.i1;
import p3.p2;
import p3.s0;
import p3.v;
import p3.w0;
import p3.x0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzof {
    static final s0 zza = s0.p("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    public static final /* synthetic */ int zzb = 0;

    public static String zza(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static int zzb(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @VisibleForTesting
    public static final boolean zzc(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        int i15;
        int i16;
        i1 i1Var2;
        String str4;
        zzoe zzoeVar;
        char c;
        int iZze = zze(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (iZze > 0) {
            i16 = i12;
            if (i16 == 1) {
                i15 = i11;
                if (i15 != 1) {
                    i16 = 1;
                } else {
                    i15 = 1;
                    i16 = 1;
                }
            } else {
                i15 = i11;
            }
            cArr[iZze] = '2';
        } else {
            i15 = i11;
            i16 = i12;
        }
        if (zzi(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i14, str, str2, str3, z10, z11, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            int i17 = i14;
            if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                i1Var2 = i1Var;
                str4 = str;
                if (i17 == 1) {
                    if (i1Var2.contains(str4)) {
                        if (iZze > 0 && cArr[iZze] != '2') {
                            cArr[iZze] = '1';
                        }
                        return true;
                    }
                    i17 = 1;
                }
            } else {
                i1Var2 = i1Var;
                str4 = str;
            }
            if (x0Var.containsKey(zzkpVar) && (zzoeVar = (zzoe) x0Var.get(zzkpVar)) != null) {
                int iOrdinal = zzoeVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return zzi(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? zzh(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : zzg(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        if (iOrdinal == 3) {
                            return zzi(zzkpVar, x0Var, x0Var2, i1Var2, cArr, i10, i15, i16, i13, i17, str4, str2, str3, z10, z11, true) == com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? zzg(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : zzh(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        c = '0';
                    } else if (zzi(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return zzh(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                    }
                } else if (zzi(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return zzg(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                }
                c = '8';
            } else {
                c = '0';
            }
        }
        if (iZze <= 0 || cArr[iZze] == '2') {
            return false;
        }
        cArr[iZze] = c;
        return false;
    }

    public static final Map zzd(x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return p2.p;
        }
        com.google.android.gms.internal.measurement.zzkp zzkpVar = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar = (com.google.android.gms.internal.measurement.zzkq) x0Var2.get(zzkpVar);
        com.google.android.gms.internal.measurement.zzkp zzkpVar2 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar2 = (com.google.android.gms.internal.measurement.zzkq) x0Var2.get(zzkpVar2);
        com.google.android.gms.internal.measurement.zzkp zzkpVar3 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        com.google.android.gms.internal.measurement.zzkq zzkqVar3 = (com.google.android.gms.internal.measurement.zzkq) x0Var2.get(zzkpVar3);
        com.google.android.gms.internal.measurement.zzkp zzkpVar4 = com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        com.google.android.gms.internal.measurement.zzkq zzkqVar4 = (com.google.android.gms.internal.measurement.zzkq) x0Var2.get(zzkpVar4);
        w0 w0Var = new w0();
        w0Var.b("Version", ExifInterface.GPS_MEASUREMENT_2D);
        String str4 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        w0Var.b("VendorConsent", true != z10 ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        w0Var.b("VendorLegitimateInterest", true != z11 ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        w0Var.b("gdprApplies", i12 != 1 ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        w0Var.b("EnableAdvertiserConsentMode", i11 != 1 ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        w0Var.b("PolicyVersion", String.valueOf(i13));
        w0Var.b("CmpSdkID", String.valueOf(i10));
        w0Var.b("PurposeOneTreatment", i14 != 1 ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        w0Var.b("PublisherCC", str);
        w0Var.b("PublisherRestrictions1", String.valueOf(zzkqVar != null ? zzkqVar.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        w0Var.b("PublisherRestrictions3", String.valueOf(zzkqVar2 != null ? zzkqVar2.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        w0Var.b("PublisherRestrictions4", String.valueOf(zzkqVar3 != null ? zzkqVar3.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        w0Var.b("PublisherRestrictions7", String.valueOf(zzkqVar4 != null ? zzkqVar4.zza() : com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED.zza()));
        String strZzf = zzf(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        String strZzf2 = zzf(zzkpVar2, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        String strZzf3 = zzf(zzkpVar3, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        String strZzf4 = zzf(zzkpVar4, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        v.b("Purpose1", strZzf);
        v.b("Purpose3", strZzf2);
        v.b("Purpose4", strZzf3);
        v.b("Purpose7", strZzf4);
        w0Var.c(p2.e(4, new Object[]{"Purpose1", strZzf, "Purpose3", strZzf2, "Purpose4", strZzf3, "Purpose7", strZzf4}, null).entrySet());
        Object obj = true != zzc(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        Object obj2 = true != zzc(zzkpVar2, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        Object obj3 = true != zzc(zzkpVar3, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        if (true != zzc(zzkpVar4, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true)) {
            str4 = "0";
        }
        w0Var.c(p2.e(5, new Object[]{"AuthorizePurpose1", obj, "AuthorizePurpose3", obj2, "AuthorizePurpose4", obj3, "AuthorizePurpose7", str4, "PurposeDiagnostics", new String(cArr)}, null).entrySet());
        return w0Var.a(true);
    }

    private static final int zze(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzkpVar == com.google.android.gms.internal.measurement.zzkp.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final String zzf(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < zzkpVar.zza()) ? "0" : String.valueOf(str2.charAt(zzkpVar.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= zzkpVar.zza()) {
            strValueOf = String.valueOf(str3.charAt(zzkpVar.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    private static final boolean zzg(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c;
        int iZze = zze(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z10) {
            c = '4';
        } else {
            if (str2.length() >= zzkpVar.zza()) {
                char cCharAt = str2.charAt(zzkpVar.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '6' : '1';
                }
                return z13;
            }
            c = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c;
        }
        return false;
    }

    private static final boolean zzh(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c;
        int iZze = zze(zzkpVar, x0Var, x0Var2, i1Var, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z11) {
            c = '5';
        } else {
            if (str3.length() >= zzkpVar.zza()) {
                char cCharAt = str3.charAt(zzkpVar.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iZze > 0 && cArr[iZze] != '2') {
                    cArr[iZze] = cCharAt != '1' ? '7' : '1';
                }
                return z13;
            }
            c = '0';
        }
        if (iZze > 0 && cArr[iZze] != '2') {
            cArr[iZze] = c;
        }
        return false;
    }

    private static final com.google.android.gms.internal.measurement.zzkq zzi(com.google.android.gms.internal.measurement.zzkp zzkpVar, x0 x0Var, x0 x0Var2, i1 i1Var, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        Object obj = com.google.android.gms.internal.measurement.zzkq.PURPOSE_RESTRICTION_UNDEFINED;
        Object obj2 = x0Var2.get(zzkpVar);
        if (obj2 != null) {
            obj = obj2;
        }
        return (com.google.android.gms.internal.measurement.zzkq) obj;
    }
}
