package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ekd extends icr implements jcd {
    public float a = 1.0f;
    public hsf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekd(hsf hsfVar) {
        this.b = hsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // defpackage.jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        int iRound;
        hsf hsfVar = this.b;
        if (hsfVar != null) {
            hri hriVar = (hri) hsfVar;
            iRound = hriVar.a().intValue() != Integer.MAX_VALUE ? Math.round(hriVar.a().floatValue() * this.a) : Integer.MAX_VALUE;
        }
        int iD = iRound != Integer.MAX_VALUE ? iRound : kil.d(j);
        int iC = kil.c(j);
        if (iRound == Integer.MAX_VALUE) {
            iRound = kil.b(j);
        }
        final iyl iylVarE = ixkVar.e(kim.d(iD, iRound, iC, kil.a(j)));
        return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: ekc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((iyk) obj).s(iylVarE, 0, 0, 0.0f);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int e(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.a(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int f(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.b(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int g(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.c(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int h(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.d(this, ivuVar, ivtVar, i);
    }
}
