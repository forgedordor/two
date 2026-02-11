package defpackage;

import java.util.Deque;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bpp implements Runnable {
    final /* synthetic */ bpq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpp(bpq bpqVar) {
        this.a = bpqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
    
        r0.interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r1 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        r0 = java.lang.Thread.currentThread();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003d, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        r0.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0045, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        defpackage.bbs.d("SequentialExecutor", defpackage.a.l(r0, "Exception while executing runnable "), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002b A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                try {
                    bpq bpqVar = this.a;
                    Deque deque = bpqVar.a;
                    synchronized (deque) {
                        if (z) {
                            runnable = (Runnable) deque.poll();
                            if (runnable != null) {
                            }
                        } else if (bpqVar.c != 4) {
                            bpqVar.b++;
                            bpqVar.c = 4;
                            runnable = (Runnable) deque.poll();
                            if (runnable != null) {
                                this.a.c = 1;
                            }
                        }
                    }
                    if (!zInterrupted) {
                        return;
                    } else {
                        Thread threadCurrentThread = Thread.currentThread();
                    }
                    z = true;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                bpq bpqVar2 = this.a;
                synchronized (bpqVar2.a) {
                    bpqVar2.c = 1;
                    throw e;
                }
            }
        }
    }
}
