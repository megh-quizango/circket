package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f178j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ BackHandlerCompat l;
    public final /* synthetic */ d9.h m;

    public /* synthetic */ f(BackHandlerCompat backHandlerCompat, boolean z10, d9.h hVar, int i10) {
        this.f178j = i10;
        this.l = backHandlerCompat;
        this.k = z10;
        this.m = hVar;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f178j) {
            case 0:
                return BackHandlerKt.BackHandler$lambda$6$0((ComposeBackHandler) this.l, this.k, (s9.a) this.m);
            default:
                return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$6$0((ComposePredictiveBackHandler) this.l, this.k, (s9.e) this.m);
        }
    }
}
