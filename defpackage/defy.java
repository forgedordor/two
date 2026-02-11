package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class defy implements Runnable {
    final /* synthetic */ defv a;
    final /* synthetic */ Callable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public defy(defv defvVar, Callable callable) {
        this.a = defvVar;
        this.b = callable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.v(this.b.call());
        } catch (Exception e) {
            this.a.u(e);
        } catch (Throwable th) {
            this.a.u(new RuntimeException(th));
        }
    }
}
