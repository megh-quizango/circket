package n0;

import f1.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1.m f2664a = new f1.m(1000);
    public final g1.d b = g1.g.a(10, new b4.c(26));

    public final String a(j0.g gVar) {
        String str;
        synchronized (this.f2664a) {
            str = (String) this.f2664a.a(gVar);
        }
        if (str == null) {
            o oVar = (o) this.b.acquire();
            try {
                gVar.b(oVar.f2663j);
                byte[] bArrDigest = oVar.f2663j.digest();
                char[] cArr = q.b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < bArrDigest.length; i10++) {
                        byte b = bArrDigest[i10];
                        int i11 = i10 * 2;
                        char[] cArr2 = q.f1996a;
                        cArr[i11] = cArr2[(b & 255) >>> 4];
                        cArr[i11 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                this.b.release(oVar);
            }
        }
        synchronized (this.f2664a) {
            this.f2664a.d(gVar, str);
        }
        return str;
    }
}
