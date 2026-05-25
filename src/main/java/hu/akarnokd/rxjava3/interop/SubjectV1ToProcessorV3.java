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
 * Wrap a V1 Subject and expose it as a V3 FlowableProcessor.
 * @param <T> the input/output value type
 * @since 0.9.0
 */
final class SubjectV1ToProcessorV3<T> extends io.reactivex.rxjava3.processors.FlowableProcessor<T> {

    final rx.subjects.Subject<T, T> source;

    volatile boolean terminated;

    Throwable error;

    SubjectV1ToProcessorV3(rx.subjects.Subject<T, T> source) {
        this.source = source;
    }

    @Override
    public void onSubscribe(org.reactivestreams.Subscription s) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public void onComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void subscribeActual(org.reactivestreams.Subscriber<? super T> s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasSubscribers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Throwable getThrowable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
