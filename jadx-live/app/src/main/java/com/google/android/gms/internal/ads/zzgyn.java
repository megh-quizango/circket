package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzgyn extends zzgzf implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    f0 zza;
    Object zzb;

    public zzgyn(f0 f0Var, Object obj) {
        f0Var.getClass();
        this.zza = f0Var;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (f0Var == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (f0Var.isCancelled()) {
            zzk(f0Var);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzgzo.zzs(f0Var));
                this.zzb = null;
                zze(objZzf);
            } catch (Throwable th) {
                try {
                    zzhag.zza(th);
                    zzb(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzb(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e10) {
            zzb(e10.getCause());
        } catch (Exception e11) {
            zzb(e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyh
    public final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgyh
    public final String zzd() {
        String strN;
        f0 f0Var = this.zza;
        Object obj = this.zzb;
        String strZzd = super.zzd();
        if (f0Var != null) {
            String string = f0Var.toString();
            strN = androidx.compose.ui.graphics.vector.a.n(new StringBuilder(string.length() + 16), "inputFuture=[", string, "], ");
        } else {
            strN = "";
        }
        if (obj == null) {
            if (strZzd != null) {
                return strN.concat(strZzd);
            }
            return null;
        }
        int length = strN.length();
        String string2 = obj.toString();
        return androidx.compose.ui.graphics.vector.a.o(new StringBuilder(string2.length() + length + 10 + 1), strN, "function=[", string2, "]");
    }

    public abstract void zze(Object obj);

    public abstract Object zzf(Object obj, Object obj2) throws Exception;
}
