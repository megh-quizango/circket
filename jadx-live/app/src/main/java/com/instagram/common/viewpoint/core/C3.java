package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class C3 implements InterfaceC2226ko {
    public final /* synthetic */ CC A00;

    public C3(final CC val$separatorMatcher) {
        this.A00 = val$separatorMatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.2R] */
    @Override // com.instagram.common.viewpoint.core.InterfaceC2226ko
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C2R AAl(final C2227kp splitter, final CharSequence toSplit) {
        return new AbstractC0964Bw(splitter, toSplit) { // from class: com.facebook.ads.redexgen.X.2R
            @Override // com.instagram.common.viewpoint.core.AbstractC0964Bw
            public final int A04(int separatorPosition) {
                return separatorPosition + 1;
            }

            @Override // com.instagram.common.viewpoint.core.AbstractC0964Bw
            public final int A05(int start) {
                return this.A00.A00.A08(this.A03, start);
            }
        };
    }
}
