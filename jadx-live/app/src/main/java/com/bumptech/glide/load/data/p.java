package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1020j;
    public final Uri k;
    public final ContentResolver l;
    public Object m;

    public p(ContentResolver contentResolver, Uri uri) {
        this(contentResolver, uri, false);
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        Object obj = this.m;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(Object obj);

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, d dVar) {
        try {
            Object objF = f(this.l, this.k);
            this.m = objF;
            dVar.f(objF);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            dVar.c(e);
        }
    }

    public abstract Object f(ContentResolver contentResolver, Uri uri);

    public p(ContentResolver contentResolver, Uri uri, boolean z10) {
        this.l = contentResolver;
        this.k = uri;
        this.f1020j = z10;
    }
}
