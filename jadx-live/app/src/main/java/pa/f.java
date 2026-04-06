package pa;

import d9.r0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import ra.p;
import ta.i1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2897j;
    public final /* synthetic */ g k;

    public /* synthetic */ f(g gVar, int i10) {
        this.f2897j = i10;
        this.k = gVar;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        ra.a buildSerialDescriptor = (ra.a) obj;
        switch (this.f2897j) {
            case 0:
                s.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ra.a.a(buildSerialDescriptor, "type", i1.b);
                StringBuilder sb = new StringBuilder("kotlinx.serialization.Sealed<");
                g gVar = this.k;
                sb.append(((kotlin.jvm.internal.j) gVar.f2898a).c());
                sb.append('>');
                ra.a.a(buildSerialDescriptor, "value", e.e(sb.toString(), ra.s.f3132a, new p[0], new f(gVar, 1)));
                List list = gVar.b;
                s.g(list, "<set-?>");
                buildSerialDescriptor.b = list;
                break;
            default:
                s.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                for (Map.Entry entry : this.k.e.entrySet()) {
                    ra.a.a(buildSerialDescriptor, (String) entry.getKey(), ((b) entry.getValue()).getDescriptor());
                }
                break;
        }
        return r0.f1833a;
    }
}
