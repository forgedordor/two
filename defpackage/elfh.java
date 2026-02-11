package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elfh implements Runnable {
    final int a;
    Thread b;
    volatile Thread c;
    elfg d;
    int e;
    long f;
    volatile long g;
    final /* synthetic */ elfi h;
    volatile int i = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elfh(elfi elfiVar, int i) {
        this.h = elfiVar;
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        if (this.h.j) {
            long j = this.f + 1;
            this.f = j;
            this.g = j;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        if (this.b != null) {
            this.h.f.incrementAndGet();
        }
        this.b = null;
        this.c = null;
        this.i = 3;
        this.h.o.countDown();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.h.i.newThread(this).start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(elfg elfgVar) {
        int i = this.e;
        if (i < 5) {
            elfgVar.a = this.d;
            elfgVar.b = this.a;
            this.d = elfgVar;
            this.e = i + 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        r3 = 1;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean zInterrupted;
        int i;
        int i2;
        Thread threadCurrentThread = Thread.currentThread();
        this.b = threadCurrentThread;
        this.c = threadCurrentThread;
        elfi elfiVar = this.h;
        if (elfiVar.h.get()) {
            a();
            return;
        }
        loop0: while (true) {
            elfg elfgVar = (elfg) elfiVar.c.poll();
            if (elfgVar != null) {
                elfiVar.a();
                Runnable runnable = (Runnable) elfgVar.a;
                c(elfgVar);
                try {
                    elfiVar.k.run();
                    try {
                        runnable.run();
                        try {
                            elfiVar.l.run();
                            Thread.interrupted();
                            if (elfiVar.g) {
                                break;
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            this.h.l.run();
                            throw th;
                        } finally {
                        }
                    }
                } catch (Error | RuntimeException e) {
                    if (this.h.h.get()) {
                        a();
                    } else {
                        b();
                    }
                    throw e;
                }
            } else {
                this.i = 2;
                elfg elfgVar2 = null;
                while (true) {
                    AtomicReference atomicReference = elfiVar.p;
                    elfg elfgVar3 = (elfg) atomicReference.get();
                    Object obj = elfgVar3.a;
                    zInterrupted = false;
                    if (obj == elfi.a) {
                        int i3 = elfgVar3.b;
                        if (i3 == 0) {
                            i = 3;
                            break;
                        } else if (elff.a(atomicReference, elfgVar3, elfiVar.n[i3 - 1])) {
                            if (elfgVar2 != null) {
                                c(elfgVar2);
                            }
                        }
                    } else if (obj != elfi.b || (i2 = elfgVar3.b) <= 0) {
                        if (elfgVar2 == null) {
                            elfgVar2 = this.d;
                            if (elfgVar2 == null) {
                                elfgVar2 = new elfg(elfiVar.m[0], this.a);
                            } else {
                                this.d = (elfg) elfgVar2.a;
                                this.e--;
                            }
                        }
                        elfgVar2.a = elfgVar3;
                        if (elff.a(atomicReference, elfgVar3, elfgVar2)) {
                            i = 2;
                            break;
                        }
                    } else if (elff.a(atomicReference, elfgVar3, elfiVar.m[i2 - 1])) {
                        if (elfgVar2 != null) {
                            c(elfgVar2);
                        }
                    }
                }
                int i4 = i - 1;
                if (i4 == 0) {
                    this.i = 1;
                } else {
                    if (i4 == 2) {
                        this.i = 3;
                        break;
                    }
                    while (true) {
                        LockSupport.park(elfiVar);
                        int i5 = this.i;
                        int i6 = i5 - 1;
                        if (i5 == 0) {
                            throw null;
                        }
                        if (i6 != 0) {
                            if (i6 == 1) {
                                zInterrupted |= Thread.interrupted();
                            } else if (i6 == 2) {
                                break loop0;
                            }
                        } else if (zInterrupted) {
                            Thread thread = this.b;
                            thread.getClass();
                            thread.interrupt();
                        }
                    }
                }
            }
        }
        a();
    }
}
