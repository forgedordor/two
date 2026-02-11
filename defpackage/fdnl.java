package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdnl extends fdnm implements fdkh {
    public final Handler a;
    public final fdnl b;
    private final String c;
    private final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdnl(Handler handler, String str) {
        this(handler, str, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(fcyh fcyhVar, Runnable runnable) {
        fdlw.d(fcyhVar, new CancellationException(a.h(this, "The task was rejected, the handler underlying the dispatcher '", "' was closed")));
        fdjq fdjqVar = fdkq.a;
        fdzy.a.a(fcyhVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void a(fcyh fcyhVar, Runnable runnable) {
        if (this.a.post(runnable)) {
            return;
        }
        k(fcyhVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdnm, defpackage.fdkh
    public final fdks c(long j, final Runnable runnable, fcyh fcyhVar) {
        if (this.a.postDelayed(runnable, fddu.k(j, 4611686018427387903L))) {
            return new fdks() { // from class: fdni
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdks
                public final void hz() {
                    this.a.a.removeCallbacks(runnable);
                }
            };
        }
        k(fcyhVar, runnable);
        return fdml.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdkh
    public final void d(long j, final fdis fdisVar) {
        final Runnable runnable = new Runnable() { // from class: fdnj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                fdisVar.g(this, fctx.a);
            }
        };
        if (this.a.postDelayed(runnable, fddu.k(j, 4611686018427387903L))) {
            fdisVar.d(new fdap() { // from class: fdnk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    this.a.a.removeCallbacks(runnable);
                    return fctx.a;
                }
            });
        } else {
            k(((fdiu) fdisVar).b, runnable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof fdnl)) {
            return false;
        }
        fdnl fdnlVar = (fdnl) obj;
        return fdnlVar.a == this.a && fdnlVar.d == this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final boolean ey(fcyh fcyhVar) {
        if (this.d) {
            return !fdbq.f(Looper.myLooper(), this.a.getLooper());
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        boolean z = this.d;
        return (true != z ? 1237 : 1231) ^ System.identityHashCode(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdmi
    public final /* synthetic */ fdmi j() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdmi, defpackage.fdjq
    public final String toString() {
        String strG = g();
        if (strG != null) {
            return strG;
        }
        String string = this.c;
        if (string == null) {
            string = this.a.toString();
        }
        return this.d ? String.valueOf(string).concat(".immediate") : string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private fdnl(Handler handler, String str, boolean z) {
        this.a = handler;
        this.c = str;
        this.d = z;
        this.b = z ? this : new fdnl(handler, str, true);
    }
}
