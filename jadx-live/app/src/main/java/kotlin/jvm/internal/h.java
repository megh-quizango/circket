package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements z9.b, Serializable {
    public static final Object NO_RECEIVER = g.f2473j;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient z9.b reflected;
    private final String signature;

    public h() {
        this(NO_RECEIVER);
    }

    @Override // z9.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // z9.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public z9.b compute() {
        z9.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        z9.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public abstract z9.b computeReflected();

    @Override // z9.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // z9.b
    public String getName() {
        return this.name;
    }

    public z9.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return m0.a(cls);
        }
        m0.f2481a.getClass();
        return new z(cls, "");
    }

    @Override // z9.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public z9.b getReflected() {
        z9.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new r9.a();
    }

    @Override // z9.b
    public z9.r getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // z9.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // z9.b
    public z9.s getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // z9.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // z9.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // z9.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // z9.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public h(Object obj) {
        this(obj, null, null, null, false);
    }

    public h(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
