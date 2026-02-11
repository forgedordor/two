package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbk implements Runnable {
    final /* synthetic */ fbng a;
    final /* synthetic */ fbrg b;
    final /* synthetic */ fcbw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbk(fcbw fcbwVar, fbng fbngVar, fbrg fbrgVar) {
        this.a = fbngVar;
        this.b = fbrgVar;
        this.c = fcbwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.c.b.a(this.a, this.b);
    }
}
