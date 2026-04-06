package androidx.compose.ui.autofill;

import androidx.compose.ui.semantics.SemanticsInfo;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidAutofillManager$requestAutofill$1 extends t implements g {
    final /* synthetic */ SemanticsInfo $semanticsInfo;
    final /* synthetic */ AndroidAutofillManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAutofillManager$requestAutofill$1(AndroidAutofillManager androidAutofillManager, SemanticsInfo semanticsInfo) {
        super(4);
        this.this$0 = androidAutofillManager;
        this.$semanticsInfo = semanticsInfo;
    }

    @Override // s9.g
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
        return r0.f1833a;
    }

    public final void invoke(int i10, int i11, int i12, int i13) {
        this.this$0.reusableRect.set(i10, i11, i12, i13);
        this.this$0.getPlatformAutofillManager().requestAutofill(this.this$0.view, this.$semanticsInfo.getSemanticsId(), this.this$0.reusableRect);
    }
}
