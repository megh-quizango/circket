package androidx.compose.material3.carousel;

import androidx.compose.ui.util.MathHelpersKt;
import java.util.ArrayList;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class KeylineListKt {
    public static final KeylineList emptyKeylineList() {
        return KeylineList.Companion.getEmpty();
    }

    public static final KeylineList keylineListOf(float f, float f8, int i10, float f10, c cVar) {
        KeylineListScopeImpl keylineListScopeImpl = new KeylineListScopeImpl();
        cVar.invoke(keylineListScopeImpl);
        return keylineListScopeImpl.createWithPivot(f, f8, i10, f10);
    }

    /* JADX INFO: renamed from: keylineListOf-WNYm7Xg, reason: not valid java name */
    public static final KeylineList m2654keylineListOfWNYm7Xg(float f, float f8, int i10, c cVar) {
        KeylineListScopeImpl keylineListScopeImpl = new KeylineListScopeImpl();
        cVar.invoke(keylineListScopeImpl);
        return keylineListScopeImpl.m2655createWithAlignmentwaks0t8(f, f8, i10);
    }

    public static final Keyline lerp(Keyline keyline, Keyline keyline2, float f) {
        return new Keyline(MathHelpersKt.lerp(keyline.getSize(), keyline2.getSize(), f), MathHelpersKt.lerp(keyline.getOffset(), keyline2.getOffset(), f), MathHelpersKt.lerp(keyline.getUnadjustedOffset(), keyline2.getUnadjustedOffset(), f), f < 0.5f ? keyline.isFocal() : keyline2.isFocal(), f < 0.5f ? keyline.isAnchor() : keyline2.isAnchor(), f < 0.5f ? keyline.isPivot() : keyline2.isPivot(), MathHelpersKt.lerp(keyline.getCutoff(), keyline2.getCutoff(), f));
    }

    public static final KeylineList lerp(KeylineList keylineList, KeylineList keylineList2, float f) {
        ArrayList arrayList = new ArrayList(keylineList.size());
        int size = keylineList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(lerp(keylineList.get(i10), keylineList2.get(i10), f));
        }
        return new KeylineList(arrayList);
    }
}
