package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cslb extends fcyz implements fdat {
    int a;
    final /* synthetic */ csli b;
    final /* synthetic */ csch c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cslb(fcxy fcxyVar, csli csliVar, csch cschVar) {
        super(2, fcxyVar);
        this.b = csliVar;
        this.c = cschVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cslb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r9 == r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            csli csliVar = this.b;
            csch cschVar = this.c;
            this.a = 1;
            obj = csliVar.l(cschVar);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        csla cslaVar = (csla) obj;
        if (cslaVar != null) {
            return csla.a(cslaVar, null, false, 3);
        }
        eoff eoffVar = eoff.NO_VERDICT;
        csdo csdoVar = csdo.a;
        cczv cczvVar = csli.a;
        return new csdd(eoffVar, csdoVar, null, cskz.d(eoffVar, null, 6), null, 20);
        List list = (List) obj;
        if (list == null) {
            return csdc.a();
        }
        csli csliVar2 = this.b;
        csch cschVar2 = this.c;
        this.a = 2;
        obj = csliVar2.i(cschVar2, list, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cslb cslbVar = new cslb(fcxyVar, this.b, this.c);
        cslbVar.d = obj;
        return cslbVar;
    }
}
