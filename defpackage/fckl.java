package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fckl implements Runnable {
    final /* synthetic */ fckm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fckl(fckm fckmVar) {
        this.a = fckmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fckp fckpVar = this.a.b;
        if (fckpVar.G) {
            return;
        }
        fckpVar.C.e();
    }
}
