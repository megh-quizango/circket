package androidx.savedstate.serialization;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import wa.b;
import wa.d;
import wa.e;
import wa.g;
import wa.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateConfiguration {
    public static final Companion Companion = new Companion(null);
    public static final SavedStateConfiguration DEFAULT = new SavedStateConfiguration(null, 0, false, 7, null);
    private final int classDiscriminatorMode;
    private final boolean encodeDefaults;
    private final d serializersModule;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Builder {
        private int classDiscriminatorMode;
        private boolean encodeDefaults;
        private d serializersModule;

        public Builder(SavedStateConfiguration configuration) {
            s.g(configuration, "configuration");
            this.serializersModule = configuration.getSerializersModule();
            this.encodeDefaults = configuration.getEncodeDefaults();
            this.classDiscriminatorMode = configuration.getClassDiscriminatorMode();
        }

        public static /* synthetic */ void getClassDiscriminatorMode$annotations() {
        }

        public static /* synthetic */ void getEncodeDefaults$annotations() {
        }

        public final SavedStateConfiguration build$savedstate() {
            d dVar = SavedStateConfigurationKt.DEFAULT_SERIALIZERS_MODULE;
            d other = this.serializersModule;
            b bVar = h.f3961a;
            s.g(dVar, "<this>");
            s.g(other, "other");
            e eVar = new e();
            dVar.a(eVar);
            other.a(new g(eVar));
            return new SavedStateConfiguration(eVar.f(), this.classDiscriminatorMode, this.encodeDefaults, null);
        }

        public final int getClassDiscriminatorMode() {
            return this.classDiscriminatorMode;
        }

        public final boolean getEncodeDefaults() {
            return this.encodeDefaults;
        }

        public final d getSerializersModule() {
            return this.serializersModule;
        }

        public final void setClassDiscriminatorMode(int i10) {
            this.classDiscriminatorMode = i10;
        }

        public final void setEncodeDefaults(boolean z10) {
            this.encodeDefaults = z10;
        }

        public final void setSerializersModule(d dVar) {
            s.g(dVar, "<set-?>");
            this.serializersModule = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ SavedStateConfiguration(d dVar, int i10, boolean z10, k kVar) {
        this(dVar, i10, z10);
    }

    public final int getClassDiscriminatorMode() {
        return this.classDiscriminatorMode;
    }

    public final boolean getEncodeDefaults() {
        return this.encodeDefaults;
    }

    public final d getSerializersModule() {
        return this.serializersModule;
    }

    private SavedStateConfiguration(d dVar, int i10, boolean z10) {
        this.serializersModule = dVar;
        this.classDiscriminatorMode = i10;
        this.encodeDefaults = z10;
    }

    public /* synthetic */ SavedStateConfiguration(d dVar, int i10, boolean z10, int i11, k kVar) {
        this((i11 & 1) != 0 ? SavedStateConfigurationKt.DEFAULT_SERIALIZERS_MODULE : dVar, (i11 & 2) != 0 ? 2 : i10, (i11 & 4) != 0 ? false : z10);
    }
}
