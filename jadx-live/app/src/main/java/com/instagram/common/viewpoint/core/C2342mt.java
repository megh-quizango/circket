package com.instagram.common.viewpoint.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2342mt implements InterfaceC1097Hd {
    public final byte[] A00 = new byte[4096];

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final /* synthetic */ int AIp(InterfaceC07302c interfaceC07302c, int i10, boolean z10) {
        return AbstractC1094Ha.A00(this, interfaceC07302c, i10, z10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final /* synthetic */ void AIr(C07974v c07974v, int i10) {
        AbstractC1094Ha.A01(this, c07974v, i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final void A6e(C2550qI c2550qI) {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final int AIq(InterfaceC07302c interfaceC07302c, int i10, boolean z10, int i11) throws IOException {
        int bytesSkipped = interfaceC07302c.read(this.A00, 0, Math.min(this.A00.length, i10));
        if (bytesSkipped == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesSkipped;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final void AIs(C07974v c07974v, int i10, int i11) {
        c07974v.A0g(i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    public final void AIu(long j10, int i10, int i11, int i12, C1095Hb c1095Hb) {
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1097Hd
    @MetaExoPlayerCustomization("New API added for Meta")
    public final void AKf(Uri uri) {
    }
}
