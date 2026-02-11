package defpackage;

import io.grpc.Status;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
class fccv implements fcan {
    private volatile boolean a;
    private fcap b;
    private Status c;
    private fccu e;
    public fcan f;
    private long g;
    private long h;
    private List d = new ArrayList();
    private List i = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(Runnable runnable) {
        ejwl.m(this.b != null, "May only be called after start");
        synchronized (this) {
            if (this.a) {
                runnable.run();
            } else {
                this.d.add(runnable);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(fcap fcapVar) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.i = null;
        this.f.m(fcapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(fcan fcanVar) {
        fcan fcanVar2 = this.f;
        ejwl.p(fcanVar2 == null, "realStream already set to %s", fcanVar2);
        this.f = fcanVar;
        this.h = System.nanoTime();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final fbmw a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public void b(fceg fcegVar) {
        synchronized (this) {
            if (this.b == null) {
                return;
            }
            if (this.f != null) {
                fcegVar.b("buffered_nanos", Long.valueOf(this.h - this.g));
                this.f.b(fcegVar);
            } else {
                fcegVar.b("buffered_nanos", Long.valueOf(System.nanoTime() - this.g));
                fcegVar.a("waiting_for_connection");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public void c(Status status) {
        boolean z = true;
        ejwl.m(this.b != null, "May only be called after start");
        status.getClass();
        synchronized (this) {
            if (this.f == null) {
                u(fchx.c);
                this.c = status;
                z = false;
            }
        }
        if (z) {
            s(new fcco(this, status));
            return;
        }
        r();
        p();
        this.b.a(status, fcao.PROCESSED, new fbrg());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void d() {
        ejwl.m(this.b != null, "May only be called after start");
        if (this.a) {
            this.f.d();
        } else {
            s(new fccn(this));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void e() {
        ejwl.m(this.b != null, "May only be called after start");
        s(new fccp(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void f() {
        ejwl.m(this.b == null, "May only be called before start");
        this.i.add(new fccf(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void g(int i) {
        ejwl.m(this.b != null, "May only be called after start");
        if (this.a) {
            this.f.g(i);
        } else {
            s(new fcce(this, i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void h(fbnr fbnrVar) {
        ejwl.m(this.b == null, "May only be called before start");
        fbnrVar.getClass();
        this.i.add(new fccg(this, fbnrVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void i(fbol fbolVar) {
        ejwl.m(this.b == null, "May only be called before start");
        this.i.add(new fcck(this, fbolVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void j(fboo fbooVar) {
        ejwl.m(this.b == null, "May only be called before start");
        fbooVar.getClass();
        this.i.add(new fcch(this, fbooVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void k(int i) {
        ejwl.m(this.b == null, "May only be called before start");
        this.i.add(new fcci(this, i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void l(int i) {
        ejwl.m(this.b == null, "May only be called before start");
        this.i.add(new fccj(this, i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcan
    public final void m(fcap fcapVar) {
        Status status;
        boolean z;
        ejwl.m(this.b == null, "already started");
        synchronized (this) {
            status = this.c;
            z = this.a;
            if (!z) {
                fccu fccuVar = new fccu(fcapVar);
                this.e = fccuVar;
                fcapVar = fccuVar;
            }
            this.b = fcapVar;
            this.g = System.nanoTime();
        }
        if (status != null) {
            fcapVar.a(status, fcao.PROCESSED, new fbrg());
        } else if (z) {
            t(fcapVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final void n(InputStream inputStream) {
        ejwl.m(this.b != null, "May only be called after start");
        if (this.a) {
            this.f.n(inputStream);
        } else {
            s(new fccm(this, inputStream));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmn
    public final boolean o() {
        if (this.a) {
            return this.f.o();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final Runnable q(fcan fcanVar) {
        synchronized (this) {
            if (this.f == null) {
                fcanVar.getClass();
                u(fcanVar);
                fcap fcapVar = this.b;
                if (fcapVar == null) {
                    this.d = null;
                    this.a = true;
                }
                if (fcapVar != null) {
                    t(fcapVar);
                    return new fccl(this);
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r0.hasNext() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        fccu fccuVar;
        List list;
        List list2;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.d.isEmpty()) {
                    break;
                }
                list2 = this.d;
                this.d = arrayList;
            }
            if (fccuVar != null) {
                return;
            }
            List arrayList2 = new ArrayList();
            while (true) {
                synchronized (fccuVar) {
                    if (fccuVar.c.isEmpty()) {
                        fccuVar.c = null;
                        fccuVar.b = true;
                        return;
                    } else {
                        list = fccuVar.c;
                        fccuVar.c = arrayList2;
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list.clear();
                arrayList2 = list;
            }
            list2.clear();
            arrayList = list2;
        }
        this.d = null;
        this.a = true;
        fccuVar = this.e;
        if (fccuVar != null) {
        }
    }

    protected void p() {
    }
}
