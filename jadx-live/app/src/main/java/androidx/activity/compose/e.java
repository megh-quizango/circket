package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f177j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f177j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f177j) {
            case 0:
                return BackHandlerKt.BackHandler$lambda$5$0((BackHandlerDispatcherCompat) this.k, (ComposeBackHandler) this.l, (DisposableEffectScope) obj);
            case 1:
                return BackHandlerKt.BackHandler$lambda$7$0((BackHandlerDispatcherCompat) this.k, (ComposeBackHandler) this.l, (LifecycleStartStopEffectScope) obj);
            default:
                return ReportDrawnKt.ReportDrawnWhen$lambda$1$0((FullyDrawnReporter) this.k, (s9.a) this.l, (DisposableEffectScope) obj);
        }
    }
}
