package ca;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static final double a(double d, d dVar, d targetUnit) {
        s.g(targetUnit, "targetUnit");
        long jConvert = targetUnit.f977j.convert(1L, dVar.f977j);
        return jConvert > 0 ? d * jConvert : d / r8.convert(1L, r9);
    }

    public static final long b(long j10, d sourceUnit, d targetUnit) {
        s.g(sourceUnit, "sourceUnit");
        s.g(targetUnit, "targetUnit");
        return targetUnit.f977j.convert(j10, sourceUnit.f977j);
    }
}
