package q0;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MimeTypes;
import j0.j;
import p0.c0;
import p0.d0;
import p0.e0;
import p0.k0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2903a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Context f2904j;

        public a(Context context) {
            this.f2904j = context;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new b(this.f2904j);
        }
    }

    public b(Context context) {
        this.f2903a = context.getApplicationContext();
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        return com.bumptech.glide.d.X(uri) && !uri.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j jVar) {
        Uri uri = (Uri) obj;
        if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384) {
            return null;
        }
        e1.d dVar = new e1.d(uri);
        Context context = this.f2903a;
        return new c0(dVar, k0.b.c(context, uri, new k0.a(context.getContentResolver(), 0)));
    }
}
