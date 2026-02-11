package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eotc extends eoqs implements RunnableFuture {
    private volatile eory a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eotc(eooy eooyVar) {
        this.a = new eota(this, eooyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static eotc d(Runnable runnable, Object obj) {
        return new eotc(Executors.callable(runnable, obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final String gu() {
        eory eoryVar = this.a;
        return eoryVar != null ? a.b(eoryVar, "task=[", "]") : super.gu();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final void gv() {
        eory eoryVar;
        if (p() && (eoryVar = this.a) != null) {
            eoryVar.h();
        }
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        eory eoryVar = this.a;
        if (eoryVar != null) {
            eoryVar.run();
        }
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eotc(Callable callable) {
        this.a = new eotb(this, callable);
    }
}
