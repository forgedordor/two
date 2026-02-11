package org.chromium.base;

import j$.util.Optional;

/* compiled from: PG */
@FunctionalInterface
/* loaded from: classes6.dex */
public interface Callback<T> {

    /* compiled from: PG */
    public final class Helper {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onBooleanResultFromNative(Callback callback, boolean z) {
            callback.a(Boolean.valueOf(z));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onIntResultFromNative(Callback callback, int i) {
            callback.a(Integer.valueOf(i));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onLongResultFromNative(Callback callback, long j) {
            callback.a(Long.valueOf(j));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onObjectResultFromNative(Callback callback, Object obj) {
            callback.a(obj);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onOptionalStringResultFromNative(Callback<Optional<String>> callback, boolean z, String str) {
            callback.a(z ? Optional.of(str) : Optional.empty());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void onTimeResultFromNative(Callback callback, long j) {
            callback.a(Long.valueOf(j));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static void runRunnable(Runnable runnable) {
            runnable.run();
        }
    }

    void a(Object obj);
}
