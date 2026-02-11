package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egtl implements egsc {
    public final fcsu a;
    private final egsq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egtl(fcsu fcsuVar, egsq egsqVar) {
        this.a = fcsuVar;
        this.b = egsqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final ListenableFuture a(WorkerParameters workerParameters) {
        return ((egsc) this.a.b()).a(workerParameters);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(final WorkerParameters workerParameters) {
        final eieu eieuVarK = eiiy.k("NoAccountWorkerFactory startWork()");
        try {
            ListenableFuture listenableFutureB = this.b.b(new eooy() { // from class: egtk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    ListenableFuture listenableFutureB2 = ((egsc) this.a.a.b()).b(workerParameters);
                    eieuVarK.b(listenableFutureB2);
                    return listenableFutureB2;
                }
            });
            eieuVarK.close();
            return listenableFutureB;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
