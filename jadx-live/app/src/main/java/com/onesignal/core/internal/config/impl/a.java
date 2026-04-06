package com.onesignal.core.internal.config.impl;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onesignal.common.modeling.g;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements p5.b, g {
    public static final C0169a Companion = new C0169a(null);
    private static final int INCREASE_BETWEEN_RETRIES = 10000;
    private static final int MAX_WAIT_BETWEEN_RETRIES = 90000;
    private static final int MIN_WAIT_BETWEEN_RETRIES = 30000;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final d5.b _paramsBackendService;
    private final a8.b _subscriptionManager;

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0169a {
        public /* synthetic */ C0169a(k kVar) {
            this();
        }

        private C0169a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements c {
        final /* synthetic */ String $appId;
        int I$0;
        int I$1;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, a aVar, e<? super b> eVar) {
            super(1, eVar);
            this.$appId = str;
            this.this$0 = aVar;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new b(this.$appId, this.this$0, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((b) create(eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00d0 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00dd A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00ea A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00f7 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0104 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0111 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x012b A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0138 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0145 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0156 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0167 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x017c A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0191 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01a6 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01bb A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01d0 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01e5 A[Catch: a -> 0x0028, TryCatch #0 {a -> 0x0028, blocks: (B:15:0x0044, B:18:0x0065, B:21:0x0073, B:23:0x00d0, B:24:0x00d7, B:26:0x00dd, B:27:0x00e4, B:29:0x00ea, B:30:0x00f1, B:32:0x00f7, B:33:0x00fe, B:35:0x0104, B:36:0x010b, B:38:0x0111, B:39:0x0118, B:41:0x011e, B:42:0x0125, B:44:0x012b, B:45:0x0132, B:47:0x0138, B:48:0x013f, B:50:0x0145, B:51:0x0150, B:53:0x0156, B:54:0x015d, B:56:0x0167, B:57:0x0172, B:59:0x017c, B:60:0x0187, B:62:0x0191, B:63:0x019c, B:65:0x01a6, B:66:0x01b1, B:68:0x01bb, B:69:0x01c6, B:71:0x01d0, B:72:0x01db, B:74:0x01e5, B:75:0x01f0, B:10:0x0024), top: B:90:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x023e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01fb -> B:88:0x023c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0238 -> B:87:0x023b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 575
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(com.onesignal.core.internal.config.b _configModelStore, d5.b _paramsBackendService, a8.b _subscriptionManager) {
        s.g(_configModelStore, "_configModelStore");
        s.g(_paramsBackendService, "_paramsBackendService");
        s.g(_subscriptionManager, "_subscriptionManager");
        this._configModelStore = _configModelStore;
        this._paramsBackendService = _paramsBackendService;
        this._subscriptionManager = _subscriptionManager;
    }

    private final void fetchParams() {
        String appId = ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId();
        if (appId.length() == 0) {
            return;
        }
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(appId, this, null), 1, null);
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelUpdated(com.onesignal.common.modeling.j args, String tag) {
        s.g(args, "args");
        s.g(tag, "tag");
        if (s.b(args.getProperty(), RemoteConfigConstants.RequestFieldKey.APP_ID)) {
            fetchParams();
        }
    }

    @Override // p5.b
    public void start() {
        this._configModelStore.subscribe((g) this);
        fetchParams();
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelReplaced(com.onesignal.core.internal.config.a model, String tag) {
        s.g(model, "model");
        s.g(tag, "tag");
        if (tag.equals("NORMAL")) {
            fetchParams();
        }
    }
}
