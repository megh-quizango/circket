package p0;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f2797a;
    public final Resources b;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Resources f2798j;

        public a(Resources resources) {
            this.f2798j = resources;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new m0(this.f2798j, k0Var.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Resources f2799j;

        public b(Resources resources) {
            this.f2799j = resources;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new m0(this.f2799j, k0Var.b(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Resources f2800j;

        public c(Resources resources) {
            this.f2800j = resources;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new m0(this.f2800j, p0.f2806a);
        }
    }

    public m0(Resources resources, d0 d0Var) {
        this.b = resources;
        this.f2797a = d0Var;
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        Uri uri;
        Integer num = (Integer) obj;
        try {
            uri = Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f2797a.b(uri, i10, i11, jVar);
    }
}
