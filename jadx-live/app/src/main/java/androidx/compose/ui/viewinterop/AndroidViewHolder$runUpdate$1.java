package androidx.compose.ui.viewinterop;

import android.view.ViewParent;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidViewHolder$runUpdate$1 extends t implements s9.a {
    final /* synthetic */ AndroidViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$runUpdate$1(AndroidViewHolder androidViewHolder) {
        super(0);
        this.this$0 = androidViewHolder;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m7092invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m7092invoke() {
        if (this.this$0.hasUpdateBlock && this.this$0.isAttachedToWindow()) {
            ViewParent parent = this.this$0.getView().getParent();
            AndroidViewHolder androidViewHolder = this.this$0;
            if (parent == androidViewHolder) {
                androidViewHolder.getSnapshotObserver().observeReads$ui_release(this.this$0, AndroidViewHolder.OnCommitAffectingUpdate, this.this$0.getUpdate());
            }
        }
    }
}
