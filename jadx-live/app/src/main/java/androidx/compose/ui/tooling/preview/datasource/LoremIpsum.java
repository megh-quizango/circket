package androidx.compose.ui.tooling.preview.datasource;

import aa.d;
import aa.e;
import aa.g;
import aa.h;
import aa.o;
import aa.t;
import aa.v;
import androidx.compose.foundation.b;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum;
import e9.z;
import java.util.List;
import kotlin.jvm.internal.j0;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public class LoremIpsum implements PreviewParameterProvider<String> {
    public static final int $stable = 0;
    private final int words;

    public LoremIpsum(int i10) {
        this.words = i10;
    }

    private final String generateLoremIpsum(int i10) {
        final j0 j0Var = new j0();
        final int size = LoremIpsum_androidKt.LOREM_IPSUM_SOURCE.size();
        a aVar = new a() { // from class: j.a
            @Override // s9.a
            public final Object invoke() {
                return LoremIpsum.generateLoremIpsum$lambda$0(j0Var, size);
            }
        };
        h aVar2 = new aa.a(new g(aVar, new o(aVar, 0)));
        if (i10 >= 0) {
            return t.b(i10 == 0 ? e.f152a : aVar2 instanceof d ? ((d) aVar2).b(i10) : new v(aVar2, i10), " ");
        }
        throw new IllegalArgumentException(b.p(i10, "Requested element count ", " is less than zero.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String generateLoremIpsum$lambda$0(j0 j0Var, int i10) {
        List list = LoremIpsum_androidKt.LOREM_IPSUM_SOURCE;
        int i11 = j0Var.f2477j;
        j0Var.f2477j = i11 + 1;
        return (String) list.get(i11 % i10);
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public h getValues() {
        return new z(new String[]{generateLoremIpsum(this.words)});
    }

    public LoremIpsum() {
        this(500);
    }
}
