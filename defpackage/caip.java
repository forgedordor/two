package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caip implements cnxx {
    public final cogw a;
    public final cczi b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caip(fdjx fdjxVar, cogw cogwVar) {
        fdjxVar.getClass();
        cogwVar.getClass();
        this.c = fdjxVar;
        this.a = cogwVar;
        this.b = cdag.k(cdag.b, "cms_unpause_telephony_delay_ms", eoob.e(10).toMillis());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnxx
    public final Object a(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c.hE()), new caio(null, this), fcxyVar);
    }
}
