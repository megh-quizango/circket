package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerCompat;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f176j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ BackHandlerCompat l;

    public /* synthetic */ d(BackHandlerCompat backHandlerCompat, boolean z10, int i10) {
        this.f176j = i10;
        this.l = backHandlerCompat;
        this.k = z10;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f176j) {
            case 0:
                return BackHandlerKt.BackHandler$lambda$4$0((ComposeBackHandler) this.l, this.k, (LifecycleStartStopEffectScope) obj);
            default:
                return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$4$0((ComposePredictiveBackHandler) this.l, this.k, (LifecycleStartStopEffectScope) obj);
        }
    }
}
