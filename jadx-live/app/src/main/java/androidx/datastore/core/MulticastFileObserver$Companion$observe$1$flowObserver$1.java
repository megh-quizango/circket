package androidx.datastore.core;

import d9.r0;
import ea.f0;
import ga.w;
import java.io.File;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MulticastFileObserver$Companion$observe$1$flowObserver$1 extends t implements c {
    final /* synthetic */ w $$this$channelFlow;
    final /* synthetic */ File $file;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MulticastFileObserver$Companion$observe$1$flowObserver$1(File file, w wVar) {
        super(1);
        this.$file = file;
        this.$$this$channelFlow = wVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return r0.f1833a;
    }

    public final void invoke(String str) {
        if (s.b(str, this.$file.getName())) {
            f0.h0(this.$$this$channelFlow, r0.f1833a);
        }
    }
}
