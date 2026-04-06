package com.instagram.common.viewpoint.core;

import android.os.Trace;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class P4 {
    public static void A00() {
        Trace.endSection();
    }

    public static void A01(String str) {
        Trace.beginSection(str);
    }
}
