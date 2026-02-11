package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dchi implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ dchl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dchi(dchl dchlVar, int i) {
        this.a = i;
        this.b = dchlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.h(this.a);
    }
}
