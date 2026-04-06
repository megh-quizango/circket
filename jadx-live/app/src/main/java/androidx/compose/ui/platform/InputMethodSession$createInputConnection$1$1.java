package androidx.compose.ui.platform;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.WeakReference;
import androidx.compose.ui.text.input.NullableInputConnectionWrapper;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodSession$createInputConnection$1$1 extends t implements s9.c {
    final /* synthetic */ InputMethodSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputMethodSession$createInputConnection$1$1(InputMethodSession inputMethodSession) {
        super(1);
        this.this$0 = inputMethodSession;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NullableInputConnectionWrapper) obj);
        return r0.f1833a;
    }

    public final void invoke(NullableInputConnectionWrapper nullableInputConnectionWrapper) {
        nullableInputConnectionWrapper.disposeDelegate();
        MutableVector mutableVector = this.this$0.connections;
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (s.b((WeakReference) objArr[i10], nullableInputConnectionWrapper)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.this$0.connections.removeAt(i10);
        }
        if (this.this$0.connections.getSize() == 0) {
            this.this$0.onAllConnectionsClosed.invoke();
        }
    }
}
