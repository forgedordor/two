package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egyy {
    public final Object a = new Object();
    public eopw b;
    private eopy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egyy(eopy eopyVar) {
        ecem.c();
        this.c = eopyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        synchronized (this.a) {
            ejwl.l(this.c.h().isDone());
            this.c.m(new eopx() { // from class: egyx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopx
                public final void a(eopw eopwVar) {
                    egyy egyyVar = this.a;
                    synchronized (egyyVar.a) {
                        egyyVar.b = eopwVar;
                    }
                }
            }, eoqg.a);
            this.c = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final egyh a() {
        egyh egyhVar;
        synchronized (this.a) {
            if (this.c != null) {
                d();
            }
            try {
                egyhVar = (egyh) this.b.a();
            } catch (ExecutionException e) {
                throw new egzx(e.getCause());
            }
        }
        return egyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture b() {
        synchronized (this.a) {
            eopy eopyVar = this.c;
            if (eopyVar != null) {
                return eopyVar.h();
            }
            return eork.i(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c() {
        synchronized (this.a) {
            eopy eopyVar = this.c;
            if (eopyVar != null) {
                eopyVar.n();
                d();
            }
            this.b.b();
        }
    }
}
