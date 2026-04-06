package p0;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f2805a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new o0(k0Var.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new o0(k0Var.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new o0(k0Var.b(Uri.class, InputStream.class));
        }
    }

    public o0(d0 d0Var) {
        this.f2805a = d0Var;
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        Uri uriFromFile;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            uriFromFile = null;
        } else if (str.charAt(0) == '/') {
            uriFromFile = Uri.fromFile(new File(str));
        } else {
            Uri uri = Uri.parse(str);
            uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
        }
        if (uriFromFile != null) {
            d0 d0Var = this.f2805a;
            if (d0Var.a(uriFromFile)) {
                return d0Var.b(uriFromFile, i10, i11, jVar);
            }
        }
        return null;
    }
}
