package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffet extends Thread {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffet() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        while (true) {
            try {
                ReentrantLock reentrantLock = ffew.b;
                reentrantLock.lock();
                try {
                    ffew ffewVar = ffew.f;
                    ffewVar.getClass();
                    ffew ffewVar2 = ffewVar.h;
                    if (ffewVar2 == null) {
                        long jNanoTime = System.nanoTime();
                        ffew.c.await(ffew.d, TimeUnit.MILLISECONDS);
                        ffew ffewVar3 = ffew.f;
                        ffewVar3.getClass();
                        ffewVar2 = (ffewVar3.h != null || System.nanoTime() - jNanoTime < ffew.e) ? null : ffew.f;
                        if (ffewVar2 == ffew.f) {
                            ffew.f = null;
                            return;
                        } else {
                            reentrantLock.unlock();
                            if (ffewVar2 != null) {
                                ffewVar2.a();
                            }
                        }
                    } else {
                        long jC = ffewVar2.c(System.nanoTime());
                        if (jC > 0) {
                            ffew.c.await(jC, TimeUnit.NANOSECONDS);
                            if (ffewVar2 == ffew.f) {
                            }
                        } else {
                            ffew ffewVar4 = ffew.f;
                            ffewVar4.getClass();
                            ffewVar4.h = ffewVar2.h;
                            ffewVar2.h = null;
                            ffewVar2.g = 2;
                            if (ffewVar2 == ffew.f) {
                            }
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused) {
            }
        }
    }
}
