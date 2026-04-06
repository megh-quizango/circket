package androidx.activity.contextaware;

import android.content.Context;
import com.bumptech.glide.d;
import d9.u;
import ea.i;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    final /* synthetic */ i $co;
    final /* synthetic */ c $onContextAvailable;

    public ContextAwareKt$withContextAvailable$2$listener$1(i iVar, c cVar) {
        this.$co = iVar;
        this.$onContextAvailable = cVar;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objD;
        s.g(context, "context");
        i iVar = this.$co;
        c cVar = this.$onContextAvailable;
        try {
            int i10 = u.f1836j;
            objD = cVar.invoke(context);
        } catch (Throwable th) {
            int i11 = u.f1836j;
            objD = d.D(th);
        }
        iVar.resumeWith(objD);
    }
}
