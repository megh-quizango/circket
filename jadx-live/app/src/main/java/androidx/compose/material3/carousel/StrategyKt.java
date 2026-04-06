package androidx.compose.material3.carousel;

import androidx.collection.FloatList;
import androidx.collection.FloatListKt;
import androidx.collection.MutableFloatList;
import androidx.compose.ui.util.MathHelpersKt;
import d9.r0;
import e9.d0;
import e9.e0;
import e9.m0;
import e9.p0;
import e9.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class StrategyKt {

    /* JADX INFO: renamed from: androidx.compose.material3.carousel.StrategyKt$moveKeylineAndCreateShiftedKeylineList$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ int $dstIndex;
        final /* synthetic */ KeylineList $from;
        final /* synthetic */ int $srcIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeylineList keylineList, int i10, int i11) {
            super(1);
            this.$from = keylineList;
            this.$srcIndex = i10;
            this.$dstIndex = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((KeylineListScope) obj);
            return r0.f1833a;
        }

        public final void invoke(KeylineListScope keylineListScope) {
            List listMove = StrategyKt.move(m0.T(this.$from), this.$srcIndex, this.$dstIndex);
            int size = listMove.size();
            for (int i10 = 0; i10 < size; i10++) {
                Keyline keyline = (Keyline) listMove.get(i10);
                keylineListScope.add(keyline.getSize(), keyline.isAnchor());
            }
        }
    }

    private static final KeylineList createShiftedKeylineListForContentPadding(KeylineList keylineList, float f, float f8, float f10, Keyline keyline, int i10) {
        ArrayList arrayList = new ArrayList(keylineList.size());
        int size = keylineList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Keyline keyline2 = keylineList.get(i11);
            if (!keyline2.isAnchor()) {
                arrayList.add(keyline2);
            }
        }
        float size2 = f10 / arrayList.size();
        KeylineList keylineListKeylineListOf = KeylineListKt.keylineListOf(f, f8, i10, (keyline.getOffset() - (size2 / 2.0f)) + f10, new StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1(keylineList, size2));
        ArrayList arrayList2 = new ArrayList(keylineListKeylineListOf.size());
        int size3 = keylineListKeylineListOf.size();
        for (int i12 = 0; i12 < size3; i12++) {
            arrayList2.add(Keyline.copy$default(keylineListKeylineListOf.get(i12), 0.0f, 0.0f, keylineList.get(i12).getUnadjustedOffset(), false, false, false, 0.0f, 123, null));
        }
        return new KeylineList(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<KeylineList> getEndKeylineSteps(KeylineList keylineList, float f, float f8, float f10) {
        if (keylineList.isEmpty()) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineList);
        if (keylineList.isLastFocalItemAtEndOfContainer(f)) {
            if (f10 == 0.0f) {
                return arrayList;
            }
            arrayList.add(createShiftedKeylineListForContentPadding(keylineList, f, f8, -f10, keylineList.getLastFocal(), keylineList.getLastFocalIndex()));
            return arrayList;
        }
        int lastFocalIndex = keylineList.getLastFocalIndex();
        int lastNonAnchorIndex = keylineList.getLastNonAnchorIndex();
        int i10 = lastNonAnchorIndex - lastFocalIndex;
        if (i10 <= 0 && keylineList.getLastFocal().getCutoff() > 0.0f) {
            arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList, 0, 0, f, f8));
            return arrayList;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            KeylineList keylineList2 = (KeylineList) m0.H(arrayList);
            int i12 = lastNonAnchorIndex - i11;
            arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList2, keylineList.getLastNonAnchorIndex(), i12 < d0.h(keylineList) ? keylineList2.lastIndexBeforeFocalRangeWithSize(keylineList.get(i12 + 1).getSize()) + 1 : 0, f, f8));
        }
        if (f10 == 0.0f) {
            return arrayList;
        }
        arrayList.set(d0.h(arrayList), createShiftedKeylineListForContentPadding((KeylineList) m0.H(arrayList), f, f8, -f10, ((KeylineList) m0.H(arrayList)).getLastFocal(), ((KeylineList) m0.H(arrayList)).getLastFocalIndex()));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getEndShiftDistance(List<KeylineList> list, float f) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((Keyline) m0.H((List) m0.B(list))).getUnadjustedOffset() - ((Keyline) m0.H((List) m0.H(list))).getUnadjustedOffset(), f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShiftPointRange getShiftPointRange(int i10, FloatList floatList, float f) {
        float f8 = floatList.get(0);
        Iterator it = h.h(1, i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((w0) it).nextInt();
            float f10 = floatList.get(iNextInt);
            if (f <= f10) {
                return new ShiftPointRange(iNextInt - 1, iNextInt, lerp(0.0f, 1.0f, f8, f10, f));
            }
            f8 = f10;
        }
        return new ShiftPointRange(0, 0, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<KeylineList> getStartKeylineSteps(KeylineList keylineList, float f, float f8, float f10) {
        if (keylineList.isEmpty()) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineList);
        if (keylineList.isFirstFocalItemAtStartOfContainer()) {
            if (f10 == 0.0f) {
                return arrayList;
            }
            arrayList.add(createShiftedKeylineListForContentPadding(keylineList, f, f8, f10, keylineList.getFirstFocal(), keylineList.getFirstFocalIndex()));
            return arrayList;
        }
        int firstNonAnchorIndex = keylineList.getFirstNonAnchorIndex();
        int firstFocalIndex = keylineList.getFirstFocalIndex() - firstNonAnchorIndex;
        if (firstFocalIndex <= 0 && keylineList.getFirstFocal().getCutoff() > 0.0f) {
            arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList, 0, 0, f, f8));
            return arrayList;
        }
        for (int i10 = 0; i10 < firstFocalIndex; i10++) {
            KeylineList keylineList2 = (KeylineList) m0.H(arrayList);
            int i11 = firstNonAnchorIndex + i10;
            int iH = d0.h(keylineList);
            if (i11 > 0) {
                iH = keylineList2.firstIndexAfterFocalRangeWithSize(keylineList.get(i11 - 1).getSize()) - 1;
            }
            arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList2, keylineList.getFirstNonAnchorIndex(), iH, f, f8));
        }
        if (f10 == 0.0f) {
            return arrayList;
        }
        arrayList.set(d0.h(arrayList), createShiftedKeylineListForContentPadding((KeylineList) m0.H(arrayList), f, f8, f10, ((KeylineList) m0.H(arrayList)).getFirstFocal(), ((KeylineList) m0.H(arrayList)).getFirstFocalIndex()));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float getStartShiftDistance(List<KeylineList> list, float f) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((Keyline) m0.B((List) m0.H(list))).getUnadjustedOffset() - ((Keyline) m0.B((List) m0.B(list))).getUnadjustedOffset(), f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FloatList getStepInterpolationPoints(float f, List<KeylineList> list, boolean z10) {
        MutableFloatList mutableFloatListMutableFloatListOf = FloatListKt.mutableFloatListOf(0.0f);
        if (f != 0.0f && !list.isEmpty()) {
            f fVarH = h.h(1, list.size());
            ArrayList arrayList = new ArrayList(e0.n(fVarH, 10));
            Iterator it = fVarH.iterator();
            while (it.hasNext()) {
                int iNextInt = ((w0) it).nextInt();
                int i10 = iNextInt - 1;
                KeylineList keylineList = list.get(i10);
                KeylineList keylineList2 = list.get(iNextInt);
                arrayList.add(Boolean.valueOf(mutableFloatListMutableFloatListOf.add(iNextInt == d0.h(list) ? 1.0f : mutableFloatListMutableFloatListOf.get(i10) + ((z10 ? ((Keyline) m0.B(keylineList2)).getUnadjustedOffset() - ((Keyline) m0.B(keylineList)).getUnadjustedOffset() : ((Keyline) m0.H(keylineList)).getUnadjustedOffset() - ((Keyline) m0.H(keylineList2)).getUnadjustedOffset()) / f))));
            }
        }
        return mutableFloatListMutableFloatListOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float lerp(float f, float f8, float f10, float f11, float f12) {
        return f12 <= f10 ? f : f12 >= f11 ? f8 : MathHelpersKt.lerp(f, f8, (f12 - f10) / (f11 - f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Keyline> move(List<Keyline> list, int i10, int i11) {
        Keyline keyline = list.get(i10);
        list.remove(i10);
        list.add(i11, keyline);
        return list;
    }

    private static final KeylineList moveKeylineAndCreateShiftedKeylineList(KeylineList keylineList, int i10, int i11, float f, float f8) {
        int i12 = i10 > i11 ? 1 : -1;
        return KeylineListKt.keylineListOf(f, f8, keylineList.getPivotIndex() + i12, keylineList.getPivot().getOffset() + (((keylineList.get(i10).getSize() - keylineList.get(i10).getCutoff()) + f8) * i12), new AnonymousClass1(keylineList, i10, i11));
    }
}
