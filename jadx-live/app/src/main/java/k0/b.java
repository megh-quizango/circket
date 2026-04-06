package k0;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.e;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p0.j;
import p0.k;
import p0.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2444j;
    public final Comparable k;
    public final Object l;
    public Object m;

    public /* synthetic */ b(Comparable comparable, Object obj, int i10) {
        this.f2444j = i10;
        this.k = comparable;
        this.l = obj;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(uri, new d(com.bumptech.glide.c.a(context).l.a().e(), cVar, com.bumptech.glide.c.a(context).m, context.getContentResolver()), 0);
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f2444j) {
            case 0:
                return InputStream.class;
            case 1:
                ((j) this.l).getClass();
                return InputStream.class;
            default:
                return ((q) this.l).a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        switch (this.f2444j) {
            case 0:
                InputStream inputStream = (InputStream) this.m;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            case 1:
                try {
                    j jVar = (j) this.l;
                    ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) this.m;
                    ((k) jVar).getClass();
                    byteArrayInputStream.close();
                } catch (IOException unused2) {
                    return;
                }
                break;
            default:
                Object obj = this.m;
                if (obj != null) {
                    try {
                        ((q) this.l).c(obj);
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f2444j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        switch (this.f2444j) {
        }
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(i iVar, com.bumptech.glide.load.data.d dVar) throws Throwable {
        switch (this.f2444j) {
            case 0:
                try {
                    InputStream inputStreamI = i();
                    this.m = inputStreamI;
                    dVar.f(inputStreamI);
                } catch (FileNotFoundException e) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
                    }
                    dVar.c(e);
                    return;
                }
                break;
            case 1:
                try {
                    ByteArrayInputStream byteArrayInputStreamA = ((k) ((j) this.l)).a((String) this.k);
                    this.m = byteArrayInputStreamA;
                    dVar.f(byteArrayInputStreamA);
                } catch (IllegalArgumentException e10) {
                    dVar.c(e10);
                }
                break;
            default:
                try {
                    Object objB = ((q) this.l).b((File) this.k);
                    this.m = objB;
                    dVar.f(objB);
                } catch (FileNotFoundException e11) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e11);
                    }
                    dVar.c(e11);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0028: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:41), block:B:10:0x0028 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.InputStream i() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.b.i():java.io.InputStream");
    }
}
