package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ugy implements ufz {
    final /* synthetic */ dqwl a;
    private dqpi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ugy(dqwl dqwlVar) {
        this.a = dqwlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ufz
    public final void a(fdae fdaeVar) {
        ugx ugxVar = new ugx(fdaeVar);
        this.b = ugxVar;
        this.a.M(ugxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ufz
    public final void b() {
        dqpi dqpiVar = this.b;
        if (dqpiVar == null) {
            fdbq.c("changeListener");
            dqpiVar = null;
        }
        this.a.Q(dqpiVar);
    }
}
