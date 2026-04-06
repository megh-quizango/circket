package com.instagram.common.viewpoint.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public interface InterfaceC2459oo extends InterfaceC08567c {
    void A5x();

    void A6L(C08727s c08727s, C2550qI[] c2550qIArr, DT dt, long j10, boolean z10, boolean z11, long j11, long j12) throws AD;

    InterfaceC08697p A7D();

    AnonymousClass78 A8T();

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "D18870411: Adding start stall debug reason")
    EnumC2116ir A99();

    int A9A();

    DT A9D();

    int A9N();

    boolean A9p();

    void AA9(int i10, C8O c8o);

    boolean AAN();

    boolean AAP();

    boolean AAe();

    void ACU() throws IOException;

    void AIX(long j10, long j11) throws AD;

    void AIa(C2550qI[] c2550qIArr, DT dt, long j10, long j11) throws AD;

    void AIm(long j10) throws AD;

    void AJN();

    String getName();

    void start() throws AD;

    void stop();
}
