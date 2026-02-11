package defpackage;

import org.chromium.net.CallbackException;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esnh implements Runnable {
    final /* synthetic */ CronetException a;
    final /* synthetic */ esni b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esnh(esni esniVar, CronetException cronetException) {
        this.a = cronetException;
        this.b = esniVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        CronetException cronetException = this.a;
        if (!(cronetException instanceof CallbackException) && (cronetException instanceof NetworkException)) {
            ((NetworkException) cronetException).getErrorCode();
        }
        esni esniVar = this.b;
        esniVar.a.setException(new esnl(cronetException));
    }
}
