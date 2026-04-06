package com.onesignal.core.internal.http.impl;

import androidx.browser.trusted.sharing.ShareTarget;
import ba.x;
import com.onesignal.common.f;
import d9.r0;
import e9.m0;
import ea.c0;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements i5.c {
    public static final C0171a Companion = new C0171a(null);
    private static final String OS_ACCEPT_HEADER = "application/vnd.onesignal.v1+json";
    private static final String OS_API_VERSION = "1";
    private static final int THREAD_ID = 10000;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final com.onesignal.core.internal.http.impl.c _connectionFactory;
    private final h5.d _installIdService;
    private final o5.b _prefs;
    private final q5.a _time;
    private long delayNewRequestsUntil;

    /* JADX INFO: renamed from: com.onesignal.core.internal.http.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0171a {
        public /* synthetic */ C0171a(k kVar) {
            this();
        }

        private C0171a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.makeRequest(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends j implements s9.e {
        final /* synthetic */ com.onesignal.core.internal.http.impl.d $headers;
        final /* synthetic */ JSONObject $jsonBody;
        final /* synthetic */ String $method;
        final /* synthetic */ int $timeout;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, JSONObject jSONObject, int i10, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super c> eVar) {
            super(2, eVar);
            this.$url = str;
            this.$method = str2;
            this.$jsonBody = jSONObject;
            this.$timeout = i10;
            this.$headers = dVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return a.this.new c(this.$url, this.$method, this.$jsonBody, this.$timeout, this.$headers, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super i5.a> eVar) {
            return ((c) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                return obj;
            }
            com.bumptech.glide.d.p0(obj);
            a aVar2 = a.this;
            String str = this.$url;
            String str2 = this.$method;
            JSONObject jSONObject = this.$jsonBody;
            int i11 = this.$timeout;
            com.onesignal.core.internal.http.impl.d dVar = this.$headers;
            this.label = 1;
            Object objMakeRequestIODispatcher = aVar2.makeRequestIODispatcher(str, str2, jSONObject, i11, dVar, this);
            return objMakeRequestIODispatcher == aVar ? aVar : objMakeRequestIODispatcher;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public d(i9.e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.makeRequestIODispatcher(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends j implements s9.e {
        final /* synthetic */ com.onesignal.core.internal.http.impl.d $headers;
        final /* synthetic */ JSONObject $jsonBody;
        final /* synthetic */ String $method;
        final /* synthetic */ l0 $retVal;
        final /* synthetic */ int $timeout;
        final /* synthetic */ String $url;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i10, JSONObject jSONObject, String str2, com.onesignal.core.internal.http.impl.d dVar, l0 l0Var, i9.e<? super e> eVar) {
            super(2, eVar);
            this.$url = str;
            this.$timeout = i10;
            this.$jsonBody = jSONObject;
            this.$method = str2;
            this.$headers = dVar;
            this.$retVal = l0Var;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return a.this.new e(this.$url, this.$timeout, this.$jsonBody, this.$method, this.$headers, this.$retVal, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((e) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:128:0x03a6  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0426 A[Catch: all -> 0x0442, TryCatch #0 {all -> 0x0442, blocks: (B:148:0x0422, B:150:0x0426, B:153:0x042b, B:157:0x0455, B:156:0x0444), top: B:165:0x0422 }] */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0444 A[Catch: all -> 0x0442, TryCatch #0 {all -> 0x0442, blocks: (B:148:0x0422, B:150:0x0426, B:153:0x042b, B:157:0x0455, B:156:0x0444), top: B:165:0x0422 }] */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0469  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00fe A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0105 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0137 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x015e A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0163  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0168 A[Catch: all -> 0x00ad, TRY_ENTER, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x019e A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01a6 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01b9 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01c1 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01d4 A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01d9  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01dc A[Catch: all -> 0x00ad, TryCatch #6 {all -> 0x00ad, blocks: (B:34:0x00f1, B:36:0x00fe, B:37:0x0101, B:39:0x0105, B:40:0x0114, B:43:0x0137, B:44:0x015a, B:46:0x015e, B:51:0x0168, B:53:0x018e, B:54:0x019a, B:56:0x019e, B:59:0x01a6, B:60:0x01b5, B:62:0x01b9, B:65:0x01c1, B:66:0x01d0, B:68:0x01d4, B:71:0x01dc, B:72:0x01eb, B:17:0x005b, B:19:0x0085, B:21:0x008b, B:25:0x00b3, B:27:0x00cc, B:29:0x00d2, B:30:0x00d7), top: B:177:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0211  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0220 A[Catch: all -> 0x020c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x020c, blocks: (B:75:0x0207, B:84:0x0220, B:89:0x023a, B:93:0x0245, B:95:0x026b, B:97:0x0271, B:99:0x0280, B:100:0x0285, B:102:0x02ca, B:105:0x02d9, B:101:0x02aa, B:108:0x02e2, B:110:0x02f9, B:112:0x0300, B:115:0x030e, B:117:0x0336, B:120:0x033e, B:122:0x0346, B:123:0x0392, B:126:0x03a3, B:131:0x03b9), top: B:173:0x0207 }] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x022f  */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 1152
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.http.impl.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(com.onesignal.core.internal.http.impl.c _connectionFactory, o5.b _prefs, com.onesignal.core.internal.config.b _configModelStore, q5.a _time, h5.d _installIdService) {
        s.g(_connectionFactory, "_connectionFactory");
        s.g(_prefs, "_prefs");
        s.g(_configModelStore, "_configModelStore");
        s.g(_time, "_time");
        s.g(_installIdService, "_installIdService");
        this._connectionFactory = _connectionFactory;
        this._prefs = _prefs;
        this._configModelStore = _configModelStore;
        this._time = _time;
        this._installIdService = _installIdService;
    }

    private final int getThreadTimeout(int i10) {
        return i10 + 5000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logHTTPSent(String str, URL url, JSONObject jSONObject, Map<String, ? extends List<String>> map) {
        String strG = m0.G(map.entrySet(), null, null, null, null, 63);
        if (str == null) {
            str = ShareTarget.METHOD_GET;
        }
        String unescapedEUIDString = jSONObject != null ? f.INSTANCE.toUnescapedEUIDString(jSONObject) : null;
        StringBuilder sb = new StringBuilder("HttpClient: Request Sent = ");
        sb.append(str);
        sb.append(' ');
        sb.append(url);
        sb.append(" - Body: ");
        com.onesignal.debug.internal.logging.b.debug$default(androidx.compose.ui.graphics.vector.a.n(sb, unescapedEUIDString, " - Headers: ", strG), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeRequest(java.lang.String r22, java.lang.String r23, org.json.JSONObject r24, int r25, com.onesignal.core.internal.http.impl.d r26, i9.e<? super i5.a> r27) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.http.impl.a.makeRequest(java.lang.String, java.lang.String, org.json.JSONObject, int, com.onesignal.core.internal.http.impl.d, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object makeRequestIODispatcher(java.lang.String r14, java.lang.String r15, org.json.JSONObject r16, int r17, com.onesignal.core.internal.http.impl.d r18, i9.e<? super i5.a> r19) {
        /*
            r13 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.onesignal.core.internal.http.impl.a.d
            if (r1 == 0) goto L15
            r1 = r0
            com.onesignal.core.internal.http.impl.a$d r1 = (com.onesignal.core.internal.http.impl.a.d) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.onesignal.core.internal.http.impl.a$d r1 = new com.onesignal.core.internal.http.impl.a$d
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            j9.a r11 = j9.a.f2417j
            int r2 = r1.label
            r12 = 1
            if (r2 == 0) goto L35
            if (r2 != r12) goto L2d
            java.lang.Object r1 = r1.L$0
            kotlin.jvm.internal.l0 r1 = (kotlin.jvm.internal.l0) r1
            com.bumptech.glide.d.p0(r0)
            goto L63
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            com.bumptech.glide.d.p0(r0)
            kotlin.jvm.internal.l0 r9 = new kotlin.jvm.internal.l0
            r9.<init>()
            la.d r0 = ea.p0.f1961a
            la.c r0 = la.c.f2573j
            com.onesignal.core.internal.http.impl.a$e r2 = new com.onesignal.core.internal.http.impl.a$e
            r10 = 0
            r3 = r13
            r4 = r14
            r7 = r15
            r6 = r16
            r5 = r17
            r8 = r18
            r2.<init>(r4, r5, r6, r7, r8, r9, r10)
            r3 = 2
            ea.b1 r4 = ea.b1.f1931j
            ea.a2 r0 = ea.f0.J(r4, r0, r2, r3)
            r1.L$0 = r9
            r1.label = r12
            java.lang.Object r0 = r0.j(r1)
            if (r0 != r11) goto L62
            return r11
        L62:
            r1 = r9
        L63:
            java.lang.Object r0 = r1.f2480j
            kotlin.jvm.internal.s.d(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.http.impl.a.makeRequestIODispatcher(java.lang.String, java.lang.String, org.json.JSONObject, int, com.onesignal.core.internal.http.impl.d, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer retryAfterFromResponse(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        if (headerField != null) {
            com.onesignal.debug.internal.logging.b.debug$default("HttpClient: Response Retry-After: ".concat(headerField), null, 2, null);
            Integer numF = x.f(headerField);
            return Integer.valueOf(numF != null ? numF.intValue() : ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpRetryAfterParseFailFallback());
        }
        if (httpURLConnection.getResponseCode() == 429) {
            return Integer.valueOf(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpRetryAfterParseFailFallback());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer retryLimitFromResponse(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("OneSignal-Retry-Limit");
        if (headerField == null) {
            return null;
        }
        com.onesignal.debug.internal.logging.b.debug$default("HttpClient: Response OneSignal-Retry-Limit: ".concat(headerField), null, 2, null);
        return x.f(headerField);
    }

    @Override // i5.c
    public Object delete(String str, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super i5.a> eVar) {
        return makeRequest(str, "DELETE", null, ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpTimeout(), dVar, eVar);
    }

    @Override // i5.c
    public Object get(String str, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super i5.a> eVar) {
        return makeRequest(str, null, null, ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpGetTimeout(), dVar, eVar);
    }

    @Override // i5.c
    public Object patch(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super i5.a> eVar) {
        return makeRequest(str, "PATCH", jSONObject, ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpTimeout(), dVar, eVar);
    }

    @Override // i5.c
    public Object post(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super i5.a> eVar) {
        return makeRequest(str, "POST", jSONObject, ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpTimeout(), dVar, eVar);
    }

    @Override // i5.c
    public Object put(String str, JSONObject jSONObject, com.onesignal.core.internal.http.impl.d dVar, i9.e<? super i5.a> eVar) {
        return makeRequest(str, "PUT", jSONObject, ((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getHttpTimeout(), dVar, eVar);
    }
}
