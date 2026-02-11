package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbce extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbcf b;
    final /* synthetic */ String c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbce(fcxy fcxyVar, cbcf cbcfVar, String str) {
        super(2, fcxyVar);
        this.b = cbcfVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbce) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r5.g(r1, r4) == r0) goto L31;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return cbbk.b;
        }
        if (((Boolean) cbcf.a.e()).booleanValue()) {
            return cbbk.b;
        }
        cbcf cbcfVar = this.b;
        Map map = (Map) cbcfVar.b.b();
        String str = this.c;
        fcsu fcsuVarH = (fcsu) map.get(str);
        if (fcsuVarH == null) {
            fcsuVarH = cbcfVar.h(str);
        }
        if (!((caxl) ((cazg) fcsuVarH.b()).a()).j) {
            return cbbk.a;
        }
        this.a = 1;
        obj = cbcfVar.f(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        String str2 = this.c;
        Object obj2 = ((Map) obj).get(str2);
        cbbk cbbkVar = cbbk.b;
        if (obj2 == cbbkVar) {
            return cbbkVar;
        }
        cczi ccziVar = cbcf.a;
        if (cbbr.a(str2)) {
            return cbbk.a;
        }
        cbcf cbcfVar2 = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cbce cbceVar = new cbce(fcxyVar, this.b, this.c);
        cbceVar.d = obj;
        return cbceVar;
    }
}
