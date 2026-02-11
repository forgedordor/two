package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lan implements Runnable {
    final /* synthetic */ lbe a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lan(lbe lbeVar, int i) {
        this.a = lbeVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
