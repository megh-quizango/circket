package androidx.compose.ui.platform;

import android.view.MotionEvent;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$dispatchGenericMotionEvent$handled$1 extends t implements s9.a {
    final /* synthetic */ MotionEvent $motionEvent;
    final /* synthetic */ AndroidComposeView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$dispatchGenericMotionEvent$handled$1(AndroidComposeView androidComposeView, MotionEvent motionEvent) {
        super(0);
        this.this$0 = androidComposeView;
        this.$motionEvent = motionEvent;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent(this.$motionEvent));
    }
}
