package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.SlotWriter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.DropUnlessLifecycleKt;
import java.util.List;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.connection.ConnectPlan;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f255j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f255j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f255j) {
            case 0:
                return OperationKt.attachComposeStackTrace$lambda$1((Anchor) this.k, (SlotWriter) this.l, (OperationErrorContext) this.m);
            case 1:
                return DropUnlessLifecycleKt.dropUnlessStateIsAtLeast$lambda$1$0((LifecycleOwner) this.k, (Lifecycle.State) this.l, (s9.a) this.m);
            case 2:
                return CertificatePinner.check$lambda$0((CertificatePinner) this.k, (List) this.l, (String) this.m);
            default:
                return ConnectPlan.connectTls$lambda$0((CertificatePinner) this.k, (Handshake) this.l, (Address) this.m);
        }
    }
}
