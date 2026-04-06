package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdjg extends zzdhd implements zzbde {
    private final Map zzb;
    private final Context zzc;
    private final zzfir zzd;

    public zzdjg(Context context, Set set, zzfir zzfirVar) {
        super(set);
        this.zzb = new WeakHashMap(1);
        this.zzc = context;
        this.zzd = zzfirVar;
    }

    public final synchronized void zza(View view) {
        try {
            Map map = this.zzb;
            zzbdg zzbdgVar = (zzbdg) map.get(view);
            if (zzbdgVar == null) {
                zzbdg zzbdgVar2 = new zzbdg(this.zzc, view);
                zzbdgVar2.zza(this);
                map.put(view, zzbdgVar2);
                zzbdgVar = zzbdgVar2;
            }
            if (this.zzd.zzX) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzbV)).booleanValue()) {
                    zzbdgVar.zzd(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzbU)).longValue());
                    return;
                }
            }
            zzbdgVar.zze();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(View view) {
        Map map = this.zzb;
        if (map.containsKey(view)) {
            ((zzbdg) map.get(view)).zzb(this);
            map.remove(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbde
    public final synchronized void zzdj(final zzbdd zzbddVar) {
        zzs(new zzdhc() { // from class: com.google.android.gms.internal.ads.zzdjf
            @Override // com.google.android.gms.internal.ads.zzdhc
            public final /* synthetic */ void zza(Object obj) {
                ((zzbde) obj).zzdj(zzbddVar);
            }
        });
    }
}
