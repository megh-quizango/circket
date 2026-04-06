package androidx.compose.foundation.text.input.internal.selection;

import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.ui.text.TextRange;
import d9.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextPreparedSelectionKt {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IndexTransformationType.values().length];
            try {
                iArr[IndexTransformationType.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IndexTransformationType.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IndexTransformationType.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IndexTransformationType.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @VisibleForTesting
    public static final int calculateAdjacentCursorPosition(String str, int i10, boolean z10, TransformedTextFieldState transformedTextFieldState) {
        int iFindFollowingBreak = z10 ? StringHelpers_androidKt.findFollowingBreak(str, i10) : StringHelpers_androidKt.findPrecedingBreak(str, i10);
        if (iFindFollowingBreak == -1) {
            return i10;
        }
        long jM1256mapFromTransformedjx7JFs = transformedTextFieldState.m1256mapFromTransformedjx7JFs(iFindFollowingBreak);
        long jM1259mapToTransformedGEjPoXI = transformedTextFieldState.m1259mapToTransformedGEjPoXI(jM1256mapFromTransformedjx7JFs);
        int i11 = WhenMappings.$EnumSwitchMapping$0[((TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) && TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Untransformed : (TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? (!TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion : IndexTransformationType.Replacement).ordinal()];
        if (i11 == 1 || i11 == 2) {
            return iFindFollowingBreak;
        }
        if (i11 == 3) {
            return z10 ? TextRange.m6301getEndimpl(jM1259mapToTransformedGEjPoXI) : TextRange.m6306getStartimpl(jM1259mapToTransformedGEjPoXI);
        }
        if (i11 != 4) {
            throw new o();
        }
        if (z10) {
            if (iFindFollowingBreak == TextRange.m6306getStartimpl(jM1259mapToTransformedGEjPoXI)) {
                transformedTextFieldState.setSelectionWedgeAffinity(new SelectionWedgeAffinity(WedgeAffinity.Start));
                return iFindFollowingBreak;
            }
            transformedTextFieldState.setSelectionWedgeAffinity(new SelectionWedgeAffinity(WedgeAffinity.End));
            return i10;
        }
        if (iFindFollowingBreak == TextRange.m6301getEndimpl(jM1259mapToTransformedGEjPoXI)) {
            transformedTextFieldState.setSelectionWedgeAffinity(new SelectionWedgeAffinity(WedgeAffinity.End));
            return iFindFollowingBreak;
        }
        transformedTextFieldState.setSelectionWedgeAffinity(new SelectionWedgeAffinity(WedgeAffinity.Start));
        return i10;
    }
}
