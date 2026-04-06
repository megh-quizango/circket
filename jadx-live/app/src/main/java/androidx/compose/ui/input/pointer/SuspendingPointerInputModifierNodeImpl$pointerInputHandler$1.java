package androidx.compose.ui.input.pointer;

import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1", f = "SuspendingPointerInputFilter.kt", l = {}, m = "invokeSuspend")
public final class SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1 extends j implements s9.e {
    int label;

    public SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1(i9.e<? super SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1> eVar) {
        super(2, eVar);
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1(eVar);
    }

    @Override // s9.e
    public final Object invoke(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
        return ((SuspendingPointerInputModifierNodeImpl$pointerInputHandler$1) create(pointerInputScope, eVar)).invokeSuspend(r0.f1833a);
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
