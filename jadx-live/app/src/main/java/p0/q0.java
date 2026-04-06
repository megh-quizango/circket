package p0;

import android.content.ContentResolver;
import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class q0 implements d0 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", FirebaseAnalytics.Param.CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f2808a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements e0, r0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ContentResolver f2809j;
        public final boolean k;

        public a(ContentResolver contentResolver) {
            this(contentResolver, false);
        }

        @Override // p0.r0
        public final com.bumptech.glide.load.data.e a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f2809j, uri, this.k);
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new q0(this);
        }

        public a(ContentResolver contentResolver, boolean z10) {
            this.f2809j = contentResolver;
            this.k = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements e0, r0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ContentResolver f2810j;
        public final boolean k;

        public b(ContentResolver contentResolver) {
            this(contentResolver, false);
        }

        @Override // p0.r0
        public final com.bumptech.glide.load.data.e a(Uri uri) {
            return new com.bumptech.glide.load.data.m(this.f2810j, uri, this.k);
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new q0(this);
        }

        public b(ContentResolver contentResolver, boolean z10) {
            this.f2810j = contentResolver;
            this.k = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c implements e0, r0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final ContentResolver f2811j;
        public final boolean k;

        public c(ContentResolver contentResolver) {
            this(contentResolver, false);
        }

        @Override // p0.r0
        public final com.bumptech.glide.load.data.e a(Uri uri) {
            return new com.bumptech.glide.load.data.r(this.f2811j, uri, this.k);
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new q0(this);
        }

        public c(ContentResolver contentResolver, boolean z10) {
            this.f2811j = contentResolver;
            this.k = z10;
        }
    }

    public q0(r0 r0Var) {
        this.f2808a = r0Var;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        Uri uri = (Uri) obj;
        return new c0(new e1.d(uri), this.f2808a.a(uri));
    }
}
