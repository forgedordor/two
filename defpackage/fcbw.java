package defpackage;

import io.grpc.Status;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fcbw extends fbnh {
    private static final Logger c = Logger.getLogger(fcbw.class.getName());
    private static final fbnh d = new fcbp();
    public final fbog a;
    public fbnh b;
    private final ScheduledFuture e;
    private final Executor f;
    private volatile boolean g;
    private fbng h;
    private Status i;
    private List j = new ArrayList();
    private fcbv k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fcbw(Executor executor, ScheduledExecutorService scheduledExecutorService, fbol fbolVar) {
        ScheduledFuture<?> scheduledFutureSchedule;
        executor.getClass();
        this.f = executor;
        scheduledExecutorService.getClass();
        fbog fbogVarK = fbog.k();
        this.a = fbogVarK;
        fbol fbolVarB = fbogVarK.b();
        if (fbolVar == null && fbolVarB == null) {
            scheduledFutureSchedule = null;
        } else {
            long jB = fbolVar != null ? fbolVar.b(TimeUnit.NANOSECONDS) : Long.MAX_VALUE;
            if (fbolVarB != null && fbolVarB.b(TimeUnit.NANOSECONDS) < jB) {
                jB = fbolVarB.b(TimeUnit.NANOSECONDS);
                Logger logger = c;
                if (logger.isLoggable(Level.FINE)) {
                    StringBuilder sb = new StringBuilder(String.format(Locale.US, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jB)));
                    if (fbolVar == null) {
                        sb.append(" Explicit call timeout was not set.");
                    } else {
                        sb.append(String.format(Locale.US, " Explicit call timeout was '%d' ns.", Long.valueOf(fbolVar.b(TimeUnit.NANOSECONDS))));
                    }
                    logger.logp(Level.FINE, "io.grpc.internal.DelayedClientCall", "scheduleDeadlineIfNeeded", sb.toString());
                }
            }
            long jAbs = Math.abs(jB) / TimeUnit.SECONDS.toNanos(1L);
            long jAbs2 = Math.abs(jB) % TimeUnit.SECONDS.toNanos(1L);
            StringBuilder sb2 = new StringBuilder();
            String str = true != (fbolVar == null ? true : fbolVarB == null ? false : fbolVarB.f(fbolVar)) ? "CallOptions" : "Context";
            if (jB < 0) {
                sb2.append("ClientCall started after ");
                sb2.append(str);
                sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb2.append("Deadline ");
                sb2.append(str);
                sb2.append(" will be exceeded in ");
            }
            sb2.append(jAbs);
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
            sb2.append("s. ");
            scheduledFutureSchedule = scheduledExecutorService.schedule(new fcbi(this, sb2), jB, TimeUnit.NANOSECONDS);
        }
        this.e = scheduledFutureSchedule;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(Runnable runnable) {
        synchronized (this) {
            if (this.g) {
                runnable.run();
            } else {
                this.j.add(runnable);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void a(fbng fbngVar, fbrg fbrgVar) {
        Status status;
        boolean z;
        ejwl.m(this.h == null, "already started");
        synchronized (this) {
            fbngVar.getClass();
            this.h = fbngVar;
            status = this.i;
            z = this.g;
            if (!z) {
                fcbv fcbvVar = new fcbv(fbngVar);
                this.k = fcbvVar;
                fbngVar = fcbvVar;
            }
        }
        if (status != null) {
            this.f.execute(new fcbq(this, fbngVar, status));
        } else if (z) {
            this.b.a(fbngVar, fbrgVar);
        } else {
            j(new fcbk(this, fbngVar, fbrgVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void c(String str, Throwable th) {
        Status status = Status.c;
        Status statusWithDescription = str != null ? status.withDescription(str) : status.withDescription("Call cancelled without message");
        if (th != null) {
            statusWithDescription = statusWithDescription.d(th);
        }
        g(statusWithDescription, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void d() {
        j(new fcbo(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void e(int i) {
        if (this.g) {
            this.b.e(i);
        } else {
            j(new fcbn(this, i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final void f(Object obj) {
        if (this.g) {
            this.b.f(obj);
        } else {
            j(new fcbm(this, obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Status status, boolean z) {
        fbng fbngVar;
        boolean z2;
        synchronized (this) {
            if (this.b == null) {
                i(d);
                fbngVar = this.h;
                this.i = status;
                z2 = false;
            } else {
                if (z) {
                    return;
                }
                fbngVar = null;
                z2 = true;
            }
            if (z2) {
                j(new fcbl(this, status));
            } else {
                if (fbngVar != null) {
                    this.f.execute(new fcbq(this, fbngVar, status));
                }
                h();
            }
            b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r0.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        fcbv fcbvVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.j.isEmpty()) {
                    break;
                }
                list = this.j;
                this.j = arrayList;
            }
            if (fcbvVar == null) {
                this.f.execute(new fcbj(this, fcbvVar));
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.j = null;
        this.g = true;
        fcbvVar = this.k;
        if (fcbvVar == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(fbnh fbnhVar) {
        fbnh fbnhVar2 = this.b;
        ejwl.p(fbnhVar2 == null, "realCall already set to %s", fbnhVar2);
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.b = fbnhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final boolean k() {
        if (this.g) {
            return this.b.k();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("realCall", this.b);
        return ejwfVarB.toString();
    }

    protected void b() {
    }
}
