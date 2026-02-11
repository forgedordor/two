package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drph extends ub {
    final /* synthetic */ drpq c;
    final /* synthetic */ drpl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drph(drpl drplVar, drpq drpqVar) {
        this.c = drpqVar;
        this.d = drplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ub
    public final int b(int i) {
        int iDF = this.d.g.dF(i);
        if (iDF == drrq.a || iDF == drrp.a || iDF == drsb.a) {
            return this.c.a();
        }
        return 1;
    }
}
