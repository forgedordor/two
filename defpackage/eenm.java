package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eenm implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ eenp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eenm(eenp eenpVar, int i) {
        this.a = i;
        this.b = eenpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.M(this.a);
    }
}
