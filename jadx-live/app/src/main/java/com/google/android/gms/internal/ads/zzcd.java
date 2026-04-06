package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcd {
    private final zzgru zza;
    private final Handler zzb;

    @Nullable
    private zzcc zzc;

    @Nullable
    private zzd zzd;
    private int zzf;
    private zzch zzh;
    private float zzg = 1.0f;
    private int zze = 0;

    public zzcd(final Context context, Looper looper, zzcc zzccVar) {
        this.zza = zzgry.zza(new zzgru() { // from class: com.google.android.gms.internal.ads.zzcb
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return zzcj.zza(context);
            }
        });
        this.zzc = zzccVar;
        this.zzb = new Handler(looper);
    }

    private final void zzf() {
        int i10 = this.zze;
        if (i10 == 1 || i10 == 0 || this.zzh == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.zza.zza();
        zzch zzchVar = this.zzh;
        if (Build.VERSION.SDK_INT >= 26) {
            audioManager.abandonAudioFocusRequest(zzchVar.zzc());
        } else {
            audioManager.abandonAudioFocus(zzchVar.zzb());
        }
    }

    private final void zzg(int i10) {
        if (this.zze == i10) {
            return;
        }
        this.zze = i10;
        float f = i10 == 4 ? 0.2f : 1.0f;
        if (this.zzg != f) {
            this.zzg = f;
            zzcc zzccVar = this.zzc;
            if (zzccVar != null) {
                zzccVar.zza(f);
            }
        }
    }

    private final void zzh(int i10) {
        zzcc zzccVar = this.zzc;
        if (zzccVar != null) {
            zzccVar.zzb(i10);
        }
    }

    public final float zza() {
        return this.zzg;
    }

    public final void zzb(@Nullable zzd zzdVar) {
        if (Objects.equals(this.zzd, zzdVar)) {
            return;
        }
        this.zzd = zzdVar;
        this.zzf = zzdVar == null ? 0 : 1;
    }

    public final int zzc(boolean z10, int i10) {
        int iRequestAudioFocus;
        if (i10 == 1 || this.zzf != 1) {
            zzf();
            zzg(0);
            return 1;
        }
        if (!z10) {
            int i11 = this.zze;
            if (i11 == 1) {
                return -1;
            }
            if (i11 == 3) {
                return 0;
            }
        } else if (this.zze != 2) {
            if (this.zzh == null) {
                zzce zzceVar = new zzce(1);
                zzd zzdVar = this.zzd;
                zzdVar.getClass();
                zzceVar.zzb(zzdVar);
                zzceVar.zza(new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.zzca
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final /* synthetic */ void onAudioFocusChange(int i12) {
                        this.zza.zze(i12);
                    }
                }, this.zzb);
                this.zzh = zzceVar.zzc();
            }
            AudioManager audioManager = (AudioManager) this.zza.zza();
            zzch zzchVar = this.zzh;
            if (Build.VERSION.SDK_INT >= 26) {
                iRequestAudioFocus = audioManager.requestAudioFocus(zzchVar.zzc());
            } else {
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListenerZzb = zzchVar.zzb();
                zzchVar.zza();
                iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListenerZzb, 3, 1);
            }
            if (iRequestAudioFocus == 1) {
                zzg(2);
                return 1;
            }
            zzg(1);
            return -1;
        }
        return 1;
    }

    public final void zzd() {
        this.zzc = null;
        zzf();
        zzg(0);
    }

    public final /* synthetic */ void zze(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2) {
                zzg(4);
                return;
            } else {
                zzh(0);
                zzg(3);
                return;
            }
        }
        if (i10 == -1) {
            zzh(-1);
            zzf();
            zzg(1);
        } else if (i10 != 1) {
            com.google.android.gms.ads.internal.client.a.p(new StringBuilder(String.valueOf(i10).length() + 27), "Unknown focus change type: ", i10, "AudioFocusManager");
        } else {
            zzg(2);
            zzh(1);
        }
    }
}
