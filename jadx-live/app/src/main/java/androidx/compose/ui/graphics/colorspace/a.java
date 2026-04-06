package androidx.compose.ui.graphics.colorspace;

import android.view.SurfaceView;
import androidx.compose.runtime.ShouldPauseCallback;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextInclusionStrategy;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Player;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.exoplayer.audio.AudioOutput;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements DoubleFunction, ShouldPauseCallback, TextInclusionStrategy, VisualTransformation, Interpolator, DebugViewProvider, ListenerSet.Event, DefaultGainProvider.FadeProvider, CacheKeyFactory {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f394j;

    public /* synthetic */ a(int i10) {
        this.f394j = i10;
    }

    @Override // androidx.media3.datasource.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheKeyFactory.lambda$static$0(dataSpec);
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText filter(AnnotatedString annotatedString) {
        return VisualTransformation.Companion.None$lambda$0(annotatedString);
    }

    @Override // androidx.media3.common.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i10, int i11) {
        return DebugViewProvider.lambda$static$0(i10, i11);
    }

    @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
    public float getGainFactorAt(long j10, long j11) {
        switch (this.f394j) {
            case 21:
                return DefaultGainProvider.lambda$static$0(j10, j11);
            case 22:
                return DefaultGainProvider.lambda$static$1(j10, j11);
            case 23:
                return DefaultGainProvider.lambda$static$2(j10, j11);
            default:
                return DefaultGainProvider.lambda$static$3(j10, j11);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        switch (this.f394j) {
            case 12:
                return Transition.lambda$getInterpolator$1(f);
            case 13:
                return Transition.lambda$getInterpolator$2(f);
            case 14:
                return Transition.lambda$getInterpolator$3(f);
            case 15:
                return Transition.lambda$getInterpolator$4(f);
            case 16:
                return Transition.lambda$getInterpolator$5(f);
            case 17:
                return Transition.lambda$getInterpolator$6(f);
            default:
                return Transition.lambda$getInterpolator$7(f);
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d) {
        switch (this.f394j) {
            case 0:
                return ColorSpaces.ExtendedSrgb$lambda$0(d);
            case 1:
                return ColorSpaces.ExtendedSrgb$lambda$1(d);
            case 2:
                return ColorSpaces.Bt2020Hlg$lambda$2(d);
            case 3:
                return ColorSpaces.Bt2020Hlg$lambda$3(d);
            case 4:
                return ColorSpaces.Bt2020Pq$lambda$4(d);
            case 5:
                return ColorSpaces.Bt2020Pq$lambda$5(d);
            default:
                return Rgb.DoubleIdentity$lambda$8(d);
        }
    }

    @Override // androidx.compose.ui.text.TextInclusionStrategy
    public boolean isIncluded(Rect rect, Rect rect2) {
        switch (this.f394j) {
            case 8:
                return rect.overlaps(rect2);
            case 9:
                return TextInclusionStrategy.Companion.ContainsAll$lambda$1(rect, rect2);
            default:
                return TextInclusionStrategy.Companion.ContainsCenter$lambda$2(rect, rect2);
        }
    }

    @Override // androidx.compose.runtime.ShouldPauseCallback
    public boolean shouldPause() {
        return LayoutNodeSubcompositionsState.applyPausedPrecomposition$lambda$28$lambda$27$lambda$26();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f394j) {
            case 20:
                ((Player.Listener) obj).onRenderedFirstFrame();
                break;
            case 26:
                ((AudioOutput.Listener) obj).onUnderrun();
                break;
            case 27:
                ((AudioOutput.Listener) obj).onReleased();
                break;
            case 28:
                ((AudioOutput.Listener) obj).onOffloadDataRequest();
                break;
            default:
                ((AudioOutput.Listener) obj).onOffloadPresentationEnded();
                break;
        }
    }
}
