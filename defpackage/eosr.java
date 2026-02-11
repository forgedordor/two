package defpackage;

import java.util.Deque;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eosr implements Runnable {
    Runnable a;
    final /* synthetic */ eoss b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eosr(eoss eossVar) {
        this.b = eossVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if (r1 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        r0 = java.lang.Thread.currentThread();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
    
        r11.a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0050, code lost:
    
        defpackage.eoss.a.a().logp(java.util.logging.Level.SEVERE, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", "Exception while executing runnable " + java.lang.String.valueOf(r11.a), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
    
        r11.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
    
        r11.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x002d A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Thread threadCurrentThread;
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                try {
                    eoss eossVar = this.b;
                    Deque deque = eossVar.b;
                    synchronized (deque) {
                        if (z) {
                            runnable = (Runnable) deque.poll();
                            this.a = runnable;
                            if (runnable != null) {
                            }
                        } else if (eossVar.d != 4) {
                            eossVar.c++;
                            eossVar.d = 4;
                            runnable = (Runnable) deque.poll();
                            this.a = runnable;
                            if (runnable != null) {
                                this.b.d = 1;
                            }
                        }
                    }
                    if (!zInterrupted) {
                        return;
                    } else {
                        threadCurrentThread = Thread.currentThread();
                    }
                    z = true;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                eoss eossVar2 = this.b;
                synchronized (eossVar2.b) {
                    eossVar2.d = 1;
                    throw e;
                }
            }
        }
        threadCurrentThread.interrupt();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Runnable runnable = this.a;
        if (runnable != null) {
            return a.b(runnable, "SequentialExecutorWorker{running=", "}");
        }
        int i = this.b.d;
        return a.a(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE", "SequentialExecutorWorker{state=", "}");
    }
}
