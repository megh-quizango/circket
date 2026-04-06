package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.NonNull;
import java.util.List;
import java.util.Map;
import l0.u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f extends ContextWrapper {
    public static final a k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.b f999a;
    public final f1.i b;
    public final c1.f c;
    public final b d;
    public final List e;
    public final Map f;
    public final u g;
    public final h h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b1.g f1001j;

    public f(@NonNull Context context, @NonNull m0.b bVar, @NonNull f1.j jVar, @NonNull c1.f fVar, @NonNull b bVar2, @NonNull Map<Class<?>, q> map, @NonNull List<b1.f> list, @NonNull u uVar, @NonNull h hVar, int i10) {
        super(context.getApplicationContext());
        this.f999a = bVar;
        this.c = fVar;
        this.d = bVar2;
        this.e = list;
        this.f = map;
        this.g = uVar;
        this.h = hVar;
        this.f1000i = i10;
        this.b = new f1.i(jVar);
    }

    public final j a() {
        return (j) this.b.get();
    }
}
