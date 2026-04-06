package k2;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d implements TypeEvaluator {
    public static final d b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2452a = new g();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        g gVar = (g) obj;
        g gVar2 = (g) obj2;
        float f8 = gVar.f2455a;
        float f10 = 1.0f - f;
        float f11 = (gVar2.f2455a * f) + (f8 * f10);
        float f12 = gVar.b;
        float f13 = (gVar2.b * f) + (f12 * f10);
        float f14 = gVar.c;
        float f15 = (f * gVar2.c) + (f10 * f14);
        g gVar3 = this.f2452a;
        gVar3.f2455a = f11;
        gVar3.b = f13;
        gVar3.c = f15;
        return gVar3;
    }
}
