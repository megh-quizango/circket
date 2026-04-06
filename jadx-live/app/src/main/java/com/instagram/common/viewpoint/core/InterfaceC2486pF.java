package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public interface InterfaceC2486pF extends InterfaceC07302c {
    void A43(InterfaceC08215t interfaceC08215t);

    Map<String, List<String>> A8t();

    Uri A9P();

    long AGi(C08105i c08105i) throws IOException;

    void close() throws IOException;
}
