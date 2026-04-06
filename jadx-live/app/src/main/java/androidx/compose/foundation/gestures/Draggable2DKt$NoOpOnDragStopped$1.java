package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import j9.a;
import k9.e;
import k9.j;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStopped$1", f = "Draggable2D.kt", l = {}, m = "invokeSuspend")
public final class Draggable2DKt$NoOpOnDragStopped$1 extends j implements f {
    int label;

    public Draggable2DKt$NoOpOnDragStopped$1(i9.e<? super Draggable2DKt$NoOpOnDragStopped$1> eVar) {
        super(3, eVar);
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m448invokeLuvzFrg((c0) obj, ((Velocity) obj2).m7086unboximpl(), (i9.e) obj3);
    }

    /* JADX INFO: renamed from: invoke-LuvzFrg, reason: not valid java name */
    public final Object m448invokeLuvzFrg(c0 c0Var, long j10, i9.e<? super r0> eVar) {
        return new Draggable2DKt$NoOpOnDragStopped$1(eVar).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.p0(obj);
        return r0.f1833a;
    }
}
