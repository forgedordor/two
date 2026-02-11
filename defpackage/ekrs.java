package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekrs implements Runnable {
    final /* synthetic */ ekrr a;
    final /* synthetic */ ekrt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekrs(ekrt ekrtVar, ekrr ekrrVar) {
        this.a = ekrrVar;
        this.b = ekrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.remove(this.a);
    }
}
