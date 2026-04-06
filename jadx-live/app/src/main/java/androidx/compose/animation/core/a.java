package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Easing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f234a;

    public /* synthetic */ a(int i10) {
        this.f234a = i10;
    }

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        switch (this.f234a) {
            case 0:
                return EasingFunctionsKt.EaseInElastic$lambda$0(f);
            case 1:
                return EasingFunctionsKt.EaseOutElastic$lambda$1(f);
            case 2:
                return EasingFunctionsKt.EaseInOutElastic$lambda$2(f);
            case 3:
                return EasingFunctionsKt.EaseOutBounce$lambda$3(f);
            case 4:
                return EasingFunctionsKt.EaseInBounce$lambda$4(f);
            case 5:
                return EasingFunctionsKt.EaseInOutBounce$lambda$5(f);
            default:
                return EasingKt.LinearEasing$lambda$0(f);
        }
    }
}
