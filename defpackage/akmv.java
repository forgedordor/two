package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akmv extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ akmw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akmv(akmw akmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = akmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akmv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        akmy akmyVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.d.b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            akmyVar = obj2;
            akmw akmwVar = this.c;
            ekgb ekgbVar = (ekgb) obj;
            akcv akcvVar = (akcv) akmwVar.a.b();
            ekgbVar.getClass();
            akmyVar.getClass();
            this.a = null;
            this.b = 3;
            Object objA = akcvVar.a(ekgbVar, akmyVar, null, akmwVar.b, true, this);
            return objA != fcylVar ? fcylVar : objA;
        }
        fctl.b(obj);
        akmy akmyVar2 = (akmy) obj;
        eiju eijuVarB2 = this.c.c.b();
        eijuVarB2.getClass();
        this.a = akmyVar2;
        this.b = 2;
        Object objC = fdxs.c(eijuVarB2, this);
        if (objC != fcylVar) {
            akmyVar = akmyVar2;
            obj = objC;
            akmw akmwVar2 = this.c;
            ekgb ekgbVar2 = (ekgb) obj;
            akcv akcvVar2 = (akcv) akmwVar2.a.b();
            ekgbVar2.getClass();
            akmyVar.getClass();
            this.a = null;
            this.b = 3;
            Object objA2 = akcvVar2.a(ekgbVar2, akmyVar, null, akmwVar2.b, true, this);
            if (objA2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akmv(this.c, fcxyVar);
    }
}
