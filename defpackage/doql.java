package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doql extends eaig {
    private final cgvg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doql(cgvg cgvgVar) {
        super(null);
        this.a = cgvgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eaig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(eahv eahvVar, fcxy fcxyVar) throws Throwable {
        doqk doqkVar;
        if (fcxyVar instanceof doqk) {
            doqkVar = (doqk) fcxyVar;
            int i = doqkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqkVar.c = i - Integer.MIN_VALUE;
            } else {
                doqkVar = new doqk(this, fcxyVar);
            }
        }
        Object obj = doqkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doqkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cgvg cgvgVar = this.a;
            doqkVar.c = 1;
            if (cgvgVar.a(eahvVar, doqkVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        eahe eaheVar = (eahe) eahf.a.createBuilder();
        eaheVar.getClass();
        evsn evsnVarBuild = eaheVar.build();
        evsnVarBuild.getClass();
        return (eahf) evsnVarBuild;
    }
}
