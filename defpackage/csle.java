package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csle extends fcyz implements fdat {
    int a;
    final /* synthetic */ csli b;
    final /* synthetic */ csch c;
    final /* synthetic */ int d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csle(fcxy fcxyVar, csli csliVar, csch cschVar, int i) {
        super(2, fcxyVar);
        this.b = csliVar;
        this.c = cschVar;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csle) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r0 == r6) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objL;
        Object objJ;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            csli csliVar = this.b;
            csch cschVar = this.c;
            new Integer(this.d);
            this.a = 1;
            objL = csliVar.l(cschVar);
            if (objL != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            objJ = obj;
            csla cslaVar = (csla) objJ;
            if (cslaVar != null) {
                return csla.a(cslaVar, new Integer(this.d), false, 2);
            }
            int i2 = this.d;
            eoff eoffVar = eoff.NO_VERDICT;
            csdo csdoVar = csdo.a;
            cczv cczvVar = csli.a;
            return new csdd(eoffVar, csdoVar, null, cskz.d(eoffVar, new Integer(i2), 2), null, 20);
        }
        objL = obj;
        List list = (List) objL;
        if (list == null) {
            return csdc.a();
        }
        csli csliVar2 = this.b;
        csch cschVar2 = this.c;
        int i3 = this.d;
        eoeo eoeoVar = eoeo.RECLASSIFICATION;
        Integer num = new Integer(i3);
        this.a = 2;
        objJ = csliVar2.j(cschVar2, list, eoeoVar, num, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csle csleVar = new csle(fcxyVar, this.b, this.c, this.d);
        csleVar.e = obj;
        return csleVar;
    }
}
