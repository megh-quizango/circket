package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f1012j;
    public final AssetManager k;
    public Object l;

    public b(AssetManager assetManager, String str) {
        this.k = assetManager;
        this.f1012j = str;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        Object obj = this.l;
        if (obj == null) {
            return;
        }
        try {
            c(obj);
        } catch (IOException unused) {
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
            Object objF = f(this.k, this.f1012j);
            this.l = objF;
            dVar.f(objF);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            dVar.c(e);
        }
    }

    public abstract Object f(AssetManager assetManager, String str);
}
