package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcpg implements Runnable {
    final /* synthetic */ fcpj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcpg(fcpj fcpjVar) {
        this.a = fcpjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcpj fcpjVar = this.a;
        fcpjVar.o.execute(fcpjVar.q);
        synchronized (fcpjVar.m) {
            fcpjVar.z = Alert.DURATION_SHOW_INDEFINITELY;
            fcpjVar.r();
        }
    }
}
