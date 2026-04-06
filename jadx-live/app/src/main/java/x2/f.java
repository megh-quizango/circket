package x2;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f3982a;
    public final /* synthetic */ TextPaint b;
    public final /* synthetic */ h c;
    public final /* synthetic */ g d;

    public f(g gVar, Context context, TextPaint textPaint, h hVar) {
        this.d = gVar;
        this.f3982a = context;
        this.b = textPaint;
        this.c = hVar;
    }

    @Override // x2.h
    public final void a(int i10) {
        this.c.a(i10);
    }

    @Override // x2.h
    public final void b(Typeface typeface, boolean z10) {
        this.d.f(this.f3982a, this.b, typeface);
        this.c.b(typeface, z10);
    }
}
