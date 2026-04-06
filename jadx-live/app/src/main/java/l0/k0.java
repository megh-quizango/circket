package l0;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements j0.g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f1.m f2509j = new f1.m(50);
    public final m0.b b;
    public final j0.g c;
    public final j0.g d;
    public final int e;
    public final int f;
    public final Class g;
    public final j0.j h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0.n f2510i;

    public k0(m0.b bVar, j0.g gVar, j0.g gVar2, int i10, int i11, j0.n nVar, Class cls, j0.j jVar) {
        this.b = bVar;
        this.c = gVar;
        this.d = gVar2;
        this.e = i10;
        this.f = i11;
        this.f2510i = nVar;
        this.g = cls;
        this.h = jVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        Object objE;
        m0.k kVar = (m0.k) this.b;
        synchronized (kVar) {
            m0.j jVar = kVar.b;
            m0.m mVarE = (m0.m) ((ArrayDeque) jVar.b).poll();
            if (mVarE == null) {
                mVarE = jVar.e();
            }
            m0.i iVar = (m0.i) mVarE;
            iVar.b = 8;
            iVar.c = byte[].class;
            objE = kVar.e(iVar, byte[].class);
        }
        byte[] bArr = (byte[]) objE;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        j0.n nVar = this.f2510i;
        if (nVar != null) {
            nVar.b(messageDigest);
        }
        this.h.b(messageDigest);
        f1.m mVar = f2509j;
        Class cls = this.g;
        byte[] bytes = (byte[]) mVar.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(j0.g.f2363a);
            mVar.d(cls, bytes);
        }
        messageDigest.update(bytes);
        ((m0.k) this.b).g(bArr);
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.f == k0Var.f && this.e == k0Var.e && f1.q.b(this.f2510i, k0Var.f2510i) && this.g.equals(k0Var.g) && this.c.equals(k0Var.c) && this.d.equals(k0Var.d) && this.h.equals(k0Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        j0.n nVar = this.f2510i;
        if (nVar != null) {
            iHashCode = (iHashCode * 31) + nVar.hashCode();
        }
        return this.h.b.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.f2510i + "', options=" + this.h + '}';
    }
}
