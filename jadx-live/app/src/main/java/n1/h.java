package n1;

import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f2674a = new h();

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(u.class, e.f2671a);
        encoderConfig.registerEncoder(q1.b.class, a.f2665a);
        encoderConfig.registerEncoder(q1.h.class, g.f2673a);
        encoderConfig.registerEncoder(q1.f.class, d.f2670a);
        encoderConfig.registerEncoder(q1.e.class, c.f2669a);
        encoderConfig.registerEncoder(q1.c.class, b.f2667a);
        encoderConfig.registerEncoder(q1.g.class, f.f2672a);
    }
}
