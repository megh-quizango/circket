package g8;

import androidx.collection.SieveCacheKt;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NewHtcHomeBadger;
import ea.f0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import s8.a0;
import s8.a2;
import s8.a4;
import s8.a5;
import s8.a7;
import s8.aa;
import s8.b1;
import s8.b4;
import s8.b5;
import s8.b6;
import s8.b8;
import s8.c1;
import s8.c2;
import s8.c3;
import s8.c4;
import s8.c5;
import s8.c8;
import s8.c9;
import s8.d0;
import s8.d1;
import s8.d4;
import s8.d6;
import s8.d8;
import s8.e2;
import s8.e3;
import s8.e4;
import s8.e5;
import s8.e7;
import s8.e8;
import s8.f3;
import s8.f4;
import s8.g1;
import s8.g2;
import s8.g4;
import s8.g5;
import s8.g6;
import s8.ga;
import s8.h3;
import s8.h4;
import s8.h5;
import s8.h8;
import s8.h9;
import s8.i1;
import s8.i2;
import s8.i7;
import s8.ia;
import s8.j3;
import s8.j4;
import s8.j8;
import s8.j9;
import s8.k2;
import s8.k3;
import s8.k5;
import s8.k6;
import s8.k9;
import s8.l0;
import s8.l1;
import s8.l2;
import s8.l3;
import s8.l4;
import s8.l5;
import s8.l7;
import s8.l8;
import s8.l9;
import s8.la;
import s8.m4;
import s8.m6;
import s8.m7;
import s8.m8;
import s8.n0;
import s8.n3;
import s8.n4;
import s8.n9;
import s8.o1;
import s8.o5;
import s8.o6;
import s8.o8;
import s8.oa;
import s8.p1;
import s8.p2;
import s8.p3;
import s8.p4;
import s8.p9;
import s8.pa;
import s8.q0;
import s8.q3;
import s8.q5;
import s8.q7;
import s8.q8;
import s8.r2;
import s8.r4;
import s8.r6;
import s8.r7;
import s8.r8;
import s8.s2;
import s8.s3;
import s8.s4;
import s8.s5;
import s8.s7;
import s8.s8;
import s8.s9;
import s8.t0;
import s8.t1;
import s8.t2;
import s8.t3;
import s8.t4;
import s8.t5;
import s8.t7;
import s8.u2;
import s8.u5;
import s8.u7;
import s8.u8;
import s8.u9;
import s8.v4;
import s8.v5;
import s8.v6;
import s8.w1;
import s8.w4;
import s8.w5;
import s8.w7;
import s8.w8;
import s8.x0;
import s8.x2;
import s8.x6;
import s8.y1;
import s8.y4;
import s8.y7;
import s8.y8;
import s8.y9;
import s8.z0;
import s8.z5;
import s8.z6;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l<T> implements p {
    public static <T> l<T> amb(Iterable<? extends p> iterable) {
        m8.i.b(iterable, "sources is null");
        return new s8.r(null, iterable);
    }

    public static <T> l<T> ambArray(p... pVarArr) {
        m8.i.b(pVarArr, "sources is null");
        int length = pVarArr.length;
        return length == 0 ? empty() : length == 1 ? wrap(pVarArr[0]) : new s8.r(pVarArr, null);
    }

    public static int bufferSize() {
        return f.f2177j;
    }

    public static <T, R> l<R> combineLatest(k8.n nVar, int i10, p... pVarArr) {
        return combineLatest(pVarArr, nVar, i10);
    }

    public static <T, R> l<R> combineLatestDelayError(p[] pVarArr, k8.n nVar) {
        return combineLatestDelayError(pVarArr, nVar, bufferSize());
    }

    public static <T> l<T> concat(Iterable<? extends p> iterable) {
        m8.i.b(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(m8.i.f2647a, bufferSize(), false);
    }

    public static <T> l<T> concatArray(p... pVarArr) {
        return pVarArr.length == 0 ? empty() : pVarArr.length == 1 ? wrap(pVarArr[0]) : new x0(fromArray(pVarArr), m8.i.f2647a, bufferSize(), x8.f.k);
    }

    public static <T> l<T> concatArrayDelayError(p... pVarArr) {
        return pVarArr.length == 0 ? empty() : pVarArr.length == 1 ? wrap(pVarArr[0]) : concatDelayError(fromArray(pVarArr));
    }

    public static <T> l<T> concatArrayEager(p... pVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), pVarArr);
    }

    public static <T> l<T> concatArrayEagerDelayError(p... pVarArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), pVarArr);
    }

    public static <T> l<T> concatDelayError(Iterable<? extends p> iterable) {
        m8.i.b(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    public static <T> l<T> concatEager(p pVar) {
        return concatEager(pVar, bufferSize(), bufferSize());
    }

    public static <T> l<T> create(n nVar) {
        m8.i.b(nVar, "source is null");
        return new i1(nVar);
    }

    public static <T> l<T> defer(Callable<? extends p> callable) {
        m8.i.b(callable, "supplier is null");
        return new p1(callable);
    }

    public static <T> l<T> empty() {
        return s2.f3466j;
    }

    public static <T> l<T> error(Callable<? extends Throwable> callable) {
        m8.i.b(callable, "errorSupplier is null");
        return new t2(callable);
    }

    public static <T> l<T> fromArray(T... tArr) {
        m8.i.b(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : new j3(tArr);
    }

    public static <T> l<T> fromCallable(Callable<? extends T> callable) {
        m8.i.b(callable, "supplier is null");
        return new k3(callable);
    }

    public static <T> l<T> fromFuture(Future<? extends T> future) {
        m8.i.b(future, "future is null");
        return new l3(future, 0L, null);
    }

    public static <T> l<T> fromIterable(Iterable<? extends T> iterable) {
        m8.i.b(iterable, "source is null");
        return new n3(iterable);
    }

    public static <T> l<T> fromPublisher(za.a aVar) {
        m8.i.b(aVar, "publisher is null");
        return new p3(aVar);
    }

    public static <T> l<T> generate(k8.f fVar) {
        m8.i.b(fVar, "generator is null");
        return generate(m8.i.h, new m8.g(fVar, 3), m8.i.d);
    }

    public static l<Long> interval(long j10, long j11, TimeUnit timeUnit) {
        return interval(j10, j11, timeUnit, b9.f.f902a);
    }

    public static l<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit) {
        return intervalRange(j10, j11, j12, j13, timeUnit, b9.f.f902a);
    }

    public static <T> l<T> just(T t2) {
        m8.i.b(t2, "item is null");
        return new n4(t2);
    }

    public static <T> l<T> merge(Iterable<? extends p> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap((k8.n) m8.i.f2647a, false, i10, i11);
    }

    public static <T> l<T> mergeArray(int i10, int i11, p... pVarArr) {
        return fromArray(pVarArr).flatMap((k8.n) m8.i.f2647a, false, i10, i11);
    }

    public static <T> l<T> mergeArrayDelayError(int i10, int i11, p... pVarArr) {
        return fromArray(pVarArr).flatMap((k8.n) m8.i.f2647a, true, i10, i11);
    }

    public static <T> l<T> mergeDelayError(Iterable<? extends p> iterable) {
        return fromIterable(iterable).flatMap((k8.n) m8.i.f2647a, true);
    }

    public static <T> l<T> never() {
        return c5.f3263j;
    }

    public static l<Integer> range(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(a5.a.h(i11, "count >= 0 required but it was "));
        }
        if (i11 == 0) {
            return empty();
        }
        if (i11 == 1) {
            return just(Integer.valueOf(i10));
        }
        if (((long) i10) + ((long) (i11 - 1)) <= SieveCacheKt.NodeLinkMask) {
            return new s5(i10, i11);
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static l<Long> rangeLong(long j10, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.q(j11, "count >= 0 required but it was "));
        }
        if (j11 == 0) {
            return empty();
        }
        if (j11 == 1) {
            return just(Long.valueOf(j10));
        }
        long j12 = (j11 - 1) + j10;
        if (j10 <= 0 || j12 >= 0) {
            return new t5(j10, j11);
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    public static <T> w sequenceEqual(p pVar, p pVar2) {
        return sequenceEqual(pVar, pVar2, m8.i.f2649j, bufferSize());
    }

    public static <T> l<T> switchOnNext(p pVar, int i10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "bufferSize");
        return new h8(pVar, m8.i.f2647a, i10, false);
    }

    public static <T> l<T> switchOnNextDelayError(p pVar) {
        return switchOnNextDelayError(pVar, bufferSize());
    }

    public static l<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, b9.f.f902a);
    }

    public static <T> l<T> unsafeCreate(p pVar) {
        m8.i.b(pVar, "onSubscribe is null");
        if (pVar instanceof l) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return new q3(pVar);
    }

    public static <T, D> l<T> using(Callable<? extends D> callable, k8.n nVar, k8.f fVar) {
        return using(callable, nVar, fVar, true);
    }

    public static <T> l<T> wrap(p pVar) {
        m8.i.b(pVar, "source is null");
        return pVar instanceof l ? (l) pVar : new q3(pVar);
    }

    public static <T, R> l<R> zip(Iterable<? extends p> iterable, k8.n nVar) {
        m8.i.b(nVar, "zipper is null");
        m8.i.b(iterable, "sources is null");
        return new oa(null, iterable, nVar, bufferSize(), false);
    }

    public static <T, R> l<R> zipArray(k8.n nVar, boolean z10, int i10, p... pVarArr) {
        if (pVarArr.length == 0) {
            return empty();
        }
        m8.i.b(nVar, "zipper is null");
        m8.i.c(i10, "bufferSize");
        return new oa(pVarArr, null, nVar, i10, z10);
    }

    public static <T, R> l<R> zipIterable(Iterable<? extends p> iterable, k8.n nVar, boolean z10, int i10) {
        m8.i.b(nVar, "zipper is null");
        m8.i.b(iterable, "sources is null");
        m8.i.c(i10, "bufferSize");
        return new oa(null, iterable, nVar, i10, z10);
    }

    public final w all(k8.o oVar) {
        m8.i.b(oVar, "predicate is null");
        return new s8.o(this, oVar);
    }

    public final l<T> ambWith(p pVar) {
        m8.i.b(pVar, "other is null");
        return ambArray(this, pVar);
    }

    public final w any(k8.o oVar) {
        m8.i.b(oVar, "predicate is null");
        return new s8.t(this, oVar);
    }

    public final <R> R as(m mVar) {
        m8.i.b(mVar, "converter is null");
        throw new ClassCastException();
    }

    public final k2 b(k8.f fVar, k8.f fVar2, k8.a aVar, k8.a aVar2) {
        m8.i.b(fVar, "onNext is null");
        m8.i.b(fVar2, "onError is null");
        m8.i.b(aVar, "onComplete is null");
        return new k2(this, fVar, fVar2, aVar, aVar2);
    }

    public final T blockingFirst() {
        o8.e eVar = new o8.e();
        subscribe(eVar);
        T t2 = (T) eVar.a();
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException();
    }

    public final void blockingForEach(k8.f fVar) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                fVar.accept(it.next());
            } catch (Throwable th) {
                f0.b0(th);
                ((i8.b) it).dispose();
                throw x8.h.d(th);
            }
        }
    }

    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    public final T blockingLast() {
        o8.f fVar = new o8.f();
        subscribe(fVar);
        T t2 = (T) fVar.a();
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException();
    }

    public final Iterable<T> blockingLatest() {
        return new s8.e(this);
    }

    public final Iterable<T> blockingMostRecent(T t2) {
        return new s8.h(this, t2);
    }

    public final Iterable<T> blockingNext() {
        return new s8.k(this);
    }

    public final T blockingSingle() {
        h hVarSingleElement = singleElement();
        hVarSingleElement.getClass();
        o8.g gVar = new o8.g();
        hVarSingleElement.b(gVar);
        T t2 = (T) gVar.a();
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException();
    }

    public final void blockingSubscribe() {
        x8.d dVar = new x8.d();
        b4.c cVar = m8.i.d;
        o8.o oVar = new o8.o(cVar, dVar, dVar, cVar);
        subscribe(oVar);
        if (dVar.getCount() != 0) {
            try {
                dVar.await();
            } catch (InterruptedException e) {
                l8.c.a(oVar);
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
            }
        }
        Throwable th = dVar.f3988j;
        if (th != null) {
            throw x8.h.d(th);
        }
    }

    public final l<List<T>> buffer(long j10, long j11, TimeUnit timeUnit) {
        return (l<List<T>>) buffer(j10, j11, timeUnit, b9.f.f902a, x8.b.f3987j);
    }

    public final h9 c(long j10, TimeUnit timeUnit, v vVar, p pVar) {
        m8.i.b(timeUnit, "timeUnit is null");
        m8.i.b(vVar, "scheduler is null");
        return new h9(this, j10, timeUnit, vVar, pVar);
    }

    public final l<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    public final l<T> cacheWithInitialCapacity(int i10) {
        m8.i.c(i10, "initialCapacity");
        return new n0(this, i10);
    }

    public final <U> l<U> cast(Class<U> cls) {
        m8.i.b(cls, "clazz is null");
        return (l<U>) map(new m8.b(cls));
    }

    public final <U> w collect(Callable<? extends U> callable, k8.b bVar) {
        m8.i.b(callable, "initialValueSupplier is null");
        m8.i.b(bVar, "collector is null");
        return new q0(this, callable, bVar);
    }

    public final <U> w collectInto(U u10, k8.b bVar) {
        m8.i.b(u10, "initialValue is null");
        return collect(new h0.a(u10, 1), bVar);
    }

    public final <R> l<R> compose(q qVar) {
        m8.i.b(qVar, "composer is null");
        throw new ClassCastException();
    }

    public final <R> l<R> concatMap(k8.n nVar) {
        return concatMap(nVar, 2);
    }

    public final b concatMapCompletable(k8.n nVar) {
        return concatMapCompletable(nVar, 2);
    }

    public final b concatMapCompletableDelayError(k8.n nVar) {
        return concatMapCompletableDelayError(nVar, true, 2);
    }

    public final <R> l<R> concatMapDelayError(k8.n nVar) {
        return concatMapDelayError(nVar, bufferSize(), true);
    }

    public final <R> l<R> concatMapEager(k8.n nVar) {
        return concatMapEager(nVar, Integer.MAX_VALUE, bufferSize());
    }

    public final <R> l<R> concatMapEagerDelayError(k8.n nVar, boolean z10) {
        return concatMapEagerDelayError(nVar, Integer.MAX_VALUE, bufferSize(), z10);
    }

    public final <U> l<U> concatMapIterable(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new h3(this, nVar);
    }

    public final <R> l<R> concatMapMaybe(k8.n nVar) {
        return concatMapMaybe(nVar, 2);
    }

    public final <R> l<R> concatMapMaybeDelayError(k8.n nVar) {
        return concatMapMaybeDelayError(nVar, true, 2);
    }

    public final <R> l<R> concatMapSingle(k8.n nVar) {
        return concatMapSingle(nVar, 2);
    }

    public final <R> l<R> concatMapSingleDelayError(k8.n nVar) {
        return concatMapSingleDelayError(nVar, true, 2);
    }

    public final l<T> concatWith(p pVar) {
        m8.i.b(pVar, "other is null");
        return concat(this, pVar);
    }

    public final w contains(Object obj) {
        m8.i.b(obj, "element is null");
        return any(new com.bumptech.glide.load.data.i(obj));
    }

    public final w count() {
        return new g1(this);
    }

    public final l<T> debounce(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit, b9.f.f902a);
    }

    public final l<T> defaultIfEmpty(T t2) {
        m8.i.b(t2, "defaultItem is null");
        return switchIfEmpty(just(t2));
    }

    public final l<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, b9.f.f902a, false);
    }

    public final l<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, b9.f.f902a);
    }

    @Deprecated
    public final <T2> l<T2> dematerialize() {
        return new y1(this, m8.i.f2647a);
    }

    public final l<T> distinct() {
        return distinct(m8.i.f2647a, m8.d.f2642j);
    }

    public final l<T> distinctUntilChanged() {
        return distinctUntilChanged((k8.n) m8.i.f2647a);
    }

    public final l<T> doAfterNext(k8.f fVar) {
        m8.i.b(fVar, "onAfterNext is null");
        return new g2(this, fVar);
    }

    public final l<T> doAfterTerminate(k8.a aVar) {
        m8.i.b(aVar, "onFinally is null");
        b4.c cVar = m8.i.d;
        return b(cVar, cVar, m8.i.c, aVar);
    }

    public final l<T> doFinally(k8.a aVar) {
        m8.i.b(aVar, "onFinally is null");
        return new i2(this, aVar);
    }

    public final l<T> doOnComplete(k8.a aVar) {
        b4.c cVar = m8.i.d;
        return b(cVar, cVar, aVar, m8.i.c);
    }

    public final l<T> doOnDispose(k8.a aVar) {
        return doOnLifecycle(m8.i.d, aVar);
    }

    public final l<T> doOnEach(k8.f fVar) {
        m8.i.b(fVar, "onNotification is null");
        return b(new m8.g(fVar, 2), new m8.g(fVar, 1), new m8.g(fVar, 0), m8.i.c);
    }

    public final l<T> doOnError(k8.f fVar) {
        b4.c cVar = m8.i.d;
        b4.c cVar2 = m8.i.c;
        return b(cVar, fVar, cVar2, cVar2);
    }

    public final l<T> doOnLifecycle(k8.f fVar, k8.a aVar) {
        m8.i.b(fVar, "onSubscribe is null");
        m8.i.b(aVar, "onDispose is null");
        return new l2(this, fVar, aVar);
    }

    public final l<T> doOnNext(k8.f fVar) {
        b4.c cVar = m8.i.d;
        b4.c cVar2 = m8.i.c;
        return b(fVar, cVar, cVar2, cVar2);
    }

    public final l<T> doOnSubscribe(k8.f fVar) {
        return doOnLifecycle(fVar, m8.i.c);
    }

    public final l<T> doOnTerminate(k8.a aVar) {
        m8.i.b(aVar, "onTerminate is null");
        return b(m8.i.d, new a4.g(aVar, 15), aVar, m8.i.c);
    }

    public final h elementAt(long j10) {
        if (j10 >= 0) {
            return new p2(this, j10);
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.b.q(j10, "index >= 0 required but it was "));
    }

    public final w elementAtOrError(long j10) {
        if (j10 >= 0) {
            return new r2(this, j10, null);
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.b.q(j10, "index >= 0 required but it was "));
    }

    public final l<T> filter(k8.o oVar) {
        m8.i.b(oVar, "predicate is null");
        return new u2(this, oVar);
    }

    public final w first(T t2) {
        return elementAt(0L, t2);
    }

    public final h firstElement() {
        return elementAt(0L);
    }

    public final w firstOrError() {
        return elementAtOrError(0L);
    }

    public final <R> l<R> flatMap(k8.n nVar) {
        return flatMap(nVar, false);
    }

    public final b flatMapCompletable(k8.n nVar) {
        return flatMapCompletable(nVar, false);
    }

    public final <U> l<U> flatMapIterable(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new h3(this, nVar);
    }

    public final <R> l<R> flatMapMaybe(k8.n nVar) {
        return flatMapMaybe(nVar, false);
    }

    public final <R> l<R> flatMapSingle(k8.n nVar) {
        return flatMapSingle(nVar, false);
    }

    public final i8.b forEach(k8.f fVar) {
        return subscribe(fVar);
    }

    public final i8.b forEachWhile(k8.o oVar) {
        return forEachWhile(oVar, m8.i.e, m8.i.c);
    }

    public final <K> l<s8.a> groupBy(k8.n nVar) {
        return groupBy(nVar, m8.i.f2647a, false, bufferSize());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> l<R> groupJoin(p pVar, k8.n nVar, k8.n nVar2, k8.c cVar) {
        m8.i.b(pVar, "other is null");
        m8.i.b(nVar, "leftEnd is null");
        m8.i.b(nVar2, "rightEnd is null");
        m8.i.b(cVar, "resultSelector is null");
        return new a4(this, pVar, nVar, nVar2, cVar);
    }

    public final l<T> hide() {
        return new b4(this);
    }

    public final b ignoreElements() {
        return new d4(this);
    }

    public final w isEmpty() {
        return all(m8.i.g);
    }

    public final <TRight, TLeftEnd, TRightEnd, R> l<R> join(p pVar, k8.n nVar, k8.n nVar2, k8.c cVar) {
        m8.i.b(pVar, "other is null");
        m8.i.b(nVar, "leftEnd is null");
        m8.i.b(nVar2, "rightEnd is null");
        m8.i.b(cVar, "resultSelector is null");
        return new m4(this, pVar, nVar, nVar2, cVar);
    }

    public final w last(T t2) {
        m8.i.b(t2, "defaultItem is null");
        return new r4(this, t2);
    }

    public final h lastElement() {
        return new p4(this);
    }

    public final w lastOrError() {
        return new r4(this, null);
    }

    public final <R> l<R> lift(o oVar) {
        m8.i.b(oVar, "lifter is null");
        return new s4(this, oVar);
    }

    public final <R> l<R> map(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new t4(this, nVar);
    }

    public final l<k> materialize() {
        return new w4(this);
    }

    public final l<T> mergeWith(p pVar) {
        m8.i.b(pVar, "other is null");
        return merge(this, pVar);
    }

    public final l<T> observeOn(v vVar) {
        return observeOn(vVar, false, bufferSize());
    }

    public final <U> l<U> ofType(Class<U> cls) {
        m8.i.b(cls, "clazz is null");
        return filter(new m8.b(cls)).cast(cls);
    }

    public final l<T> onErrorResumeNext(k8.n nVar) {
        m8.i.b(nVar, "resumeFunction is null");
        return new g5(this, nVar, false);
    }

    public final l<T> onErrorReturn(k8.n nVar) {
        m8.i.b(nVar, "valueSupplier is null");
        return new h5(this, nVar);
    }

    public final l<T> onErrorReturnItem(T t2) {
        m8.i.b(t2, "item is null");
        return onErrorReturn(new h0.a(t2, 1));
    }

    public final l<T> onExceptionResumeNext(p pVar) {
        m8.i.b(pVar, "next is null");
        return new g5(this, new h0.a(pVar, 1), true);
    }

    public final l<T> onTerminateDetach() {
        return new a2(this);
    }

    public final y8.a publish() {
        AtomicReference atomicReference = new AtomicReference();
        return new l5(new k5(atomicReference), this, atomicReference);
    }

    public final h reduce(k8.c cVar) {
        m8.i.b(cVar, "reducer is null");
        return new u5(this, cVar);
    }

    public final <R> w reduceWith(Callable<R> callable, k8.c cVar) {
        m8.i.b(callable, "seedSupplier is null");
        m8.i.b(cVar, "reducer is null");
        return new w5(this, callable, cVar);
    }

    public final l<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    public final l<T> repeatUntil(k8.e eVar) {
        m8.i.b(eVar, "stop is null");
        return new d6(this, eVar);
    }

    public final l<T> repeatWhen(k8.n nVar) {
        m8.i.b(nVar, "handler is null");
        return new g6(this, nVar);
    }

    public final y8.a replay() {
        return v6.e(this, v6.n);
    }

    public final l<T> retry() {
        return retry(Long.MAX_VALUE, m8.i.f);
    }

    public final l<T> retryUntil(k8.e eVar) {
        m8.i.b(eVar, "stop is null");
        return retry(Long.MAX_VALUE, new b4.c(18));
    }

    public final l<T> retryWhen(k8.n nVar) {
        m8.i.b(nVar, "handler is null");
        return new a7(this, nVar);
    }

    public final void safeSubscribe(r rVar) {
        m8.i.b(rVar, "observer is null");
        if (rVar instanceof z8.d) {
            subscribe(rVar);
        } else {
            subscribe(new z8.d(rVar));
        }
    }

    public final l<T> sample(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit, b9.f.f902a);
    }

    public final l<T> scan(k8.c cVar) {
        m8.i.b(cVar, "accumulator is null");
        return new l7(this, cVar);
    }

    public final <R> l<R> scanWith(Callable<R> callable, k8.c cVar) {
        m8.i.b(callable, "seedSupplier is null");
        m8.i.b(cVar, "accumulator is null");
        return new m7(this, callable, cVar);
    }

    public final l<T> serialize() {
        return new r7(this);
    }

    public final l<T> share() {
        y8.a aVarPublish = publish();
        aVarPublish.getClass();
        if (aVarPublish instanceof l5) {
            aVarPublish = new o5(((l5) aVarPublish).f3386j);
        }
        return new z5(aVarPublish);
    }

    public final w single(T t2) {
        m8.i.b(t2, "defaultItem is null");
        return new t7(this, t2);
    }

    public final h singleElement() {
        return new s7(this);
    }

    public final w singleOrError() {
        return new t7(this, null);
    }

    public final l<T> skip(long j10) {
        return j10 <= 0 ? this : new u7(this, j10);
    }

    public final l<T> skipLast(long j10, TimeUnit timeUnit) {
        return skipLast(j10, timeUnit, b9.f.c, false, bufferSize());
    }

    public final <U> l<T> skipUntil(p pVar) {
        m8.i.b(pVar, "other is null");
        return new b8(this, pVar);
    }

    public final l<T> skipWhile(k8.o oVar) {
        m8.i.b(oVar, "predicate is null");
        return new c8(this, oVar);
    }

    public final l<T> sorted() {
        y list = toList();
        list.getClass();
        return (list instanceof n8.a ? ((n8.a) list).a() : new t8.b(list)).map(new a4.g(m8.e.f2643j, 17)).flatMapIterable(m8.i.f2647a);
    }

    public final l<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    public final l<T> startWithArray(T... tArr) {
        l lVarFromArray = fromArray(tArr);
        return lVarFromArray == empty() ? this : concatArray(lVarFromArray, this);
    }

    public final i8.b subscribe() {
        b4.c cVar = m8.i.d;
        return subscribe(cVar, m8.i.e, m8.i.c, cVar);
    }

    public abstract void subscribeActual(r rVar);

    public final l<T> subscribeOn(v vVar) {
        m8.i.b(vVar, "scheduler is null");
        return new d8(this, vVar);
    }

    public final <E extends r> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    public final l<T> switchIfEmpty(p pVar) {
        m8.i.b(pVar, "other is null");
        return new e8(this, pVar);
    }

    public final <R> l<R> switchMap(k8.n nVar) {
        return switchMap(nVar, bufferSize());
    }

    public final b switchMapCompletable(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.i(this, nVar, false);
    }

    public final b switchMapCompletableDelayError(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.i(this, nVar, true);
    }

    public final <R> l<R> switchMapDelayError(k8.n nVar) {
        return switchMapDelayError(nVar, bufferSize());
    }

    public final <R> l<R> switchMapMaybe(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.l(this, nVar, false);
    }

    public final <R> l<R> switchMapMaybeDelayError(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.l(this, nVar, true);
    }

    public final <R> l<R> switchMapSingle(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.o(this, nVar, false);
    }

    public final <R> l<R> switchMapSingleDelayError(k8.n nVar) {
        m8.i.b(nVar, "mapper is null");
        return new r8.o(this, nVar, true);
    }

    public final l<T> take(long j10) {
        if (j10 >= 0) {
            return new j8(this, j10);
        }
        throw new IllegalArgumentException(androidx.compose.foundation.b.q(j10, "count >= 0 required but it was "));
    }

    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit) {
        return takeLast(j10, j11, timeUnit, b9.f.c, false, bufferSize());
    }

    public final <U> l<T> takeUntil(p pVar) {
        m8.i.b(pVar, "other is null");
        return new q8(this, pVar);
    }

    public final l<T> takeWhile(k8.o oVar) {
        m8.i.b(oVar, "predicate is null");
        return new s8(this, oVar);
    }

    public final z8.g test() {
        z8.g gVar = new z8.g();
        subscribe(gVar);
        return gVar;
    }

    public final l<T> throttleFirst(long j10, TimeUnit timeUnit) {
        return throttleFirst(j10, timeUnit, b9.f.f902a);
    }

    public final l<T> throttleLast(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit);
    }

    public final l<T> throttleLatest(long j10, TimeUnit timeUnit) {
        return throttleLatest(j10, timeUnit, b9.f.f902a, false);
    }

    public final l<T> throttleWithTimeout(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit);
    }

    public final l<b9.g> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, b9.f.f902a);
    }

    public final l<T> timeout(long j10, TimeUnit timeUnit) {
        return c(j10, timeUnit, b9.f.f902a, null);
    }

    public final l<b9.g> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, b9.f.f902a);
    }

    public final <R> R to(k8.n nVar) {
        try {
            m8.i.b(nVar, "converter is null");
            return (R) nVar.apply(this);
        } catch (Throwable th) {
            f0.b0(th);
            throw x8.h.d(th);
        }
    }

    public final f toFlowable(a aVar) {
        p8.c cVar = new p8.c(this);
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return cVar;
        }
        if (iOrdinal == 1) {
            return new p8.i(cVar);
        }
        if (iOrdinal == 3) {
            return new p8.g(cVar);
        }
        if (iOrdinal == 4) {
            return new p8.k(cVar);
        }
        int i10 = f.f2177j;
        m8.i.c(i10, "capacity");
        return new p8.e(cVar, i10, true, false, m8.i.c);
    }

    public final Future<T> toFuture() {
        return (Future) subscribeWith(new o8.l());
    }

    public final w toList() {
        return toList(16);
    }

    public final <K> w toMap(k8.n nVar) {
        m8.i.b(nVar, "keySelector is null");
        return collect(x8.i.f3992j, new m8.h(nVar, 0));
    }

    public final <K> w toMultimap(k8.n nVar) {
        return toMultimap(nVar, m8.i.f2647a, x8.i.f3992j, x8.b.f3987j);
    }

    public final w toSortedList() {
        return toSortedList(m8.i.f2648i);
    }

    public final l<T> unsubscribeOn(v vVar) {
        m8.i.b(vVar, "scheduler is null");
        return new n9(this, vVar);
    }

    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit) {
        return window(j10, j11, timeUnit, b9.f.f902a, bufferSize());
    }

    public final <U, R> l<R> withLatestFrom(p pVar, k8.c cVar) {
        m8.i.b(pVar, "other is null");
        m8.i.b(cVar, "combiner is null");
        return new ia(this, cVar, pVar);
    }

    public final <U, R> l<R> zipWith(Iterable<U> iterable, k8.c cVar) {
        m8.i.b(iterable, "other is null");
        m8.i.b(cVar, "zipper is null");
        return new pa(this, iterable, cVar);
    }

    public static <T, R> l<R> combineLatest(Iterable<? extends p> iterable, k8.n nVar) {
        return combineLatest(iterable, nVar, bufferSize());
    }

    public static <T, R> l<R> combineLatestDelayError(k8.n nVar, int i10, p... pVarArr) {
        return combineLatestDelayError(pVarArr, nVar, i10);
    }

    public static <T> l<T> concatArrayEager(int i10, int i11, p... pVarArr) {
        return fromArray(pVarArr).concatMapEagerDelayError(m8.i.f2647a, i10, i11, false);
    }

    public static <T> l<T> concatArrayEagerDelayError(int i10, int i11, p... pVarArr) {
        return fromArray(pVarArr).concatMapEagerDelayError(m8.i.f2647a, i10, i11, true);
    }

    public static <T> l<T> concatEager(p pVar, int i10, int i11) {
        return wrap(pVar).concatMapEager(m8.i.f2647a, i10, i11);
    }

    public static <T> l<T> merge(Iterable<? extends p> iterable) {
        return fromIterable(iterable).flatMap(m8.i.f2647a);
    }

    public static <T> l<T> mergeArray(p... pVarArr) {
        return fromArray(pVarArr).flatMap(m8.i.f2647a, pVarArr.length);
    }

    public static <T> l<T> mergeArrayDelayError(p... pVarArr) {
        return fromArray(pVarArr).flatMap((k8.n) m8.i.f2647a, true, pVarArr.length);
    }

    public static <T> l<T> mergeDelayError(Iterable<? extends p> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap((k8.n) m8.i.f2647a, true, i10, i11);
    }

    public static <T> w sequenceEqual(p pVar, p pVar2, k8.d dVar) {
        return sequenceEqual(pVar, pVar2, dVar, bufferSize());
    }

    public static <T> l<T> switchOnNextDelayError(p pVar, int i10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "prefetch");
        return new h8(pVar, m8.i.f2647a, i10, true);
    }

    public static <T, D> l<T> using(Callable<? extends D> callable, k8.n nVar, k8.f fVar, boolean z10) {
        m8.i.b(callable, "resourceSupplier is null");
        m8.i.b(nVar, "sourceSupplier is null");
        m8.i.b(fVar, "disposer is null");
        return new p9(callable, nVar, fVar, z10);
    }

    public final Iterable<T> blockingIterable(int i10) {
        m8.i.c(i10, "bufferSize");
        return new s8.c(this, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l<R> concatMap(k8.n nVar, int i10) throws Exception {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        if (!(this instanceof n8.d)) {
            return new x0(this, nVar, i10, x8.f.f3990j);
        }
        Object objCall = ((n8.d) this).call();
        return objCall == null ? empty() : new k6(objCall, nVar, 1);
    }

    public final b concatMapCompletable(k8.n nVar, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "capacityHint");
        return new r8.c(this, nVar, x8.f.f3990j, i10);
    }

    public final b concatMapCompletableDelayError(k8.n nVar, boolean z10) {
        return concatMapCompletableDelayError(nVar, z10, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l<R> concatMapDelayError(k8.n nVar, int i10, boolean z10) throws Exception {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        if (!(this instanceof n8.d)) {
            return new x0(this, nVar, i10, z10 ? x8.f.l : x8.f.k);
        }
        Object objCall = ((n8.d) this).call();
        return objCall == null ? empty() : new k6(objCall, nVar, 1);
    }

    public final <R> l<R> concatMapEager(k8.n nVar, int i10, int i11) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "maxConcurrency");
        m8.i.c(i11, "prefetch");
        return new z0(this, nVar, x8.f.f3990j, i10, i11);
    }

    public final <R> l<R> concatMapEagerDelayError(k8.n nVar, int i10, int i11, boolean z10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "maxConcurrency");
        m8.i.c(i11, "prefetch");
        return new z0(this, nVar, z10 ? x8.f.l : x8.f.k, i10, i11);
    }

    public final <R> l<R> concatMapMaybe(k8.n nVar, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return new r8.e(this, nVar, x8.f.f3990j, i10);
    }

    public final <R> l<R> concatMapMaybeDelayError(k8.n nVar, boolean z10) {
        return concatMapMaybeDelayError(nVar, z10, 2);
    }

    public final <R> l<R> concatMapSingle(k8.n nVar, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return new r8.f(this, nVar, x8.f.f3990j, i10);
    }

    public final <R> l<R> concatMapSingleDelayError(k8.n nVar, boolean z10) {
        return concatMapSingleDelayError(nVar, z10, 2);
    }

    public final <R> l<R> dematerialize(k8.n nVar) {
        m8.i.b(nVar, "selector is null");
        return new y1(this, nVar);
    }

    public final <K> l<T> distinct(k8.n nVar) {
        return distinct(nVar, m8.d.f2642j);
    }

    public final <K> l<T> distinctUntilChanged(k8.n nVar) {
        m8.i.b(nVar, "keySelector is null");
        return new e2(this, nVar, m8.i.f2649j);
    }

    public final <R> l<R> flatMap(k8.n nVar, boolean z10) {
        return flatMap(nVar, z10, Integer.MAX_VALUE);
    }

    public final b flatMapCompletable(k8.n nVar, boolean z10) {
        m8.i.b(nVar, "mapper is null");
        return new c3(this, nVar, z10);
    }

    public final <R> l<R> flatMapMaybe(k8.n nVar, boolean z10) {
        m8.i.b(nVar, "mapper is null");
        return new e3(this, nVar, z10);
    }

    public final <R> l<R> flatMapSingle(k8.n nVar, boolean z10) {
        m8.i.b(nVar, "mapper is null");
        return new f3(this, nVar, z10);
    }

    public final i8.b forEachWhile(k8.o oVar, k8.f fVar) {
        return forEachWhile(oVar, fVar, m8.i.c);
    }

    public final <K> l<s8.a> groupBy(k8.n nVar, boolean z10) {
        return groupBy(nVar, m8.i.f2647a, z10, bufferSize());
    }

    public final l<T> observeOn(v vVar, boolean z10) {
        return observeOn(vVar, z10, bufferSize());
    }

    public final l<T> repeat(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? empty() : new b6(this, j10);
        }
        throw new IllegalArgumentException(androidx.compose.foundation.b.q(j10, "times >= 0 required but it was "));
    }

    public final <R> l<R> replay(k8.n nVar, int i10, long j10, TimeUnit timeUnit) {
        return replay(nVar, i10, j10, timeUnit, b9.f.f902a);
    }

    public final l<T> retry(k8.d dVar) {
        m8.i.b(dVar, "predicate is null");
        return new x6(this, dVar);
    }

    public final l<T> skip(long j10, TimeUnit timeUnit) {
        return skipUntil(timer(j10, timeUnit));
    }

    public final l<T> startWith(p pVar) {
        m8.i.b(pVar, "other is null");
        return concatArray(pVar, this);
    }

    public final i8.b subscribe(k8.f fVar) {
        return subscribe(fVar, m8.i.e, m8.i.c, m8.i.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l<R> switchMap(k8.n nVar, int i10) throws Exception {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "bufferSize");
        if (!(this instanceof n8.d)) {
            return new h8(this, nVar, i10, false);
        }
        Object objCall = ((n8.d) this).call();
        return objCall == null ? empty() : new k6(objCall, nVar, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l<R> switchMapDelayError(k8.n nVar, int i10) throws Exception {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "bufferSize");
        if (!(this instanceof n8.d)) {
            return new h8(this, nVar, i10, true);
        }
        Object objCall = ((n8.d) this).call();
        return objCall == null ? empty() : new k6(objCall, nVar, 1);
    }

    public final l<T> throttleLast(long j10, TimeUnit timeUnit, v vVar) {
        return sample(j10, timeUnit, vVar);
    }

    public final l<T> throttleWithTimeout(long j10, TimeUnit timeUnit, v vVar) {
        return debounce(j10, timeUnit, vVar);
    }

    public final w toList(int i10) {
        m8.i.c(i10, "capacityHint");
        return new l9(this, i10);
    }

    public final w toSortedList(Comparator<? super T> comparator) {
        m8.i.b(comparator, "comparator is null");
        w list = toList();
        a4.g gVar = new a4.g(comparator, 17);
        list.getClass();
        return new t8.a(list, gVar);
    }

    public static <T, R> l<R> combineLatest(Iterable<? extends p> iterable, k8.n nVar, int i10) {
        m8.i.b(iterable, "sources is null");
        m8.i.b(nVar, "combiner is null");
        m8.i.c(i10, "bufferSize");
        return new t0(null, iterable, nVar, i10 << 1, false);
    }

    public static <T, R> l<R> combineLatestDelayError(p[] pVarArr, k8.n nVar, int i10) {
        m8.i.c(i10, "bufferSize");
        m8.i.b(nVar, "combiner is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        return new t0(pVarArr, null, nVar, i10 << 1, true);
    }

    public static <T> l<T> concat(p pVar) {
        return concat(pVar, bufferSize());
    }

    public static <T> l<T> concatDelayError(p pVar) {
        return concatDelayError(pVar, bufferSize(), true);
    }

    public static <T> l<T> concatEager(Iterable<? extends p> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    public static <T> l<T> error(Throwable th) {
        m8.i.b(th, "exception is null");
        return error(new h0.a(th, 1));
    }

    public static <T> l<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        m8.i.b(future, "future is null");
        m8.i.b(timeUnit, "unit is null");
        return new l3(future, j10, timeUnit);
    }

    public static l<Long> interval(long j10, TimeUnit timeUnit) {
        return interval(j10, j10, timeUnit, b9.f.f902a);
    }

    public static l<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, v vVar) {
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.q(j11, "count >= 0 required but it was "));
        }
        if (j11 == 0) {
            return empty().delay(j12, timeUnit, vVar);
        }
        long j14 = (j11 - 1) + j10;
        if (j10 > 0 && j14 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new l4(j10, j14, Math.max(0L, j12), Math.max(0L, j13), timeUnit, vVar);
    }

    public static <T> l<T> just(T t2, T t10) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        return fromArray(t2, t10);
    }

    public static <T> l<T> merge(Iterable<? extends p> iterable, int i10) {
        return fromIterable(iterable).flatMap(m8.i.f2647a, i10);
    }

    public static <T> l<T> mergeDelayError(Iterable<? extends p> iterable, int i10) {
        return fromIterable(iterable).flatMap((k8.n) m8.i.f2647a, true, i10);
    }

    public static <T> w sequenceEqual(p pVar, p pVar2, k8.d dVar, int i10) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(dVar, "isEqual is null");
        m8.i.c(i10, "bufferSize");
        return new q7(pVar, pVar2, dVar, i10);
    }

    public static l<Long> timer(long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new j9(Math.max(j10, 0L), timeUnit, vVar);
    }

    public final l<List<T>> buffer(long j10, TimeUnit timeUnit) {
        return buffer(j10, timeUnit, b9.f.f902a, Integer.MAX_VALUE);
    }

    public final b concatMapCompletableDelayError(k8.n nVar, boolean z10, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return new r8.c(this, nVar, z10 ? x8.f.l : x8.f.k, i10);
    }

    public final <U> l<U> concatMapIterable(k8.n nVar, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return (l<U>) concatMap(new m8.h(nVar, 1), i10);
    }

    public final <R> l<R> concatMapMaybeDelayError(k8.n nVar, boolean z10, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return new r8.e(this, nVar, z10 ? x8.f.l : x8.f.k, i10);
    }

    public final <R> l<R> concatMapSingleDelayError(k8.n nVar, boolean z10, int i10) {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "prefetch");
        return new r8.f(this, nVar, z10 ? x8.f.l : x8.f.k, i10);
    }

    public final l<T> concatWith(y yVar) {
        m8.i.b(yVar, "other is null");
        return new d1(this, yVar);
    }

    public final <U> l<T> debounce(k8.n nVar) {
        m8.i.b(nVar, "debounceSelector is null");
        return new l1(this, nVar);
    }

    public final l<T> delay(long j10, TimeUnit timeUnit, boolean z10) {
        return delay(j10, timeUnit, b9.f.f902a, z10);
    }

    public final <U> l<T> delaySubscription(p pVar) {
        m8.i.b(pVar, "other is null");
        return new w1(this, pVar);
    }

    public final <K> l<T> distinct(k8.n nVar, Callable<? extends Collection<? super K>> callable) {
        m8.i.b(nVar, "keySelector is null");
        m8.i.b(callable, "collectionSupplier is null");
        return new c2(this, nVar, callable);
    }

    public final <R> l<R> flatMap(k8.n nVar, boolean z10, int i10) {
        return flatMap(nVar, z10, i10, bufferSize());
    }

    public final <U, V> l<V> flatMapIterable(k8.n nVar, k8.c cVar) {
        m8.i.b(nVar, "mapper is null");
        m8.i.b(cVar, "resultSelector is null");
        return (l<V>) flatMap(new m8.h(nVar, 1), cVar, false, bufferSize(), bufferSize());
    }

    public final i8.b forEachWhile(k8.o oVar, k8.f fVar, k8.a aVar) {
        m8.i.b(oVar, "onNext is null");
        m8.i.b(fVar, "onError is null");
        m8.i.b(aVar, "onComplete is null");
        o8.k kVar = new o8.k(oVar, fVar, aVar);
        subscribe(kVar);
        return kVar;
    }

    public final <K, V> l<s8.a> groupBy(k8.n nVar, k8.n nVar2) {
        return groupBy(nVar, nVar2, false, bufferSize());
    }

    public final l<T> mergeWith(y yVar) {
        m8.i.b(yVar, "other is null");
        return new b5(this, yVar);
    }

    public final l<T> observeOn(v vVar, boolean z10, int i10) {
        m8.i.b(vVar, "scheduler is null");
        m8.i.c(i10, "bufferSize");
        return new e5(this, vVar, z10, i10);
    }

    public final l<T> onErrorResumeNext(p pVar) {
        m8.i.b(pVar, "next is null");
        return onErrorResumeNext(new h0.a(pVar, 1));
    }

    public final <R> w reduce(R r10, k8.c cVar) {
        m8.i.b(r10, "seed is null");
        m8.i.b(cVar, "reducer is null");
        return new v5(this, r10, cVar);
    }

    public final l<T> sample(long j10, TimeUnit timeUnit, boolean z10) {
        return sample(j10, timeUnit, b9.f.f902a, z10);
    }

    public final <R> l<R> scan(R r10, k8.c cVar) {
        m8.i.b(r10, "initialValue is null");
        return scanWith(new h0.a(r10, 1), cVar);
    }

    public final l<T> skip(long j10, TimeUnit timeUnit, v vVar) {
        return skipUntil(timer(j10, timeUnit, vVar));
    }

    public final l<T> skipLast(long j10, TimeUnit timeUnit, boolean z10) {
        return skipLast(j10, timeUnit, b9.f.c, z10, bufferSize());
    }

    public final i8.b subscribe(k8.f fVar, k8.f fVar2) {
        return subscribe(fVar, fVar2, m8.i.c, m8.i.d);
    }

    public final l<T> takeLast(long j10, TimeUnit timeUnit) {
        return takeLast(j10, timeUnit, b9.f.c, false, bufferSize());
    }

    public final l<T> takeUntil(k8.o oVar) {
        m8.i.b(oVar, "stopPredicate is null");
        return new r8(this, oVar);
    }

    public final z8.g test(boolean z10) {
        z8.g gVar = new z8.g();
        if (z10) {
            gVar.dispose();
        }
        subscribe(gVar);
        return gVar;
    }

    public final l<T> throttleFirst(long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new u8(this, j10, timeUnit, vVar);
    }

    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, boolean z10) {
        return throttleLatest(j10, timeUnit, b9.f.f902a, z10);
    }

    public final l<b9.g> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, b9.f.f902a);
    }

    public final <V> l<T> timeout(k8.n nVar, p pVar) {
        m8.i.b(pVar, "other is null");
        m8.i.b(nVar, "itemTimeoutIndicator is null");
        return new c9(this, null, nVar, pVar);
    }

    public final l<b9.g> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, b9.f.f902a);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit) {
        return window(j10, timeUnit, b9.f.f902a, Long.MAX_VALUE, false);
    }

    public static <T> l<T> concat(p pVar, int i10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "prefetch");
        return new x0(pVar, m8.i.f2647a, i10, x8.f.f3990j);
    }

    public static <T> l<T> concatDelayError(p pVar, int i10, boolean z10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "prefetch is null");
        return new x0(pVar, m8.i.f2647a, i10, z10 ? x8.f.l : x8.f.k);
    }

    public static <T> l<T> concatEager(Iterable<? extends p> iterable, int i10, int i11) {
        return fromIterable(iterable).concatMapEagerDelayError(m8.i.f2647a, i10, i11, false);
    }

    public static <T> l<T> merge(p pVar) {
        m8.i.b(pVar, "sources is null");
        return new x2(pVar, m8.i.f2647a, false, Integer.MAX_VALUE, bufferSize());
    }

    public static <T> l<T> mergeDelayError(p pVar) {
        m8.i.b(pVar, "sources is null");
        return new x2(pVar, m8.i.f2647a, true, Integer.MAX_VALUE, bufferSize());
    }

    public static <T> l<T> switchOnNext(p pVar) {
        return switchOnNext(pVar, bufferSize());
    }

    public static <T, R> l<R> zip(p pVar, k8.n nVar) {
        m8.i.b(nVar, "zipper is null");
        m8.i.b(pVar, "sources is null");
        return new k9(pVar, 16).flatMap(new m8.h(nVar, 3));
    }

    public final l<T> distinctUntilChanged(k8.d dVar) {
        m8.i.b(dVar, "comparer is null");
        return new e2(this, m8.i.f2647a, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> l<R> flatMap(k8.n nVar, boolean z10, int i10, int i11) throws Exception {
        m8.i.b(nVar, "mapper is null");
        m8.i.c(i10, "maxConcurrency");
        m8.i.c(i11, "bufferSize");
        if (this instanceof n8.d) {
            Object objCall = ((n8.d) this).call();
            if (objCall == null) {
                return empty();
            }
            return new k6(objCall, nVar, 1);
        }
        return new x2(this, nVar, z10, i10, i11);
    }

    public final <K, V> l<s8.a> groupBy(k8.n nVar, k8.n nVar2, boolean z10) {
        return groupBy(nVar, nVar2, z10, bufferSize());
    }

    public final <R> l<R> publish(k8.n nVar) {
        m8.i.b(nVar, "selector is null");
        return new q5(this, nVar);
    }

    public final <R> l<R> replay(k8.n nVar, long j10, TimeUnit timeUnit) {
        return replay(nVar, j10, timeUnit, b9.f.f902a);
    }

    public final l<T> retry(long j10) {
        return retry(j10, m8.i.f);
    }

    public final l<T> startWith(T t2) {
        m8.i.b(t2, "item is null");
        return concatArray(just(t2), this);
    }

    public final i8.b subscribe(k8.f fVar, k8.f fVar2, k8.a aVar) {
        return subscribe(fVar, fVar2, aVar, m8.i.d);
    }

    public final <U extends Collection<? super T>> w toList(Callable<U> callable) {
        m8.i.b(callable, "collectionSupplier is null");
        return new l9(this, callable);
    }

    public final <K, V> w toMap(k8.n nVar, k8.n nVar2) {
        m8.i.b(nVar, "keySelector is null");
        m8.i.b(nVar2, "valueSelector is null");
        return collect(x8.i.f3992j, new d0.c(12, nVar2, nVar));
    }

    public final <T1, T2, R> l<R> withLatestFrom(p pVar, p pVar2, k8.g gVar) {
        m8.i.b(pVar, "o1 is null");
        m8.i.b(pVar2, "o2 is null");
        m8.i.b(gVar, "combiner is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <U, R> l<R> zipWith(p pVar, k8.c cVar) {
        m8.i.b(pVar, "other is null");
        return zip(this, pVar, cVar);
    }

    public static l<Long> interval(long j10, long j11, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new j4(Math.max(0L, j10), Math.max(0L, j11), timeUnit, vVar);
    }

    public final T blockingFirst(T t2) {
        o8.e eVar = new o8.e();
        subscribe(eVar);
        T t10 = (T) eVar.a();
        return t10 != null ? t10 : t2;
    }

    public final T blockingLast(T t2) {
        o8.f fVar = new o8.f();
        subscribe(fVar);
        T t10 = (T) fVar.a();
        return t10 != null ? t10 : t2;
    }

    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, int i10) {
        return buffer(j10, timeUnit, b9.f.f902a, i10);
    }

    public final l<T> concatWith(j jVar) {
        m8.i.b(jVar, "other is null");
        return new c1(this, jVar);
    }

    public final l<T> debounce(long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new o1(this, j10, timeUnit, vVar);
    }

    public final <U> l<T> delay(k8.n nVar) {
        m8.i.b(nVar, "itemDelay is null");
        return (l<T>) flatMap(new m8.h(nVar, 2));
    }

    public final l<T> delaySubscription(long j10, TimeUnit timeUnit, v vVar) {
        return delaySubscription(timer(j10, timeUnit, vVar));
    }

    public final <K, V> l<s8.a> groupBy(k8.n nVar, k8.n nVar2, boolean z10, int i10) {
        m8.i.b(nVar, "keySelector is null");
        m8.i.b(nVar2, "valueSelector is null");
        m8.i.c(i10, "bufferSize");
        return new t3(this, nVar, nVar2, i10, z10);
    }

    public final l<T> mergeWith(j jVar) {
        m8.i.b(jVar, "other is null");
        return new a5(this, jVar);
    }

    public final l<T> retry(long j10, k8.o oVar) {
        if (j10 >= 0) {
            m8.i.b(oVar, "predicate is null");
            return new z6(this, j10, oVar);
        }
        throw new IllegalArgumentException(androidx.compose.foundation.b.q(j10, "times >= 0 required but it was "));
    }

    public final l<T> sample(long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new e7(this, j10, timeUnit, vVar, false);
    }

    public final l<T> skipLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? this : new w7(this, i10);
        }
        throw new IndexOutOfBoundsException(a5.a.h(i10, "count >= 0 required but it was "));
    }

    public final i8.b subscribe(k8.f fVar, k8.f fVar2, k8.a aVar, k8.f fVar3) {
        m8.i.b(fVar, "onNext is null");
        m8.i.b(fVar2, "onError is null");
        m8.i.b(aVar, "onComplete is null");
        m8.i.b(fVar3, "onSubscribe is null");
        o8.o oVar = new o8.o(fVar, fVar2, aVar, fVar3);
        subscribe(oVar);
        return oVar;
    }

    public final l<T> takeLast(long j10, TimeUnit timeUnit, boolean z10) {
        return takeLast(j10, timeUnit, b9.f.c, z10, bufferSize());
    }

    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, v vVar) {
        return throttleLatest(j10, timeUnit, vVar, false);
    }

    public final <K, V> w toMultimap(k8.n nVar, k8.n nVar2) {
        return toMultimap(nVar, nVar2, x8.i.f3992j, x8.b.f3987j);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, long j11) {
        return window(j10, timeUnit, b9.f.f902a, j11, false);
    }

    public static <T> l<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(vVar, "scheduler is null");
        return fromFuture(future, j10, timeUnit).subscribeOn(vVar);
    }

    public static <T, S> l<T> generate(Callable<S> callable, k8.b bVar) {
        m8.i.b(bVar, "generator is null");
        return generate(callable, new o3.x(bVar, 7), m8.i.d);
    }

    public static <T> l<T> just(T t2, T t10, T t11) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        return fromArray(t2, t10, t11);
    }

    public static <T> l<T> merge(p pVar, int i10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "maxConcurrency");
        return new x2(pVar, m8.i.f2647a, false, i10, bufferSize());
    }

    public static <T> l<T> mergeDelayError(p pVar, int i10) {
        m8.i.b(pVar, "sources is null");
        m8.i.c(i10, "maxConcurrency");
        return new x2(pVar, m8.i.f2647a, true, i10, bufferSize());
    }

    public final T blockingSingle(T t2) {
        w wVarSingle = single(t2);
        wVarSingle.getClass();
        o8.g gVar = new o8.g();
        wVarSingle.b(gVar);
        return (T) gVar.a();
    }

    public final y8.a replay(int i10, long j10, TimeUnit timeUnit) {
        return replay(i10, j10, timeUnit, b9.f.f902a);
    }

    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, v vVar, boolean z10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new w8(this, j10, timeUnit, vVar, z10);
    }

    public final l<b9.g> timeInterval(v vVar) {
        return timeInterval(TimeUnit.MILLISECONDS, vVar);
    }

    public final l<T> timeout(long j10, TimeUnit timeUnit, p pVar) {
        m8.i.b(pVar, "other is null");
        return c(j10, timeUnit, b9.f.f902a, pVar);
    }

    public final l<b9.g> timestamp(v vVar) {
        return timestamp(TimeUnit.MILLISECONDS, vVar);
    }

    public final <U, R> l<R> zipWith(p pVar, k8.c cVar, boolean z10) {
        return zip(this, pVar, cVar, z10);
    }

    public static <T, R> l<R> combineLatest(p[] pVarArr, k8.n nVar) {
        return combineLatest(pVarArr, nVar, bufferSize());
    }

    public static <T> l<T> concat(p pVar, p pVar2) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        return concatArray(pVar, pVar2);
    }

    public final l<List<T>> buffer(int i10) {
        return buffer(i10, i10);
    }

    public final l<T> concatWith(d dVar) {
        m8.i.b(dVar, "other is null");
        return new b1(this, dVar);
    }

    public final l<T> doOnEach(r rVar) {
        m8.i.b(rVar, "observer is null");
        return b(new g4(rVar, 2), new g4(rVar, 1), new g4(rVar, 0), m8.i.c);
    }

    public final l<T> mergeWith(d dVar) {
        m8.i.b(dVar, "other is null");
        return new y4(this, dVar);
    }

    public final l<T> sorted(Comparator<? super T> comparator) {
        l bVar;
        m8.i.b(comparator, "sortFunction is null");
        y list = toList();
        list.getClass();
        if (list instanceof n8.a) {
            bVar = ((n8.a) list).a();
        } else {
            bVar = new t8.b(list);
        }
        return bVar.map(new a4.g(comparator, 17)).flatMapIterable(m8.i.f2647a);
    }

    public final l<T> takeLast(int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(a5.a.h(i10, "count >= 0 required but it was "));
        }
        if (i10 == 0) {
            return new c4(this);
        }
        if (i10 == 1) {
            return new m8(this);
        }
        return new l8(this, i10);
    }

    public final l<b9.g> timeInterval(TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new y8(this, timeUnit, vVar);
    }

    public final l<b9.g> timestamp(TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return map(new d0.c(11, timeUnit, vVar));
    }

    public final w toSortedList(Comparator<? super T> comparator, int i10) {
        m8.i.b(comparator, "comparator is null");
        w list = toList(i10);
        a4.g gVar = new a4.g(comparator, 17);
        list.getClass();
        return new t8.a(list, gVar);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, long j11, boolean z10) {
        return window(j10, timeUnit, b9.f.f902a, j11, z10);
    }

    public final <U, R> l<R> zipWith(p pVar, k8.c cVar, boolean z10, int i10) {
        return zip(this, pVar, cVar, z10, i10);
    }

    public static <T, R> l<R> combineLatest(p[] pVarArr, k8.n nVar, int i10) {
        m8.i.b(pVarArr, "sources is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        m8.i.b(nVar, "combiner is null");
        m8.i.c(i10, "bufferSize");
        return new t0(pVarArr, null, nVar, i10 << 1, false);
    }

    public static <T, R> l<R> combineLatestDelayError(Iterable<? extends p> iterable, k8.n nVar) {
        return combineLatestDelayError(iterable, nVar, bufferSize());
    }

    public static l<Long> interval(long j10, TimeUnit timeUnit, v vVar) {
        return interval(j10, j10, timeUnit, vVar);
    }

    public static <T> w sequenceEqual(p pVar, p pVar2, int i10) {
        return sequenceEqual(pVar, pVar2, m8.i.f2649j, i10);
    }

    public final l<List<T>> buffer(int i10, int i11) {
        return (l<List<T>>) buffer(i10, i11, x8.b.f3987j);
    }

    public final l<T> delay(long j10, TimeUnit timeUnit, v vVar) {
        return delay(j10, timeUnit, vVar, false);
    }

    public final y8.a replay(long j10, TimeUnit timeUnit) {
        return replay(j10, timeUnit, b9.f.f902a);
    }

    public final l<T> sample(long j10, TimeUnit timeUnit, v vVar, boolean z10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new e7(this, j10, timeUnit, vVar, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> w toMap(k8.n nVar, k8.n nVar2, Callable<? extends Map<K, V>> callable) {
        m8.i.b(nVar, "keySelector is null");
        m8.i.b(nVar2, "valueSelector is null");
        m8.i.b(callable, "mapSupplier is null");
        return collect(callable, new d0.c(12, nVar2, nVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> w toMultimap(k8.n nVar, k8.n nVar2, Callable<? extends Map<K, Collection<V>>> callable, k8.n nVar3) {
        m8.i.b(nVar, "keySelector is null");
        m8.i.b(nVar2, "valueSelector is null");
        m8.i.b(callable, "mapSupplier is null");
        m8.i.b(nVar3, "collectionFactory is null");
        return collect(callable, new l0.h(nVar3, nVar2, nVar, 5));
    }

    public final <T1, T2, T3, R> l<R> withLatestFrom(p pVar, p pVar2, p pVar3, k8.h hVar) {
        m8.i.b(pVar, "o1 is null");
        m8.i.b(pVar2, "o2 is null");
        m8.i.b(pVar3, "o3 is null");
        m8.i.b(hVar, "combiner is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T, R> l<R> combineLatestDelayError(Iterable<? extends p> iterable, k8.n nVar, int i10) {
        m8.i.b(iterable, "sources is null");
        m8.i.b(nVar, "combiner is null");
        m8.i.c(i10, "bufferSize");
        return new t0(null, iterable, nVar, i10 << 1, true);
    }

    public static <T> l<T> fromFuture(Future<? extends T> future, v vVar) {
        m8.i.b(vVar, "scheduler is null");
        return fromFuture(future).subscribeOn(vVar);
    }

    public static <T, S> l<T> generate(Callable<S> callable, k8.b bVar, k8.f fVar) {
        m8.i.b(bVar, "generator is null");
        return generate(callable, new o3.x(bVar, 7), fVar);
    }

    public static <T> l<T> merge(p pVar, p pVar2) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap((k8.n) m8.i.f2647a, false, 2);
    }

    public static <T> l<T> mergeDelayError(p pVar, p pVar2) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap((k8.n) m8.i.f2647a, true, 2);
    }

    public static <T1, T2, R> l<R> zip(p pVar, p pVar2, k8.c cVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(cVar, "f is null");
        return zipArray(new a4.g(cVar, 16), false, bufferSize(), pVar, pVar2);
    }

    public final <U extends Collection<? super T>> l<U> buffer(int i10, int i11, Callable<U> callable) {
        m8.i.c(i10, NewHtcHomeBadger.COUNT);
        m8.i.c(i11, "skip");
        m8.i.b(callable, "bufferSupplier is null");
        return new s8.w(this, i10, i11, callable);
    }

    public final l<T> delay(long j10, TimeUnit timeUnit, v vVar, boolean z10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new t1(this, j10, timeUnit, vVar, z10);
    }

    public final w elementAt(long j10, T t2) {
        if (j10 >= 0) {
            m8.i.b(t2, "defaultItem is null");
            return new r2(this, j10, t2);
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.b.q(j10, "index >= 0 required but it was "));
    }

    public final l<T> take(long j10, TimeUnit timeUnit) {
        return takeUntil(timer(j10, timeUnit));
    }

    public final l<T> timeout(long j10, TimeUnit timeUnit, v vVar, p pVar) {
        m8.i.b(pVar, "other is null");
        return c(j10, timeUnit, vVar, pVar);
    }

    public final l<l<T>> window(long j10) {
        return window(j10, j10, bufferSize());
    }

    public static <T> l<T> concat(p pVar, p pVar2, p pVar3) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        return concatArray(pVar, pVar2, pVar3);
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        return fromArray(t2, t10, t11, t12);
    }

    public final <R> l<R> replay(k8.n nVar) {
        m8.i.b(nVar, "selector is null");
        return new k6(new h0.a(this, 2), nVar, 0);
    }

    public final l<T> take(long j10, TimeUnit timeUnit, v vVar) {
        return takeUntil(timer(j10, timeUnit, vVar));
    }

    public final l<l<T>> window(long j10, long j11) {
        return window(j10, j11, bufferSize());
    }

    public final <U> l<T> sample(p pVar) {
        m8.i.b(pVar, "sampler is null");
        return new i7(this, pVar, false);
    }

    @Override // g8.p
    public final void subscribe(r rVar) {
        m8.i.b(rVar, "observer is null");
        try {
            subscribeActual(rVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            f0.b0(th);
            com.bumptech.glide.d.d0(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final l<T> timeout(long j10, TimeUnit timeUnit, v vVar) {
        return c(j10, timeUnit, vVar, null);
    }

    public final l<l<T>> window(long j10, long j11, int i10) {
        m8.i.d(j10, NewHtcHomeBadger.COUNT);
        m8.i.d(j11, "skip");
        m8.i.c(i10, "bufferSize");
        return new s9(this, j10, j11, i10);
    }

    public static <T, S> l<T> generate(Callable<S> callable, k8.c cVar) {
        return generate(callable, cVar, m8.i.d);
    }

    public static <T> l<T> merge(p pVar, p pVar2, p pVar3) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap((k8.n) m8.i.f2647a, false, 3);
    }

    public static <T> l<T> mergeDelayError(p pVar, p pVar2, p pVar3) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap((k8.n) m8.i.f2647a, true, 3);
    }

    public final void blockingSubscribe(k8.f fVar) {
        pa.e.M(this, fVar, m8.i.e, m8.i.c);
    }

    public final <U, V> l<T> delay(p pVar, k8.n nVar) {
        return delaySubscription(pVar).delay(nVar);
    }

    public final <R> l<R> flatMap(k8.n nVar, k8.n nVar2, Callable<? extends p> callable) {
        m8.i.b(nVar, "onNextMapper is null");
        m8.i.b(nVar2, "onErrorMapper is null");
        m8.i.b(callable, "onCompleteSupplier is null");
        return merge(new v4(this, nVar, nVar2, callable));
    }

    public final <U, V> l<T> timeout(p pVar, k8.n nVar) {
        m8.i.b(pVar, "firstTimeoutIndicator is null");
        m8.i.b(nVar, "itemTimeoutIndicator is null");
        return new c9(this, pVar, nVar, null);
    }

    public final w toSortedList(int i10) {
        return toSortedList(m8.i.f2648i, i10);
    }

    public static <T, S> l<T> generate(Callable<S> callable, k8.c cVar, k8.f fVar) {
        m8.i.b(callable, "initialState is null");
        m8.i.b(cVar, "generator is null");
        m8.i.b(fVar, "disposeState is null");
        return new s3(callable, cVar, fVar);
    }

    public final void blockingSubscribe(k8.f fVar, k8.f fVar2) {
        pa.e.M(this, fVar, fVar2, m8.i.c);
    }

    public final <U extends Collection<? super T>> l<U> buffer(int i10, Callable<U> callable) {
        return buffer(i10, i10, callable);
    }

    public final <R> l<R> replay(k8.n nVar, int i10) {
        m8.i.b(nVar, "selector is null");
        m8.i.c(i10, "bufferSize");
        return new k6(new e4(this, i10), nVar, 0);
    }

    public final <U> l<T> sample(p pVar, boolean z10) {
        m8.i.b(pVar, "sampler is null");
        return new i7(this, pVar, z10);
    }

    public final l<T> skipLast(long j10, TimeUnit timeUnit, v vVar) {
        return skipLast(j10, timeUnit, vVar, false, bufferSize());
    }

    public final <T1, T2, T3, T4, R> l<R> withLatestFrom(p pVar, p pVar2, p pVar3, p pVar4, k8.i iVar) {
        m8.i.b(pVar, "o1 is null");
        m8.i.b(pVar2, "o2 is null");
        m8.i.b(pVar3, "o3 is null");
        m8.i.b(pVar4, "o4 is null");
        m8.i.b(iVar, "combiner is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, R> l<R> combineLatest(p pVar, p pVar2, k8.c cVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(cVar, "f is null");
        return combineLatest(new a4.g(cVar, 16), bufferSize(), pVar, pVar2);
    }

    public static <T> l<T> concat(p pVar, p pVar2, p pVar3, p pVar4) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        return concatArray(pVar, pVar2, pVar3, pVar4);
    }

    public static <T1, T2, R> l<R> zip(p pVar, p pVar2, k8.c cVar, boolean z10) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(cVar, "f is null");
        return zipArray(new a4.g(cVar, 16), z10, bufferSize(), pVar, pVar2);
    }

    public final void blockingSubscribe(k8.f fVar, k8.f fVar2, k8.a aVar) {
        pa.e.M(this, fVar, fVar2, aVar);
    }

    public final l<List<T>> buffer(long j10, long j11, TimeUnit timeUnit, v vVar) {
        return (l<List<T>>) buffer(j10, j11, timeUnit, vVar, x8.b.f3987j);
    }

    public final l<T> retry(k8.o oVar) {
        return retry(Long.MAX_VALUE, oVar);
    }

    public final l<T> skipLast(long j10, TimeUnit timeUnit, v vVar, boolean z10) {
        return skipLast(j10, timeUnit, vVar, z10, bufferSize());
    }

    public final <K, V> w toMultimap(k8.n nVar, k8.n nVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(nVar, nVar2, callable, x8.b.f3987j);
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        return fromArray(t2, t10, t11, t12, t13);
    }

    public final void blockingSubscribe(r rVar) {
        pa.e.L(this, rVar);
    }

    public final <U extends Collection<? super T>> l<U> buffer(long j10, long j11, TimeUnit timeUnit, v vVar, Callable<U> callable) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        m8.i.b(callable, "bufferSupplier is null");
        return new l0(this, j10, j11, timeUnit, vVar, callable, Integer.MAX_VALUE, false);
    }

    public final l<T> skipLast(long j10, TimeUnit timeUnit, v vVar, boolean z10, int i10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        m8.i.c(i10, "bufferSize");
        return new y7(this, j10, timeUnit, vVar, i10 << 1, z10);
    }

    public final <U, V> l<T> timeout(p pVar, k8.n nVar, p pVar2) {
        m8.i.b(pVar, "firstTimeoutIndicator is null");
        m8.i.b(pVar2, "other is null");
        m8.i.b(nVar, "itemTimeoutIndicator is null");
        return new c9(this, pVar, nVar, pVar2);
    }

    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit, v vVar) {
        return window(j10, j11, timeUnit, vVar, bufferSize());
    }

    public static <T> l<T> merge(p pVar, p pVar2, p pVar3, p pVar4) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap((k8.n) m8.i.f2647a, false, 4);
    }

    public static <T> l<T> mergeDelayError(p pVar, p pVar2, p pVar3, p pVar4) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap((k8.n) m8.i.f2647a, true, 4);
    }

    public final <R> l<R> flatMap(k8.n nVar, k8.n nVar2, Callable<? extends p> callable, int i10) {
        m8.i.b(nVar, "onNextMapper is null");
        m8.i.b(nVar2, "onErrorMapper is null");
        m8.i.b(callable, "onCompleteSupplier is null");
        return merge(new v4(this, nVar, nVar2, callable), i10);
    }

    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit, v vVar, int i10) {
        m8.i.d(j10, "timespan");
        m8.i.d(j11, "timeskip");
        m8.i.c(i10, "bufferSize");
        m8.i.b(vVar, "scheduler is null");
        m8.i.b(timeUnit, "unit is null");
        return new ga(this, j10, j11, timeUnit, vVar, Long.MAX_VALUE, i10, false);
    }

    public final <R> l<R> replay(k8.n nVar, int i10, long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(nVar, "selector is null");
        m8.i.c(i10, "bufferSize");
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new k6(new f4(this, i10, j10, timeUnit, vVar), nVar, 0);
    }

    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit, v vVar) {
        return takeLast(j10, j11, timeUnit, vVar, false, bufferSize());
    }

    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit, v vVar, boolean z10, int i10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        m8.i.c(i10, "bufferSize");
        if (j10 >= 0) {
            return new o8(this, j10, j11, timeUnit, vVar, i10, z10);
        }
        throw new IndexOutOfBoundsException(androidx.compose.foundation.b.q(j10, "count >= 0 required but it was "));
    }

    public static <T1, T2, T3, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, k8.g gVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, R> l<R> zip(p pVar, p pVar2, k8.c cVar, boolean z10, int i10) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(cVar, "f is null");
        return zipArray(new a4.g(cVar, 16), z10, i10, pVar, pVar2);
    }

    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, v vVar, int i10) {
        return (l<List<T>>) buffer(j10, timeUnit, vVar, i10, x8.b.f3987j, false);
    }

    public final <V> l<T> timeout(k8.n nVar) {
        m8.i.b(nVar, "itemTimeoutIndicator is null");
        return new c9(this, null, nVar, null);
    }

    public final <R> l<R> withLatestFrom(p[] pVarArr, k8.n nVar) {
        m8.i.b(pVarArr, "others is null");
        m8.i.b(nVar, "combiner is null");
        return new la(this, pVarArr, nVar);
    }

    public final <U extends Collection<? super T>> l<U> buffer(long j10, TimeUnit timeUnit, v vVar, int i10, Callable<U> callable, boolean z10) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        m8.i.b(callable, "bufferSupplier is null");
        m8.i.c(i10, NewHtcHomeBadger.COUNT);
        return new l0(this, j10, j10, timeUnit, vVar, callable, i10, z10);
    }

    public final <R> l<R> flatMap(k8.n nVar, int i10) {
        return flatMap(nVar, false, i10, bufferSize());
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13, T t14) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        m8.i.b(t14, "item6 is null");
        return fromArray(t2, t10, t11, t12, t13, t14);
    }

    public final <U, R> l<R> flatMap(k8.n nVar, k8.c cVar) {
        return flatMap(nVar, cVar, false, bufferSize(), bufferSize());
    }

    public final <U, R> l<R> flatMap(k8.n nVar, k8.c cVar, boolean z10) {
        return flatMap(nVar, cVar, z10, bufferSize(), bufferSize());
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, v vVar) {
        return window(j10, timeUnit, vVar, Long.MAX_VALUE, false);
    }

    public final <R> l<R> withLatestFrom(Iterable<? extends p> iterable, k8.n nVar) {
        m8.i.b(iterable, "others is null");
        m8.i.b(nVar, "combiner is null");
        return new la(this, iterable, nVar);
    }

    public static <T1, T2, T3, T4, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, k8.h hVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <U, R> l<R> flatMap(k8.n nVar, k8.c cVar, boolean z10, int i10) {
        return flatMap(nVar, cVar, z10, i10, bufferSize());
    }

    public final <R> l<R> replay(k8.n nVar, int i10, v vVar) {
        m8.i.b(nVar, "selector is null");
        m8.i.b(vVar, "scheduler is null");
        m8.i.c(i10, "bufferSize");
        return new k6(new e4(this, i10), new d0.c(27, nVar, vVar), 0);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, v vVar, long j11) {
        return window(j10, timeUnit, vVar, j11, false);
    }

    public static <T1, T2, T3, R> l<R> zip(p pVar, p pVar2, p pVar3, k8.g gVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <U, R> l<R> flatMap(k8.n nVar, k8.c cVar, boolean z10, int i10, int i11) {
        m8.i.b(nVar, "mapper is null");
        m8.i.b(cVar, "combiner is null");
        return flatMap(new d0.c(26, cVar, nVar), z10, i10, i11);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, v vVar, long j11, boolean z10) {
        return window(j10, timeUnit, vVar, j11, z10, bufferSize());
    }

    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, v vVar) {
        return (l<List<T>>) buffer(j10, timeUnit, vVar, Integer.MAX_VALUE, x8.b.f3987j, false);
    }

    public final l<l<T>> window(long j10, TimeUnit timeUnit, v vVar, long j11, boolean z10, int i10) {
        m8.i.c(i10, "bufferSize");
        m8.i.b(vVar, "scheduler is null");
        m8.i.b(timeUnit, "unit is null");
        m8.i.d(j11, NewHtcHomeBadger.COUNT);
        return new ga(this, j10, j10, timeUnit, vVar, j11, i10, z10);
    }

    public final <TOpening, TClosing> l<List<T>> buffer(p pVar, k8.n nVar) {
        return (l<List<T>>) buffer(pVar, nVar, x8.b.f3987j);
    }

    public final <TOpening, TClosing, U extends Collection<? super T>> l<U> buffer(p pVar, k8.n nVar, Callable<U> callable) {
        m8.i.b(pVar, "openingIndicator is null");
        m8.i.b(nVar, "closingIndicator is null");
        m8.i.b(callable, "bufferSupplier is null");
        return new a0(this, pVar, nVar, callable);
    }

    public static <T1, T2, T3, T4, T5, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, k8.i iVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13, T t14, T t15) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        m8.i.b(t14, "item6 is null");
        m8.i.b(t15, "item7 is null");
        return fromArray(t2, t10, t11, t12, t13, t14, t15);
    }

    public static <T1, T2, T3, T4, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, k8.h hVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <U, R> l<R> flatMap(k8.n nVar, k8.c cVar, int i10) {
        return flatMap(nVar, cVar, false, i10, bufferSize());
    }

    public final <R> l<R> replay(k8.n nVar, long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(nVar, "selector is null");
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return new k6(new h4(this, j10, timeUnit, vVar), nVar, 0);
    }

    public final l<T> takeLast(long j10, TimeUnit timeUnit, v vVar) {
        return takeLast(j10, timeUnit, vVar, false, bufferSize());
    }

    public final l<T> takeLast(long j10, TimeUnit timeUnit, v vVar, boolean z10) {
        return takeLast(j10, timeUnit, vVar, z10, bufferSize());
    }

    public final <B> l<l<T>> window(p pVar) {
        return window(pVar, bufferSize());
    }

    public final <B> l<List<T>> buffer(p pVar) {
        return (l<List<T>>) buffer(pVar, (Callable) x8.b.f3987j);
    }

    public final l<T> takeLast(long j10, TimeUnit timeUnit, v vVar, boolean z10, int i10) {
        return takeLast(Long.MAX_VALUE, j10, timeUnit, vVar, z10, i10);
    }

    public final <B> l<l<T>> window(p pVar, int i10) {
        m8.i.b(pVar, "boundary is null");
        m8.i.c(i10, "bufferSize");
        return new u9(this, pVar, i10);
    }

    public final <B> l<List<T>> buffer(p pVar, int i10) {
        m8.i.c(i10, "initialCapacity");
        return (l<List<T>>) buffer(pVar, new m8.a(i10));
    }

    public static <T1, T2, T3, T4, T5, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, k8.i iVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, k8.j jVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <R> l<R> replay(k8.n nVar, v vVar) {
        m8.i.b(nVar, "selector is null");
        m8.i.b(vVar, "scheduler is null");
        return new k6(new h0.a(this, 2), new d0.c(27, nVar, vVar), 0);
    }

    public final <U, V> l<l<T>> window(p pVar, k8.n nVar) {
        return window(pVar, nVar, bufferSize());
    }

    public final <B, U extends Collection<? super T>> l<U> buffer(p pVar, Callable<U> callable) {
        m8.i.b(pVar, "boundary is null");
        m8.i.b(callable, "bufferSupplier is null");
        return new s8.f0(this, pVar, callable);
    }

    public final <U, V> l<l<T>> window(p pVar, k8.n nVar, int i10) {
        m8.i.b(pVar, "openingIndicator is null");
        m8.i.b(nVar, "closingIndicator is null");
        m8.i.c(i10, "bufferSize");
        return new y9(this, pVar, nVar, i10);
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        m8.i.b(t14, "item6 is null");
        m8.i.b(t15, "item7 is null");
        m8.i.b(t16, "item8 is null");
        return fromArray(t2, t10, t11, t12, t13, t14, t15, t16);
    }

    public final <B> l<List<T>> buffer(Callable<? extends p> callable) {
        return (l<List<T>>) buffer(callable, x8.b.f3987j);
    }

    public static <T1, T2, T3, T4, T5, T6, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, k8.j jVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final <B, U extends Collection<? super T>> l<U> buffer(Callable<? extends p> callable, Callable<U> callable2) {
        m8.i.b(callable, "boundarySupplier is null");
        m8.i.b(callable2, "bufferSupplier is null");
        return new d0(this, callable, callable2);
    }

    public final y8.a replay(int i10) {
        m8.i.c(i10, "bufferSize");
        if (i10 == Integer.MAX_VALUE) {
            return v6.e(this, v6.n);
        }
        return v6.e(this, new o6(i10));
    }

    public final <B> l<l<T>> window(Callable<? extends p> callable) {
        return window(callable, bufferSize());
    }

    public final <B> l<l<T>> window(Callable<? extends p> callable, int i10) {
        m8.i.b(callable, "boundary is null");
        m8.i.c(i10, "bufferSize");
        return new aa(this, callable, i10);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, k8.k kVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final y8.a replay(int i10, long j10, TimeUnit timeUnit, v vVar) {
        m8.i.c(i10, "bufferSize");
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return v6.e(this, new r6(i10, j10, timeUnit, vVar));
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        m8.i.b(t14, "item6 is null");
        m8.i.b(t15, "item7 is null");
        m8.i.b(t16, "item8 is null");
        m8.i.b(t17, "item9 is null");
        return fromArray(t2, t10, t11, t12, t13, t14, t15, t16, t17);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, k8.k kVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final y8.a replay(int i10, v vVar) {
        m8.i.c(i10, "bufferSize");
        y8.a aVarReplay = replay(i10);
        return new m6(aVarReplay, aVarReplay.observeOn(vVar));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, k8.l lVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(pVar8, "source8 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public final y8.a replay(long j10, TimeUnit timeUnit, v vVar) {
        m8.i.b(timeUnit, "unit is null");
        m8.i.b(vVar, "scheduler is null");
        return v6.e(this, new r6(Integer.MAX_VALUE, j10, timeUnit, vVar));
    }

    public final y8.a replay(v vVar) {
        m8.i.b(vVar, "scheduler is null");
        y8.a aVarReplay = replay();
        return new m6(aVarReplay, aVarReplay.observeOn(vVar));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, k8.l lVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(pVar8, "source8 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T> l<T> just(T t2, T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        m8.i.b(t2, "item1 is null");
        m8.i.b(t10, "item2 is null");
        m8.i.b(t11, "item3 is null");
        m8.i.b(t12, "item4 is null");
        m8.i.b(t13, "item5 is null");
        m8.i.b(t14, "item6 is null");
        m8.i.b(t15, "item7 is null");
        m8.i.b(t16, "item8 is null");
        m8.i.b(t17, "item9 is null");
        m8.i.b(t18, "item10 is null");
        return fromArray(t2, t10, t11, t12, t13, t14, t15, t16, t17, t18);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l<R> combineLatest(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, k8.m mVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(pVar8, "source8 is null");
        m8.i.b(pVar9, "source9 is null");
        m8.i.b(null, "f is null");
        throw null;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l<R> zip(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, k8.m mVar) {
        m8.i.b(pVar, "source1 is null");
        m8.i.b(pVar2, "source2 is null");
        m8.i.b(pVar3, "source3 is null");
        m8.i.b(pVar4, "source4 is null");
        m8.i.b(pVar5, "source5 is null");
        m8.i.b(pVar6, "source6 is null");
        m8.i.b(pVar7, "source7 is null");
        m8.i.b(pVar8, "source8 is null");
        m8.i.b(pVar9, "source9 is null");
        m8.i.b(null, "f is null");
        throw null;
    }
}
