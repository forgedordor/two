package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import defpackage.eooj;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eooi<V> extends eooj<V> {

    /* compiled from: PG */
    final class a {
        static final a a;
        static final a b;
        final boolean c;
        final Throwable d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        static {
            if (eooj.m) {
                b = null;
                a = null;
            } else {
                b = new a(false, null);
                a = new a(true, null);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(boolean z, Throwable th) {
            this.c = z;
            this.d = th;
        }
    }

    /* compiled from: PG */
    final class b<V> implements Runnable {
        final eooi<V> a;
        final ListenableFuture<? extends V> b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(eooi eooiVar, ListenableFuture listenableFuture) {
            this.a = eooiVar;
            this.b = listenableFuture;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.valueField != this) {
                return;
            }
            if (eooj.s(this.a, this, eooi.i(this.b))) {
                eooi.k(this.a, false);
            }
        }
    }

    /* compiled from: PG */
    final class c {
        static final c a = new c(new Throwable() { // from class: eooi.c.1
            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public c(Throwable th) {
            th.getClass();
            this.b = th;
        }
    }

    /* compiled from: PG */
    final class d {
        static final d a = new d();
        final Runnable b;
        final Executor c;
        d next;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d() {
            this.b = null;
            this.c = null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public d(Runnable runnable, Executor executor) {
            this.b = runnable;
            this.c = executor;
        }
    }

    /* compiled from: PG */
    interface e<V> extends ListenableFuture<V> {
    }

    /* compiled from: PG */
    public abstract class f<V> extends eooi<V> implements e<V> {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Object d(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    eosk.a();
                }
                throw th;
            }
        }
        if (z) {
            eosk.a();
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(StringBuilder sb) {
        try {
            Object objD = d(this);
            sb.append("SUCCESS, result=[");
            if (objD == null) {
                sb.append("null");
            } else if (objD == this) {
                sb.append("this future");
            } else {
                sb.append(objD.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objD)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            l.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", defpackage.a.c(executor, runnable, "RuntimeException while executing runnable ", " with executor "), (Throwable) e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Object h(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).d;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).b);
        }
        if (obj == k) {
            return null;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.google.common.util.concurrent.ListenableFuture */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object i(ListenableFuture listenableFuture) {
        Throwable thJ;
        if (listenableFuture instanceof e) {
            Object aVar = ((eooi) listenableFuture).valueField;
            if (aVar instanceof a) {
                a aVar2 = (a) aVar;
                if (aVar2.c) {
                    Throwable th = aVar2.d;
                    aVar = th != null ? new a(false, th) : a.b;
                }
            }
            aVar.getClass();
            return aVar;
        }
        if ((listenableFuture instanceof eotf) && (thJ = ((eotf) listenableFuture).j()) != null) {
            return new c(thJ);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!m) && zIsCancelled) {
            a aVar3 = a.b;
            aVar3.getClass();
            return aVar3;
        }
        try {
            Object objD = d(listenableFuture);
            return zIsCancelled ? new a(false, new IllegalArgumentException(defpackage.a.E(listenableFuture, "get() did not throw CancellationException, despite reporting isCancelled() == true: "))) : objD == null ? k : objD;
        } catch (Error | Exception e2) {
            return new c(e2);
        } catch (CancellationException e3) {
            return !zIsCancelled ? new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(String.valueOf(listenableFuture))), e3)) : new a(false, e3);
        } catch (ExecutionException e4) {
            return zIsCancelled ? new a(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(String.valueOf(listenableFuture))), e4)) : new c(e4.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void k(eooi eooiVar, boolean z) {
        d dVar = null;
        while (true) {
            for (eooj.e eVarB = eooj.n.b(eooiVar, eooj.e.a); eVarB != null; eVarB = eVarB.next) {
                Thread thread = eVarB.thread;
                if (thread != null) {
                    eVarB.thread = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                eooiVar.l();
            }
            eooiVar.gv();
            d dVar2 = dVar;
            d dVarA = eooj.n.a(eooiVar, d.a);
            d dVar3 = dVar2;
            while (dVarA != null) {
                d dVar4 = dVarA.next;
                dVarA.next = dVar3;
                dVar3 = dVarA;
                dVarA = dVar4;
            }
            while (dVar3 != null) {
                Runnable runnable = dVar3.b;
                dVar = dVar3.next;
                runnable.getClass();
                if (runnable instanceof b) {
                    b bVar = (b) runnable;
                    eooiVar = bVar.a;
                    if (eooiVar.valueField != bVar || !s(eooiVar, bVar, i(bVar.b))) {
                    }
                } else {
                    Executor executor = dVar3.c;
                    executor.getClass();
                    f(runnable, executor);
                }
                dVar3 = dVar;
            }
            return;
            z = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean n(Object obj) {
        return !(obj instanceof b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.common.util.concurrent.ListenableFuture
    public void b(Runnable runnable, Executor executor) {
        d dVar;
        runnable.getClass();
        executor.getClass();
        if (!isDone() && (dVar = this.listenersField) != d.a) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.next = dVar;
                if (eooj.n.e(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.listenersField;
                }
            } while (dVar != d.a);
        }
        f(runnable, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean cancel(boolean z) {
        a aVar;
        Object obj = this.valueField;
        if (!(obj instanceof b) && !(obj == null)) {
            return false;
        }
        if (m) {
            aVar = new a(z, new CancellationException("Future.cancel() was called."));
        } else {
            aVar = z ? a.a : a.b;
            aVar.getClass();
        }
        eooi<V> eooiVar = this;
        boolean z2 = false;
        while (true) {
            if (s(eooiVar, obj, aVar)) {
                k(eooiVar, z);
                if (!(obj instanceof b)) {
                    break;
                }
                ListenableFuture<? extends V> listenableFuture = ((b) obj).b;
                if (!(listenableFuture instanceof e)) {
                    listenableFuture.cancel(z);
                    break;
                }
                eooiVar = (eooi) listenableFuture;
                obj = eooiVar.valueField;
                if (!(obj == null) && !(obj instanceof b)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = eooiVar.valueField;
                if (n(obj)) {
                    return z2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public Object get() {
        return q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: eooi<V> */
    /* JADX WARN: Multi-variable type inference failed */
    protected String gu() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.valueField instanceof a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.valueField;
        return (obj != null) & n(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eotf
    public final Throwable j() {
        if (!(this instanceof e)) {
            return null;
        }
        Object obj = this.valueField;
        if (obj instanceof c) {
            return ((c) obj).b;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void m(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(p());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o(ListenableFuture listenableFuture) {
        c cVar;
        listenableFuture.getClass();
        Object obj = this.valueField;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!s(this, null, i(listenableFuture))) {
                    return false;
                }
                k(this, false);
                return true;
            }
            b bVar = new b(this, listenableFuture);
            if (s(this, null, bVar)) {
                try {
                    listenableFuture.b(bVar, eoqg.a);
                } catch (Throwable th) {
                    try {
                        cVar = new c(th);
                    } catch (Error | Exception unused) {
                        cVar = c.a;
                    }
                    s(this, bVar, cVar);
                }
                return true;
            }
            obj = this.valueField;
        }
        if (obj instanceof a) {
            listenableFuture.cancel(((a) obj).c);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean p() {
        Object obj = this.valueField;
        return (obj instanceof a) && ((a) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean set(V v) {
        if (v == null) {
            v = (V) k;
        }
        if (!s(this, null, v)) {
            return false;
        }
        k(this, false);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean setException(Throwable th) {
        th.getClass();
        if (!s(this, null, new c(th))) {
            return false;
        }
        k(this, false);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.valueField;
            if (obj instanceof b) {
                sb.append(", setFuture=[");
                ListenableFuture<? extends V> listenableFuture = ((b) obj).b;
                try {
                    if (listenableFuture == this) {
                        sb.append("this future");
                    } else {
                        sb.append(listenableFuture);
                    }
                } catch (Throwable th) {
                    eosk.c(th);
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = ejwk.a(gu());
                } catch (Throwable th2) {
                    eosk.c(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(String.valueOf(th2.getClass())));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                e(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return r(j, timeUnit);
    }

    protected void gv() {
    }

    protected void l() {
    }
}
