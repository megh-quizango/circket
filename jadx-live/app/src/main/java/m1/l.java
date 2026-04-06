package m1;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f2613a = new l();

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig encoderConfig) {
        c cVar = c.f2596a;
        encoderConfig.registerEncoder(g0.class, cVar);
        encoderConfig.registerEncoder(o.class, cVar);
        j jVar = j.f2610a;
        encoderConfig.registerEncoder(p0.class, jVar);
        encoderConfig.registerEncoder(c0.class, jVar);
        d dVar = d.f2598a;
        encoderConfig.registerEncoder(h0.class, dVar);
        encoderConfig.registerEncoder(q.class, dVar);
        b bVar = b.f2592a;
        encoderConfig.registerEncoder(a.class, bVar);
        encoderConfig.registerEncoder(n.class, bVar);
        i iVar = i.f2606a;
        encoderConfig.registerEncoder(o0.class, iVar);
        encoderConfig.registerEncoder(a0.class, iVar);
        e eVar = e.f2600a;
        encoderConfig.registerEncoder(j0.class, eVar);
        encoderConfig.registerEncoder(s.class, eVar);
        h hVar = h.f2605a;
        encoderConfig.registerEncoder(n0.class, hVar);
        encoderConfig.registerEncoder(y.class, hVar);
        g gVar = g.f2604a;
        encoderConfig.registerEncoder(m0.class, gVar);
        encoderConfig.registerEncoder(w.class, gVar);
        k kVar = k.f2611a;
        encoderConfig.registerEncoder(r0.class, kVar);
        encoderConfig.registerEncoder(f0.class, kVar);
        f fVar = f.f2602a;
        encoderConfig.registerEncoder(l0.class, fVar);
        encoderConfig.registerEncoder(u.class, fVar);
    }
}
