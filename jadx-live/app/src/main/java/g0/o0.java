package g0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzax;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjr;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements ServiceConnection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2080j;
    public final /* synthetic */ Object k;

    public /* synthetic */ o0(Object obj, int i10) {
        this.f2080j = i10;
        this.k = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f2080j) {
            case 0:
                zzc.zzn("BillingClientTesting", "Billing Override Service connected.");
                p0 p0Var = (p0) this.k;
                p0Var.C = zzax.zzb(iBinder);
                p0Var.B = 2;
                int i10 = q0.f2083a;
                zzja zzjaVarC = q0.c(26, zzjk.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(zzjaVarC, "ApiSuccess should not be null");
                d0.c cVar = p0Var.h;
                cVar.getClass();
                try {
                    cVar.x(zzjaVarC, (zzjr) cVar.k);
                } catch (Throwable th) {
                    zzc.zzp("BillingLogger", "Unable to log.", th);
                    return;
                }
                break;
            default:
                l3.n nVar = (l3.n) this.k;
                nVar.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                nVar.a().post(new k3.f(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f2080j) {
            case 0:
                zzc.zzo("BillingClientTesting", "Billing Override Service disconnected.");
                p0 p0Var = (p0) this.k;
                p0Var.C = null;
                p0Var.B = 0;
                break;
            default:
                l3.n nVar = (l3.n) this.k;
                nVar.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                nVar.a().post(new l3.l(this, 1));
                break;
        }
    }
}
