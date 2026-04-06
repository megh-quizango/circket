package com.onesignal.location.internal;

import i9.e;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements g6.a {
    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Exception getEXCEPTION() {
            return new Exception("Must include gradle module com.onesignal:Location in order to use this functionality!");
        }

        private a() {
        }
    }

    @Override // g6.a
    public boolean isShared() throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // g6.a
    public Object requestPermission(e<?> eVar) throws Exception {
        throw Companion.getEXCEPTION();
    }

    @Override // g6.a
    public void setShared(boolean z10) throws Exception {
        throw Companion.getEXCEPTION();
    }
}
