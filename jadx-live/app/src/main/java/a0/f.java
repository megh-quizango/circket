package a0;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;
import y.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f76a;
    public final r.i b;
    public final String c;
    public final long d;
    public final d e;
    public final long f;
    public final String g;
    public final List h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f77i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f78j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y.j f79q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final y.k f80r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final y.b f81s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f82t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f83u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f84v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final z.a f85w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c0.i f86x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final z.h f87y;

    public f(List<z.c> list, r.i iVar, String str, long j10, d dVar, long j11, @Nullable String str2, List<z.j> list2, n nVar, int i10, int i11, int i12, float f, float f8, float f10, float f11, @Nullable y.j jVar, @Nullable y.k kVar, List<f0.a> list3, e eVar, @Nullable y.b bVar, boolean z10, @Nullable z.a aVar, @Nullable c0.i iVar2, z.h hVar) {
        this.f76a = list;
        this.b = iVar;
        this.c = str;
        this.d = j10;
        this.e = dVar;
        this.f = j11;
        this.g = str2;
        this.h = list2;
        this.f77i = nVar;
        this.f78j = i10;
        this.k = i11;
        this.l = i12;
        this.m = f;
        this.n = f8;
        this.o = f10;
        this.p = f11;
        this.f79q = jVar;
        this.f80r = kVar;
        this.f82t = list3;
        this.f83u = eVar;
        this.f81s = bVar;
        this.f84v = z10;
        this.f85w = aVar;
        this.f86x = iVar2;
        this.f87y = hVar;
    }

    public final String a(String str) {
        int i10;
        StringBuilder sbY = androidx.compose.foundation.b.y(str);
        sbY.append(this.c);
        sbY.append("\n");
        long j10 = this.f;
        r.i iVar = this.b;
        f fVar = (f) iVar.f3009i.get(j10);
        if (fVar != null) {
            sbY.append("\t\tParents: ");
            sbY.append(fVar.c);
            for (f fVar2 = (f) iVar.f3009i.get(fVar.f); fVar2 != null; fVar2 = (f) iVar.f3009i.get(fVar2.f)) {
                sbY.append("->");
                sbY.append(fVar2.c);
            }
            sbY.append(str);
            sbY.append("\n");
        }
        List list = this.h;
        if (!list.isEmpty()) {
            sbY.append(str);
            sbY.append("\tMasks: ");
            sbY.append(list.size());
            sbY.append("\n");
        }
        int i11 = this.f78j;
        if (i11 != 0 && (i10 = this.k) != 0) {
            sbY.append(str);
            sbY.append("\tBackground: ");
            sbY.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.l)));
        }
        List list2 = this.f76a;
        if (!list2.isEmpty()) {
            sbY.append(str);
            sbY.append("\tShapes:\n");
            for (Object obj : list2) {
                sbY.append(str);
                sbY.append("\t\t");
                sbY.append(obj);
                sbY.append("\n");
            }
        }
        return sbY.toString();
    }

    public final String toString() {
        return a("");
    }
}
