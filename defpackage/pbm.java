package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pbm implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ pbn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pbm(pbn pbnVar, int i) {
        this.b = pbnVar;
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.r(this.a, "Selection-Changed");
    }
}
