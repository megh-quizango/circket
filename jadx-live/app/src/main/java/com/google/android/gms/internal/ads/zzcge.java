package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzcge extends zzcld, zzclg, zzbrd {
    Context getContext();

    void setBackgroundColor(int i10);

    void zzA(int i10);

    void zzB(int i10);

    @Nullable
    zzcft zzdm();

    void zzdn(boolean z10);

    @Nullable
    zzckr zzh();

    @Nullable
    zzbhq zzi();

    @Nullable
    Activity zzj();

    @Nullable
    com.google.android.gms.ads.internal.zza zzk();

    void zzl();

    String zzm();

    @Nullable
    String zzn();

    void zzo(int i10);

    int zzp();

    zzbhr zzq();

    @Nullable
    zzchr zzr(String str);

    VersionInfoParcel zzs();

    void zzt(String str, zzchr zzchrVar);

    void zzu(boolean z10, long j10);

    void zzv(int i10);

    void zzw(zzckr zzckrVar);

    int zzx();

    int zzy();

    void zzz();
}
