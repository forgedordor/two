package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class deew implements Runnable {
    final /* synthetic */ deex a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deew(deex deexVar) {
        this.a = deexVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        deex deexVar = this.a;
        synchronized (deexVar.a) {
            deexVar.b.a();
        }
    }
}
