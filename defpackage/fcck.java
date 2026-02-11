package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcck implements Runnable {
    final /* synthetic */ fbol a;
    final /* synthetic */ fccv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcck(fccv fccvVar, fbol fbolVar) {
        this.a = fbolVar;
        this.b = fccvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.i(this.a);
    }
}
