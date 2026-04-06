package com.onesignal.inAppMessages.internal.display.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import ba.r;
import com.onesignal.common.AndroidUtils;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import ja.p;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements c5.d {
    public static final String EVENT_TYPE_ACTION_TAKEN = "action_taken";
    public static final String EVENT_TYPE_KEY = "type";
    public static final String EVENT_TYPE_PAGE_CHANGE = "page_change";
    public static final String EVENT_TYPE_RENDERING_COMPLETE = "rendering_complete";
    public static final String EVENT_TYPE_RESIZE = "resize";
    public static final String GET_PAGE_META_DATA_JS_FUNCTION = "getPageMetaData()";
    public static final String IAM_DISPLAY_LOCATION_KEY = "displayLocation";
    public static final String IAM_DRAG_TO_DISMISS_DISABLED_KEY = "dragToDismissDisabled";
    public static final String IAM_PAGE_META_DATA_KEY = "pageMetaData";
    public static final String JS_OBJ_NAME = "OSAndroid";
    public static final String SAFE_AREA_JS_OBJECT = "{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}";
    public static final String SET_SAFE_AREA_INSETS_JS_FUNCTION = "setSafeAreaInsets(%s)";
    public static final String SET_SAFE_AREA_INSETS_SCRIPT = "\n\n<script>\n    setSafeAreaInsets(%s);\n</script>";
    private final c5.f _applicationService;
    private final z5.b _lifecycle;
    private final c6.a _promptFactory;
    private Activity activity;
    private boolean closing;
    private String currentActivityName;
    private boolean dismissFired;
    private Integer lastPageHeight;
    private final com.onesignal.inAppMessages.internal.a message;
    private final com.onesignal.inAppMessages.internal.d messageContent;
    private com.onesignal.inAppMessages.internal.display.impl.d messageView;
    private final na.a messageViewMutex;
    private com.onesignal.inAppMessages.internal.display.impl.i webView;
    public static final a Companion = new a(null);
    private static final int MARGIN_PX_SIZE = com.onesignal.common.l.INSTANCE.dpToPx(24);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class b {
        public b() {
        }

        private final c getDisplayLocation(JSONObject jSONObject) {
            c cVar = c.FULL_SCREEN;
            try {
                if (jSONObject.has(n.IAM_DISPLAY_LOCATION_KEY) && !s.b(jSONObject.get(n.IAM_DISPLAY_LOCATION_KEY), "")) {
                    String strOptString = jSONObject.optString(n.IAM_DISPLAY_LOCATION_KEY, "FULL_SCREEN");
                    s.f(strOptString, "optString(...)");
                    Locale locale = Locale.getDefault();
                    s.f(locale, "getDefault(...)");
                    String upperCase = strOptString.toUpperCase(locale);
                    s.f(upperCase, "toUpperCase(...)");
                    return c.valueOf(upperCase);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return cVar;
        }

        private final boolean getDragToDismissDisabled(JSONObject jSONObject) {
            try {
                return jSONObject.getBoolean(n.IAM_DRAG_TO_DISMISS_DISABLED_KEY);
            } catch (JSONException unused) {
                return false;
            }
        }

        private final int getPageHeightData(JSONObject jSONObject) {
            try {
                n nVar = n.this;
                Activity activity = nVar.activity;
                JSONObject jSONObject2 = jSONObject.getJSONObject(n.IAM_PAGE_META_DATA_KEY);
                s.f(jSONObject2, "getJSONObject(...)");
                return nVar.pageRectToViewHeight(activity, jSONObject2);
            } catch (JSONException unused) {
                return -1;
            }
        }

        private final void handleActionTaken(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = jSONObject.getJSONObject(TtmlNode.TAG_BODY);
            s.d(jSONObject2);
            String strSafeString = com.onesignal.common.e.safeString(jSONObject2, "id");
            n.this.closing = jSONObject2.getBoolean("close");
            if (n.this.message.isPreview()) {
                n.this._lifecycle.messageActionOccurredOnPreview(n.this.message, new com.onesignal.inAppMessages.internal.c(jSONObject2, n.this._promptFactory));
            } else if (strSafeString != null) {
                n.this._lifecycle.messageActionOccurredOnMessage(n.this.message, new com.onesignal.inAppMessages.internal.c(jSONObject2, n.this._promptFactory));
            }
            if (n.this.closing) {
                n.this.backgroundDismissAndAwaitNextMessage();
            }
        }

        private final void handlePageChange(JSONObject jSONObject) throws JSONException {
            n.this._lifecycle.messagePageChanged(n.this.message, new com.onesignal.inAppMessages.internal.g(jSONObject));
        }

        private final void handleRenderComplete(JSONObject jSONObject) {
            c displayLocation = getDisplayLocation(jSONObject);
            int pageHeightData = displayLocation == c.FULL_SCREEN ? -1 : getPageHeightData(jSONObject);
            boolean dragToDismissDisabled = getDragToDismissDisabled(jSONObject);
            n.this.messageContent.setDisplayLocation(displayLocation);
            n.this.messageContent.setPageHeight(pageHeightData);
            n.this.createNewInAppMessageView(dragToDismissDisabled);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JavascriptInterface
        public final void postMessage(String message) {
            com.onesignal.inAppMessages.internal.display.impl.d dVar;
            s.g(message, "message");
            try {
                com.onesignal.debug.internal.logging.b.debug$default("OSJavaScriptInterface:postMessage: ".concat(message), null, 2, null);
                JSONObject jSONObject = new JSONObject(message);
                String string = jSONObject.getString("type");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1484226720:
                            if (string.equals(n.EVENT_TYPE_PAGE_CHANGE)) {
                                handlePageChange(jSONObject);
                            }
                            break;
                        case -934437708:
                            string.equals(n.EVENT_TYPE_RESIZE);
                            break;
                        case 42998156:
                            if (string.equals(n.EVENT_TYPE_RENDERING_COMPLETE)) {
                                handleRenderComplete(jSONObject);
                            }
                            break;
                        case 1851145598:
                            if (string.equals(n.EVENT_TYPE_ACTION_TAKEN) && (dVar = n.this.messageView) != null && !dVar.isDragging()) {
                                handleActionTaken(jSONObject);
                            }
                            break;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c {
        private static final /* synthetic */ l9.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c TOP_BANNER = new c("TOP_BANNER", 0);
        public static final c BOTTOM_BANNER = new c("BOTTOM_BANNER", 1);
        public static final c CENTER_MODAL = new c("CENTER_MODAL", 2);
        public static final c FULL_SCREEN = new c("FULL_SCREEN", 3);

        private static final /* synthetic */ c[] $values() {
            return new c[]{TOP_BANNER, BOTTOM_BANNER, CENTER_MODAL, FULL_SCREEN};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = com.bumptech.glide.d.E(cVarArr$values);
        }

        private c(String str, int i10) {
        }

        public static l9.a getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final boolean isBanner() {
            int i10 = o.$EnumSwitchMapping$0[ordinal()];
            return i10 == 1 || i10 == 2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.j implements s9.c {
        int label;

        public d(i9.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return n.this.new d(eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((d) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                n nVar = n.this;
                this.label = 1;
                if (nVar.dismissAndAwaitNextMessage(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public e(i9.e<? super e> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.calculateHeightAndShowWebViewAfterNewActivity(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends k9.j implements s9.c {
        final /* synthetic */ int $pagePxHeight;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10, i9.e<? super f> eVar) {
            super(1, eVar);
            this.$pagePxHeight = i10;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return n.this.new f(this.$pagePxHeight, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((f) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                n nVar = n.this;
                Integer num = new Integer(this.$pagePxHeight);
                this.label = 1;
                if (nVar.showMessageView(num, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class g implements com.onesignal.inAppMessages.internal.display.impl.e {
        final /* synthetic */ n $self;

        public g(n nVar) {
            this.$self = nVar;
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.e
        public void onMessageWasDismissed() {
            n.this._lifecycle.messageWasDismissed(n.this.message);
            n.this._applicationService.removeActivityLifecycleHandler(this.$self);
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.e
        public void onMessageWasDisplayed() {
            n.this._lifecycle.messageWasDisplayed(n.this.message);
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.e
        public void onMessageWillDismiss() {
            n.this._lifecycle.messageWillDismiss(n.this.message);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class h extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public h(i9.e<? super h> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.dismissAndAwaitNextMessage(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class i extends k9.j implements s9.c {
        final /* synthetic */ String $lastActivityName;
        int label;
        final /* synthetic */ n this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, n nVar, i9.e<? super i> eVar) {
            super(1, eVar);
            this.$lastActivityName = str;
            this.this$0 = nVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return new i(this.$lastActivityName, this.this$0, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((i) create(eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        
            if (r6.showMessageView(null, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
        
            if (r6.showMessageView(r1, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
        
            if (r6.calculateHeightAndShowWebViewAfterNewActivity(r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        
            return r0;
         */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1c
                if (r1 == r4) goto L18
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                goto L18
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                com.bumptech.glide.d.p0(r6)
                goto L71
            L1c:
                com.bumptech.glide.d.p0(r6)
                java.lang.String r6 = r5.$lastActivityName
                if (r6 != 0) goto L2f
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                r5.label = r4
                r1 = 0
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$showMessageView(r6, r1, r5)
                if (r6 != r0) goto L71
                goto L70
            L2f:
                com.onesignal.inAppMessages.internal.display.impl.n r1 = r5.this$0
                java.lang.String r1 = com.onesignal.inAppMessages.internal.display.impl.n.access$getCurrentActivityName$p(r1)
                boolean r6 = kotlin.jvm.internal.s.b(r6, r1)
                if (r6 != 0) goto L66
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                boolean r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$getClosing$p(r6)
                if (r6 != 0) goto L71
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                com.onesignal.inAppMessages.internal.display.impl.d r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$getMessageView$p(r6)
                if (r6 == 0) goto L57
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                com.onesignal.inAppMessages.internal.display.impl.d r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$getMessageView$p(r6)
                kotlin.jvm.internal.s.d(r6)
                r6.removeAllViews()
            L57:
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                java.lang.Integer r1 = com.onesignal.inAppMessages.internal.display.impl.n.access$getLastPageHeight$p(r6)
                r5.label = r3
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$showMessageView(r6, r1, r5)
                if (r6 != r0) goto L71
                goto L70
            L66:
                com.onesignal.inAppMessages.internal.display.impl.n r6 = r5.this$0
                r5.label = r2
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.n.access$calculateHeightAndShowWebViewAfterNewActivity(r6, r5)
                if (r6 != r0) goto L71
            L70:
                return r0
            L71:
                d9.r0 r6 = d9.r0.f1833a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.n.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class j extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public j(i9.e<? super j> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.setupWebView(null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class k extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public k(i9.e<? super k> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return n.this.showMessageView(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class l extends k9.j implements s9.e {
        int label;

        public l(i9.e<? super l> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return n.this.new l(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((l) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            int[] cutoutAndStatusBarInsets = com.onesignal.common.l.INSTANCE.getCutoutAndStatusBarInsets(n.this.activity);
            String str = String.format(n.SET_SAFE_AREA_INSETS_JS_FUNCTION, Arrays.copyOf(new Object[]{String.format(n.SAFE_AREA_JS_OBJECT, Arrays.copyOf(new Object[]{new Integer(cutoutAndStatusBarInsets[0]), new Integer(cutoutAndStatusBarInsets[1]), new Integer(cutoutAndStatusBarInsets[2]), new Integer(cutoutAndStatusBarInsets[3])}, 4))}, 1));
            com.onesignal.inAppMessages.internal.display.impl.i iVar = n.this.webView;
            s.d(iVar);
            iVar.evaluateJavascript(str, null);
            return r0.f1833a;
        }
    }

    public n(com.onesignal.inAppMessages.internal.a message, Activity activity, com.onesignal.inAppMessages.internal.d messageContent, z5.b _lifecycle, c5.f _applicationService, c6.a _promptFactory) {
        s.g(message, "message");
        s.g(activity, "activity");
        s.g(messageContent, "messageContent");
        s.g(_lifecycle, "_lifecycle");
        s.g(_applicationService, "_applicationService");
        s.g(_promptFactory, "_promptFactory");
        this.message = message;
        this.activity = activity;
        this.messageContent = messageContent;
        this._lifecycle = _lifecycle;
        this._applicationService = _applicationService;
        this._promptFactory = _promptFactory;
        this.messageViewMutex = na.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object calculateHeightAndShowWebViewAfterNewActivity(i9.e<? super d9.r0> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.onesignal.inAppMessages.internal.display.impl.n.e
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.inAppMessages.internal.display.impl.n$e r0 = (com.onesignal.inAppMessages.internal.display.impl.n.e) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.n$e r0 = new com.onesignal.inAppMessages.internal.display.impl.n$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 3
            r4 = 1
            d9.r0 r5 = d9.r0.f1833a
            r6 = 2
            if (r2 == 0) goto L47
            if (r2 == r4) goto L43
            if (r2 == r6) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.n r0 = (com.onesignal.inAppMessages.internal.display.impl.n) r0
            com.bumptech.glide.d.p0(r9)
            goto L96
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3b:
            java.lang.Object r2 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.n r2 = (com.onesignal.inAppMessages.internal.display.impl.n) r2
            com.bumptech.glide.d.p0(r9)
            goto L7d
        L43:
            com.bumptech.glide.d.p0(r9)
            return r5
        L47:
            com.bumptech.glide.d.p0(r9)
            com.onesignal.inAppMessages.internal.display.impl.d r9 = r8.messageView
            if (r9 != 0) goto L4f
            goto L69
        L4f:
            com.onesignal.inAppMessages.internal.display.impl.n$c r9 = r9.getDisplayPosition()
            com.onesignal.inAppMessages.internal.display.impl.n$c r2 = com.onesignal.inAppMessages.internal.display.impl.n.c.FULL_SCREEN
            r7 = 0
            if (r9 != r2) goto L6a
            com.onesignal.inAppMessages.internal.d r9 = r8.messageContent
            boolean r9 = r9.isFullBleed()
            if (r9 != 0) goto L6a
            r0.label = r4
            java.lang.Object r9 = r8.showMessageView(r7, r0)
            if (r9 != r1) goto L69
            goto L94
        L69:
            return r5
        L6a:
            java.lang.String r9 = "In app message new activity, calculate height and show "
            com.onesignal.debug.internal.logging.b.debug$default(r9, r7, r6, r7)
            c5.f r9 = r8._applicationService
            r0.L$0 = r8
            r0.label = r6
            java.lang.Object r9 = r9.waitUntilActivityReady(r0)
            if (r9 != r1) goto L7c
            goto L94
        L7c:
            r2 = r8
        L7d:
            android.app.Activity r9 = r2.activity
            r2.setWebViewToMaxSize(r9)
            com.onesignal.inAppMessages.internal.d r9 = r2.messageContent
            boolean r9 = r9.isFullBleed()
            if (r9 == 0) goto L97
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r9 = r2.updateSafeAreaInsets(r0)
            if (r9 != r1) goto L95
        L94:
            return r1
        L95:
            r0 = r2
        L96:
            r2 = r0
        L97:
            com.onesignal.inAppMessages.internal.display.impl.i r9 = r2.webView
            kotlin.jvm.internal.s.d(r9)
            com.onesignal.inAppMessages.internal.display.impl.m r0 = new com.onesignal.inAppMessages.internal.display.impl.m
            r0.<init>()
            java.lang.String r1 = "getPageMetaData()"
            r9.evaluateJavascript(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.n.calculateHeightAndShowWebViewAfterNewActivity(i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void calculateHeightAndShowWebViewAfterNewActivity$lambda$0(n this$0, String str) {
        s.g(this$0, "this$0");
        try {
            com.onesignal.common.threading.b.suspendifyOnThread$default(0, this$0.new f(this$0.pageRectToViewHeight(this$0.activity, new JSONObject(str)), null), 1, null);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private final void enableWebViewRemoteDebugging() {
        if (com.onesignal.debug.internal.logging.b.atLogLevel(s5.c.DEBUG)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    private final int getWebViewMaxSizeX(Activity activity) {
        if (this.messageContent.isFullBleed()) {
            return com.onesignal.common.l.INSTANCE.getFullbleedWindowWidth(activity);
        }
        return com.onesignal.common.l.INSTANCE.getWindowWidth(activity) - (MARGIN_PX_SIZE * 2);
    }

    private final int getWebViewMaxSizeY(Activity activity) {
        return com.onesignal.common.l.INSTANCE.getWindowHeight(activity) - (this.messageContent.isFullBleed() ? 0 : MARGIN_PX_SIZE * 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int pageRectToViewHeight(Activity activity, JSONObject jSONObject) {
        try {
            int iDpToPx = com.onesignal.common.l.INSTANCE.dpToPx(jSONObject.getJSONObject("rect").getInt("height"));
            com.onesignal.debug.internal.logging.b.debug$default("getPageHeightData:pxHeight: " + iDpToPx, null, 2, null);
            int webViewMaxSizeY = getWebViewMaxSizeY(activity);
            if (iDpToPx <= webViewMaxSizeY) {
                return iDpToPx;
            }
            com.onesignal.debug.internal.logging.b.debug$default("getPageHeightData:pxHeight is over screen max: " + webViewMaxSizeY, null, 2, null);
            return webViewMaxSizeY;
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.b.error("pageRectToViewHeight could not get page height", e10);
            return -1;
        }
    }

    private final void setMessageView(com.onesignal.inAppMessages.internal.display.impl.d dVar) {
        this.messageView = dVar;
    }

    private final void setWebViewToMaxSize(Activity activity) {
        com.onesignal.inAppMessages.internal.display.impl.i iVar = this.webView;
        s.d(iVar);
        iVar.layout(0, 0, getWebViewMaxSizeX(activity), getWebViewMaxSizeY(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f3, code lost:
    
        if (r12.checkIfShouldDismiss(r1) == r2) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:15:0x0035, B:22:0x004c, B:52:0x00e3, B:54:0x00e7, B:25:0x0059, B:47:0x00ce, B:49:0x00d2, B:32:0x0088, B:34:0x008c, B:37:0x0097, B:39:0x00aa, B:41:0x00b4, B:43:0x00ba), top: B:59:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:15:0x0035, B:22:0x004c, B:52:0x00e3, B:54:0x00e7, B:25:0x0059, B:47:0x00ce, B:49:0x00d2, B:32:0x0088, B:34:0x008c, B:37:0x0097, B:39:0x00aa, B:41:0x00b4, B:43:0x00ba), top: B:59:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showMessageView(java.lang.Integer r11, i9.e<? super d9.r0> r12) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.n.showMessageView(java.lang.Integer, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateSafeAreaInsets(i9.e<? super r0> eVar) {
        la.d dVar = p0.f1961a;
        Object objJ0 = f0.j0(p.f2435a, new l(null), eVar);
        return objJ0 == j9.a.f2417j ? objJ0 : r0.f1833a;
    }

    public final void backgroundDismissAndAwaitNextMessage() {
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new d(null), 1, null);
    }

    public final void createNewInAppMessageView(boolean z10) {
        this.lastPageHeight = Integer.valueOf(this.messageContent.getPageHeight());
        boolean manifestMetaBoolean = AndroidUtils.INSTANCE.getManifestMetaBoolean(this._applicationService.getAppContext(), "com.onesignal.inAppMessageHideGrayOverlay");
        com.onesignal.inAppMessages.internal.display.impl.i iVar = this.webView;
        s.d(iVar);
        setMessageView(new com.onesignal.inAppMessages.internal.display.impl.d(iVar, this.messageContent, z10, manifestMetaBoolean));
        com.onesignal.inAppMessages.internal.display.impl.d dVar = this.messageView;
        s.d(dVar);
        dVar.setMessageController(new g(this));
        this._applicationService.addActivityLifecycleHandler(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dismissAndAwaitNextMessage(i9.e<? super d9.r0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.onesignal.inAppMessages.internal.display.impl.n.h
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.inAppMessages.internal.display.impl.n$h r0 = (com.onesignal.inAppMessages.internal.display.impl.n.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.n$h r0 = new com.onesignal.inAppMessages.internal.display.impl.n$h
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            d9.r0 r3 = d9.r0.f1833a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.n r0 = (com.onesignal.inAppMessages.internal.display.impl.n) r0
            com.bumptech.glide.d.p0(r7)
            goto L56
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            com.bumptech.glide.d.p0(r7)
            com.onesignal.inAppMessages.internal.display.impl.d r7 = r6.messageView
            if (r7 == 0) goto L5d
            boolean r2 = r6.dismissFired
            if (r2 == 0) goto L41
            goto L5d
        L41:
            r6.dismissFired = r4
            z5.b r2 = r6._lifecycle
            com.onesignal.inAppMessages.internal.a r5 = r6.message
            r2.messageWillDismiss(r5)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.dismissAndAwaitNextMessage(r0)
            if (r7 != r1) goto L55
            return r1
        L55:
            r0 = r6
        L56:
            r7 = 0
            r0.dismissFired = r7
            r7 = 0
            r0.setMessageView(r7)
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.n.dismissAndAwaitNextMessage(i9.e):java.lang.Object");
    }

    @Override // c5.d
    public void onActivityAvailable(Activity activity) {
        s.g(activity, "activity");
        String str = this.currentActivityName;
        this.activity = activity;
        this.currentActivityName = activity.getLocalClassName();
        com.onesignal.debug.internal.logging.b.debug$default(androidx.compose.ui.graphics.vector.a.n(new StringBuilder("In app message activity available currentActivityName: "), this.currentActivityName, " lastActivityName: ", str), null, 2, null);
        com.onesignal.common.threading.b.suspendifyOnMain(new i(str, this, null));
    }

    @Override // c5.d
    public void onActivityStopped(Activity activity) {
        s.g(activity, "activity");
        com.onesignal.debug.internal.logging.b.debug$default(r.b("\n            In app message activity stopped, cleaning views, currentActivityName: " + this.currentActivityName + "\n            activity: " + this.activity + "\n            messageView: " + this.messageView + "\n            "), null, 2, null);
        if (this.messageView == null || !s.b(activity.getLocalClassName(), this.currentActivityName)) {
            return;
        }
        com.onesignal.inAppMessages.internal.display.impl.d dVar = this.messageView;
        s.d(dVar);
        dVar.removeAllViews();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void secureSetup(WebView webView) {
        s.g(webView, "webView");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
    }

    public final void setContentSafeAreaInsets(com.onesignal.inAppMessages.internal.d content, Activity activity) {
        s.g(content, "content");
        s.g(activity, "activity");
        String contentHtml = content.getContentHtml();
        int[] cutoutAndStatusBarInsets = com.onesignal.common.l.INSTANCE.getCutoutAndStatusBarInsets(activity);
        content.setContentHtml(contentHtml + String.format(SET_SAFE_AREA_INSETS_SCRIPT, Arrays.copyOf(new Object[]{String.format(SAFE_AREA_JS_OBJECT, Arrays.copyOf(new Object[]{Integer.valueOf(cutoutAndStatusBarInsets[0]), Integer.valueOf(cutoutAndStatusBarInsets[1]), Integer.valueOf(cutoutAndStatusBarInsets[2]), Integer.valueOf(cutoutAndStatusBarInsets[3])}, 4))}, 1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setupWebView(android.app.Activity r7, java.lang.String r8, boolean r9, i9.e<? super d9.r0> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.onesignal.inAppMessages.internal.display.impl.n.j
            if (r0 == 0) goto L13
            r0 = r10
            com.onesignal.inAppMessages.internal.display.impl.n$j r0 = (com.onesignal.inAppMessages.internal.display.impl.n.j) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.n$j r0 = new com.onesignal.inAppMessages.internal.display.impl.n$j
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            android.app.Activity r7 = (android.app.Activity) r7
            java.lang.Object r9 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.n r9 = (com.onesignal.inAppMessages.internal.display.impl.n) r9
            com.bumptech.glide.d.p0(r10)
            goto La8
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            com.bumptech.glide.d.p0(r10)
            r6.enableWebViewRemoteDebugging()
            com.onesignal.inAppMessages.internal.display.impl.i r10 = new com.onesignal.inAppMessages.internal.display.impl.i
            r10.<init>(r7)
            r6.webView = r10
            r2 = 2
            r10.setOverScrollMode(r2)
            com.onesignal.inAppMessages.internal.display.impl.i r10 = r6.webView
            kotlin.jvm.internal.s.d(r10)
            r2 = 0
            r10.setVerticalScrollBarEnabled(r2)
            com.onesignal.inAppMessages.internal.display.impl.i r10 = r6.webView
            kotlin.jvm.internal.s.d(r10)
            r10.setHorizontalScrollBarEnabled(r2)
            com.onesignal.inAppMessages.internal.display.impl.i r10 = r6.webView
            kotlin.jvm.internal.s.d(r10)
            r6.secureSetup(r10)
            com.onesignal.inAppMessages.internal.display.impl.i r10 = r6.webView
            kotlin.jvm.internal.s.d(r10)
            com.onesignal.inAppMessages.internal.display.impl.n$b r4 = new com.onesignal.inAppMessages.internal.display.impl.n$b
            r4.<init>()
            java.lang.String r5 = "OSAndroid"
            r10.addJavascriptInterface(r4, r5)
            if (r9 == 0) goto L8f
            com.onesignal.inAppMessages.internal.display.impl.i r9 = r6.webView
            kotlin.jvm.internal.s.d(r9)
            r10 = 3074(0xc02, float:4.308E-42)
            r9.setSystemUiVisibility(r10)
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 30
            if (r9 < r10) goto L8f
            com.onesignal.inAppMessages.internal.display.impl.i r9 = r6.webView
            kotlin.jvm.internal.s.d(r9)
            r9.setFitsSystemWindows(r2)
        L8f:
            z5.b r9 = r6._lifecycle
            com.onesignal.inAppMessages.internal.a r10 = r6.message
            r9.messageWillDisplay(r10)
            c5.f r9 = r6._applicationService
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r9 = r9.waitUntilActivityReady(r0)
            if (r9 != r1) goto La7
            return r1
        La7:
            r9 = r6
        La8:
            r9.setWebViewToMaxSize(r7)
            com.onesignal.inAppMessages.internal.display.impl.i r7 = r9.webView
            kotlin.jvm.internal.s.d(r7)
            java.lang.String r9 = "text/html; charset=utf-8"
            java.lang.String r10 = "base64"
            r7.loadData(r8, r9, r10)
            d9.r0 r7 = d9.r0.f1833a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.n.setupWebView(android.app.Activity, java.lang.String, boolean, i9.e):java.lang.Object");
    }
}
