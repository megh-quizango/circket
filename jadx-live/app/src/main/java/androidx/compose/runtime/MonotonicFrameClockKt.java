package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MonotonicFrameClockKt {

    /* JADX INFO: renamed from: androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 implements s9.c {
        final /* synthetic */ s9.c $onFrame;

        public AnonymousClass2(s9.c cVar) {
            this.$onFrame = cVar;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [R, java.lang.Object] */
        public final R invoke(long j10) {
            return this.$onFrame.invoke(Long.valueOf(j10 / 1000000));
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }
    }

    public static final MonotonicFrameClock getMonotonicFrameClock(i9.j jVar) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) jVar.get(MonotonicFrameClock.Key);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    @ExperimentalComposeApi
    public static /* synthetic */ void getMonotonicFrameClock$annotations(i9.j jVar) {
    }

    public static final <R> Object withFrameMillis(MonotonicFrameClock monotonicFrameClock, s9.c cVar, i9.e<? super R> eVar) {
        return monotonicFrameClock.withFrameNanos(new AnonymousClass2(cVar), eVar);
    }

    public static final <R> Object withFrameNanos(s9.c cVar, i9.e<? super R> eVar) {
        return getMonotonicFrameClock(eVar.getContext()).withFrameNanos(cVar, eVar);
    }

    public static final <R> Object withFrameMillis(s9.c cVar, i9.e<? super R> eVar) {
        return getMonotonicFrameClock(eVar.getContext()).withFrameNanos(new AnonymousClass2(cVar), eVar);
    }
}
