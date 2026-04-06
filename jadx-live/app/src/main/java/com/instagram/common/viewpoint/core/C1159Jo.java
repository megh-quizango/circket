package com.instagram.common.viewpoint.core;

import android.text.Layout;
import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1159Jo {
    public static final Comparator<C1159Jo> A02 = new Comparator() { // from class: com.facebook.ads.redexgen.X.Jn
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((C1159Jo) obj2).A00, ((C1159Jo) obj).A00);
        }
    };
    public final int A00;
    public final C2500pT A01;

    public C1159Jo(CharSequence charSequence, Layout.Alignment alignment, float f, int i10, int i11, float f8, int i12, float f10, boolean z10, int i13, int i14) {
        C07643o cueBuilder = new C07643o().A0G(charSequence).A0F(alignment).A07(f, i10).A09(i11).A04(f8).A0A(i12).A06(f10);
        if (z10) {
            cueBuilder.A0C(i13);
        }
        this.A01 = cueBuilder.A0H();
        this.A00 = i14;
    }
}
