package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g0 extends h implements z9.q {
    private final boolean syntheticJavaProperty;

    public g0() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.h
    public z9.b compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            return getOwner().equals(g0Var.getOwner()) && getName().equals(g0Var.getName()) && getSignature().equals(g0Var.getSignature()) && s.b(getBoundReceiver(), g0Var.getBoundReceiver());
        }
        if (obj instanceof z9.q) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // z9.q
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // z9.q
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        z9.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.h
    public z9.q getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (z9.q) super.getReflected();
    }

    public g0(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public g0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
