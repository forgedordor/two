package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbr implements Runnable {
    final /* synthetic */ fbrg a;
    final /* synthetic */ fcbv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbr(fcbv fcbvVar, fbrg fbrgVar) {
        this.a = fbrgVar;
        this.b = fcbvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.b(this.a);
    }
}
