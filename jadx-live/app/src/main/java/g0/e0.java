package g0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zzao;
import com.google.android.gms.internal.play_billing.zzap;
import com.google.android.gms.internal.play_billing.zzbl;
import com.google.android.gms.internal.play_billing.zzbo;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjb;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjf;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzkf;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.gms.internal.play_billing.zzkl;
import com.google.android.gms.internal.play_billing.zzkn;
import com.google.android.gms.internal.play_billing.zzkr;
import com.google.android.gms.internal.play_billing.zzks;
import com.google.android.gms.internal.play_billing.zzku;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements ServiceConnection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a4.g f2062j;
    public final zzbl k;
    public final zzbl l;
    public final int m;
    public final /* synthetic */ e n;

    public /* synthetic */ e0(e eVar, a4.g gVar, int i10) {
        this.n = eVar;
        zzbo zzboVar = eVar.f2061z;
        this.k = zzbl.zzc(zzboVar);
        this.l = zzbl.zzc(zzboVar);
        this.f2062j = gVar;
        this.m = i10;
    }

    public final Long a(boolean z10) {
        try {
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th);
        }
        if (z10) {
            synchronized (this.n.f2049a) {
                try {
                    zzbl zzblVar = this.k;
                    if (!zzblVar.zzg()) {
                        return null;
                    }
                    zzblVar.zzf();
                    return Long.valueOf(zzblVar.zza(TimeUnit.MILLISECONDS));
                } finally {
                }
            }
        }
        synchronized (this.n.f2049a) {
            try {
                zzbl zzblVar2 = this.l;
                if (!zzblVar2.zzg()) {
                    return null;
                }
                zzblVar2.zzf();
                return Long.valueOf(zzblVar2.zza(TimeUnit.MILLISECONDS));
            } finally {
            }
        }
        zzc.zzp("BillingClient", "Exception getting connection establishment duration.", th);
        return null;
    }

    public final void b(h hVar, zzjd zzjdVar, String str, boolean z10) {
        try {
            zzjb zzjbVarZza = zzjf.zza();
            zzjbVarZza.zzp(hVar.f2067a);
            zzjbVarZza.zzb(hVar.c);
            zzjbVarZza.zze(zzjdVar);
            zzjbVarZza.zzc(0);
            if (str != null) {
                zzjbVarZza.zza(str);
            }
            Long lA = a(z10);
            e eVar = this.n;
            if (!z10) {
                zzkl zzklVarZza = zzkn.zza();
                zzklVarZza.zza(zzjbVarZza);
                if (lA != null) {
                    zzklVarZza.zzb(lA.longValue());
                }
                eVar.h.v((zzkn) zzklVarZza.zzi());
                return;
            }
            zzks zzksVarZza = zzku.zza();
            int i10 = this.m;
            zzksVarZza.zza(i10 > 0);
            zzksVarZza.zzb(i10);
            zzksVarZza.zzd(0);
            if (lA != null) {
                zzksVarZza.zzc(lA.longValue());
            }
            zziu zziuVarZza = zziw.zza();
            zziuVarZza.zzb(zzjbVarZza);
            zziuVarZza.zzp(6);
            zziuVarZza.zze(zzksVarZza);
            eVar.o((zziw) zziuVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(h hVar) {
        e eVar = this.n;
        synchronized (eVar.f2049a) {
            try {
                if (eVar.b == 3) {
                    return;
                }
                try {
                    this.f2062j.e(hVar);
                } catch (Throwable th) {
                    zzc.zzp("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z10;
        boolean z11;
        zzc.zzo("BillingClient", "Billing service died.");
        try {
            e eVar = this.n;
            synchronized (eVar.f2049a) {
                z10 = true;
                z11 = eVar.b == 1;
            }
            if (z11) {
                d0.c cVar = eVar.h;
                zziu zziuVarZza = zziw.zza();
                zziuVarZza.zzp(6);
                zzjb zzjbVarZza = zzjf.zza();
                zzjbVarZza.zze(zzjd.BINDING_DIED);
                zziuVarZza.zzb(zzjbVarZza);
                zzks zzksVarZza = zzku.zza();
                int i10 = this.m;
                if (i10 <= 0) {
                    z10 = false;
                }
                zzksVarZza.zza(z10);
                zzksVarZza.zzb(i10);
                zziuVarZza.zze(zzksVarZza);
                cVar.r((zziw) zziuVarZza.zzi());
            } else {
                d0.c cVar2 = eVar.h;
                zzji zzjiVarZzb = zzji.zzb();
                cVar2.getClass();
                try {
                    zzkf zzkfVarZza = zzkh.zza();
                    zzkfVarZza.zzd((zzjr) cVar2.k);
                    zzkfVarZza.zzc(zzjiVarZzb);
                    ((u0) cVar2.l).b((zzkh) zzkfVarZza.zzi());
                } catch (Throwable th) {
                    zzc.zzp("BillingLogger", "Unable to log.", th);
                }
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
        e eVar2 = this.n;
        synchronized (eVar2.f2049a) {
            if (eVar2.b != 3 && eVar2.b != 0) {
                eVar2.r(0);
                eVar2.t();
                try {
                    this.f2062j.c();
                } catch (Throwable th3) {
                    zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzc.zzn("BillingClient", "Billing service connected.");
        e eVar = this.n;
        synchronized (eVar.f2049a) {
            try {
                if (eVar.b == 3) {
                    return;
                }
                eVar.f2050i = zzao.zzt(iBinder);
                if (e.f(new Callable() { // from class: g0.c0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundle;
                        zzap zzapVar;
                        e0 e0Var = this.f2047j;
                        e eVar2 = e0Var.n;
                        synchronized (eVar2.f2049a) {
                            try {
                                if (eVar2.b == 3) {
                                    return null;
                                }
                                boolean z10 = eVar2.b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    bundle.putString("accountName", null);
                                    zzc.zzc(bundle, eVar2.c, eVar2.d, eVar2.f2060y.longValue());
                                }
                                zzjd zzjdVar = zzjd.REASON_UNSPECIFIED;
                                synchronized (eVar2.f2049a) {
                                    zzapVar = eVar2.f2050i;
                                }
                                if (zzapVar == null) {
                                    e eVar3 = e0Var.n;
                                    eVar3.r(0);
                                    int i10 = e0Var.m;
                                    zzjd zzjdVar2 = zzjd.SERVICE_RESET_TO_NULL;
                                    h hVar = s0.f2087i;
                                    eVar3.q(i10, zzjdVar2, hVar);
                                    e0Var.c(hVar);
                                    return null;
                                }
                                e eVar4 = e0Var.n;
                                String packageName = eVar4.g.getPackageName();
                                int iZzb = 3;
                                int i11 = 27;
                                while (true) {
                                    if (i11 < 3) {
                                        i11 = 0;
                                        break;
                                    }
                                    try {
                                        zzc.zzn("BillingClient", "trying subs apiVersion: " + i11);
                                        iZzb = bundle == null ? zzapVar.zzb(i11, packageName, "subs") : zzapVar.zzc(i11, packageName, "subs", bundle);
                                        if (iZzb == 0) {
                                            zzc.zzn("BillingClient", "highestLevelSupportedForSubs: " + i11);
                                            break;
                                        }
                                        i11--;
                                    } catch (Exception e) {
                                        zzc.zzp("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z11 = e instanceof DeadObjectException;
                                        zzjd zzjdVar3 = z11 ? zzjd.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION : e instanceof RemoteException ? zzjd.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION : e instanceof SecurityException ? zzjd.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzjd.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                        String strA = zzjdVar3.equals(zzjd.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? q0.a(e) : null;
                                        e0Var.n.r(0);
                                        e0Var.b(z11 ? s0.f2087i : s0.g, zzjdVar3, strA, z10);
                                        e0Var.c(z11 ? s0.f2087i : s0.g);
                                    }
                                }
                                eVar4.k = i11 >= 3;
                                if (i11 < 3) {
                                    zzjdVar = zzjd.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    zzc.zzn("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                int i12 = 27;
                                while (true) {
                                    if (i12 < 3) {
                                        break;
                                    }
                                    zzc.zzn("BillingClient", "trying inapp apiVersion: " + i12);
                                    iZzb = bundle == null ? zzapVar.zzb(i12, packageName, "inapp") : zzapVar.zzc(i12, packageName, "inapp", bundle);
                                    if (iZzb == 0) {
                                        eVar4.l = i12;
                                        zzc.zzn("BillingClient", "mHighestLevelSupportedForInApp: " + i12);
                                        break;
                                    }
                                    i12--;
                                }
                                int i13 = eVar4.l;
                                eVar4.l = i13;
                                eVar4.f2056u = i13 >= 21;
                                eVar4.f2055t = i13 >= 20;
                                eVar4.f2054s = i13 >= 19;
                                eVar4.f2053r = i13 >= 17;
                                eVar4.f2052q = i13 >= 16;
                                eVar4.p = i13 >= 15;
                                eVar4.o = i13 >= 14;
                                eVar4.n = i13 >= 9;
                                eVar4.m = i13 >= 6;
                                if (i13 < 3) {
                                    zzjdVar = zzjd.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    zzc.zzo("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                e.j(eVar4, iZzb);
                                if (iZzb != 0) {
                                    h hVar2 = s0.b;
                                    e0Var.b(hVar2, zzjdVar, null, z10);
                                    e0Var.c(hVar2);
                                    return null;
                                }
                                try {
                                    Long lA = e0Var.a(z10);
                                    if (z10) {
                                        zziy zziyVarZza = zzja.zza();
                                        zziyVarZza.zze(6);
                                        zzks zzksVarZza = zzku.zza();
                                        int i14 = e0Var.m;
                                        zzksVarZza.zza(i14 > 0);
                                        zzksVarZza.zzb(i14);
                                        zzksVarZza.zzd(0);
                                        if (lA != null) {
                                            zzksVarZza.zzc(lA.longValue());
                                        }
                                        e eVar5 = e0Var.n;
                                        zziyVarZza.zzd(zzksVarZza);
                                        eVar5.p((zzja) zziyVarZza.zzi());
                                    } else {
                                        zzkl zzklVarZza = zzkn.zza();
                                        zzjb zzjbVarZza = zzjf.zza();
                                        zzjbVarZza.zzp(0);
                                        zzjbVarZza.zzc(0);
                                        zzklVarZza.zza(zzjbVarZza);
                                        if (lA != null) {
                                            zzklVarZza.zzb(lA.longValue());
                                        }
                                        e0Var.n.h.v((zzkn) zzklVarZza.zzi());
                                    }
                                } catch (Throwable th) {
                                    zzc.zzp("BillingClient", "Unable to log.", th);
                                }
                                e0Var.c(s0.h);
                                return null;
                            } finally {
                            }
                        }
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: g0.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        e0 e0Var = this.f2048j;
                        e eVar2 = e0Var.n;
                        eVar2.r(0);
                        zzjd zzjdVar = zzjd.EXECUTE_ASYNC_TIMEOUT;
                        h hVar = s0.f2088j;
                        eVar2.q(e0Var.m, zzjdVar, hVar);
                        e0Var.c(hVar);
                    }
                }, Looper.myLooper() == null ? eVar.e : new Handler(Looper.myLooper()), eVar.e()) == null) {
                    int i10 = this.m;
                    h hVarM = eVar.m();
                    eVar.q(i10, zzjd.MISSING_RESULT_FROM_EXECUTE_ASYNC, hVarM);
                    c(hVarM);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z10;
        boolean z11;
        zzc.zzo("BillingClient", "Billing service disconnected.");
        try {
            e eVar = this.n;
            synchronized (eVar.f2049a) {
                z10 = true;
                z11 = eVar.b == 1;
            }
            if (z11) {
                d0.c cVar = eVar.h;
                zziu zziuVarZza = zziw.zza();
                zziuVarZza.zzp(6);
                zzjb zzjbVarZza = zzjf.zza();
                zzjbVarZza.zze(zzjd.SERVICE_DISCONNECTED);
                zziuVarZza.zzb(zzjbVarZza);
                zzks zzksVarZza = zzku.zza();
                int i10 = this.m;
                if (i10 <= 0) {
                    z10 = false;
                }
                zzksVarZza.zza(z10);
                zzksVarZza.zzb(i10);
                zziuVarZza.zze(zzksVarZza);
                cVar.r((zziw) zziuVarZza.zzi());
            } else {
                d0.c cVar2 = eVar.h;
                zzkr zzkrVarZzb = zzkr.zzb();
                cVar2.getClass();
                if (zzkrVarZzb != null) {
                    try {
                        zzkf zzkfVarZza = zzkh.zza();
                        zzkfVarZza.zzd((zzjr) cVar2.k);
                        zzkfVarZza.zzp(zzkrVarZzb);
                        ((u0) cVar2.l).b((zzkh) zzkfVarZza.zzi());
                    } catch (Throwable th) {
                        zzc.zzp("BillingLogger", "Unable to log.", th);
                    }
                }
            }
        } catch (Throwable th2) {
            zzc.zzp("BillingClient", "Unable to log.", th2);
        }
        e eVar2 = this.n;
        synchronized (eVar2.f2049a) {
            try {
                zzbl zzblVar = this.l;
                zzblVar.zzd();
                zzblVar.zze();
                if (eVar2.b == 3) {
                    return;
                }
                eVar2.r(0);
                try {
                    this.f2062j.c();
                } catch (Throwable th3) {
                    zzc.zzp("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            } finally {
            }
        }
    }
}
