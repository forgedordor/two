package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qfd implements Runnable {
    final /* synthetic */ qjn a;
    final /* synthetic */ qfe b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qfd(qfe qfeVar, qjn qjnVar) {
        this.b = qfeVar;
        this.a = qjnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        qjn qjnVar = this.a;
        qas.c().a(qfe.a, "Scheduling work ".concat(qjnVar.c));
        this.b.b.c(qjnVar);
    }
}
