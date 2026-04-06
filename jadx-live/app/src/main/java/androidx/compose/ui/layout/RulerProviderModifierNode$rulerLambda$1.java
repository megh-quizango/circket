package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.collection.MutableObjectList;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableState;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RulerProviderModifierNode$rulerLambda$1 extends t implements c {
    final /* synthetic */ InsetsListener $insetsListener;
    final /* synthetic */ RulerProviderModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RulerProviderModifierNode$rulerLambda$1(RulerProviderModifierNode rulerProviderModifierNode, InsetsListener insetsListener) {
        super(1);
        this.this$0 = rulerProviderModifierNode;
        this.$insetsListener = insetsListener;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RulerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(RulerScope rulerScope) {
        RulerProviderModifierNode rulerProviderModifierNode = this.this$0;
        rulerProviderModifierNode.setPreviousGeneration(rulerProviderModifierNode.getGeneration().getIntValue());
        if (this.this$0.getPreviousGeneration() > 0) {
            long jMo5551getSizeYbymL2g = rulerScope.getCoordinates().mo5551getSizeYbymL2g();
            ScatterMap<Object, WindowWindowInsetsAnimationValues> insetsValues = this.$insetsListener.getInsetsValues();
            int i10 = (int) (jMo5551getSizeYbymL2g >> 32);
            int i11 = (int) (jMo5551getSizeYbymL2g & 4294967295L);
            WindowInsetsRulers[] windowInsetsRulersArr = WindowInsetsRulers_androidKt.AnimatableInsetsRulers;
            int length = windowInsetsRulersArr.length;
            int i12 = 0;
            while (i12 < length) {
                WindowInsetsRulers windowInsetsRulers = windowInsetsRulersArr[i12];
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = insetsValues.get(windowInsetsRulers);
                s.d(windowWindowInsetsAnimationValues);
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = windowWindowInsetsAnimationValues;
                RulerScope rulerScope2 = rulerScope;
                WindowInsetsRulers_androidKt.m5666provideInsetsValuescytEWk0(rulerScope2, windowInsetsRulers.getCurrent(), windowWindowInsetsAnimationValues2.m5667getCurrenthdzbrEE(), i10, i11);
                if (windowWindowInsetsAnimationValues2.isAnimating()) {
                    WindowInsetsRulers_androidKt.m5666provideInsetsValuescytEWk0(rulerScope2, windowWindowInsetsAnimationValues2.getSource(), windowWindowInsetsAnimationValues2.m5669getSourceValueInsetshdzbrEE(), i10, i11);
                    WindowInsetsRulers_androidKt.m5666provideInsetsValuescytEWk0(rulerScope2, windowWindowInsetsAnimationValues2.getTarget(), windowWindowInsetsAnimationValues2.m5670getTargetValueInsetshdzbrEE(), i10, i11);
                }
                WindowInsetsRulers_androidKt.m5666provideInsetsValuescytEWk0(rulerScope2, windowInsetsRulers.getMaximum(), windowWindowInsetsAnimationValues2.m5668getMaximumhdzbrEE(), i10, i11);
                i12++;
                rulerScope = rulerScope2;
            }
            RulerScope rulerScope3 = rulerScope;
            if (this.this$0.getCutoutRects().isNotEmpty()) {
                MutableObjectList<MutableState<Rect>> cutoutRects = this.this$0.getCutoutRects();
                RulerProviderModifierNode rulerProviderModifierNode2 = this.this$0;
                Object[] objArr = cutoutRects.content;
                int i13 = cutoutRects._size;
                for (int i14 = 0; i14 < i13; i14++) {
                    MutableState mutableState = (MutableState) objArr[i14];
                    RectRulers rectRulers = rulerProviderModifierNode2.getCutoutRulers().get(i14);
                    Rect rect = (Rect) mutableState.getValue();
                    rulerScope3.provides(rectRulers.getLeft(), rect.left);
                    rulerScope3.provides(rectRulers.getTop(), rect.top);
                    rulerScope3.provides(rectRulers.getRight(), rect.right);
                    rulerScope3.provides(rectRulers.getBottom(), rect.bottom);
                }
            }
        }
    }
}
