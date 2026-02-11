package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class euh extends icr {
    private eug a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euh(eug eugVar) {
        this.a = eugVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        eug eugVar = this.a;
        if (eugVar instanceof eug) {
            eugVar.getClass();
            eugVar.a.m(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(eug eugVar) {
        e();
        if (eugVar instanceof eug) {
            eugVar.a.n(this);
        }
        this.a = eugVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final boolean dN() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        e();
    }
}
