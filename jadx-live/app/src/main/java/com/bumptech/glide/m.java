package com.bumptech.glide;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import s0.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends b1.a {
    public final Context B;
    public final p C;
    public final Class D;
    public final f E;
    public q F;
    public Object G;
    public ArrayList H;
    public m I;
    public m J;
    public final boolean K = true;
    public boolean L;
    public boolean M;

    static {
    }

    public m(c cVar, p pVar, Class cls, Context context) {
        b1.g gVar;
        this.C = pVar;
        this.D = cls;
        this.B = context;
        Map map = pVar.f1025j.l.f;
        q qVar = (q) map.get(cls);
        if (qVar == null) {
            for (Map.Entry entry : map.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    qVar = (q) entry.getValue();
                }
            }
        }
        this.F = qVar == null ? f.k : qVar;
        this.E = cVar.l;
        Iterator it = pVar.f1027r.iterator();
        while (it.hasNext()) {
            t((b1.f) it.next());
        }
        synchronized (pVar) {
            gVar = pVar.f1028s;
        }
        a(gVar);
    }

    public final m A(Integer num) {
        PackageInfo packageInfo;
        m mVarB = B(num);
        Context context = this.B;
        m mVar = (m) mVarB.p(context.getTheme());
        ConcurrentHashMap concurrentHashMap = e1.b.f1882a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = e1.b.f1882a;
        j0.g gVar = (j0.g) concurrentHashMap2.get(packageName);
        if (gVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
                packageInfo = null;
            }
            e1.d dVar = new e1.d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            j0.g gVar2 = (j0.g) concurrentHashMap2.putIfAbsent(packageName, dVar);
            gVar = gVar2 == null ? dVar : gVar2;
        }
        return (m) mVar.n(new e1.a(context.getResources().getConfiguration().uiMode & 48, gVar));
    }

    public final m B(Object obj) {
        if (this.f817y) {
            return clone().B(obj);
        }
        this.G = obj;
        this.L = true;
        l();
        return this;
    }

    @Override // b1.a
    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return super.equals(mVar) && Objects.equals(this.D, mVar.D) && this.F.equals(mVar.F) && Objects.equals(this.G, mVar.G) && Objects.equals(this.H, mVar.H) && Objects.equals(this.I, mVar.I) && Objects.equals(this.J, mVar.J) && this.K == mVar.K && this.L == mVar.L;
    }

    @Override // b1.a
    public final int hashCode() {
        return f1.q.g(this.L ? 1 : 0, f1.q.g(this.K ? 1 : 0, f1.q.h(f1.q.h(f1.q.h(f1.q.h(f1.q.h(f1.q.h(f1.q.h(super.hashCode(), this.D), this.F), this.G), this.H), this.I), this.J), null)));
    }

    public final m t(b1.f fVar) {
        if (this.f817y) {
            return clone().t(fVar);
        }
        if (fVar != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(fVar);
        }
        l();
        return this;
    }

    @Override // b1.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final m a(b1.a aVar) {
        f1.h.b(aVar);
        return (m) super.a(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final b1.d v(Object obj, c1.h hVar, b1.e eVar, q qVar, i iVar, int i10, int i11, b1.a aVar) {
        b1.e eVar2;
        b1.e bVar;
        b1.a aVar2;
        b1.d hVar2;
        i iVar2;
        if (this.J != null) {
            bVar = new b1.b(obj, eVar);
            eVar2 = bVar;
        } else {
            eVar2 = null;
            bVar = eVar;
        }
        m mVar = this.I;
        if (mVar == null) {
            Context context = this.B;
            f fVar = this.E;
            aVar2 = aVar;
            hVar2 = new b1.h(context, fVar, obj, this.G, this.D, aVar2, i10, i11, iVar, hVar, this.H, bVar, fVar.g, qVar.f1029j);
        } else {
            if (this.M) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            q qVar2 = mVar.K ? qVar : mVar.F;
            if (b1.a.g(mVar.f808j, 8)) {
                iVar2 = this.I.l;
            } else {
                int iOrdinal = iVar.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    iVar2 = i.f1004j;
                } else if (iOrdinal == 2) {
                    iVar2 = i.k;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalArgumentException("unknown priority: " + this.l);
                    }
                    iVar2 = i.l;
                }
            }
            i iVar3 = iVar2;
            m mVar2 = this.I;
            int i12 = mVar2.p;
            int i13 = mVar2.o;
            if (f1.q.i(i10, i11)) {
                m mVar3 = this.I;
                if (!f1.q.i(mVar3.p, mVar3.o)) {
                    i12 = aVar.p;
                    i13 = aVar.o;
                }
            }
            int i14 = i13;
            b1.i iVar4 = new b1.i(obj, bVar);
            Context context2 = this.B;
            b1.i iVar5 = iVar4;
            f fVar2 = this.E;
            b1.h hVar3 = new b1.h(context2, fVar2, obj, this.G, this.D, aVar, i10, i11, iVar, hVar, this.H, iVar5, fVar2.g, qVar.f1029j);
            this.M = true;
            m mVar4 = this.I;
            b1.d dVarV = mVar4.v(obj, hVar, iVar5, qVar2, iVar3, i12, i14, mVar4);
            this.M = false;
            iVar5.c = hVar3;
            iVar5.d = dVarV;
            aVar2 = aVar;
            hVar2 = iVar5;
        }
        if (eVar2 == null) {
            return hVar2;
        }
        m mVar5 = this.J;
        int i15 = mVar5.p;
        int i16 = mVar5.o;
        if (f1.q.i(i10, i11)) {
            m mVar6 = this.J;
            if (!f1.q.i(mVar6.p, mVar6.o)) {
                i15 = aVar2.p;
                i16 = aVar2.o;
            }
        }
        int i17 = i16;
        m mVar7 = this.J;
        b1.b bVar2 = eVar2;
        b1.d dVarV2 = mVar7.v(obj, hVar, bVar2, mVar7.F, mVar7.l, i15, i17, mVar7);
        bVar2.c = hVar2;
        bVar2.d = dVarV2;
        return bVar2;
    }

    @Override // b1.a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final m clone() {
        m mVar = (m) super.clone();
        mVar.F = mVar.F.clone();
        if (mVar.H != null) {
            mVar.H = new ArrayList(mVar.H);
        }
        m mVar2 = mVar.I;
        if (mVar2 != null) {
            mVar.I = mVar2.clone();
        }
        m mVar3 = mVar.J;
        if (mVar3 != null) {
            mVar.J = mVar3.clone();
        }
        return mVar;
    }

    public final void x(ImageView imageView) {
        b1.a aVarH;
        c1.h dVar;
        f1.q.a();
        f1.h.b(imageView);
        if (!b1.a.g(this.f808j, 2048) && this.f811s && imageView.getScaleType() != null) {
            switch (l.f1008a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarH = clone().h(s0.q.c, new s0.j());
                    break;
                case 2:
                    aVarH = clone().h(s0.q.b, new s0.k());
                    aVarH.f818z = true;
                    break;
                case 3:
                case 4:
                case 5:
                    aVarH = clone().h(s0.q.f3161a, new x());
                    aVarH.f818z = true;
                    break;
                case 6:
                    aVarH = clone().h(s0.q.b, new s0.k());
                    aVarH.f818z = true;
                    break;
                default:
                    aVarH = this;
                    break;
            }
        } else {
            aVarH = this;
        }
        this.E.c.getClass();
        Class cls = this.D;
        if (Bitmap.class.equals(cls)) {
            dVar = new c1.b(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            dVar = new c1.d(imageView);
        }
        y(dVar, aVarH);
    }

    public final void y(c1.h hVar, b1.a aVar) {
        f1.h.b(hVar);
        if (!this.L) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        b1.d dVarV = v(new Object(), hVar, null, this.F, aVar.l, aVar.p, aVar.o, aVar);
        b1.d dVarC = hVar.c();
        if (dVarV.c(dVarC) && (aVar.n || !dVarC.isComplete())) {
            f1.h.c(dVarC, "Argument must not be null");
            if (dVarC.isRunning()) {
                return;
            }
            dVarC.i();
            return;
        }
        this.C.k(hVar);
        hVar.f(dVarV);
        p pVar = this.C;
        synchronized (pVar) {
            pVar.o.f4018j.add(hVar);
            y0.q qVar = pVar.m;
            qVar.f4013a.add(dVarV);
            if (qVar.c) {
                dVarV.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                qVar.b.add(dVarV);
            } else {
                dVarV.i();
            }
        }
    }

    public final m z(b1.f fVar) {
        if (this.f817y) {
            return clone().z(fVar);
        }
        this.H = null;
        return t(fVar);
    }
}
