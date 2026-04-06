package p0;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0.g f2785a;
    public final List b;
    public final com.bumptech.glide.load.data.e c;

    public c0(@NonNull j0.g gVar, @NonNull com.bumptech.glide.load.data.e eVar) {
        this(gVar, Collections.EMPTY_LIST, eVar);
    }

    public c0(@NonNull j0.g gVar, @NonNull List<j0.g> list, @NonNull com.bumptech.glide.load.data.e eVar) {
        f1.h.c(gVar, "Argument must not be null");
        this.f2785a = gVar;
        f1.h.c(list, "Argument must not be null");
        this.b = list;
        f1.h.c(eVar, "Argument must not be null");
        this.c = eVar;
    }
}
