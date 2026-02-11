package defpackage;

import android.os.Bundle;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class sum extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ sun d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sum(sun sunVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = sunVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((sum) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcxy fcxyVar;
        fdkf fdkfVar;
        fdkf fdkfVar2;
        Map map;
        fcxy fcxyVar2;
        Object objC;
        Map map2;
        fcxy fcxyVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (Exception e) {
            this.d.a.w(fctl.a(e));
        }
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.e;
            sun sunVar = this.d;
            Bundle resultExtras = sunVar.getResultExtras(false);
            if (resultExtras == null) {
                ((eksl) sux.a.j()).q("GET_LANGUAGE_DETAILS returned null extras.");
                sunVar.a.w(fcvp.a);
                return fctx.a;
            }
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fdkf fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new suj(null, sunVar, resultExtras));
            fdkf fdkfVarB2 = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new suk(null, sunVar, resultExtras));
            fdkf fdkfVarB3 = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new sul(null, sunVar, resultExtras));
            fcxyVar = sunVar.a;
            this.e = fdkfVarB2;
            this.a = fdkfVarB3;
            this.b = fcxyVar;
            this.c = 1;
            Object objC2 = fdkfVarB.c(this);
            if (objC2 != fcylVar) {
                fdkfVar = fdkfVarB3;
                obj = objC2;
                fdkfVar2 = fdkfVarB2;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                map2 = (Map) this.a;
                fcxyVar3 = (fcxy) this.e;
                fctl.b(obj);
                fcxyVar3.w(fcwa.j(map2, (Map) obj));
                return fctx.a;
            }
            map = (Map) this.b;
            fcxyVar2 = (fcxy) this.a;
            fdkfVar = (fdkf) this.e;
            fctl.b(obj);
            Map mapJ = fcwa.j(map, (Map) obj);
            this.e = fcxyVar2;
            this.a = mapJ;
            this.b = null;
            this.c = 3;
            objC = fdkfVar.c(this);
            if (objC != fcylVar) {
                map2 = mapJ;
                obj = objC;
                fcxyVar3 = fcxyVar2;
                fcxyVar3.w(fcwa.j(map2, (Map) obj));
                return fctx.a;
            }
            return fcylVar;
        }
        fcxyVar = (fcxy) this.b;
        fdkfVar = (fdkf) this.a;
        fdkfVar2 = (fdkf) this.e;
        fctl.b(obj);
        Map map3 = (Map) obj;
        this.e = fdkfVar;
        this.a = fcxyVar;
        this.b = map3;
        this.c = 2;
        Object objC3 = fdkfVar2.c(this);
        if (objC3 != fcylVar) {
            fcxy fcxyVar4 = fcxyVar;
            map = map3;
            obj = objC3;
            fcxyVar2 = fcxyVar4;
            Map mapJ2 = fcwa.j(map, (Map) obj);
            this.e = fcxyVar2;
            this.a = mapJ2;
            this.b = null;
            this.c = 3;
            objC = fdkfVar.c(this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        sum sumVar = new sum(this.d, fcxyVar);
        sumVar.e = obj;
        return sumVar;
    }
}
