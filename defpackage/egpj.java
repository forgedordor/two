package defpackage;

import java.util.Deque;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egpj implements Runnable {
    Runnable a;
    final /* synthetic */ egpl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egpj(egpl egplVar) {
        this.b = egplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
    
        r3 = r3 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003a, code lost:
    
        r7.a.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r7.a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b A[Catch: all -> 0x0056, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0056, blocks: (B:3:0x0001, B:18:0x002b, B:34:0x004e, B:35:0x0055, B:5:0x0007, B:6:0x000b, B:21:0x0034, B:24:0x003f, B:28:0x0046, B:29:0x0048, B:32:0x004b, B:23:0x003a, B:8:0x000e, B:12:0x0016, B:13:0x001c, B:15:0x0026, B:16:0x0028, B:20:0x0033), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0026 A[EDGE_INSN: B:53:0x0026->B:15:0x0026 BREAK  A[LOOP:0: B:47:0x0007->B:24:0x003f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        egpl egplVar;
        Runnable runnable;
        try {
            ecem.c();
            boolean z = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    egplVar = this.b;
                    Deque deque = egplVar.a;
                    synchronized (deque) {
                        if (!z) {
                            ejwl.l(egplVar.b == 2);
                            egplVar.b = 3;
                            runnable = (Runnable) deque.poll();
                            this.a = runnable;
                            if (runnable != null) {
                                break;
                            }
                        } else {
                            runnable = (Runnable) deque.poll();
                            this.a = runnable;
                            if (runnable != null) {
                            }
                        }
                    }
                    if (zInterrupted) {
                        return;
                    }
                    Thread.currentThread().interrupt();
                    return;
                    this.a = null;
                    z = true;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            egplVar.b = 1;
            if (zInterrupted) {
            }
        } catch (Throwable th2) {
            egpl egplVar2 = this.b;
            synchronized (egplVar2.a) {
                egplVar2.b = 1;
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Runnable runnable = this.a;
        if (runnable != null) {
            return a.b(runnable, "SequentialExecutorWorker{running=", "}");
        }
        int i = this.b.b;
        return a.a(i != 1 ? i != 2 ? i != 3 ? "null" : "RUNNING" : "QUEUED" : "IDLE", "SequentialExecutorWorker{state=", "}");
    }
}
