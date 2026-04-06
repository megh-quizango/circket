package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuq extends Exception {

    @Nullable
    public final String zza;
    public final boolean zzb;

    @Nullable
    public final zzun zzc;

    @Nullable
    public final String zzd;

    public zzuq(zzv zzvVar, @Nullable Throwable th, boolean z10, int i10) {
        String string = zzvVar.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 25 + string.length());
        sb.append("Decoder init failed: [");
        sb.append(i10);
        sb.append("], ");
        sb.append(string);
        String string2 = sb.toString();
        String str = zzvVar.zzo;
        int iAbs = Math.abs(i10);
        this(string2, th, str, false, null, androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(iAbs).length() + 60), "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_", iAbs), null);
    }

    public final /* synthetic */ zzuq zza(zzuq zzuqVar) {
        return new zzuq(getMessage(), getCause(), this.zza, false, this.zzc, this.zzd, zzuqVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzuq(zzv zzvVar, @Nullable Throwable th, boolean z10, zzun zzunVar) {
        String str = zzunVar.zza;
        int length = str.length();
        String string = zzvVar.toString();
        this(androidx.compose.ui.graphics.vector.a.o(new StringBuilder(length + 23 + string.length()), "Decoder init failed: ", str, ", ", string), th, zzvVar.zzo, false, zzunVar, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
    }

    private zzuq(@Nullable String str, @Nullable Throwable th, @Nullable String str2, boolean z10, @Nullable zzun zzunVar, @Nullable String str3, @Nullable zzuq zzuqVar) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzunVar;
        this.zzd = str3;
    }
}
