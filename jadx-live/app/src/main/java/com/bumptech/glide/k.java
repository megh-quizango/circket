package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.e;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.o;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import p0.b;
import p0.d;
import p0.i;
import p0.l;
import p0.m0;
import p0.n0;
import p0.o;
import p0.o0;
import p0.p0;
import p0.q0;
import p0.s0;
import p0.x;
import q0.a;
import q0.b;
import q0.c;
import q0.i;
import s0.c0;
import s0.e0;
import s0.g0;
import s0.h0;
import s0.l0;
import s0.m0;
import s0.o0;
import s0.s;
import s0.w;
import t0.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {
    public static j a(c cVar, ArrayList arrayList) {
        Class cls;
        j0.l hVar;
        j0.l h0Var;
        m0.d dVar;
        int i10;
        Class cls2;
        m0.d dVar2 = cVar.f995j;
        m0.b bVar = cVar.m;
        f fVar = cVar.l;
        Context applicationContext = fVar.getApplicationContext();
        h hVar2 = fVar.h;
        j jVar = new j();
        s0.o oVar = new s0.o();
        a1.c cVar2 = jVar.g;
        synchronized (cVar2) {
            cVar2.f98a.add(oVar);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            w wVar = new w();
            a1.c cVar3 = jVar.g;
            synchronized (cVar3) {
                cls = AssetFileDescriptor.class;
                cVar3.f98a.add(wVar);
            }
        } else {
            cls = AssetFileDescriptor.class;
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = jVar.e();
        w0.a aVar = new w0.a(applicationContext, arrayListE, dVar2, bVar);
        o0 o0Var = new o0(dVar2, new m0(3));
        s sVar = new s(jVar.e(), resources.getDisplayMetrics(), dVar2, bVar);
        if (i11 < 28 || !hVar2.f1003a.containsKey(d.class)) {
            hVar = new s0.h(sVar);
            h0Var = new h0(sVar, bVar);
        } else {
            h0Var = new c0();
            hVar = new s0.i();
        }
        if (i11 >= 28) {
            i10 = i11;
            dVar = dVar2;
            jVar.d("Animation", InputStream.class, Drawable.class, new u0.a(new y0.l(arrayListE, bVar), 1));
            jVar.d("Animation", ByteBuffer.class, Drawable.class, new u0.a(new y0.l(arrayListE, bVar), 0));
        } else {
            dVar = dVar2;
            i10 = i11;
        }
        u0.d dVar3 = new u0.d(applicationContext);
        s0.c cVar4 = new s0.c(bVar);
        x0.a aVar2 = new x0.a();
        x0.d dVar4 = new x0.d();
        ContentResolver contentResolver = applicationContext.getContentResolver();
        jVar.a(ByteBuffer.class, new p0.g());
        jVar.a(InputStream.class, new n0(bVar));
        jVar.d("Bitmap", ByteBuffer.class, Bitmap.class, hVar);
        jVar.d("Bitmap", InputStream.class, Bitmap.class, h0Var);
        String str = Build.FINGERPRINT;
        if ("robolectric".equals(str)) {
            cls2 = ParcelFileDescriptor.class;
        } else {
            e0 e0Var = new e0(sVar);
            cls2 = ParcelFileDescriptor.class;
            jVar.d("Bitmap", cls2, Bitmap.class, e0Var);
        }
        m0.d dVar5 = dVar;
        jVar.d("Bitmap", cls, Bitmap.class, new o0(dVar5, new m0(0)));
        jVar.d("Bitmap", cls2, Bitmap.class, o0Var);
        p0.a aVar3 = p0.a.f2807j;
        jVar.c(Bitmap.class, Bitmap.class, aVar3);
        jVar.d("Bitmap", Bitmap.class, Bitmap.class, new l0());
        jVar.b(Bitmap.class, cVar4);
        jVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new s0.a(resources, hVar));
        jVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new s0.a(resources, h0Var));
        jVar.d("BitmapDrawable", cls2, BitmapDrawable.class, new s0.a(resources, o0Var));
        jVar.b(BitmapDrawable.class, new s0.b(dVar5, cVar4));
        jVar.d("Animation", InputStream.class, w0.c.class, new w0.l(arrayListE, aVar, bVar));
        jVar.d("Animation", ByteBuffer.class, w0.c.class, aVar);
        jVar.b(w0.c.class, new w0.d());
        jVar.c(i0.b.class, i0.b.class, aVar3);
        jVar.d("Bitmap", i0.b.class, Bitmap.class, new w0.j(dVar5));
        jVar.d("legacy_append", Uri.class, Drawable.class, dVar3);
        jVar.d("legacy_append", Uri.class, Bitmap.class, new g0(dVar3, dVar5));
        jVar.h(new a.C0238a());
        jVar.c(File.class, ByteBuffer.class, new i.a());
        jVar.c(File.class, InputStream.class, new o.c());
        jVar.d("legacy_append", File.class, File.class, new v0.a());
        jVar.c(File.class, cls2, new o.b());
        jVar.c(File.class, File.class, aVar3);
        jVar.h(new o.a(bVar));
        if (!"robolectric".equals(str)) {
            jVar.h(new ParcelFileDescriptorRewinder.a());
        }
        n1.n nVar = new n1.n(applicationContext, 3);
        n1.n nVar2 = new n1.n(applicationContext, 1);
        n1.n nVar3 = new n1.n(applicationContext, 2);
        Class cls3 = Integer.TYPE;
        jVar.c(cls3, InputStream.class, nVar);
        jVar.c(Integer.class, InputStream.class, nVar);
        Class cls4 = cls;
        jVar.c(cls3, cls4, nVar2);
        jVar.c(Integer.class, cls4, nVar2);
        jVar.c(cls3, Drawable.class, nVar3);
        jVar.c(Integer.class, Drawable.class, nVar3);
        jVar.c(Uri.class, InputStream.class, new n1.n(applicationContext, 5));
        jVar.c(Uri.class, cls4, new n1.n(applicationContext, 4));
        m0.c cVar5 = new m0.c(resources);
        m0.a aVar4 = new m0.a(resources);
        m0.b bVar2 = new m0.b(resources);
        jVar.c(Integer.class, Uri.class, cVar5);
        jVar.c(cls3, Uri.class, cVar5);
        jVar.c(Integer.class, cls4, aVar4);
        jVar.c(cls3, cls4, aVar4);
        jVar.c(Integer.class, InputStream.class, bVar2);
        jVar.c(cls3, InputStream.class, bVar2);
        jVar.c(String.class, InputStream.class, new l.a());
        jVar.c(Uri.class, InputStream.class, new l.a());
        jVar.c(String.class, InputStream.class, new o0.c());
        jVar.c(String.class, cls2, new o0.b());
        jVar.c(String.class, cls4, new o0.a());
        jVar.c(Uri.class, InputStream.class, new b.C0234b(applicationContext.getAssets()));
        jVar.c(Uri.class, cls4, new b.a(applicationContext.getAssets()));
        jVar.c(Uri.class, InputStream.class, new b.a(applicationContext));
        jVar.c(Uri.class, InputStream.class, new c.a(applicationContext));
        if (i10 >= 29) {
            jVar.c(Uri.class, InputStream.class, new q0.f(applicationContext));
            jVar.c(Uri.class, cls2, new q0.e(applicationContext));
        }
        boolean zContainsKey = hVar2.f1003a.containsKey(e.c.class);
        jVar.c(Uri.class, InputStream.class, new q0.c(contentResolver, zContainsKey));
        jVar.c(Uri.class, cls2, new q0.b(contentResolver, zContainsKey));
        jVar.c(Uri.class, cls4, new q0.a(contentResolver, zContainsKey));
        jVar.c(Uri.class, InputStream.class, new s0.a());
        jVar.c(URL.class, InputStream.class, new i.a());
        jVar.c(Uri.class, File.class, new x.a(applicationContext));
        jVar.c(p0.s.class, InputStream.class, new a.C0235a());
        jVar.c(byte[].class, ByteBuffer.class, new d.a());
        jVar.c(byte[].class, InputStream.class, new d.b());
        jVar.c(Uri.class, Uri.class, aVar3);
        jVar.c(Drawable.class, Drawable.class, aVar3);
        jVar.d("legacy_append", Drawable.class, Drawable.class, new u0.e());
        jVar.i(Bitmap.class, BitmapDrawable.class, new x0.b(resources));
        jVar.i(Bitmap.class, byte[].class, aVar2);
        jVar.i(Drawable.class, byte[].class, new x0.c(dVar5, aVar2, dVar4));
        jVar.i(w0.c.class, byte[].class, dVar4);
        s0.o0 o0Var2 = new s0.o0(dVar5, new s0.m0(1));
        jVar.d("legacy_append", ByteBuffer.class, Bitmap.class, o0Var2);
        jVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new s0.a(resources, o0Var2));
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return jVar;
        }
        it.next().getClass();
        throw new ClassCastException();
    }
}
