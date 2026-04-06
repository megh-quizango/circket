package p0;

import android.content.res.AssetManager;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f2781a;
    public final p0.a b;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0, p0.a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AssetManager f2782j;

        public a(AssetManager assetManager) {
            this.f2782j = assetManager;
        }

        @Override // p0.a
        public final com.bumptech.glide.load.data.e a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.l(assetManager, str);
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new b(this.f2782j, this);
        }
    }

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class C0234b implements e0, p0.a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AssetManager f2783j;

        public C0234b(AssetManager assetManager) {
            this.f2783j = assetManager;
        }

        @Override // p0.a
        public final com.bumptech.glide.load.data.e a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.q(assetManager, str);
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new b(this.f2783j, this);
        }
    }

    public b(AssetManager assetManager, p0.a aVar) {
        this.f2781a = assetManager;
        this.b = aVar;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        Uri uri = (Uri) obj;
        return new c0(new e1.d(uri), this.b.a(this.f2781a, uri.toString().substring(22)));
    }
}
