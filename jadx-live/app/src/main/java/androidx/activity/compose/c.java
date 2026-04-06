package androidx.activity.compose;

import kotlin.jvm.internal.h0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f175j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ d9.h l;

    public /* synthetic */ c(Object obj, d9.h hVar, int i10) {
        this.f175j = i10;
        this.k = obj;
        this.l = hVar;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f175j) {
            case 0:
                return BackHandlerKt.BackHandler$lambda$3$0((ComposeBackHandler) this.k, (s9.a) this.l);
            case 1:
                return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$3$0((ComposePredictiveBackHandler) this.k, (s9.e) this.l);
            default:
                return ReportDrawnComposition.observeReporter$lambda$0((h0) this.k, (s9.a) this.l);
        }
    }
}
