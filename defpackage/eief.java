package defpackage;

import android.os.Build;
import java.lang.ref.Reference;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eief implements eifn, eijf {
    public final eifn a;
    public Thread b;
    public eiit c;
    private final eije d;
    private final eijg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eief(eije eijeVar, eief eiefVar, eifi eifiVar) {
        this.d = eijeVar;
        this.e = eiefVar.e;
        this.a = eiefVar;
        eiit eiitVar = eifiVar.e;
        if (eiitVar == null) {
            this.c = null;
            this.b = Thread.currentThread();
        } else {
            this.c = eiitVar;
            this.b = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        if (Build.VERSION.SDK_INT >= 28) {
            Reference.reachabilityFence(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eifn a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiit b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eijf
    public final int c() {
        return this.d.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        eidc.p(this);
        this.b = null;
        this.c = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final String d() {
        return this.d.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final String e() {
        return this.e.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final Thread f() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final UUID g() {
        return this.e.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eijf
    public final eiim h() {
        return this.e.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiev j(eiew eiewVar) {
        return eiez.j(eiewVar, k());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiez k() {
        eije eijeVar = this.d;
        return eiez.e(eijeVar.e, eijeVar.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final long l() {
        return this.e.a() / 1000000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final eiez n() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final void o(int i) {
        eije eijeVar = this.d;
        if (eijeVar.e()) {
            eijeVar = eijeVar.b;
        }
        eijeVar.addAndGet(i);
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final void p(eiew eiewVar, Object obj) {
        eije eijeVar;
        eija eijaVar;
        eijb eijbVarA;
        eijb eijbVar = new eijb(eiewVar, obj);
        do {
            eijeVar = this.d;
            eijaVar = eije.a;
            eijbVarA = eijaVar.a(eijeVar);
            if (eijbVarA != null) {
                eijbVar.c = eijbVarA;
            }
        } while (!eijaVar.b(eijeVar, eijbVarA, eijbVar));
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final void q(boolean z) {
        long jA = this.e.a();
        eije eijeVar = this.d;
        long j = jA - eijeVar.d;
        ejwl.l(!eijeVar.d());
        eijeVar.i = (j & 4611686018427387903L) | (true != z ? 0L : 4611686018427387904L) | Long.MIN_VALUE;
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final boolean r() {
        return this.e.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r9 = new defpackage.eief(r2, r8, r11);
        r10 = r9.a;
        r11 = defpackage.eidc.a;
        r10.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r9.b != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r9.c == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        defpackage.ejwl.m(r11, "isSynchronousChild should not be called if the trace has been closed on its creation thread.");
        r11 = r9.c;
        r10 = (defpackage.eief) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r11 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        if (r11 != r10.c) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        if (r10.b != r9.b) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0074, code lost:
    
        r2.h = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        return r9;
     */
    @Override // defpackage.eifn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eifn s(String str, eiez eiezVar, eifi eifiVar) {
        eijg eijgVar = this.e;
        eije eijeVar = new eije(this.d, str, eijgVar.a(), eiezVar);
        loop0: while (true) {
            AtomicReference atomicReference = eijgVar.f;
            eije eijeVar2 = (eije) atomicReference.get();
            boolean z = true;
            int i = eijeVar2.f + 1;
            if (i < eijgVar.a.f) {
                eijeVar.c(i, eijeVar2);
                while (!atomicReference.compareAndSet(eijeVar2, eijeVar)) {
                    if (atomicReference.get() != eijeVar2) {
                        break;
                    }
                }
                break loop0;
            }
            eijeVar.c(Integer.MIN_VALUE, null);
            synchronized (eijgVar) {
                eijgVar.h++;
            }
            break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return eidc.o(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eifn
    public final void u() {
        this.d.j = 3;
    }

    public eief(eije eijeVar, eijg eijgVar, eifi eifiVar) {
        this.d = eijeVar;
        this.e = eijgVar;
        Thread threadCurrentThread = null;
        this.a = null;
        eiit eiitVar = eifiVar.e;
        if (eiitVar == null) {
            this.c = null;
            threadCurrentThread = Thread.currentThread();
        } else {
            this.c = eiitVar;
        }
        this.b = threadCurrentThread;
    }
}
