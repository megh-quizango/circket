package va;

import e9.a1;
import e9.k1;
import e9.r0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m0;
import ta.u0;
import va.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class x extends b {
    public final ua.t g;
    public final ra.p h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3934j;

    public /* synthetic */ x(ua.b bVar, ua.t tVar, String str, ra.p pVar, int i10, kotlin.jvm.internal.k kVar) {
        this(bVar, tVar, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : pVar);
    }

    @Override // va.b, ta.j1, sa.e
    public final sa.c beginStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ra.p pVar = this.h;
        if (descriptor != pVar) {
            return super.beginStructure(descriptor);
        }
        ua.i iVarU = u();
        String strH = pVar.h();
        if (iVarU instanceof ua.t) {
            return new x(this.c, (ua.t) iVarU, this.e, pVar);
        }
        throw p9.a.e("Expected " + m0.a(ua.t.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH + " at element: " + s(), iVarU.toString(), -1);
    }

    @Override // sa.c
    public int decodeElementIndex(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        while (this.f3933i < descriptor.d()) {
            int i10 = this.f3933i;
            this.f3933i = i10 + 1;
            String strN = n(descriptor, i10);
            int i11 = this.f3933i - 1;
            this.f3934j = false;
            boolean zContainsKey = v().containsKey(strN);
            ua.b bVar = this.c;
            if (!zContainsKey) {
                boolean z10 = (bVar.f3798a.f || descriptor.i(i11) || !descriptor.g(i11).b()) ? false : true;
                this.f3934j = z10;
                if (!z10) {
                    continue;
                }
            }
            if (this.f.h) {
                boolean zI = descriptor.i(i11);
                ra.p pVarG = descriptor.g(i11);
                if (!zI || pVarG.b() || !(t(strN) instanceof ua.r)) {
                    if (kotlin.jvm.internal.s.b(pVarG.getKind(), ra.t.f3133a) && (!pVarG.b() || !(t(strN) instanceof ua.r))) {
                        ua.i iVarT = t(strN);
                        String strA = null;
                        ua.w wVar = iVarT instanceof ua.w ? (ua.w) iVarT : null;
                        if (wVar != null) {
                            ta.a0 a0Var = ua.j.f3805a;
                            if (!(wVar instanceof ua.r)) {
                                strA = wVar.a();
                            }
                        }
                        if (strA != null) {
                            int iB = s.b(pVarG, bVar, strA);
                            boolean z11 = !bVar.f3798a.f && pVarG.b();
                            if (iB != -3 || (!zI && !z11)) {
                            }
                        }
                    }
                }
            }
            return i11;
        }
        return -1;
    }

    @Override // va.b, ta.j1, sa.e
    public final boolean decodeNotNullMark() {
        return !this.f3934j && super.decodeNotNullMark();
    }

    @Override // va.b, ta.j1, sa.c
    public void endStructure(ra.p descriptor) {
        Set setC;
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.g gVar = this.f;
        if (gVar.b || (descriptor.getKind() instanceof ra.e)) {
            return;
        }
        ua.b bVar = this.c;
        s.d(descriptor, bVar);
        if (gVar.l) {
            Set setB = u0.b(descriptor);
            Map map = (Map) bVar.c.a(descriptor, s.f3929a);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = r0.f1918j;
            }
            setC = k1.c(setB, setKeySet);
        } else {
            setC = u0.b(descriptor);
        }
        for (String key : v().f3812j.keySet()) {
            if (!setC.contains(key) && !kotlin.jvm.internal.s.b(key, this.e)) {
                String input = v().toString();
                kotlin.jvm.internal.s.g(key, "key");
                kotlin.jvm.internal.s.g(input, "input");
                StringBuilder sbU = a5.a.u("Encountered an unknown key '", key, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                sbU.append((Object) p9.a.A(input, -1));
                throw p9.a.d(-1, sbU.toString());
            }
        }
    }

    @Override // ta.n0
    public String q(ra.p descriptor, int i10) {
        Object next;
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.b bVar = this.c;
        s.d(descriptor, bVar);
        String strE = descriptor.e(i10);
        if (this.f.l && !v().f3812j.keySet().contains(strE)) {
            k kVar = bVar.c;
            k.a key = s.f3929a;
            androidx.compose.runtime.d dVar = new androidx.compose.runtime.d(7, descriptor, bVar);
            kVar.getClass();
            kotlin.jvm.internal.s.g(key, "key");
            Object objA = kVar.a(descriptor, key);
            if (objA == null) {
                objA = dVar.invoke();
                ConcurrentHashMap concurrentHashMap = kVar.f3926a;
                Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(descriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(key, objA);
            }
            Map map = (Map) objA;
            Iterator it = v().f3812j.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = (Integer) map.get((String) next);
                if (num != null && num.intValue() == i10) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        return strE;
    }

    @Override // va.b
    public ua.i t(String tag) {
        kotlin.jvm.internal.s.g(tag, "tag");
        return (ua.i) a1.d(v(), tag);
    }

    @Override // va.b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public ua.t v() {
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ua.b json, ua.t value, String str, ra.p pVar) {
        super(json, value, str, null);
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(value, "value");
        this.g = value;
        this.h = pVar;
    }
}
