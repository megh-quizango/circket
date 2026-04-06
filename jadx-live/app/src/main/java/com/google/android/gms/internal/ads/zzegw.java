package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzegw extends zzbzg {
    private final Context zza;
    private final zzgzy zzb;
    private final zzehe zzc;
    private final zzcqi zzd;
    private final ArrayDeque zze;
    private final zzfor zzf;
    private final zzcac zzg;

    public zzegw(Context context, zzgzy zzgzyVar, zzcac zzcacVar, zzcqi zzcqiVar, zzehe zzeheVar, ArrayDeque arrayDeque, zzehb zzehbVar, zzfor zzforVar) {
        zzbhe.zza(context);
        this.zza = context;
        this.zzb = zzgzyVar;
        this.zzg = zzcacVar;
        this.zzc = zzeheVar;
        this.zzd = zzcqiVar;
        this.zze = arrayDeque;
        this.zzf = zzforVar;
    }

    private static f0 zzm(final zzbzu zzbzuVar, zzfnu zzfnuVar, final zzfbz zzfbzVar) {
        zzgyw zzgywVar = new zzgyw() { // from class: com.google.android.gms.internal.ads.zzegk
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return zzfbzVar.zzc().zza(com.google.android.gms.ads.internal.client.zzbb.zza().zzm((Bundle) obj), zzbzuVar.zzm, false);
            }
        };
        return zzfnuVar.zza(zzfno.GMS_SIGNALS, zzgzo.zza(zzbzuVar.zza)).zzc(zzgywVar).zzb(zzegl.zza).zzi();
    }

    private static f0 zzn(f0 f0Var, zzfnu zzfnuVar, zzbsz zzbszVar, zzfoo zzfooVar, zzfoe zzfoeVar) {
        zzbsp zzbspVarZza = zzbszVar.zza("AFMA_getAdDictionary", zzbsw.zza, zzegq.zza);
        zzfon.zzb(f0Var, zzfoeVar);
        zzfnb zzfnbVarZzi = zzfnuVar.zza(zzfno.BUILD_URL, f0Var).zzc(zzbspVarZza).zzi();
        zzfon.zzf(zzfnbVarZzi, zzfooVar, zzfoeVar);
        return zzfnbVarZzi;
    }

    private final void zzo(f0 f0Var, zzbzl zzbzlVar, zzbzu zzbzuVar) {
        zzgzo.zzr(zzgzo.zzj(f0Var, new zzgyw(this) { // from class: com.google.android.gms.internal.ads.zzego
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return zzgzo.zza(zzfkl.zza((InputStream) obj));
            }
        }, zzcei.zza), new zzegh(this, zzbzuVar, zzbzlVar), zzcei.zzg);
    }

    private final synchronized void zzp() {
        int iIntValue = ((Long) zzbjl.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private final synchronized void zzq(zzegr zzegrVar) {
        zzp();
        this.zze.addLast(zzegrVar);
    }

    @Nullable
    private final synchronized zzegr zzr(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzegr zzegrVar = (zzegr) it.next();
            if (zzegrVar.zzc.equals(str)) {
                it.remove();
                return zzegrVar;
            }
        }
        return null;
    }

    public final f0 zzb(final zzbzu zzbzuVar, int i10) {
        zzegr zzegrVarZzr;
        zzfnb zzfnbVarZzi;
        zzbsq zzbsqVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbsz zzbszVarZza = zzbsqVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfbz zzfbzVarZzy = this.zzd.zzy(zzbzuVar, i10);
        zzbsp zzbspVarZza = zzbszVarZza.zza("google.afma.response.normalize", zzegt.zzd, zzbsw.zzb);
        if (((Boolean) zzbjl.zza.zze()).booleanValue()) {
            zzegrVarZzr = zzr(zzbzuVar.zzh);
            if (zzegrVarZzr == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzbzuVar.zzj;
            zzegrVarZzr = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzegr zzegrVar = zzegrVarZzr;
        zzfoe zzfoeVarZzn = zzegrVar == null ? zzfoe.zzn(context, 9) : zzegrVar.zzd;
        zzfoo zzfooVarZzf = zzfbzVarZzy.zzf();
        zzfooVarZzf.zzb(zzbzuVar.zza.getStringArrayList("ad_types"));
        zzehd zzehdVar = new zzehd(zzbzuVar.zzg, zzfooVarZzf, zzfoeVarZzn);
        zzeha zzehaVar = new zzeha(context, zzbzuVar.zzb.afmaVersion, this.zzg, i10, null);
        zzfnu zzfnuVarZze = zzfbzVarZzy.zze();
        zzfoe zzfoeVarZzn2 = zzfoe.zzn(context, 11);
        if (zzegrVar == null) {
            final f0 f0VarZzm = zzm(zzbzuVar, zzfnuVarZze, zzfbzVarZzy);
            final f0 f0VarZzn = zzn(f0VarZzm, zzfnuVarZze, zzbszVarZza, zzfooVarZzf, zzfoeVarZzn);
            zzfoe zzfoeVarZzn3 = zzfoe.zzn(context, 10);
            final zzfnb zzfnbVarZzi2 = zzfnuVarZze.zzb(zzfno.HTTP, f0VarZzn, f0VarZzm).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzegp
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    zzbzw zzbzwVar = (zzbzw) f0VarZzn.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcK)).booleanValue() && (bundle = zzbzuVar.zzm) != null) {
                        bundle.putLong(zzdxh.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzbzwVar.zzj());
                        bundle.putLong(zzdxh.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzbzwVar.zzk());
                    }
                    return new zzehc((JSONObject) f0VarZzm.get(), zzbzwVar);
                }
            }).zzb(zzehdVar).zzb(zzfon.zzc(zzfoeVarZzn3)).zzb(zzehaVar).zzi();
            zzfon.zzd(zzfnbVarZzi2, zzfooVarZzf, zzfoeVarZzn3);
            zzfon.zzb(zzfnbVarZzi2, zzfoeVarZzn2);
            zzfnbVarZzi = zzfnuVarZze.zzb(zzfno.PRE_PROCESS, f0VarZzm, f0VarZzn, zzfnbVarZzi2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzegi
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcK)).booleanValue() && (bundle = zzbzuVar.zzm) != null) {
                        com.google.android.gms.ads.internal.client.a.m(bundle, zzdxh.HTTP_RESPONSE_READY.zza());
                    }
                    return new zzegt((zzegz) zzfnbVarZzi2.get(), (JSONObject) f0VarZzm.get(), (zzbzw) f0VarZzn.get());
                }
            }).zzc(zzbspVarZza).zzi();
        } else {
            zzehc zzehcVar = new zzehc(zzegrVar.zzb, zzegrVar.zza);
            zzfoe zzfoeVarZzn4 = zzfoe.zzn(context, 10);
            final zzfnb zzfnbVarZzi3 = zzfnuVarZze.zza(zzfno.HTTP, zzgzo.zza(zzehcVar)).zzb(zzehdVar).zzb(zzfon.zzc(zzfoeVarZzn4)).zzb(zzehaVar).zzi();
            zzfon.zzd(zzfnbVarZzi3, zzfooVarZzf, zzfoeVarZzn4);
            final f0 f0VarZza = zzgzo.zza(zzegrVar);
            zzfon.zzb(zzfnbVarZzi3, zzfoeVarZzn2);
            zzfnbVarZzi = zzfnuVarZze.zzb(zzfno.PRE_PROCESS, zzfnbVarZzi3, f0VarZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzegj
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzegz zzegzVar = (zzegz) zzfnbVarZzi3.get();
                    f0 f0Var = f0VarZza;
                    return new zzegt(zzegzVar, ((zzegr) f0Var.get()).zzb, ((zzegr) f0Var.get()).zza);
                }
            }).zzc(zzbspVarZza).zzi();
        }
        zzfon.zzd(zzfnbVarZzi, zzfooVarZzf, zzfoeVarZzn2);
        return zzfnbVarZzi;
    }

    public final f0 zzc(final zzbzu zzbzuVar, int i10) {
        if (!((Boolean) zzbjl.zza.zze()).booleanValue()) {
            return zzgzo.zzc(new Exception("Split request is disabled."));
        }
        zzflg zzflgVar = zzbzuVar.zzi;
        if (zzflgVar == null) {
            return zzgzo.zzc(new Exception("Pool configuration missing from request."));
        }
        if (zzflgVar.zzc == 0 || zzflgVar.zzd == 0) {
            return zzgzo.zzc(new Exception("Caching is disabled."));
        }
        Context context = this.zza;
        zzbsz zzbszVarZza = com.google.android.gms.ads.internal.zzt.zzr().zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzfbz zzfbzVarZzy = this.zzd.zzy(zzbzuVar, i10);
        zzfnu zzfnuVarZze = zzfbzVarZzy.zze();
        final f0 f0VarZzm = zzm(zzbzuVar, zzfnuVarZze, zzfbzVarZzy);
        zzfoo zzfooVarZzf = zzfbzVarZzy.zzf();
        final zzfoe zzfoeVarZzn = zzfoe.zzn(context, 9);
        final f0 f0VarZzn = zzn(f0VarZzm, zzfnuVarZze, zzbszVarZza, zzfooVarZzf, zzfoeVarZzn);
        return zzfnuVarZze.zzb(zzfno.GET_URL_AND_CACHE_KEY, f0VarZzm, f0VarZzn).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzegm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzl(f0VarZzn, f0VarZzm, zzbzuVar, zzfoeVarZzn);
            }
        }).zzi();
    }

    public final f0 zzd(String str) {
        if (((Boolean) zzbjl.zza.zze()).booleanValue()) {
            return zzr(str) == null ? zzgzo.zzc(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzgzo.zza(new zzegg(this));
        }
        return zzgzo.zzc(new Exception("Split request is disabled."));
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zze(zzbzu zzbzuVar, zzbzl zzbzlVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcK)).booleanValue() && (bundle = zzbzuVar.zzm) != null) {
            com.google.android.gms.ads.internal.client.a.m(bundle, zzdxh.SERVICE_CONNECTED.zza());
        }
        f0 f0VarZzb = zzb(zzbzuVar, Binder.getCallingUid());
        zzo(f0VarZzb, zzbzlVar, zzbzuVar);
        if (((Boolean) zzbje.zzi.zze()).booleanValue()) {
            final zzehe zzeheVar = this.zzc;
            Objects.requireNonNull(zzeheVar);
            f0VarZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeheVar.zza();
                }
            }, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(zzbzu zzbzuVar, zzbzl zzbzlVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcK)).booleanValue() && (bundle = zzbzuVar.zzm) != null) {
            com.google.android.gms.ads.internal.client.a.m(bundle, zzdxh.SERVICE_CONNECTED.zza());
        }
        zzo(zzk(zzbzuVar, Binder.getCallingUid()), zzbzlVar, zzbzuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg(zzbzu zzbzuVar, zzbzl zzbzlVar) {
        zzo(zzc(zzbzuVar, Binder.getCallingUid()), zzbzlVar, zzbzuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzh(String str, zzbzl zzbzlVar) {
        zzo(zzd(str), zzbzlVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzi(String str) throws RemoteException {
        int callingUid = Binder.getCallingUid();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzpz)).booleanValue()) {
            String str2 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzpA);
            if (str2.isEmpty()) {
                return;
            }
            Iterable<String> iterableZzd = zzgrr.zza(zzgqq.zzc(',')).zzd(str2);
            com.google.android.gms.ads.internal.util.zze.zza("AdRequestServiceImpl: Preconnecting");
            for (String str3 : iterableZzd) {
                Context context = this.zza;
                zzeha zzehaVar = new zzeha(context, str, this.zzg, callingUid, "HEAD");
                HashMap map = new HashMap();
                map.put("User-Agent", com.google.android.gms.ads.internal.zzt.zzc().zze(context, str));
                try {
                    zzegz zzegzVarZzb = zzehaVar.zza(new zzegy(str3, 30000, map, new byte[0], "", false));
                    if (zzegzVarZzb.zza != 200) {
                        int i10 = zzegzVarZzb.zza;
                        StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 32);
                        sb.append("Unexpected preconnect response: ");
                        sb.append(i10);
                        throw new RemoteException(sb.toString());
                    }
                } catch (Exception e) {
                    throw new RemoteException(e.getMessage());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzj(zzbzd zzbzdVar, zzbzm zzbzmVar) {
        if (((Boolean) zzbjt.zza.zze()).booleanValue()) {
            this.zzd.zzF();
            String str = zzbzdVar.zza;
            zzgzo.zzr(zzgzo.zza(null), new zzegf(this, zzbzmVar, zzbzdVar), zzcei.zzg);
        } else {
            try {
                zzbzmVar.zze("", zzbzdVar);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
            }
        }
    }

    public final f0 zzk(final zzbzu zzbzuVar, int i10) {
        zzbsq zzbsqVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbsz zzbszVarZza = zzbsqVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbjr.zza.zze()).booleanValue()) {
            return zzgzo.zzc(new Exception("Signal collection disabled."));
        }
        zzfbz zzfbzVarZzy = this.zzd.zzy(zzbzuVar, i10);
        final zzfba zzfbaVarZzd = zzfbzVarZzy.zzd();
        zzbsp zzbspVarZza = zzbszVarZza.zza("google.afma.request.getSignals", zzbsw.zza, zzbsw.zzb);
        zzfoe zzfoeVarZzn = zzfoe.zzn(context, 22);
        zzfnu zzfnuVarZze = zzfbzVarZzy.zze();
        zzfno zzfnoVar = zzfno.GET_SIGNALS;
        Bundle bundle = zzbzuVar.zza;
        zzfnb zzfnbVarZzi = zzfnuVarZze.zza(zzfnoVar, zzgzo.zza(bundle)).zzb(zzfon.zzc(zzfoeVarZzn)).zzc(new zzgyw() { // from class: com.google.android.gms.internal.ads.zzegn
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) throws JSONException {
                return zzfbaVarZzd.zza(com.google.android.gms.ads.internal.client.zzbb.zza().zzm((Bundle) obj), zzbzuVar.zzm, false);
            }
        }).zzj(zzfno.JS_SIGNALS).zzc(zzbspVarZza).zzi();
        zzfoo zzfooVarZzf = zzfbzVarZzy.zzf();
        zzfooVarZzf.zzb(bundle.getStringArrayList("ad_types"));
        zzfooVarZzf.zzd(bundle.getBundle("extras"));
        zzfon.zze(zzfnbVarZzi, zzfooVarZzf, zzfoeVarZzn);
        if (((Boolean) zzbje.zzj.zze()).booleanValue()) {
            final zzehe zzeheVar = this.zzc;
            Objects.requireNonNull(zzeheVar);
            zzfnbVarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeheVar.zza();
                }
            }, this.zzb);
        }
        return zzfnbVarZzi;
    }

    public final /* synthetic */ InputStream zzl(f0 f0Var, f0 f0Var2, zzbzu zzbzuVar, zzfoe zzfoeVar) {
        String strZzi = ((zzbzw) f0Var.get()).zzi();
        zzq(new zzegr((zzbzw) f0Var.get(), (JSONObject) f0Var2.get(), zzbzuVar.zzh, strZzi, zzfoeVar));
        return new ByteArrayInputStream(strZzi.getBytes(StandardCharsets.UTF_8));
    }
}
