package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lxa implements Runnable {
    private final lvn a;
    private final lva b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lxa(lvn lvnVar, lva lvaVar) {
        lvaVar.getClass();
        this.a = lvnVar;
        this.b = lvaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.c) {
            return;
        }
        this.a.e(this.b);
        this.c = true;
    }
}
