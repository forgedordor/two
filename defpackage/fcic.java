package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcic implements Runnable {
    final /* synthetic */ fcil a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcic(fcil fcilVar) {
        this.a = fcilVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcil fcilVar = this.a;
        fcilVar.l = null;
        if (fcilVar.i.e()) {
            fcilVar.c();
        }
    }
}
