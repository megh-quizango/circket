package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import androidx.compose.ui.graphics.vector.PathBuilder;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zziaw;
import com.google.android.gms.internal.consent_sdk.zzpv;
import com.google.android.gms.internal.measurement.zzlm;
import com.google.android.gms.measurement.internal.zzic;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.util.List;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static int a(int i10, int i11) {
        return String.valueOf(i10).length() + i11;
    }

    public static int b(int i10, int i11, int i12) {
        return zziaw.zzA(i10) + i11 + i12;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return ((i10 + i11) - i12) + i13;
    }

    public static int d(int i10, int i11, int i12, int i13, int i14) {
        return Math.max(((i10 * i11) / i12) + i13, i14);
    }

    public static PathBuilder e(float f, float f8) {
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(f, f8);
        return pathBuilder;
    }

    public static IObjectWrapper f(Parcel parcel) {
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
        parcel.recycle();
        return iObjectWrapperAsInterface;
    }

    public static FieldDescriptor g(int i10, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i10).build()).build();
    }

    public static Object h(com.google.android.gms.internal.measurement.zzbk zzbkVar, int i10, List list, int i11) {
        com.google.android.gms.internal.measurement.zzh.zza(zzbkVar.name(), i10, list);
        return list.get(i11);
    }

    public static String i(StringBuilder sb, String str) {
        return str + ((Object) sb);
    }

    public static String j(StringBuilder sb, String str, int i10, String str2) {
        sb.append(str);
        sb.append(i10);
        sb.append(str2);
        return sb.toString();
    }

    public static String k(Path path, String str) {
        return str + path;
    }

    public static List l(PathBuilder pathBuilder, float f, float f8, float f10, float f11) {
        pathBuilder.reflectiveCurveToRelative(f, f8, f10, f11);
        pathBuilder.close();
        return pathBuilder.getNodes();
    }

    public static void m(Bundle bundle, String str) {
        bundle.putLong(str, com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
    }

    public static void n(zzic zzicVar, String str) {
        zzicVar.zzaV().zzb().zza(str);
    }

    public static void o(String str, String str2, String str3) {
        com.google.android.gms.internal.ads.zzee.zzc(str3, str2.concat(String.valueOf(str)));
    }

    public static void p(StringBuilder sb, String str, int i10, String str2) {
        sb.append(str);
        sb.append(i10);
        com.google.android.gms.internal.ads.zzee.zzc(str2, sb.toString());
    }

    public static int q(int i10, int i11, int i12) {
        int i13 = i10 / i11;
        return i13 + i13 + i12;
    }

    public static int r(int i10, int i11, int i12, int i13) {
        return zziaw.zzA(i10) + i11 + i12 + i13;
    }

    public static void s(zzic zzicVar, String str) {
        zzicVar.zzaV().zze().zza(str);
    }

    public static int t(int i10, int i11, int i12) {
        return zzpv.zzC(i10) + i11 + i12;
    }

    public static int u(int i10, int i11, int i12, int i13) {
        return com.google.android.gms.internal.play_billing.zzfc.zzy(i10) + i11 + i12 + i13;
    }

    public static int v(int i10, int i11, int i12) {
        return zzlm.zzz(i10) + i11 + i12;
    }

    public static int w(int i10, int i11, int i12) {
        return com.google.android.gms.internal.play_billing.zzfc.zzy(i10) + i11 + i12;
    }

    public static /* synthetic */ String x(int i10) {
        switch (i10) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String y(int i10) {
        switch (i10) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }
}
