package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujo implements auji {
    private static final eksp a = eksp.c("BugleDataModel");
    private final asrc b;
    private final fdjx c;
    private final awnf d;
    private final ardl e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aujo(asrc asrcVar, fdjx fdjxVar, awnf awnfVar, ardl ardlVar) {
        asrcVar.getClass();
        fdjxVar.getClass();
        awnfVar.getClass();
        ardlVar.getClass();
        this.b = asrcVar;
        this.c = fdjxVar;
        this.d = awnfVar;
        this.e = ardlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auji
    public final eiju a(aujk aujkVar) {
        aujkVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new aujn(this, aujkVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v24, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ee, code lost:
    
        if (r14 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0133, code lost:
    
        if (r14 == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aujk aujkVar, fcxy fcxyVar) {
        aujm aujmVar;
        aujl aujlVar;
        aueg auegVarA;
        evwn evwnVarB;
        aude audeVarA;
        aude audeVar;
        aude audeVar2;
        aueg auegVar;
        asrc asrcVar;
        aubl aublVar;
        if (fcxyVar instanceof aujm) {
            aujmVar = (aujm) fcxyVar;
            int i = aujmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aujmVar.d = i - Integer.MIN_VALUE;
            } else {
                aujmVar = new aujm(this, fcxyVar);
            }
        }
        Object objC = aujmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aujmVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            aujkVar.getClass();
            aujlVar = (aujl) aujkVar;
            if (this.e.a()) {
                asrc asrcVar2 = this.b;
                auegVarA = auef.a((aued) auee.a.createBuilder());
                evwnVarB = auegVarA.b();
                audeVarA = audd.a((audb) audc.c.createBuilder());
                String str = aujlVar.a;
                audeVarA.b(str);
                awnf awnfVar = this.d;
                aujmVar.e = aujlVar;
                aujmVar.f = auegVarA;
                aujmVar.g = auegVarA;
                aujmVar.h = evwnVarB;
                aujmVar.i = audeVarA;
                aujmVar.j = audeVarA;
                aujmVar.k = audeVarA;
                aujmVar.a = asrcVar2;
                aujmVar.d = 1;
                objC = awnfVar.m(str, aujmVar);
                if (objC != fcylVar) {
                    audeVar = audeVarA;
                    audeVar2 = audeVar;
                    auegVar = auegVarA;
                    asrcVar = asrcVar2;
                    audeVarA.e(awou.b((awpx) objC));
                    aucs aucsVar = (aucs) aucv.a.createBuilder();
                    aucsVar.getClass();
                    aucy.b(aucu.CAUSE_GROUP_NOT_FOUND, aucsVar);
                    audeVar.d(aucy.a(aucsVar));
                    audeVar.c(aujlVar.c);
                    auegVarA.d(evwnVarB, audeVar2.a());
                    eiju eijuVarE = asrcVar.e(auegVar.a());
                    eijuVarE.getClass();
                    aujmVar.e = null;
                    aujmVar.f = null;
                    aujmVar.g = null;
                    aujmVar.h = null;
                    aujmVar.i = null;
                    aujmVar.j = null;
                    aujmVar.k = null;
                    aujmVar.a = null;
                    aujmVar.d = 2;
                    objC = fdxs.c(eijuVarE, aujmVar);
                }
            } else {
                asrc asrcVar3 = this.b;
                aude audeVarA2 = audd.a((audb) audc.c.createBuilder());
                audeVarA2.b(aujlVar.a);
                aucs aucsVar2 = (aucs) aucv.a.createBuilder();
                aucsVar2.getClass();
                aucy.b(aucu.CAUSE_GROUP_NOT_FOUND, aucsVar2);
                audeVarA2.d(aucy.a(aucsVar2));
                audeVarA2.c(aujlVar.c);
                eiju eijuVarC = asrcVar3.c(audeVarA2.a());
                eijuVarC.getClass();
                aujmVar.d = 3;
                objC = fdxs.c(eijuVarC, aujmVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = aujmVar.a;
            audeVarA = aujmVar.k;
            audeVar = aujmVar.j;
            audeVar2 = aujmVar.i;
            evwnVarB = aujmVar.h;
            auegVarA = aujmVar.g;
            auegVar = aujmVar.f;
            aujlVar = aujmVar.e;
            fctl.b(objC);
            asrcVar = obj;
            audeVarA.e(awou.b((awpx) objC));
            aucs aucsVar3 = (aucs) aucv.a.createBuilder();
            aucsVar3.getClass();
            aucy.b(aucu.CAUSE_GROUP_NOT_FOUND, aucsVar3);
            audeVar.d(aucy.a(aucsVar3));
            audeVar.c(aujlVar.c);
            auegVarA.d(evwnVarB, audeVar2.a());
            eiju eijuVarE2 = asrcVar.e(auegVar.a());
            eijuVarE2.getClass();
            aujmVar.e = null;
            aujmVar.f = null;
            aujmVar.g = null;
            aujmVar.h = null;
            aujmVar.i = null;
            aujmVar.j = null;
            aujmVar.k = null;
            aujmVar.a = null;
            aujmVar.d = 2;
            objC = fdxs.c(eijuVarE2, aujmVar);
        } else if (i2 == 2) {
            fctl.b(objC);
            aublVar = (aubl) objC;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            aublVar = (aubl) objC;
        }
        aubk aubkVarB = aubk.b(aublVar.c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        int iOrdinal = aubkVarB.ordinal();
        if (iOrdinal == 1) {
            ((eksl) a.h()).q("Recovering by recreating group succeeds");
            return aujh.a;
        }
        if (iOrdinal != 3) {
            eksl ekslVar = (eksl) a.j();
            aubk aubkVarB2 = aubk.b(aublVar.c);
            if (aubkVarB2 == null) {
                aubkVarB2 = aubk.UNKNOWN_STATUS;
            }
            ekslVar.t("Recovering by recreating group fails with result: %s", aubkVarB2);
            return aujh.d;
        }
        eksl ekslVar2 = (eksl) a.j();
        aubk aubkVarB3 = aubk.b(aublVar.c);
        if (aubkVarB3 == null) {
            aubkVarB3 = aubk.UNKNOWN_STATUS;
        }
        ekslVar2.t("Recovering by recreating group fails with result: %s", aubkVarB3);
        return aujh.c;
    }
}
