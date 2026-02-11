package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rqi extends rbw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static rqi b() {
        rqi rqiVar = new rqi();
        rqiVar.d(new rue().a());
        return rqiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static rqi c(ruf rufVar) {
        rqi rqiVar = new rqi();
        rqiVar.d(rufVar);
        return rqiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(ruf rufVar) {
        rvi.f(rufVar);
        this.a = rufVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rbw
    public final boolean equals(Object obj) {
        return (obj instanceof rqi) && super.equals(obj);
    }
}
