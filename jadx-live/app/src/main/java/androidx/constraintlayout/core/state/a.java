package androidx.constraintlayout.core.state;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Interpolator, ObjectConstructor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f452j;
    public final /* synthetic */ String k;

    public /* synthetic */ a(String str, int i10) {
        this.f452j = i10;
        this.k = str;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f452j) {
            case 1:
                return ConstructorConstructor.lambda$newUnsafeAllocator$20(this.k);
            case 2:
                return ConstructorConstructor.lambda$newDefaultConstructor$7(this.k);
            case 3:
                return ConstructorConstructor.lambda$newDefaultConstructor$8(this.k);
            case 4:
                return ConstructorConstructor.lambda$get$2(this.k);
            case 5:
                return ConstructorConstructor.lambda$get$3(this.k);
            default:
                return ConstructorConstructor.lambda$get$4(this.k);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.lambda$getInterpolator$0(this.k, f);
    }
}
