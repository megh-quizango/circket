package androidx.compose.ui.scrollcapture;

import androidx.compose.foundation.b;
import d9.r0;
import k9.c;
import s9.e;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class RelativeScroller {
    private float scrollAmount;
    private final e scrollBy;
    private final int viewportSize;

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.RelativeScroller$scrollBy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", l = {296}, m = "scrollBy")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RelativeScroller.this.scrollBy(0.0f, this);
        }
    }

    public RelativeScroller(int i10, e eVar) {
        this.viewportSize = i10;
        this.scrollBy = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object scrollBy(float r5, i9.e<? super d9.r0> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.scrollcapture.RelativeScroller.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.ui.scrollcapture.RelativeScroller$scrollBy$1 r0 = (androidx.compose.ui.scrollcapture.RelativeScroller.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.scrollcapture.RelativeScroller$scrollBy$1 r0 = new androidx.compose.ui.scrollcapture.RelativeScroller$scrollBy$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            com.bumptech.glide.d.p0(r6)
            goto L42
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            com.bumptech.glide.d.p0(r6)
            s9.e r6 = r4.scrollBy
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r2, r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.scrollAmount
            float r6 = r6 + r5
            r4.scrollAmount = r6
            d9.r0 r5 = d9.r0.f1833a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.scrollcapture.RelativeScroller.scrollBy(float, i9.e):java.lang.Object");
    }

    public final float getScrollAmount() {
        return this.scrollAmount;
    }

    public final int mapOffsetToViewport(int i10) {
        return h.c(i10 - u9.c.b(this.scrollAmount), 0, this.viewportSize);
    }

    public final void reset() {
        this.scrollAmount = 0.0f;
    }

    public final Object scrollRangeIntoView(int i10, int i11, i9.e<? super r0> eVar) {
        if (i10 > i11) {
            throw new IllegalArgumentException(b.r("Expected min=", i10, " ≤ max=", i11).toString());
        }
        int i12 = i11 - i10;
        int i13 = this.viewportSize;
        if (i12 > i13) {
            StringBuilder sbP = a5.a.p(i12, "Expected range (", ") to be ≤ viewportSize=");
            sbP.append(this.viewportSize);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        float f = i10;
        float f8 = this.scrollAmount;
        r0 r0Var = r0.f1833a;
        if (f >= f8 && i11 <= i13 + f8) {
            return r0Var;
        }
        if (f >= f8) {
            i10 = i11 - i13;
        }
        Object objScrollTo = scrollTo(i10, eVar);
        return objScrollTo == j9.a.f2417j ? objScrollTo : r0Var;
    }

    public final Object scrollTo(float f, i9.e<? super r0> eVar) {
        Object objScrollBy = scrollBy(f - this.scrollAmount, eVar);
        return objScrollBy == j9.a.f2417j ? objScrollBy : r0.f1833a;
    }
}
