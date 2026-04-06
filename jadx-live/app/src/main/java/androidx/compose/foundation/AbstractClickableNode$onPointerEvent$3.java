package androidx.compose.foundation;

import androidx.compose.ui.input.pointer.PointerInputScope;
import com.bumptech.glide.d;
import d9.r0;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3", f = "Clickable.kt", l = {1042}, m = "invokeSuspend")
public final class AbstractClickableNode$onPointerEvent$3 extends j implements s9.e {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractClickableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClickableNode$onPointerEvent$3(AbstractClickableNode abstractClickableNode, i9.e<? super AbstractClickableNode$onPointerEvent$3> eVar) {
        super(2, eVar);
        this.this$0 = abstractClickableNode;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        AbstractClickableNode$onPointerEvent$3 abstractClickableNode$onPointerEvent$3 = new AbstractClickableNode$onPointerEvent$3(this.this$0, eVar);
        abstractClickableNode$onPointerEvent$3.L$0 = obj;
        return abstractClickableNode$onPointerEvent$3;
    }

    @Override // s9.e
    public final Object invoke(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
        return ((AbstractClickableNode$onPointerEvent$3) create(pointerInputScope, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            AbstractClickableNode abstractClickableNode = this.this$0;
            this.label = 1;
            if (abstractClickableNode.clickPointerInput(pointerInputScope, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
