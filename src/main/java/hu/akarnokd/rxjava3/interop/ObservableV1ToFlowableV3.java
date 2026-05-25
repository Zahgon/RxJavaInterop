/*
 * Copyright 2016-2020 David Karnok
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package hu.akarnokd.rxjava3.interop;

/**
 * Convert a V1 Observable into a V3 Flowable, composing backpressure and cancellation.
 *
 * @param <T> the value type
 */
final class ObservableV1ToFlowableV3<T> extends io.reactivex.rxjava3.core.Flowable<T> {

    final rx.Observable<T> source;

    ObservableV1ToFlowableV3(rx.Observable<T> source) {
        this.source = source;
    }

    @Override
    protected void subscribeActual(org.reactivestreams.Subscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ObservableSubscriber<T> extends rx.Subscriber<T> {

        final org.reactivestreams.Subscriber<? super T> actual;

        boolean done;

        ObservableSubscriber(org.reactivestreams.Subscriber<? super T> actual) {
            this.actual = actual;
            // suppress starting out with Long.MAX_VALUE
            this.request(0L);
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onCompleted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void requestMore(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ObservableSubscriberSubscription implements org.reactivestreams.Subscription {

        final ObservableSubscriber<?> parent;

        ObservableSubscriberSubscription(ObservableSubscriber<?> parent) {
            this.parent = parent;
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
