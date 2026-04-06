package androidx.activity.compose;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@k9.e(c = "androidx.activity.compose.ComposePredictiveBackHandler$currentOnBack$1", f = "PredictiveBackHandler.kt", l = {}, m = "invokeSuspend", v = 1)
public final class ComposePredictiveBackHandler$currentOnBack$1 extends k9.j implements s9.e {
    int label;

    public ComposePredictiveBackHandler$currentOnBack$1(i9.e<? super ComposePredictiveBackHandler$currentOnBack$1> eVar) {
        super(2, eVar);
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new ComposePredictiveBackHandler$currentOnBack$1(eVar);
    }

    @Override // s9.e
    public final Object invoke(ha.j jVar, i9.e<? super r0> eVar) {
        return ((ComposePredictiveBackHandler$currentOnBack$1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        com.bumptech.glide.d.p0(obj);
        return r0.f1833a;
    }
}
