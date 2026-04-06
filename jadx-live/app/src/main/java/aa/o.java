package aa;

import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.text.font.PlatformFontVariationSettings_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventTransitionState;
import androidx.navigationevent.compose.NavigationEventHandlerKt;
import androidx.navigationevent.compose.NavigationEventState;
import androidx.navigationevent.compose.RememberNavigationEventDispatcherOwnerKt;
import d9.r0;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.internal.cache.DiskLruCache;
import okio.ForwardingFileSystem;
import okio.Path;
import ta.i1;
import ta.s0;
import ta.w0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f158j;
    public final /* synthetic */ Object k;

    public /* synthetic */ o(Object obj, int i10) {
        this.f158j = i10;
        this.k = obj;
    }

    @Override // s9.c
    public final Object invoke(Object it) {
        switch (this.f158j) {
            case 0:
                s9.a aVar = (s9.a) this.k;
                kotlin.jvm.internal.s.g(it, "it");
                return aVar.invoke();
            case 1:
                return SnapshotKt.takeNewSnapshot$lambda$12((s9.c) this.k, (SnapshotIdSet) it);
            case 2:
                return SnapshotStateObserver.readObserver$lambda$7((SnapshotStateObserver) this.k, it);
            case 3:
                return PlatformFontVariationSettings_androidKt.toAndroidString$lambda$0((Density) this.k, (FontVariation.Setting) it);
            case 4:
                return NavigationEventHandlerKt.NavigationEventHandler$lambda$10$lambda$9((NavigationEventState) this.k, (NavigationEventTransitionState) it);
            case 5:
                return RememberNavigationEventDispatcherOwnerKt.rememberNavigationEventDispatcherOwner$lambda$5$lambda$4((NavigationEventDispatcher) this.k, (DisposableEffectScope) it);
            case 6:
                return ((ba.m) this.k).a(((Integer) it).intValue());
            case 7:
                return it == ((e9.a) this.k) ? "(this Collection)" : String.valueOf(it);
            case 8:
                e9.i iVar = (e9.i) this.k;
                Map.Entry it2 = (Map.Entry) it;
                kotlin.jvm.internal.s.g(it2, "it");
                StringBuilder sb = new StringBuilder();
                Object key = it2.getKey();
                sb.append(key == iVar ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = it2.getValue();
                sb.append(value != iVar ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 9:
                return DiskLruCache.newJournalWriter$lambda$0((DiskLruCache) this.k, (IOException) it);
            case 10:
                return ForwardingFileSystem.listRecursively$lambda$0((ForwardingFileSystem) this.k, (Path) it);
            case 11:
                pa.d dVar = (pa.d) this.k;
                ra.a buildSerialDescriptor = (ra.a) it;
                kotlin.jvm.internal.s.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ra.a.a(buildSerialDescriptor, "type", i1.b);
                ra.a.a(buildSerialDescriptor, "value", pa.e.e("kotlinx.serialization.Polymorphic<" + ((kotlin.jvm.internal.j) dVar.f2895a).c() + '>', ra.s.f3132a, new ra.p[0], new androidx.compose.ui.text.f(15)));
                List list = dVar.b;
                kotlin.jvm.internal.s.g(list, "<set-?>");
                buildSerialDescriptor.b = list;
                return r0.f1833a;
            case 12:
                ra.q qVar = (ra.q) this.k;
                int iIntValue = ((Integer) it).intValue();
                return qVar.f[iIntValue] + ": " + qVar.g[iIntValue].h();
            case 13:
                s0 s0Var = (s0) this.k;
                ra.a buildSerialDescriptor2 = (ra.a) it;
                kotlin.jvm.internal.s.g(buildSerialDescriptor2, "$this$buildSerialDescriptor");
                List list2 = s0Var.b;
                kotlin.jvm.internal.s.g(list2, "<set-?>");
                buildSerialDescriptor2.b = list2;
                return r0.f1833a;
            default:
                w0 w0Var = (w0) this.k;
                int iIntValue2 = ((Integer) it).intValue();
                return w0Var.e[iIntValue2] + ": " + w0Var.g(iIntValue2).h();
        }
    }
}
