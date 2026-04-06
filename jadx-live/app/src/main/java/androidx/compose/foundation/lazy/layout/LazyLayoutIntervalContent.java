package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;
import androidx.compose.runtime.internal.StabilityInferred;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 2)
@ExperimentalFoundationApi
public abstract class LazyLayoutIntervalContent<Interval extends Interval> {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @ExperimentalFoundationApi
    public interface Interval {
        default c getKey() {
            return null;
        }

        default c getType() {
            return LazyLayoutIntervalContent$Interval$type$1.INSTANCE;
        }
    }

    public final Object getContentType(int i10) {
        IntervalList.Interval<Interval> interval = getIntervals().get(i10);
        return interval.getValue().getType().invoke(Integer.valueOf(i10 - interval.getStartIndex()));
    }

    public abstract IntervalList<Interval> getIntervals();

    public final int getItemCount() {
        return getIntervals().getSize();
    }

    public final Object getKey(int i10) {
        Object objInvoke;
        IntervalList.Interval<Interval> interval = getIntervals().get(i10);
        int startIndex = i10 - interval.getStartIndex();
        c key = interval.getValue().getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(startIndex))) == null) ? Lazy_androidKt.getDefaultLazyLayoutKey(i10) : objInvoke;
    }

    public final <T> T withInterval(int i10, e eVar) {
        IntervalList.Interval<Interval> interval = getIntervals().get(i10);
        return (T) eVar.invoke(Integer.valueOf(i10 - interval.getStartIndex()), interval.getValue());
    }
}
