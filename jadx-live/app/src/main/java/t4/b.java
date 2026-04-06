package t4;

import android.content.Intent;
import com.onesignal.NotificationOpenedActivityHMS;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends j implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3661j;
    public final /* synthetic */ l0 k;
    public final /* synthetic */ NotificationOpenedActivityHMS l;
    public final /* synthetic */ Intent m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l0 l0Var, NotificationOpenedActivityHMS notificationOpenedActivityHMS, Intent intent, e eVar) {
        super(1, eVar);
        this.k = l0Var;
        this.l = notificationOpenedActivityHMS;
        this.m = intent;
    }

    @Override // k9.a
    public final e create(e eVar) {
        return new b(this.k, this.l, this.m, eVar);
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        return ((b) create((e) obj)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.f3661j;
        if (i10 == 0) {
            com.bumptech.glide.d.p0(obj);
            f7.b bVar = (f7.b) this.k.f2480j;
            this.f3661j = 1;
            if (bVar.handleHMSNotificationOpenIntent(this.l, this.m, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
        }
        return r0.f1833a;
    }
}
