package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s6 extends h6 {
    public final g8.v l;
    public final long m;
    public final TimeUnit n;
    public final int o;

    public s6(int i10, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.l = vVar;
        this.o = i10;
        this.m = j10;
        this.n = timeUnit;
    }

    @Override // s8.h6
    public final Object d(Object obj) {
        this.l.getClass();
        TimeUnit timeUnit = this.n;
        return new b9.g(obj, g8.v.a(timeUnit), timeUnit);
    }

    @Override // s8.h6
    public final l6 e() {
        l6 l6Var;
        this.l.getClass();
        long jA = g8.v.a(this.n) - this.m;
        l6 l6Var2 = (l6) get();
        Object obj = l6Var2.get();
        while (true) {
            l6 l6Var3 = (l6) obj;
            l6Var = l6Var2;
            l6Var2 = l6Var3;
            if (l6Var2 == null) {
                break;
            }
            b9.g gVar = (b9.g) l6Var2.f3387j;
            Object obj2 = gVar.f903a;
            if (obj2 != x8.l.f3995j) {
                if ((obj2 instanceof x8.k) || gVar.b > jA) {
                    break;
                }
                obj = l6Var2.get();
            } else {
                return l6Var;
            }
        }
        return l6Var;
    }

    @Override // s8.h6
    public final Object f(Object obj) {
        return ((b9.g) obj).f903a;
    }

    @Override // s8.h6
    public final void g() {
        l6 l6Var;
        this.l.getClass();
        long jA = g8.v.a(this.n) - this.m;
        l6 l6Var2 = (l6) get();
        l6 l6Var3 = (l6) l6Var2.get();
        int i10 = 0;
        while (true) {
            l6 l6Var4 = l6Var3;
            l6Var = l6Var2;
            l6Var2 = l6Var4;
            if (l6Var2 == null) {
                break;
            }
            int i11 = this.k;
            if (i11 > this.o && i11 > 1) {
                i10++;
                this.k = i11 - 1;
                l6Var3 = (l6) l6Var2.get();
            } else {
                if (((b9.g) l6Var2.f3387j).b > jA) {
                    break;
                }
                i10++;
                this.k = i11 - 1;
                l6Var3 = (l6) l6Var2.get();
            }
        }
        if (i10 != 0) {
            set(l6Var);
        }
    }

    @Override // s8.h6
    public final void h() {
        l6 l6Var;
        int i10;
        this.l.getClass();
        long jA = g8.v.a(this.n) - this.m;
        l6 l6Var2 = (l6) get();
        l6 l6Var3 = (l6) l6Var2.get();
        int i11 = 0;
        while (true) {
            l6 l6Var4 = l6Var3;
            l6Var = l6Var2;
            l6Var2 = l6Var4;
            if (l6Var2 == null || (i10 = this.k) <= 1 || ((b9.g) l6Var2.f3387j).b > jA) {
                break;
            }
            i11++;
            this.k = i10 - 1;
            l6Var3 = (l6) l6Var2.get();
        }
        if (i11 != 0) {
            set(l6Var);
        }
    }
}
