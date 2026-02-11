package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eehx implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ eeih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eehx(eeih eeihVar, int i) {
        this.a = i;
        this.b = eeihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.ag.at(this.a);
    }
}
