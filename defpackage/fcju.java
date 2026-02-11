package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcju implements Runnable {
    final /* synthetic */ fckp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcju(fckp fckpVar) {
        this.a = fckpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fckp fckpVar = this.a;
        if (fckpVar.G) {
            return;
        }
        fckpVar.C.e();
    }
}
