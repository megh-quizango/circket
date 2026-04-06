package com.bumptech.glide.load.data;

import android.os.Handler;
import android.os.Looper;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements g, k8.o, Provider {
    public static i k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1014j;

    public /* synthetic */ i(Object obj) {
        this.f1014j = obj;
    }

    @Override // com.bumptech.glide.load.data.g
    public Object a() {
        return this.f1014j;
    }

    @Override // com.bumptech.glide.load.data.g
    public void b() {
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f1014j;
    }

    @Override // k8.o
    public boolean test(Object obj) {
        return m8.i.a(obj, this.f1014j);
    }

    public i() {
        this.f1014j = new Object();
        new Handler(Looper.getMainLooper(), new d3.f(this, 0));
    }
}
