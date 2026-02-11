package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qsg implements qoh {
    final /* synthetic */ fdis a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qsg(fdis fdisVar) {
        this.a = fdisVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qoh
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        fdis fdisVar = this.a;
        Throwable th = (Throwable) obj;
        if (fdisVar.k()) {
            return;
        }
        th.getClass();
        fdisVar.w(fctl.a(th));
    }
}
