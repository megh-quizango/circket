package androidx.compose.runtime;

import d9.r0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Updater<T> {
    private final Composer composer;

    private /* synthetic */ Updater(Composer composer) {
        this.composer = composer;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Updater m3466boximpl(Composer composer) {
        return new Updater(composer);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Composer m3467constructorimpl(Composer composer) {
        return composer;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3468equalsimpl(Composer composer, Object obj) {
        return (obj instanceof Updater) && s.b(composer, ((Updater) obj).m3478unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3469equalsimpl0(Composer composer, Composer composer2) {
        return s.b(composer, composer2);
    }

    public static /* synthetic */ void getComposer$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3470hashCodeimpl(Composer composer) {
        return composer.hashCode();
    }

    /* JADX INFO: renamed from: init-impl, reason: not valid java name */
    public static final void m3471initimpl(Composer composer, s9.c cVar) {
        if (composer.getInserting()) {
            composer.apply(r0.f1833a, new o(cVar, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 init_impl$lambda$4(s9.c cVar, Object obj, r0 r0Var) {
        cVar.invoke(obj);
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: reconcile-impl, reason: not valid java name */
    public static final void m3472reconcileimpl(Composer composer, s9.c cVar) {
        composer.apply(r0.f1833a, new o(cVar, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 reconcile_impl$lambda$5(s9.c cVar, Object obj, r0 r0Var) {
        cVar.invoke(obj);
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m3473setimpl(Composer composer, int i10, s9.e eVar) {
        if (composer.getInserting() || !s.b(composer.rememberedValue(), Integer.valueOf(i10))) {
            a5.a.z(eVar, i10, composer, i10);
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3475toStringimpl(Composer composer) {
        return "Updater(composer=" + composer + ')';
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final void m3476updateimpl(Composer composer, int i10, s9.e eVar) {
        boolean inserting = composer.getInserting();
        if (inserting || !s.b(composer.rememberedValue(), Integer.valueOf(i10))) {
            composer.updateRememberedValue(Integer.valueOf(i10));
            if (inserting) {
                return;
            }
            composer.apply(Integer.valueOf(i10), eVar);
        }
    }

    public boolean equals(Object obj) {
        return m3468equalsimpl(this.composer, obj);
    }

    public int hashCode() {
        return m3470hashCodeimpl(this.composer);
    }

    public String toString() {
        return m3475toStringimpl(this.composer);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Composer m3478unboximpl() {
        return this.composer;
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final <V> void m3477updateimpl(Composer composer, V v10, s9.e eVar) {
        boolean inserting = composer.getInserting();
        if (inserting || !s.b(composer.rememberedValue(), v10)) {
            composer.updateRememberedValue(v10);
            if (inserting) {
                return;
            }
            composer.apply(v10, eVar);
        }
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final <V> void m3474setimpl(Composer composer, V v10, s9.e eVar) {
        if (composer.getInserting() || !s.b(composer.rememberedValue(), v10)) {
            composer.updateRememberedValue(v10);
            composer.apply(v10, eVar);
        }
    }
}
