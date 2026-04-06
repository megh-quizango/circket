package retrofit2.adapter.rxjava2;

import com.bumptech.glide.d;
import ea.f0;
import g8.l;
import g8.r;
import i8.b;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
final class BodyObservable<T> extends l<T> {
    private final l<Response<T>> upstream;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class BodyObserver<R> implements r {
        private final r observer;
        private boolean terminated;

        public BodyObserver(r rVar) {
            this.observer = rVar;
        }

        @Override // g8.r
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // g8.r
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            d.d0(assertionError);
        }

        @Override // g8.r
        public void onSubscribe(b bVar) {
            this.observer.onSubscribe(bVar);
        }

        @Override // g8.r
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                f0.b0(th);
                d.d0(new j8.b(httpException, th));
            }
        }
    }

    public BodyObservable(l<Response<T>> lVar) {
        this.upstream = lVar;
    }

    @Override // g8.l
    public void subscribeActual(r rVar) {
        this.upstream.subscribe(new BodyObserver(rVar));
    }
}
