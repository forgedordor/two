package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdxg implements fcxy, fcyw {
    private final fcxy a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdxg(fcxy fcxyVar, fcyh fcyhVar) {
        this.a = fcxyVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyw
    public final fcyw dJ() {
        fcxy fcxyVar = this.a;
        if (fcxyVar instanceof fcyw) {
            return (fcyw) fcxyVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxy
    public final fcyh u() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxy
    public final void w(Object obj) {
        this.a.w(obj);
    }

    @Override // defpackage.fcyw
    public final void dK() {
    }
}
