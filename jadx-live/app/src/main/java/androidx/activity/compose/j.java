package androidx.activity.compose;

import androidx.compose.runtime.CompositionLocalAccessorScope;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f182j;

    public /* synthetic */ j(int i10) {
        this.f182j = i10;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f182j) {
            case 0:
                return ReportDrawnComposition.snapshotStateObserver$lambda$0((s9.a) obj);
            default:
                return LocalActivityKt.LocalActivity$lambda$0((CompositionLocalAccessorScope) obj);
        }
    }
}
