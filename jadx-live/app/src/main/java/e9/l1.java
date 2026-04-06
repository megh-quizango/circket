package e9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends k9.i implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1912j;
    public Iterator k;
    public int l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ Iterator p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Iterator it, i9.e eVar) {
        super(2, eVar);
        this.p = it;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        l1 l1Var = new l1(this.p, eVar);
        l1Var.o = obj;
        return l1Var;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l1) create((aa.j) obj, (i9.e) obj2)).invokeSuspend(d9.r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        int i10;
        Iterator it;
        int i11;
        Object[] array;
        aa.j jVar = (aa.j) this.o;
        j9.a aVar = j9.a.f2417j;
        int i12 = this.n;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                } else if (i12 == 3) {
                    i10 = this.m;
                    i11 = this.l;
                    it = this.k;
                    h1Var = (h1) this.f1912j;
                    com.bumptech.glide.d.p0(obj);
                    h1Var.a();
                } else if (i12 == 4) {
                    int i13 = this.m;
                    int i14 = this.l;
                    h1 h1Var2 = (h1) this.f1912j;
                    com.bumptech.glide.d.p0(obj);
                    h1Var2.a();
                    if (h1Var2.size() > 1) {
                        this.o = jVar;
                        this.f1912j = h1Var2;
                        this.k = null;
                        this.l = i14;
                        this.m = i13;
                        this.n = 4;
                        jVar.a(this, h1Var2);
                        return aVar;
                    }
                    if (!h1Var2.isEmpty()) {
                        this.o = null;
                        this.f1912j = null;
                        this.k = null;
                        this.l = i14;
                        this.m = i13;
                        this.n = 5;
                        jVar.a(this, h1Var2);
                        return aVar;
                    }
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                com.bumptech.glide.d.p0(obj);
            } else {
                int i15 = this.m;
                int i16 = this.l;
                Iterator it2 = this.k;
                ArrayList arrayList = (ArrayList) this.f1912j;
                com.bumptech.glide.d.p0(obj);
                arrayList.clear();
                int i17 = i15;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (i17 > 0) {
                        i17--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == 2) {
                            this.o = jVar;
                            this.f1912j = arrayList;
                            this.k = it2;
                            this.l = i16;
                            this.m = i15;
                            this.n = 1;
                            jVar.a(this, arrayList);
                            j9.a aVar2 = j9.a.f2417j;
                            return aVar;
                        }
                    }
                }
                if (!arrayList.isEmpty() && arrayList.size() == 2) {
                    this.o = null;
                    this.f1912j = null;
                    this.k = null;
                    this.l = i16;
                    this.m = i15;
                    this.n = 2;
                    jVar.a(this, arrayList);
                    j9.a aVar3 = j9.a.f2417j;
                    return aVar;
                }
            }
            return d9.r0.f1833a;
        }
        com.bumptech.glide.d.p0(obj);
        h1Var = new h1(2);
        i10 = -1;
        it = this.p;
        i11 = 2;
        while (true) {
            int i18 = h1Var.k;
            Object[] objArr = h1Var.f1910j;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (h1Var.size() == i18) {
                throw new IllegalStateException("ring buffer is full");
            }
            objArr[(h1Var.size() + h1Var.l) % i18] = next2;
            h1Var.m = h1Var.size() + 1;
            if (h1Var.size() == i18) {
                if (h1Var.size() >= 2) {
                    this.o = jVar;
                    this.f1912j = h1Var;
                    this.k = it;
                    this.l = i11;
                    this.m = i10;
                    this.n = 3;
                    jVar.a(this, h1Var);
                    j9.a aVar4 = j9.a.f2417j;
                    return aVar;
                }
                int i19 = i18 + (i18 >> 1) + 1;
                if (i19 > 2) {
                    i19 = 2;
                }
                if (h1Var.l == 0) {
                    array = Arrays.copyOf(objArr, i19);
                    kotlin.jvm.internal.s.f(array, "copyOf(...)");
                } else {
                    array = h1Var.toArray(new Object[i19]);
                }
                h1Var = new h1(array, h1Var.size());
            }
        }
    }
}
