package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollConnection {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public static Object m5283onPostFlingRZ2iAVY(NestedScrollConnection nestedScrollConnection, long j10, long j11, e<? super Velocity> eVar) {
            return NestedScrollConnection.super.mo493onPostFlingRZ2iAVY(j10, j11, eVar);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public static long m5284onPostScrollDzOQY0M(NestedScrollConnection nestedScrollConnection, long j10, long j11, int i10) {
            return NestedScrollConnection.super.mo494onPostScrollDzOQY0M(j10, j11, i10);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public static Object m5285onPreFlingQWom1Mo(NestedScrollConnection nestedScrollConnection, long j10, e<? super Velocity> eVar) {
            return NestedScrollConnection.super.mo768onPreFlingQWom1Mo(j10, eVar);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public static long m5286onPreScrollOzD1aCk(NestedScrollConnection nestedScrollConnection, long j10, int i10) {
            return NestedScrollConnection.super.mo769onPreScrollOzD1aCk(j10, i10);
        }
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m5281onPostFlingRZ2iAVY$suspendImpl(NestedScrollConnection nestedScrollConnection, long j10, long j11, e<? super Velocity> eVar) {
        return Velocity.m7068boximpl(Velocity.Companion.m7088getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m5282onPreFlingQWom1Mo$suspendImpl(NestedScrollConnection nestedScrollConnection, long j10, e<? super Velocity> eVar) {
        return Velocity.m7068boximpl(Velocity.Companion.m7088getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo493onPostFlingRZ2iAVY(long j10, long j11, e<? super Velocity> eVar) {
        return m5281onPostFlingRZ2iAVY$suspendImpl(this, j10, j11, eVar);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo494onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return Offset.Companion.m3904getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default Object mo768onPreFlingQWom1Mo(long j10, e<? super Velocity> eVar) {
        return m5282onPreFlingQWom1Mo$suspendImpl(this, j10, eVar);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo769onPreScrollOzD1aCk(long j10, int i10) {
        return Offset.Companion.m3904getZeroF1C5BW0();
    }
}
