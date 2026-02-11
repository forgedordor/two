package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcib implements Runnable {
    final /* synthetic */ fcil a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcib(fcil fcilVar) {
        this.a = fcilVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcil fcilVar = this.a;
        fcilVar.p = null;
        fcilVar.i.c();
        fcilVar.c();
    }
}
