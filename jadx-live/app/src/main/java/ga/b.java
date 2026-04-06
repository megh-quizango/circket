package ga;

import android.text.Spannable;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import d9.r0;
import ea.f0;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import na.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2186j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f2186j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i10 = this.f2186j;
        r0 r0Var = r0.f1833a;
        Object obj4 = this.l;
        Object obj5 = this.k;
        switch (i10) {
            case 0:
                AtomicLongFieldUpdater atomicLongFieldUpdater = c.l;
                f0.i((s9.c) obj5, obj4, (i9.j) obj3);
                return r0Var;
            case 1:
                return SpannableExtensions_androidKt.setFontAttributes$lambda$12((Spannable) obj5, (s9.g) obj4, (SpanStyle) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            default:
                na.b bVar = (na.b) obj5;
                b.a aVar = (b.a) obj4;
                na.b.h.set(bVar, aVar.k);
                bVar.f(aVar.k);
                return r0Var;
        }
    }
}
