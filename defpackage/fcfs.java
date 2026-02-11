package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcfs implements Runnable {
    final /* synthetic */ fcgx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcfs(fcgx fcgxVar) {
        this.a = fcgxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcgx fcgxVar = this.a;
        fcgxVar.H.a(2, "Entering SHUTDOWN state");
        fcgxVar.p.a(fbnv.SHUTDOWN);
    }
}
