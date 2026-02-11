package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgfh implements Runnable {
    final /* synthetic */ fgfw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgfh(fgfw fgfwVar) {
        this.a = fgfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fgfw fgfwVar = this.a;
        fgfwVar.m = fgfwVar.p;
        fgfwVar.p = null;
        fgfwVar.h();
    }
}
