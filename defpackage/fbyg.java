package defpackage;

import java.lang.Thread;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbyg implements Thread.UncaughtExceptionHandler {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (!(th instanceof Error)) {
            throw new RuntimeException(th);
        }
        throw new Error(th);
    }
}
