package com.instagram.common.viewpoint.core;

import android.media.AudioDeviceInfo;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public interface InterfaceC09018z {
    void A59(C2550qI c2550qI, int i10, int[] iArr) throws C08968s;

    void A5z();

    void A6M();

    void A6T();

    long A7f(boolean z10);

    C2529px A8m();

    boolean A9e(ByteBuffer byteBuffer, long j10, int i10) throws C09008y, C08978t;

    void A9h();

    boolean A9o();

    boolean AAP();

    void AH0();

    void AH2() throws C09008y;

    void AJG(C2556qQ c2556qQ);

    void AJH(int i10);

    void AJI(AnonymousClass21 anonymousClass21);

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "Enable Retry Audio Track")
    void AJQ(boolean z10);

    void AJV(InterfaceC08988v interfaceC08988v);

    void AJd(C2529px c2529px);

    void AJg(C8O c8o);

    void AJi(AudioDeviceInfo audioDeviceInfo);

    void AJo(boolean z10);

    boolean AKN(C2550qI c2550qI);

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Old API that can be removed when we move to MediaCodecRenderer2")
    boolean AKP(int i10, int i11);

    void flush();

    void pause();

    void setVolume(float f);
}
