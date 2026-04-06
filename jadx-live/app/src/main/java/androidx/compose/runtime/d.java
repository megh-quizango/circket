package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import e9.q0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import ra.p;
import ra.t;
import ra.y;
import ta.s0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f256j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f256j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // s9.a
    public final Object invoke() {
        String[] strArrNames;
        switch (this.f256j) {
            case 0:
                return ComposerImpl.insertMovableContentGuarded$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35((ComposerImpl) this.k, (MovableContentStateReference) this.l);
            case 1:
                return Recomposer.performRecompose$lambda$69$lambda$68((MutableScatterSet) this.k, (ControlledComposition) this.l);
            case 2:
                return CompositionErrorContextImpl.attachComposeStackTrace$lambda$0((CompositionErrorContextImpl) this.k, this.l);
            case 3:
                return Http2Connection.ReaderRunnable.headers$lambda$0$0((Http2Connection) this.k, (Http2Stream) this.l);
            case 4:
                return Http2Connection.ReaderRunnable.applyAndAckSettings$lambda$0$0$1((Http2Connection) this.k, (l0) this.l);
            case 5:
                return pa.e.e((String) this.k, ra.d.f3118a, new p[0], new pa.f((pa.g) this.l, 0));
            case 6:
                return pa.e.e((String) this.k, y.f3137a, new p[0], new aa.o((s0) this.l, 13));
            default:
                p pVar = (p) this.k;
                ua.b bVar = (ua.b) this.l;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean z10 = bVar.f3798a.m && s.b(pVar.getKind(), t.f3133a);
                va.s.d(pVar, bVar);
                int iD = pVar.d();
                for (int i10 = 0; i10 < iD; i10++) {
                    List listF = pVar.f(i10);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listF) {
                        if (obj instanceof ua.p) {
                            arrayList.add(obj);
                        }
                    }
                    String lowerCase = null;
                    ua.p pVar2 = (ua.p) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (pVar2 != null && (strArrNames = pVar2.names()) != null) {
                        for (String lowerCase2 : strArrNames) {
                            if (z10) {
                                lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                                s.f(lowerCase2, "toLowerCase(...)");
                            }
                            va.s.a(linkedHashMap, pVar, lowerCase2, i10);
                        }
                    }
                    if (z10) {
                        lowerCase = pVar.e(i10).toLowerCase(Locale.ROOT);
                        s.f(lowerCase, "toLowerCase(...)");
                    }
                    if (lowerCase != null) {
                        va.s.a(linkedHashMap, pVar, lowerCase, i10);
                    }
                }
                return linkedHashMap.isEmpty() ? q0.f1917j : linkedHashMap;
        }
    }
}
