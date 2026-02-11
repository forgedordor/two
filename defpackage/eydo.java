package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class eydo implements Runnable {
    private final eycz a;
    private final eycv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eydo(eycz eyczVar, eycv eycvVar) {
        this.a = eyczVar;
        this.b = eycvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
