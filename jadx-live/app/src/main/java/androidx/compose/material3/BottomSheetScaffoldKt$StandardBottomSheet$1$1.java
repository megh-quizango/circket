package androidx.compose.material3;

import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BottomSheetScaffoldKt$StandardBottomSheet$1$1 extends t implements e {
    final /* synthetic */ float $peekHeightPx;
    final /* synthetic */ SheetState $state;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SheetValue.values().length];
            try {
                iArr[SheetValue.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SheetValue.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SheetValue.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$StandardBottomSheet$1$1(SheetState sheetState, float f) {
        super(2);
        this.$state = sheetState;
        this.$peekHeightPx = f;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m1536invokeGpV2Q24(((IntSize) obj).m7014unboximpl(), ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[PHI: r4
  0x003c: PHI (r4v7 androidx.compose.material3.SheetValue) = 
  (r4v5 androidx.compose.material3.SheetValue)
  (r4v8 androidx.compose.material3.SheetValue)
  (r4v9 androidx.compose.material3.SheetValue)
  (r4v10 androidx.compose.material3.SheetValue)
  (r4v11 androidx.compose.material3.SheetValue)
  (r4v12 androidx.compose.material3.SheetValue)
  (r4v13 androidx.compose.material3.SheetValue)
 binds: [B:29:0x0077, B:20:0x005c, B:23:0x0065, B:26:0x006e, B:9:0x003a, B:12:0x0044, B:15:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: invoke-GpV2Q24, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d9.q m1536invokeGpV2Q24(long r2, long r4) {
        /*
            r1 = this;
            int r4 = androidx.compose.ui.unit.Constraints.m6791getMaxHeightimpl(r4)
            float r4 = (float) r4
            int r2 = androidx.compose.ui.unit.IntSize.m7009getHeightimpl(r2)
            float r2 = (float) r2
            androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1$newAnchors$1 r3 = new androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1$newAnchors$1
            androidx.compose.material3.SheetState r5 = r1.$state
            float r0 = r1.$peekHeightPx
            r3.<init>(r5, r4, r0, r2)
            androidx.compose.material3.internal.DraggableAnchors r2 = androidx.compose.material3.internal.AnchoredDraggableKt.DraggableAnchors(r3)
            androidx.compose.material3.SheetState r3 = r1.$state
            androidx.compose.material3.internal.AnchoredDraggableState r3 = r3.getAnchoredDraggableState$material3_release()
            java.lang.Object r3 = r3.getTargetValue()
            androidx.compose.material3.SheetValue r3 = (androidx.compose.material3.SheetValue) r3
            int[] r4 = androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1.WhenMappings.$EnumSwitchMapping$0
            int r5 = r3.ordinal()
            r4 = r4[r5]
            r5 = 1
            if (r4 == r5) goto L71
            r5 = 2
            if (r4 == r5) goto L56
            r5 = 3
            if (r4 != r5) goto L50
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Expanded
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L3e
        L3c:
            r3 = r4
            goto L7a
        L3e:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.PartiallyExpanded
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L47
            goto L3c
        L47:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Hidden
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L7a
            goto L3c
        L50:
            d9.o r2 = new d9.o
            r2.<init>()
            throw r2
        L56:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.PartiallyExpanded
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L5f
            goto L3c
        L5f:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Expanded
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L68
            goto L3c
        L68:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Hidden
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L7a
            goto L3c
        L71:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Hidden
            boolean r5 = r2.hasAnchorFor(r4)
            if (r5 == 0) goto L7a
            goto L3c
        L7a:
            d9.q r4 = new d9.q
            r4.<init>(r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1.m1536invokeGpV2Q24(long, long):d9.q");
    }
}
