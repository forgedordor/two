package defpackage;

import java.lang.Thread;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egvt extends fcxs implements CoroutineExceptionHandler {
    public static final egvt a = new egvt();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private egvt() {
        super(CoroutineExceptionHandler.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(fcyh fcyhVar, Throwable th) {
        fcyhVar.getClass();
        th.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        uncaughtExceptionHandler.getClass();
        uncaughtExceptionHandler.uncaughtException(threadCurrentThread, th);
    }
}
