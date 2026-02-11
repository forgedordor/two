package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckbr implements anpj {
    public final cjzq a;
    public final fdjx b;
    public final cqtq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckbr(cqtp cqtpVar, cjzq cjzqVar, fdjx fdjxVar) {
        cqtpVar.getClass();
        cjzqVar.getClass();
        fdjxVar.getClass();
        this.a = cjzqVar;
        this.b = fdjxVar;
        this.c = cqtpVar.a(new ckbo(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.c.a(new cqtk() { // from class: ckbl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "RcsSettingsObservableSupplierV2::register", "RcsSettingsObservableSupplierV2::callback", "RcsSettingsObservableSupplierV2::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new ckbm(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }
}
