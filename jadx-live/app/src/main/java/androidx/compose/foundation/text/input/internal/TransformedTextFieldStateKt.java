package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransformedTextFieldStateKt {
    public static final <R> R getIndexTransformationType(TransformedTextFieldState transformedTextFieldState, int i10, s9.f fVar) {
        long jM1256mapFromTransformedjx7JFs = transformedTextFieldState.m1256mapFromTransformedjx7JFs(i10);
        long jM1259mapToTransformedGEjPoXI = transformedTextFieldState.m1259mapToTransformedGEjPoXI(jM1256mapFromTransformedjx7JFs);
        return (R) fVar.invoke((TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) && TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Untransformed : (TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? (!TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion : IndexTransformationType.Replacement, TextRange.m6294boximpl(jM1256mapFromTransformedjx7JFs), TextRange.m6294boximpl(jM1259mapToTransformedGEjPoXI));
    }
}
