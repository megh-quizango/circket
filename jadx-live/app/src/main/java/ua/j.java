package ua;

import androidx.collection.SieveCacheKt;
import kotlin.jvm.internal.m0;
import ta.a0;
import ta.i1;
import ta.u0;
import va.g0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f3805a = u0.a("kotlinx.serialization.json.JsonUnquotedLiteral", i1.f3679a);

    public static final int a(w wVar) {
        try {
            long jH = new g0(wVar.a()).h();
            if (SieveCacheKt.NodeMetaAndPreviousMask <= jH && jH <= SieveCacheKt.NodeLinkMask) {
                return (int) jH;
            }
            throw new NumberFormatException(wVar.a() + " is not an Int");
        } catch (va.n e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    public static final w b(i iVar) {
        w wVar = iVar instanceof w ? (w) iVar : null;
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalArgumentException("Element " + m0.a(iVar.getClass()) + " is not a JsonPrimitive");
    }
}
