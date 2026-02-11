package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lbj implements Runnable {
    final /* synthetic */ lbz a;
    final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lbj(lbz lbzVar, Object obj) {
        this.a = lbzVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.accept(this.b);
    }
}
