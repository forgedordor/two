package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rbs implements Runnable {
    final /* synthetic */ rbv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rbs(rbv rbvVar) {
        this.a = rbvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        rbv rbvVar = this.a;
        rbvVar.c.a(rbvVar);
    }
}
