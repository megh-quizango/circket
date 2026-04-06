package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfyj extends zzfxx {
    private zzgru<Integer> zza;
    private zzgru<Integer> zzb;

    @Nullable
    private zzfxz zzc;

    @Nullable
    private HttpURLConnection zzd;

    public zzfyj(zzgru<Integer> zzgruVar, zzgru<Integer> zzgruVar2, @Nullable zzfxz zzfxzVar) {
        this.zza = zzgruVar;
        this.zzb = zzgruVar2;
        this.zzc = zzfxzVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzA() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzB() {
        return -1;
    }

    public static void zzi(@Nullable HttpURLConnection httpURLConnection) {
        zzfxy.zzb();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        zzi(this.zzd);
    }

    public URLConnection zzf(@NonNull final URL url, final int i10) throws IOException {
        this.zza = new zzgru() { // from class: com.google.android.gms.internal.ads.zzfyb
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i10);
            }
        };
        this.zzc = new zzfxz() { // from class: com.google.android.gms.internal.ads.zzfyc
            @Override // com.google.android.gms.internal.ads.zzfxz
            public final /* synthetic */ URLConnection zza() {
                return url.openConnection();
            }
        };
        return zzj();
    }

    public HttpURLConnection zzg(@NonNull final Network network, @NonNull final URL url, final int i10, final int i11) throws IOException {
        this.zza = new zzgru() { // from class: com.google.android.gms.internal.ads.zzfyd
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i10);
            }
        };
        this.zzb = new zzgru() { // from class: com.google.android.gms.internal.ads.zzfye
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i11);
            }
        };
        this.zzc = new zzfxz() { // from class: com.google.android.gms.internal.ads.zzfyf
            @Override // com.google.android.gms.internal.ads.zzfxz
            public final /* synthetic */ URLConnection zza() {
                return network.openConnection(url);
            }
        };
        return zzj();
    }

    public HttpURLConnection zzh(zzfxz zzfxzVar, final int i10, final int i11) throws IOException {
        this.zza = new zzgru() { // from class: com.google.android.gms.internal.ads.zzfyg
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i10);
            }
        };
        this.zzb = new zzgru() { // from class: com.google.android.gms.internal.ads.zzfyh
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i11);
            }
        };
        this.zzc = zzfxzVar;
        return zzj();
    }

    public HttpURLConnection zzj() throws IOException {
        zzfxy.zza(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfxz zzfxzVar = this.zzc;
        zzfxzVar.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) zzfxzVar.zza();
        this.zzd = httpURLConnection;
        return httpURLConnection;
    }

    public zzfyj() {
        this(zzfyi.zza, zzfya.zza, null);
    }
}
