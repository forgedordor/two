package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class ceqa {
    private final cepb a;
    private final fcrn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceqa(cepb cepbVar, fcrn fcrnVar) {
        this.a = cepbVar;
        this.b = fcrnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcrn a(ceog ceogVar, fbrg fbrgVar) {
        String strF;
        cepb cepbVar = this.a;
        fbrg fbrgVarE = cepbVar.e();
        if (fbrgVar != null) {
            fbrgVarE.g(fbrgVar);
        }
        fcrn fcrnVar = this.b;
        if (ceogVar != null) {
            strF = ceogVar.b;
        } else {
            strF = cepbVar.f();
            strF.getClass();
        }
        fcrn fcrnVarD = ceqb.d(fcrnVar, fbrgVarE, strF);
        fcrnVarD.getClass();
        return fcrnVarD;
    }
}
