package g0;

import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzcv;
import com.google.android.gms.internal.play_billing.zzjd;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements zzcv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2064a;
    public final Object b;
    public final Object c;
    public final Object d;

    public f0(int i10, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f2064a = i10;
        this.d = str;
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcv
    public void zza(Throwable th) {
        p0 p0Var = (p0) this.d;
        if (th instanceof TimeoutException) {
            p0Var.E(28, zzjd.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, s0.f2089q);
            zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            p0Var.E(28, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, s0.f2089q);
            zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzcv
    public void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        p0 p0Var = (p0) this.d;
        if (iIntValue <= 0) {
            ((Runnable) this.c).run();
            return;
        }
        int iIntValue2 = num.intValue();
        p0Var.getClass();
        h hVarA = s0.a(iIntValue2, "Billing override value was set by a license tester.");
        p0Var.E(this.f2064a, zzjd.LICENSE_TESTER_BILLING_OVERRIDE, hVarA);
        ((Consumer) this.b).accept(hVarA);
    }

    public f0(p0 p0Var, int i10, Consumer consumer, Runnable runnable) {
        this.f2064a = i10;
        this.b = consumer;
        this.c = runnable;
        this.d = p0Var;
    }
}
