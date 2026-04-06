package androidx.compose.ui.node;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.layout.Ruler;
import e9.a0;
import java.util.Arrays;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class RulerTrackingMap {
    private int size;
    private Ruler[] rulers = new Ruler[32];
    private float[] values = new float[32];
    private byte[] accessFlags = new byte[32];
    private MutableScatterSet<WeakReference<LayoutNode>> layoutNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet<Ruler> newRulers = ScatterSetKt.mutableScatterSetOf();

    public final void clear() {
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            this.rulers[i11] = null;
            this.values[i11] = Float.NaN;
            this.accessFlags[i11] = 0;
        }
        this.size = 0;
    }

    public final boolean contains(Ruler ruler) {
        return a0.w(this.rulers, ruler);
    }

    public final float getOrDefault(Ruler ruler, float f) {
        int iF = a0.F(this.rulers, ruler);
        return iF < 0 ? f : this.values[iF];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyChanged(boolean r23, androidx.compose.ui.node.LookaheadCapablePlaceable r24, androidx.collection.MutableScatterMap<androidx.compose.ui.layout.Ruler, androidx.collection.MutableScatterSet<androidx.compose.ui.node.WeakReference<androidx.compose.ui.node.LayoutNode>>> r25) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.RulerTrackingMap.notifyChanged(boolean, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.collection.MutableScatterMap):void");
    }

    public final void set(Ruler ruler, float f) {
        int iF = a0.F(this.rulers, ruler);
        if (iF >= 0) {
            float[] fArr = this.values;
            if (fArr[iF] != f) {
                fArr[iF] = f;
                this.accessFlags[iF] = 1;
                return;
            } else {
                byte[] bArr = this.accessFlags;
                if (bArr[iF] == 2) {
                    bArr[iF] = 0;
                    return;
                }
                return;
            }
        }
        int i10 = this.size;
        Ruler[] rulerArr = this.rulers;
        if (i10 == rulerArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(rulerArr, i11);
            s.f(objArrCopyOf, "copyOf(...)");
            this.rulers = (Ruler[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.values, i11);
            s.f(fArrCopyOf, "copyOf(...)");
            this.values = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.accessFlags, i11);
            s.f(bArrCopyOf, "copyOf(...)");
            this.accessFlags = bArrCopyOf;
        }
        this.rulers[i10] = ruler;
        this.accessFlags[i10] = 3;
        this.values[i10] = f;
        this.size++;
    }
}
