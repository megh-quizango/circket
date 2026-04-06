package q0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import j0.j;
import java.io.File;
import java.io.FileNotFoundException;
import p0.c0;
import p0.d0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f2908t = {"_data"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f2909j;
    public final d0 k;
    public final d0 l;
    public final Uri m;
    public final int n;
    public final int o;
    public final j p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Class f2910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f2911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile com.bumptech.glide.load.data.e f2912s;

    public g(Context context, d0 d0Var, d0 d0Var2, Uri uri, int i10, int i11, j jVar, Class cls) {
        this.f2909j = context.getApplicationContext();
        this.k = d0Var;
        this.l = d0Var2;
        this.m = uri;
        this.n = i10;
        this.o = i11;
        this.p = jVar;
        this.f2910q = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return this.f2910q;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        com.bumptech.glide.load.data.e eVar = this.f2912s;
        if (eVar != null) {
            eVar.b();
        }
    }

    public final com.bumptech.glide.load.data.e c() throws Throwable {
        c0 c0VarB;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f2909j;
        j jVar = this.p;
        int i10 = this.o;
        int i11 = this.n;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.m;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f2908t, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            c0VarB = this.k.b(file, i11, i10, jVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Uri requireOriginal = this.m;
            boolean zX = com.bumptech.glide.d.X(requireOriginal);
            d0 d0Var = this.l;
            if (zX && requireOriginal.getPathSegments().contains("picker")) {
                c0VarB = d0Var.b(requireOriginal, i11, i10, jVar);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                c0VarB = d0Var.b(requireOriginal, i11, i10, jVar);
            }
        }
        if (c0VarB != null) {
            return c0VarB.c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f2911r = true;
        com.bumptech.glide.load.data.e eVar = this.f2912s;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, com.bumptech.glide.load.data.d dVar) throws Throwable {
        try {
            com.bumptech.glide.load.data.e eVarC = c();
            if (eVarC == null) {
                dVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.m));
            } else {
                this.f2912s = eVarC;
                if (this.f2911r) {
                    cancel();
                } else {
                    eVarC.e(iVar, dVar);
                }
            }
        } catch (FileNotFoundException e) {
            dVar.c(e);
        }
    }
}
