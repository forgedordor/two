package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbs implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ fcbv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbs(fcbv fcbvVar, Object obj) {
        this.a = obj;
        this.b = fcbvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.c(this.a);
    }
}
