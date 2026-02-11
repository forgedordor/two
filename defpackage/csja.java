package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csja extends fcyz implements fdat {
    int a;
    final /* synthetic */ csjd b;
    final /* synthetic */ csch c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csja(fcxy fcxyVar, csjd csjdVar, csch cschVar) {
        super(2, fcxyVar);
        this.b = csjdVar;
        this.c = cschVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csja) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r6 != r0) goto L25;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        csef csefVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            csjd csjdVar = this.b;
            csch cschVar = this.c;
            this.a = 1;
            obj = csjdVar.a(cschVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            bvdk bvdkVar = (bvdk) obj;
            if (bvdkVar != null && fcwm.d(bvdk.SPAM_FOLDER, bvdk.BLOCKED_FOLDER, bvdk.CROSS_COUNTRY_FOLDER).contains(bvdkVar)) {
                return fctx.a;
            }
            ((cpgf) this.b.a.b()).b(this.c.j, bvdk.CROSS_COUNTRY_FOLDER, elka.CONVERSATION_FROM_CROSS_COUNTRY_HIDE, false);
            return fctx.a;
        }
        csefVar = (csef) obj;
        if (csefVar == null && !csefVar.e) {
            return fctx.a;
        }
        csch cschVar2 = this.c;
        this.a = 3;
        obj = cschVar2.e.invoke(this);
        if (!((Boolean) obj).booleanValue()) {
            return fctx.a;
        }
        csch cschVar3 = this.c;
        this.a = 2;
        obj = cschVar3.b.c(this);
        if (obj != fcylVar) {
            csefVar = (csef) obj;
            if (csefVar == null) {
            }
            csch cschVar22 = this.c;
            this.a = 3;
            obj = cschVar22.e.invoke(this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csja csjaVar = new csja(fcxyVar, this.b, this.c);
        csjaVar.d = obj;
        return csjaVar;
    }
}
