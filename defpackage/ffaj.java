package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffaj implements fexk {
    public final feyy a;
    public final fezb b;
    public final ffao c;
    public final feye d;
    public final ffai e;
    public ffaf f;
    public ffam g;
    public ffae h;
    public boolean i;
    public boolean j;
    public boolean k;
    public volatile boolean l;
    public volatile ffae m;
    public volatile ffam n;
    private final AtomicBoolean o;
    private Object p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffaj(feyy feyyVar, fezb fezbVar) {
        this.a = feyyVar;
        this.b = fezbVar;
        this.c = feyyVar.d.a;
        feye feyeVar = feyyVar.A.a;
        byte[] bArr = fezr.a;
        this.d = feyeVar;
        ffai ffaiVar = new ffai(this);
        ffaiVar.n(0L, TimeUnit.MILLISECONDS);
        this.e = ffaiVar;
        this.o = new AtomicBoolean();
        this.k = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final IOException k(IOException iOException) throws IOException {
        IOException iOException2;
        Socket socketG;
        byte[] bArr = fezr.a;
        ffam ffamVar = this.g;
        if (ffamVar != null) {
            synchronized (ffamVar) {
                socketG = g();
            }
            if (this.g == null) {
                if (socketG != null) {
                    fezr.s(socketG);
                }
            } else if (socketG != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.e.f()) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
            iOException2 = interruptedIOException;
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
                iOException2 = interruptedIOException;
            }
        } else {
            iOException2 = iOException;
        }
        if (iOException != null) {
            iOException2.getClass();
        }
        return iOException2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        this.p = ffdi.b.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fexk
    public final fezh a() {
        if (!this.o.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.e.e();
        l();
        try {
            this.a.c.b(this);
            return h();
        } finally {
            this.a.c.d(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fexk
    public final void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        ffae ffaeVar = this.m;
        if (ffaeVar != null) {
            ffaeVar.c.f();
        }
        ffam ffamVar = this.n;
        if (ffamVar != null) {
            ffamVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fexk
    public final void c(fexl fexlVar) {
        ffag ffagVar;
        if (!this.o.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        l();
        feyy feyyVar = this.a;
        ffag ffagVar2 = new ffag(this, fexlVar);
        feya feyaVar = feyyVar.c;
        synchronized (feyaVar) {
            ArrayDeque arrayDeque = feyaVar.a;
            arrayDeque.add(ffagVar2);
            String strA = ffagVar2.a();
            Iterator it = feyaVar.b.iterator();
            it.getClass();
            while (true) {
                if (!it.hasNext()) {
                    Iterator it2 = arrayDeque.iterator();
                    it2.getClass();
                    while (true) {
                        if (!it2.hasNext()) {
                            ffagVar = null;
                            break;
                        } else {
                            ffagVar = (ffag) it2.next();
                            if (fdbq.f(ffagVar.a(), strA)) {
                                break;
                            }
                        }
                    }
                } else {
                    ffagVar = (ffag) it.next();
                    if (fdbq.f(ffagVar.a(), strA)) {
                        break;
                    }
                }
            }
            if (ffagVar != null) {
                ffagVar2.a = ffagVar.a;
            }
        }
        feyaVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* bridge */ /* synthetic */ Object clone() {
        return new ffaj(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException d(ffae ffaeVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        if (fdbq.f(ffaeVar, this.m)) {
            synchronized (this) {
                z3 = true;
                z4 = false;
                if (z) {
                    try {
                        if (!this.i) {
                            if (z2 || !this.j) {
                                z3 = false;
                            } else {
                                z2 = true;
                            }
                        }
                        if (z) {
                            this.i = false;
                        }
                        if (z2) {
                            this.j = false;
                        }
                        boolean z5 = this.i;
                        boolean z6 = (z5 || this.j) ? false : true;
                        if (z5 || this.j) {
                            z3 = false;
                            z4 = z6;
                        } else {
                            if (this.k) {
                            }
                            z4 = z6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z3 = false;
                }
            }
            if (z4) {
                this.m = null;
                ffam ffamVar = this.g;
                if (ffamVar != null) {
                    ffamVar.c();
                }
            }
            if (z3) {
                return k(iOException);
            }
        }
        return iOException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final IOException e(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.k) {
                this.k = false;
                if (!this.i) {
                    if (!this.j) {
                        z = true;
                    }
                }
            }
        }
        return z ? k(iOException) : iOException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f() {
        return this.b.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Socket g() {
        ffam ffamVar = this.g;
        ffamVar.getClass();
        byte[] bArr = fezr.a;
        List list = ffamVar.l;
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (fdbq.f(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        list.remove(i);
        this.g = null;
        if (list.isEmpty()) {
            ffamVar.m = System.nanoTime();
            ffao ffaoVar = this.c;
            if (ffamVar.i) {
                ffamVar.l();
                ConcurrentLinkedQueue concurrentLinkedQueue = ffaoVar.d;
                concurrentLinkedQueue.remove(ffamVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    ffaoVar.b.a();
                }
                return ffamVar.a();
            }
            ffaoVar.b.f(ffaoVar.c);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fezh h() throws Throwable {
        boolean z;
        ArrayList arrayList = new ArrayList();
        feyy feyyVar = this.a;
        fcva.y(arrayList, feyyVar.e);
        arrayList.add(new ffbd(feyyVar));
        arrayList.add(new ffat(feyyVar.j));
        arrayList.add(new fezt());
        arrayList.add(ffab.a);
        fcva.y(arrayList, feyyVar.f);
        arrayList.add(new ffau());
        fezb fezbVar = this.b;
        try {
            fezh fezhVarB = new ffba(this, arrayList, 0, null, fezbVar, feyyVar.w, feyyVar.x, feyyVar.y).b(fezbVar);
            if (this.l) {
                fezr.r(fezhVarB);
                throw new IOException("Canceled");
            }
            e(null);
            return fezhVarB;
        } catch (IOException e) {
            try {
                IOException iOExceptionE = e(e);
                iOExceptionE.getClass();
                throw iOExceptionE;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    e(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (!z) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ffam ffamVar) {
        byte[] bArr = fezr.a;
        if (this.g != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.g = ffamVar;
        ffamVar.l.add(new ffah(this, this.p));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(boolean z) {
        ffae ffaeVar;
        synchronized (this) {
            if (!this.k) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (ffaeVar = this.m) != null) {
            ffaeVar.c.f();
            ffaeVar.a.d(ffaeVar, true, true, null);
        }
        this.h = null;
    }
}
