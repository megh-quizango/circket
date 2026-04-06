package g0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzay;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzcx;
import com.google.android.gms.internal.play_billing.zzdc;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzp;
import com.google.android.gms.internal.play_billing.zzr;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends e {
    public final Context A;
    public volatile int B;
    public volatile zzay C;
    public volatile o0 D;
    public volatile ScheduledExecutorService E;

    public p0(b4.c cVar, Context context, c cVar2) {
        super(cVar, context, cVar2);
        this.B = 0;
        this.A = context;
    }

    public final synchronized boolean C() {
        if (this.B == 2 && this.C != null) {
            if (this.D != null) {
                return true;
            }
        }
        return false;
    }

    public final zzdc D(final int i10) {
        if (C()) {
            return zzu.zza(new zzr() { // from class: g0.i0
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(zzp zzpVar) {
                    p0 p0Var = this.f2069a;
                    int i11 = i10;
                    try {
                        if (p0Var.C == null) {
                            throw null;
                        }
                        p0Var.C.zza(p0Var.A.getPackageName(), i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? i11 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW", new n0(zzpVar));
                        return "billingOverrideService.getBillingOverride";
                    } catch (Exception e) {
                        p0Var.E(28, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, s0.f2089q);
                        zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e);
                        zzpVar.zzb(0);
                        return "billingOverrideService.getBillingOverride";
                    }
                }
            });
        }
        zzc.zzo("BillingClientTesting", "Billing Override Service is not ready.");
        E(28, zzjd.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, s0.a(-1, "Billing Override Service connection is disconnected."));
        return zzcx.zza(0);
    }

    public final void E(int i10, zzjd zzjdVar, h hVar) {
        int i11 = q0.f2083a;
        zziw zziwVarB = q0.b(zzjdVar, i10, hVar, null, zzjk.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(zziwVarB, "ApiFailure should not be null");
        this.h.r(zziwVarB);
    }

    public final void F(int i10, Consumer consumer, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        zzdc zzdcVarD = D(i10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.E == null) {
                    this.E = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.E;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzcx.zzc(zzcx.zzb(zzdcVarD, 28500L, timeUnit, scheduledExecutorService), new f0(this, i10, consumer, runnable), e());
    }

    @Override // g0.e
    public final void a(final a aVar, final b bVar) {
        F(3, new Consumer() { // from class: g0.j0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                ((n4.c) bVar).a((h) obj);
            }
        }, new Runnable() { // from class: g0.k0
            @Override // java.lang.Runnable
            public final void run() {
                super/*g0.e*/.a(aVar, bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g0.e
    public final h b(final Activity activity, final g gVar) {
        Consumer consumer = new Consumer() { // from class: g0.l0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f2075j.B((h) obj);
            }
        };
        Callable callable = new Callable() { // from class: g0.m0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*g0.e*/.b(activity, gVar);
            }
        };
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(28, zzjd.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, s0.f2089q);
            zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(28, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, s0.f2089q);
            zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
        }
        if (iIntValue > 0) {
            h hVarA = s0.a(iIntValue, "Billing override value was set by a license tester.");
            E(2, zzjd.LICENSE_TESTER_BILLING_OVERRIDE, hVarA);
            consumer.accept(hVarA);
            return hVarA;
        }
        try {
            return (h) callable.call();
        } catch (Exception e11) {
            zzjd zzjdVar = zzjd.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            h hVar = s0.g;
            E(2, zzjdVar, hVar);
            zzc.zzp("BillingClientTesting", "An internal error occurred.", e11);
            return hVar;
        }
    }

    @Override // g0.e
    public final void c(final p pVar, final l lVar) {
        F(7, new Consumer() { // from class: g0.g0
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                d0.c cVar = new d0.c(4, new ArrayList(), new ArrayList());
                ((n4.c) lVar).b((h) obj, cVar);
            }
        }, new Runnable() { // from class: g0.h0
            @Override // java.lang.Runnable
            public final void run() {
                super/*g0.e*/.c(pVar, lVar);
            }
        });
    }

    @Override // g0.e
    public final void d(a4.g gVar) {
        synchronized (this) {
            int i10 = 0;
            if (C()) {
                zzc.zzn("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i11 = q0.f2083a;
                zzja zzjaVarC = q0.c(26, zzjk.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(zzjaVarC, "ApiSuccess should not be null");
                d0.c cVar = this.h;
                cVar.getClass();
                try {
                    cVar.x(zzjaVarC, (zzjr) cVar.k);
                } catch (Throwable th) {
                    zzc.zzp("BillingLogger", "Unable to log.", th);
                }
            } else if (this.B == 1) {
                zzc.zzo("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            } else if (this.B == 3) {
                zzc.zzo("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                E(26, zzjd.BILLING_CLIENT_CLOSED, s0.a(-1, "Billing Override Service connection is disconnected."));
            } else {
                this.B = 1;
                zzc.zzn("BillingClientTesting", "Starting Billing Override Service setup.");
                this.D = new o0(this, i10);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.A;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                zzjd zzjdVar = zzjd.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    zzjdVar = zzjd.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                            zzc.zzo("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.D, 1)) {
                                zzc.zzn("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                zzjdVar = zzjd.BILLING_SERVICE_BLOCKED;
                                zzc.zzo("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                            }
                        }
                    }
                }
                this.B = 0;
                zzc.zzn("BillingClientTesting", "Billing Override Service unavailable on device.");
                E(26, zzjdVar, s0.a(2, "Billing Override Service unavailable on device."));
            }
        }
        s(gVar, 0);
    }

    public p0(b4.c cVar, Context context, m mVar, c cVar2) {
        super(cVar, context, mVar, cVar2);
        this.B = 0;
        this.A = context;
    }
}
