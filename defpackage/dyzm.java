package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dyzm implements dyyv {
    public final ejxr a;
    public final AtomicReference b = new AtomicReference();
    private final eosc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyzm(ExecutorService executorService, ejxr ejxrVar) {
        this.c = eosj.a(executorService);
        this.a = ejxx.a(ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture h(final ejvr ejvrVar) {
        AtomicReference atomicReference = this.b;
        if (atomicReference.get() != null) {
            return (ListenableFuture) ejvrVar.apply((dyyv) atomicReference.get());
        }
        final ejxr ejxrVar = this.a;
        ejxrVar.getClass();
        return eiju.g(eika.h(new Callable() { // from class: dyzg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return (dyyv) ejxrVar.get();
            }
        }, this.c)).i(new eooz() { // from class: dyzh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dyyv dyyvVar = (dyyv) obj;
                this.a.b.set(dyyvVar);
                return (ListenableFuture) ejvrVar.apply(dyyvVar);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(final Runnable runnable) {
        if (this.b.get() != null) {
            runnable.run();
        } else {
            this.c.execute(eiid.k(new Runnable() { // from class: dyzf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    dyzm dyzmVar = this.a;
                    dyzmVar.b.set((dyyv) dyzmVar.a.get());
                    runnable.run();
                }
            }));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture a() {
        return h(new ejvr() { // from class: dyzd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dyyv) obj).a();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture b(final String str) {
        return h(new ejvr() { // from class: dyze
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dyyv) obj).b(str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture c() {
        return h(new ejvr() { // from class: dyzl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dyyv) obj).c();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final void d(final eglg eglgVar) {
        i(new Runnable() { // from class: dyzi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((dyyv) this.a.b.get()).d(eglgVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final void e(final eglg eglgVar) {
        i(new Runnable() { // from class: dyzc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((dyyv) this.a.b.get()).e(eglgVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture f(final String str, final int i) {
        return h(new ejvr() { // from class: dyzj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dyyv) obj).f(str, i);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyv
    public final ListenableFuture g(final String str, final int i) {
        return h(new ejvr() { // from class: dyzk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dyyv) obj).g(str, i);
            }
        });
    }
}
