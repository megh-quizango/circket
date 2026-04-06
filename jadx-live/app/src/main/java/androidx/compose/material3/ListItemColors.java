package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class ListItemColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long disabledHeadlineColor;
    private final long disabledLeadingIconColor;
    private final long disabledTrailingIconColor;
    private final long headlineColor;
    private final long leadingIconColor;
    private final long overlineColor;
    private final long supportingTextColor;
    private final long trailingIconColor;

    public /* synthetic */ ListItemColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18);
    }

    /* JADX INFO: renamed from: containerColor-0d7_KjU$material3_release, reason: not valid java name */
    public final long m1930containerColor0d7_KjU$material3_release() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1931getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getDisabledHeadlineColor-0d7_KjU, reason: not valid java name */
    public final long m1932getDisabledHeadlineColor0d7_KjU() {
        return this.disabledHeadlineColor;
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1933getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1934getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingIconColor;
    }

    /* JADX INFO: renamed from: getHeadlineColor-0d7_KjU, reason: not valid java name */
    public final long m1935getHeadlineColor0d7_KjU() {
        return this.headlineColor;
    }

    /* JADX INFO: renamed from: getLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1936getLeadingIconColor0d7_KjU() {
        return this.leadingIconColor;
    }

    /* JADX INFO: renamed from: getOverlineColor-0d7_KjU, reason: not valid java name */
    public final long m1937getOverlineColor0d7_KjU() {
        return this.overlineColor;
    }

    /* JADX INFO: renamed from: getSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1938getSupportingTextColor0d7_KjU() {
        return this.supportingTextColor;
    }

    /* JADX INFO: renamed from: getTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1939getTrailingIconColor0d7_KjU() {
        return this.trailingIconColor;
    }

    @Stable
    /* JADX INFO: renamed from: headlineColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1940headlineColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.headlineColor : this.disabledHeadlineColor;
    }

    @Stable
    /* JADX INFO: renamed from: leadingIconColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1941leadingIconColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.leadingIconColor : this.disabledLeadingIconColor;
    }

    @Stable
    /* JADX INFO: renamed from: overlineColor-0d7_KjU$material3_release, reason: not valid java name */
    public final long m1942overlineColor0d7_KjU$material3_release() {
        return this.overlineColor;
    }

    @Stable
    /* JADX INFO: renamed from: supportingColor-0d7_KjU$material3_release, reason: not valid java name */
    public final long m1943supportingColor0d7_KjU$material3_release() {
        return this.supportingTextColor;
    }

    @Stable
    /* JADX INFO: renamed from: trailingIconColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1944trailingIconColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.trailingIconColor : this.disabledTrailingIconColor;
    }

    private ListItemColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.containerColor = j10;
        this.headlineColor = j11;
        this.leadingIconColor = j12;
        this.overlineColor = j13;
        this.supportingTextColor = j14;
        this.trailingIconColor = j15;
        this.disabledHeadlineColor = j16;
        this.disabledLeadingIconColor = j17;
        this.disabledTrailingIconColor = j18;
    }
}
