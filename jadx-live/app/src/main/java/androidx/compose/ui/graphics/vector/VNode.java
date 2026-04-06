package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class VNode {
    public static final int $stable = 8;
    private c invalidateListener;

    public /* synthetic */ VNode(k kVar) {
        this();
    }

    public abstract void draw(DrawScope drawScope);

    public c getInvalidateListener$ui_release() {
        return this.invalidateListener;
    }

    public final void invalidate() {
        c invalidateListener$ui_release = getInvalidateListener$ui_release();
        if (invalidateListener$ui_release != null) {
            invalidateListener$ui_release.invoke(this);
        }
    }

    public void setInvalidateListener$ui_release(c cVar) {
        this.invalidateListener = cVar;
    }

    private VNode() {
    }
}
