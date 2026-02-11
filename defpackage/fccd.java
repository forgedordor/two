package defpackage;

import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fccd implements fchm {
    public final fbtk b;
    public Runnable c;
    public Runnable d;
    public Runnable e;
    public fchl f;
    private final Executor j;
    private final fbpn i = fbpn.a(fccd.class, null);
    public final Object a = new Object();
    public Collection g = new LinkedHashSet();
    public volatile fccc h = new fccc(null, null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fccd(Executor executor, fbtk fbtkVar) {
        this.j = executor;
        this.b = fbtkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a(fbqg fbqgVar) {
        Runnable runnable;
        synchronized (this.a) {
            this.h = new fccc(fbqgVar, this.h.b);
            if (fbqgVar != null && b()) {
                ArrayList arrayList = new ArrayList(this.g);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    fccb fccbVar = (fccb) arrayList.get(i);
                    fbqd fbqdVar = fccbVar.a;
                    fbqc fbqcVarA = fbqgVar.a(fbqdVar);
                    fbnc fbncVar = ((fcit) fbqdVar).a;
                    if (fbncVar.i() && fbqcVarA.d()) {
                        fccbVar.d = fbqcVarA.c;
                    }
                    fcaq fcaqVarC = fcdy.c(fbqcVarA, fbncVar.i());
                    if (fcaqVarC != null) {
                        Executor executor = this.j;
                        Executor executor2 = fbncVar.c;
                        fbog fbogVar = fccbVar.b;
                        fbog fbogVarA = fbogVar.a();
                        try {
                            fcan fcanVarD = fcaqVarC.d(((fcit) fbqdVar).c, ((fcit) fbqdVar).b, fbncVar, fccbVar.c);
                            fbogVar.f(fbogVarA);
                            Runnable runnableQ = fccbVar.q(fcanVarD);
                            if (runnableQ != null) {
                                if (executor2 != null) {
                                    executor = executor2;
                                }
                                executor.execute(runnableQ);
                            }
                            arrayList2.add(fccbVar);
                        } catch (Throwable th) {
                            fccbVar.b.f(fbogVarA);
                            throw th;
                        }
                    }
                }
                synchronized (this.a) {
                    if (b()) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            this.g.remove((fccb) it.next());
                        }
                        if (this.g.isEmpty()) {
                            this.g = new LinkedHashSet();
                        }
                        if (!b()) {
                            fbtk fbtkVar = this.b;
                            fbtkVar.c(this.d);
                            if (this.h.b != null && (runnable = this.e) != null) {
                                fbtkVar.c(runnable);
                                this.e = null;
                            }
                        }
                        this.b.b();
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        boolean z;
        synchronized (this.a) {
            z = !this.g.isEmpty();
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbpt
    public final fbpn c() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0074 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r3 = new defpackage.fccb(r2, r0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r0.a.i() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r4 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r4.d() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r3.d = r4.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r2.g.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r4 = r2.g.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        return r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [fcan] */
    /* JADX WARN: Type inference failed for: r3v4, types: [fcdh] */
    /* JADX WARN: Type inference failed for: r3v5, types: [fcan] */
    /* JADX WARN: Type inference failed for: r3v7, types: [fccb, java.lang.Object] */
    @Override // defpackage.fcaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fcan d(fbrk fbrkVar, fbrg fbrgVar, fbnc fbncVar, fbnm[] fbnmVarArr) {
        ?? fcdhVar;
        fbqc fbqcVarA;
        fccc fcccVar;
        int size;
        try {
            fcit fcitVar = new fcit(fbrkVar, fbrgVar, fbncVar, new fchz());
            fccc fcccVar2 = this.h;
            while (true) {
                Status status = fcccVar2.b;
                if (status != null) {
                    fcdhVar = new fcdh(status, fbnmVarArr);
                    break;
                }
                fbqg fbqgVar = fcccVar2.a;
                if (fbqgVar != null) {
                    fbqcVarA = fbqgVar.a(fcitVar);
                    fbnc fbncVar2 = fcitVar.a;
                    fcaq fcaqVarC = fcdy.c(fbqcVarA, fbncVar2.i());
                    if (fcaqVarC != null) {
                        fcdhVar = fcaqVarC.d(fcitVar.c, fcitVar.b, fbncVar2, fbnmVarArr);
                        break;
                    }
                } else {
                    fbqcVarA = null;
                }
                Object obj = this.a;
                synchronized (obj) {
                    fcccVar = this.h;
                    if (fcccVar2 == fcccVar) {
                        break;
                    }
                }
                if (size == 1) {
                    this.b.c(this.c);
                }
                for (fbnm fbnmVar : fbnmVarArr) {
                }
                fcccVar2 = fcccVar;
            }
        } finally {
            this.b.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchm
    public final Runnable e(fchl fchlVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchm
    public final void n(Status status) {
        Runnable runnable;
        synchronized (this.a) {
            if (this.h.b != null) {
                return;
            }
            this.h = new fccc(this.h.a, status);
            fbtk fbtkVar = this.b;
            fbtkVar.c(new fcca(this));
            if (!b() && (runnable = this.e) != null) {
                fbtkVar.c(runnable);
                this.e = null;
            }
            this.b.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchm
    public final void o(Status status) {
        throw null;
    }
}
