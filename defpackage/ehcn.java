package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehcn implements Closeable, egzn {
    public final egyk a;
    final /* synthetic */ ehco b;
    private final Executor c;
    private final ehaw d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private boolean f = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehcn(ehco ehcoVar, ehaw ehawVar, Executor executor) {
        this.b = ehcoVar;
        this.d = ehawVar;
        this.c = executor;
        this.a = ehawVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzn
    public final void a(egzm egzmVar) {
        if (egzmVar.c.ordinal() != 0) {
            return;
        }
        boolean andSet = this.e.getAndSet(true);
        if (ecem.g()) {
            b();
        } else {
            if (andSet) {
                return;
            }
            this.c.execute(eiid.k(new Runnable() { // from class: ehcm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            }));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        ecem.c();
        if (this.f) {
            return;
        }
        ehco ehcoVar = this.b;
        if (ehcoVar.c != null && ehcoVar.d && this.e.getAndSet(false)) {
            ehcoVar.c.a(this.d);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ecem.c();
        this.f = true;
    }
}
