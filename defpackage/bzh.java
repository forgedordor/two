package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bzh implements AutoCloseable {
    public final AtomicBoolean a;
    public final long b;
    public final bxk c;
    private final bzf d;
    private final bnu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzh(bzf bzfVar, long j, bxk bxkVar, boolean z) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.a = atomicBoolean;
        bnu bnuVarA = bnu.a();
        this.e = bnuVarA;
        this.d = bzfVar;
        this.b = j;
        this.c = bxkVar;
        if (z) {
            atomicBoolean.set(true);
        } else {
            bnuVarA.c("stop");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(int i, Throwable th) {
        final int i2;
        final Throwable th2;
        this.e.b();
        if (this.a.getAndSet(true)) {
            return;
        }
        final bzf bzfVar = this.d;
        synchronized (bzfVar.i) {
            if (!bzf.A(this, bzfVar.o) && !bzf.A(this, bzfVar.n)) {
                bbs.a("Recorder", "stop() called on a recording that is no longer active: " + this.c);
                return;
            }
            byz byzVar = null;
            switch (bzfVar.l.ordinal()) {
                case 0:
                case 3:
                    throw new IllegalStateException("Calling stop() while idling or initializing is invalid.");
                case 1:
                case 2:
                    i2 = i;
                    th2 = th;
                    lcg.c(bzf.A(this, bzfVar.o));
                    byz byzVar2 = bzfVar.o;
                    bzfVar.o = null;
                    bzfVar.m();
                    byzVar = byzVar2;
                    if (byzVar != null) {
                        if (i2 == 10) {
                            bbs.c("Recorder", "Recording was stopped due to recording being garbage collected before any valid data has been produced.");
                        }
                        bzfVar.j(byzVar, 8, new RuntimeException("Recording was stopped before any data could be produced.", th2));
                        return;
                    }
                    return;
                case 4:
                case 5:
                    bzfVar.p(bze.STOPPING);
                    final long micros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
                    final byz byzVar3 = bzfVar.n;
                    i2 = i;
                    th2 = th;
                    bzfVar.h.execute(new Runnable() { // from class: bxu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            bzfVar.t(byzVar3, micros, i2, th2);
                        }
                    });
                    if (byzVar != null) {
                    }
                    break;
                case 6:
                case 7:
                    lcg.c(bzf.A(this, bzfVar.n));
                default:
                    i2 = i;
                    th2 = th;
                    if (byzVar != null) {
                    }
                    break;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        a(0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() throws Throwable {
        try {
            this.e.d();
            a(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
