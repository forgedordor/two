package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lxt implements Runnable {
    final /* synthetic */ lvc a;
    final /* synthetic */ lxw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lxt(lvc lvcVar, lxw lxwVar) {
        this.a = lvcVar;
        this.b = lxwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.c(this.b);
    }
}
