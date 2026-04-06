package com.instagram.common.viewpoint.core;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC08055d {
    public static void A00(InterfaceC2486pF interfaceC2486pF) {
        if (interfaceC2486pF != null) {
            try {
                interfaceC2486pF.close();
            } catch (IOException unused) {
            }
        }
    }
}
