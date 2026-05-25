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

import java.util.concurrent.atomic.*;

/**
 * Wrap a 3.x Subject into a 1.x Subject.
 * @param <T> the input and output value type
 * @since 0.9.0
 */
final class SubjectV3ToSubjectV1<T> extends rx.subjects.Subject<T, T> {

    static <T> rx.subjects.Subject<T, T> createWith(io.reactivex.rxjava3.subjects.Subject<T> subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final State<T> state;

    private SubjectV3ToSubjectV1(State<T> state) {
        super(state);
        this.state = state;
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

    @Override
    public boolean hasObservers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class State<T> implements rx.Observable.OnSubscribe<T> {

        final io.reactivex.rxjava3.subjects.Subject<T> subject;

        State(io.reactivex.rxjava3.subjects.Subject<T> subject) {
            this.subject = subject;
        }

        @Override
        public void call(rx.Subscriber<? super T> t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onError(Throwable e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onCompleted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean hasObservers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SourceObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.Disposable> implements io.reactivex.rxjava3.core.Observer<T>, rx.Subscription, rx.Producer {

        private static final long serialVersionUID = -6567012932544037069L;

        final rx.Subscriber<? super T> actual;

        final AtomicLong requested;

        SourceObserver(rx.Subscriber<? super T> actual) {
            this.actual = actual;
            this.requested = new AtomicLong();
        }

        @Override
        public void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unsubscribe() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isUnsubscribed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onSubscribe(io.reactivex.rxjava3.disposables.Disposable d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
