package t1;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.media3.exoplayer.analytics.w;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import m1.a0;
import m1.b0;
import m1.c0;
import m1.e0;
import m1.f0;
import m1.i0;
import m1.k0;
import m1.p;
import m1.s;
import m1.s0;
import m1.t;
import m1.t0;
import m1.u0;
import m1.v;
import m1.y;
import m1.z;
import n1.q;
import n1.r;
import n1.u;
import n1.x;
import u1.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3651a;
    public final o1.e b;
    public final u1.d c;
    public final n d;
    public final Executor e;
    public final v1.c f;
    public final w1.a g;
    public final w1.a h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u1.c f3652i;

    @Inject
    public j(Context context, o1.e eVar, u1.d dVar, n nVar, Executor executor, v1.c cVar, w1.a aVar, w1.a aVar2, u1.c cVar2) {
        this.f3651a = context;
        this.b = eVar;
        this.c = dVar;
        this.d = nVar;
        this.e = executor;
        this.f = cVar;
        this.g = aVar;
        this.h = aVar2;
        this.f3652i = cVar2;
    }

    public final void a(x xVar, int i10) {
        o1.m mVar;
        long j10;
        o1.c cVar;
        String str;
        o1.c cVar2;
        int i11;
        l1.b bVarB;
        String str2;
        z zVar;
        int i12;
        final j jVar = this;
        final x xVar2 = xVar;
        o1.m mVarA = ((o1.k) jVar.b).a(xVar2.a());
        final int i13 = 1;
        long jMax = 0;
        new o1.c(1, 0L);
        while (true) {
            final int i14 = 0;
            v1.b bVar = new v1.b(jVar) { // from class: t1.g
                public final /* synthetic */ j k;

                {
                    this.k = jVar;
                }

                @Override // v1.b
                public final Object execute() {
                    Boolean bool;
                    switch (i14) {
                        case 0:
                            x xVar3 = xVar2;
                            o oVar = (o) this.k.c;
                            SQLiteDatabase sQLiteDatabaseA = oVar.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = o.b(sQLiteDatabaseA, xVar3);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = oVar.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseA.endTransaction();
                            }
                        default:
                            o oVar2 = (o) this.k.c;
                            oVar2.getClass();
                            return (Iterable) oVar2.c(new androidx.media3.exoplayer.analytics.a(20, oVar2, xVar2));
                    }
                }
            };
            o oVar = (o) jVar.f;
            if (!((Boolean) oVar.f(bVar)).booleanValue()) {
                oVar.f(new w(jVar, xVar2, jMax));
                return;
            }
            Iterable iterable = (Iterable) oVar.f(new v1.b(jVar) { // from class: t1.g
                public final /* synthetic */ j k;

                {
                    this.k = jVar;
                }

                @Override // v1.b
                public final Object execute() {
                    Boolean bool;
                    switch (i13) {
                        case 0:
                            x xVar3 = xVar2;
                            o oVar2 = (o) this.k.c;
                            SQLiteDatabase sQLiteDatabaseA = oVar2.a();
                            sQLiteDatabaseA.beginTransaction();
                            try {
                                Long lB = o.b(sQLiteDatabaseA, xVar3);
                                if (lB == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor cursorRawQuery = oVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                                    try {
                                        Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                        cursorRawQuery.close();
                                        bool = boolValueOf;
                                    } catch (Throwable th) {
                                        cursorRawQuery.close();
                                        throw th;
                                    }
                                }
                                sQLiteDatabaseA.setTransactionSuccessful();
                                return bool;
                            } finally {
                                sQLiteDatabaseA.endTransaction();
                            }
                        default:
                            o oVar22 = (o) this.k.c;
                            oVar22.getClass();
                            return (Iterable) oVar22.c(new androidx.media3.exoplayer.analytics.a(20, oVar22, xVar2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (mVarA == null) {
                pa.e.q("Uploader", "Unknown backend for %s, deleting event batch for it...", xVar2);
                cVar2 = new o1.c(3, -1L);
                mVar = mVarA;
                j10 = jMax;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((u1.l) it.next()).a());
                }
                if ((xVar2.b() != null ? i13 : 0) != 0) {
                    u1.c cVar3 = jVar.f3652i;
                    Objects.requireNonNull(cVar3);
                    q1.b bVar2 = (q1.b) oVar.f(new i(cVar3, i14));
                    n1.i iVar = new n1.i();
                    iVar.f = new HashMap();
                    iVar.d = Long.valueOf(jVar.g.a());
                    iVar.e = Long.valueOf(jVar.h.a());
                    iVar.f2675a = "GDT_CLIENT_METRICS";
                    k1.c cVar4 = new k1.c("proto");
                    bVar2.getClass();
                    iVar.c = new q(cVar4, u.f2691a.encode(bVar2));
                    arrayList.add(((l1.c) mVarA).a(iVar.c()));
                }
                o1.a aVar = new o1.a();
                aVar.f2724a = arrayList;
                aVar.b = xVar2.b();
                String str3 = "";
                String str4 = aVar.f2724a == null ? " events" : "";
                if (!str4.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(str4));
                }
                o1.b bVar3 = new o1.b(aVar.f2724a, aVar.b);
                l1.c cVar5 = (l1.c) mVarA;
                HashMap map = new HashMap();
                for (r rVar : bVar3.f2725a) {
                    String strK = rVar.k();
                    if (map.containsKey(strK)) {
                        ((List) map.get(strK)).add(rVar);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(rVar);
                        map.put(strK, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    o1.m mVar2 = mVarA;
                    r rVar2 = (r) ((List) entry.getValue()).get(0);
                    b0 b0Var = new b0();
                    b0Var.g = u0.f2628j;
                    b0Var.f2595a = Long.valueOf(cVar5.f.a());
                    b0Var.b = Long.valueOf(cVar5.e.a());
                    p pVar = new p();
                    long j11 = jMax;
                    pVar.f2621a = i0.f2609j;
                    m1.m mVar3 = new m1.m();
                    mVar3.f2614a = Integer.valueOf(rVar2.h("sdk-version"));
                    mVar3.b = rVar2.a("model");
                    mVar3.c = rVar2.a("hardware");
                    mVar3.d = rVar2.a("device");
                    mVar3.e = rVar2.a("product");
                    mVar3.f = rVar2.a("os-uild");
                    mVar3.g = rVar2.a("manufacturer");
                    mVar3.h = rVar2.a("fingerprint");
                    mVar3.f2616j = rVar2.a("country");
                    mVar3.f2615i = rVar2.a("locale");
                    mVar3.k = rVar2.a("mcc_mnc");
                    b0Var.c = new m1.q(pVar.f2621a, new m1.n(mVar3.f2614a, mVar3.b, mVar3.c, mVar3.d, mVar3.e, mVar3.f, mVar3.g, mVar3.h, mVar3.f2615i, mVar3.f2616j, mVar3.k, rVar2.a("application_build")));
                    try {
                        b0Var.d = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                    } catch (NumberFormatException unused) {
                        b0Var.e = (String) entry.getKey();
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = ((List) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        r rVar3 = (r) it2.next();
                        q qVarD = rVar3.d();
                        k1.c cVar6 = qVarD.f2689a;
                        byte[] bArr = qVarD.b;
                        Iterator it3 = it2;
                        if (cVar6.equals(new k1.c("proto"))) {
                            zVar = new z();
                            zVar.e = bArr;
                            str2 = str3;
                        } else {
                            str2 = str3;
                            if (cVar6.equals(new k1.c("json"))) {
                                String str5 = new String(bArr, Charset.forName("UTF-8"));
                                z zVar2 = new z();
                                zVar2.f = str5;
                                zVar = zVar2;
                            } else {
                                String strE = pa.e.E("CctTransportBackend");
                                if (Log.isLoggable(strE, 5)) {
                                    Log.w(strE, "Received event of unsupported encoding " + cVar6 + ". Skipping...");
                                }
                                it2 = it3;
                                str3 = str2;
                            }
                        }
                        zVar.f2631a = Long.valueOf(rVar3.e());
                        zVar.d = Long.valueOf(rVar3.l());
                        String str6 = (String) rVar3.b().get("tz-offset");
                        zVar.g = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        e0 e0Var = new e0();
                        e0Var.f2601a = (t0) t0.f2626j.get(rVar3.h("net-type"));
                        zVar.h = new f0(e0Var.f2601a, (s0) s0.f2624j.get(rVar3.h("mobile-subtype")));
                        if (rVar3.c() != null) {
                            zVar.b = rVar3.c();
                        }
                        if (rVar3.i() != null) {
                            new m1.r();
                            new m1.x();
                            new v();
                            y yVar = new y(new m1.w(rVar3.i()));
                            k0 k0Var = k0.f2612j;
                            zVar.c = new s(yVar);
                        }
                        if (rVar3.f() != null || rVar3.g() != null) {
                            t tVar = new t();
                            if (rVar3.f() != null) {
                                tVar.f2625a = rVar3.f();
                            }
                            if (rVar3.g() != null) {
                                tVar.b = rVar3.g();
                            }
                            zVar.f2632i = new m1.u(tVar.f2625a, tVar.b);
                        }
                        String strS = zVar.f2631a == null ? " eventTimeMs" : str2;
                        if (zVar.d == null) {
                            strS = strS.concat(" eventUptimeMs");
                        }
                        if (zVar.g == null) {
                            strS = androidx.compose.foundation.b.s(strS, " timezoneOffsetSeconds");
                        }
                        if (!strS.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(strS));
                        }
                        arrayList4.add(new a0(zVar.f2631a.longValue(), zVar.b, zVar.c, zVar.d.longValue(), zVar.e, zVar.f, zVar.g.longValue(), zVar.h, zVar.f2632i));
                        it2 = it3;
                        str3 = str2;
                    }
                    String str7 = str3;
                    b0Var.f = arrayList4;
                    String strConcat = b0Var.f2595a == null ? " requestTimeMs" : str7;
                    if (b0Var.b == null) {
                        strConcat = strConcat.concat(" requestUptimeMs");
                    }
                    if (!strConcat.isEmpty()) {
                        throw new IllegalStateException("Missing required properties:".concat(strConcat));
                    }
                    arrayList3.add(new c0(b0Var.f2595a.longValue(), b0Var.b.longValue(), b0Var.c, b0Var.d, b0Var.e, b0Var.f, b0Var.g));
                    mVarA = mVar2;
                    jMax = j11;
                    str3 = str7;
                }
                mVar = mVarA;
                j10 = jMax;
                m1.o oVar2 = new m1.o(arrayList3);
                URL urlB = cVar5.d;
                byte[] bArr2 = bVar3.b;
                if (bArr2 != null) {
                    try {
                        l1.a aVarA = l1.a.a(bArr2);
                        str = aVarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str8 = aVarA.f2545a;
                        if (str8 != null) {
                            urlB = l1.c.b(str8);
                        }
                    } catch (IllegalArgumentException unused2) {
                        cVar = new o1.c(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    l0.h hVar = new l0.h(urlB, oVar2, str, 3);
                    androidx.activity.compose.b bVar4 = new androidx.activity.compose.b(cVar5, 26);
                    int i15 = 5;
                    do {
                        bVarB = bVar4.b(hVar);
                        URL url = bVarB.b;
                        if (url != null) {
                            pa.e.q("CctTransportBackend", "Following redirect to: %s", url);
                            hVar = new l0.h(url, (m1.o) hVar.l, (String) hVar.m, 3);
                        } else {
                            hVar = null;
                        }
                        if (hVar == null) {
                            break;
                        } else {
                            i15--;
                        }
                    } while (i15 >= 1);
                    int i16 = bVarB.f2546a;
                    if (i16 == 200) {
                        cVar2 = new o1.c(1, bVarB.c);
                    } else {
                        if (i16 >= 500 || i16 == 404) {
                            cVar = new o1.c(2, -1L);
                        } else if (i16 == 400) {
                            try {
                                cVar = new o1.c(4, -1L);
                            } catch (IOException e) {
                                e = e;
                                pa.e.w("CctTransportBackend", "Could not make request to the backend", e);
                                i11 = 2;
                                cVar2 = new o1.c(2, -1L);
                            }
                        } else {
                            cVar = new o1.c(3, -1L);
                        }
                        cVar2 = cVar;
                    }
                } catch (IOException e10) {
                    e = e10;
                }
            }
            i11 = 2;
            int i17 = cVar2.f2726a;
            if (i17 == i11) {
                oVar.f(new com.google.firebase.crashlytics.internal.a(this, iterable, xVar, j10));
                this.d.a(xVar, i10 + 1, true);
                return;
            }
            jVar = this;
            xVar2 = xVar;
            jMax = j10;
            oVar.f(new androidx.media3.exoplayer.analytics.a(17, jVar, iterable));
            if (i17 == 1) {
                jMax = Math.max(jMax, cVar2.b);
                if (xVar2.b() != null) {
                    oVar.f(new androidx.activity.compose.b(jVar, 29));
                }
            } else {
                if (i17 == 4) {
                    HashMap map2 = new HashMap();
                    Iterator it4 = iterable.iterator();
                    while (it4.hasNext()) {
                        String strK2 = ((u1.l) it4.next()).a().k();
                        if (map2.containsKey(strK2)) {
                            map2.put(strK2, Integer.valueOf(((Integer) map2.get(strK2)).intValue() + 1));
                        } else {
                            map2.put(strK2, 1);
                        }
                    }
                    i12 = 1;
                    oVar.f(new androidx.media3.exoplayer.analytics.a(18, jVar, map2));
                }
                i13 = i12;
                mVarA = mVar;
            }
            i12 = 1;
            i13 = i12;
            mVarA = mVar;
        }
    }
}
