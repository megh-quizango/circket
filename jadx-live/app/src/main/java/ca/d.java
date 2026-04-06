package ca;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final d k;
    public static final d l;
    public static final d m;
    public static final d n;
    public static final d o;
    public static final d p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ d[] f976q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TimeUnit f977j;

    static {
        d dVar = new d("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        k = dVar;
        d dVar2 = new d("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        d dVar3 = new d("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        l = dVar3;
        d dVar4 = new d("SECONDS", 3, TimeUnit.SECONDS);
        m = dVar4;
        d dVar5 = new d("MINUTES", 4, TimeUnit.MINUTES);
        n = dVar5;
        d dVar6 = new d("HOURS", 5, TimeUnit.HOURS);
        o = dVar6;
        d dVar7 = new d("DAYS", 6, TimeUnit.DAYS);
        p = dVar7;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        f976q = dVarArr;
        com.bumptech.glide.d.E(dVarArr);
    }

    public d(String str, int i10, TimeUnit timeUnit) {
        this.f977j = timeUnit;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f976q.clone();
    }
}
