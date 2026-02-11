package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnec extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    int i;
    final /* synthetic */ eqds j;
    final /* synthetic */ cnef k;
    final /* synthetic */ ezol l;
    final /* synthetic */ Instant m;
    final /* synthetic */ eqfu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnec(eqds eqdsVar, cnef cnefVar, ezol ezolVar, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.j = eqdsVar;
        this.k = cnefVar;
        this.l = ezolVar;
        this.m = instant;
        this.n = eqfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnec) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0133, code lost:
    
        if (r0 == r6) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0186, code lost:
    
        if (r0 != r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01fd, code lost:
    
        if (r1 == r6) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0174 A[PHI: r0 r9
      0x0174: PHI (r0v32 java.lang.Object) = (r0v28 java.lang.Object), (r0v38 java.lang.Object) binds: [B:28:0x0170, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r9v11 asrc) = (r9v9 asrc), (r9v12 asrc) binds: [B:28:0x0170, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a9  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cnef cnefVar;
        Object objK;
        ezol ezolVar;
        eqds eqdsVar;
        asrc asrcVar;
        cnef cnefVar2;
        Instant instant;
        ezol ezolVar2;
        aueg auegVarA;
        evwn evwnVarC;
        Object objK2;
        asrc asrcVar2;
        Instant instant2;
        aueg auegVar;
        Object obj2;
        Object objC;
        aueg auegVar2;
        aueg auegVar3;
        evwn evwnVar;
        Object objC2;
        aubl aublVar;
        Object objC3;
        Object objC4;
        aubk aubkVar;
        aubk aubkVarB;
        Object objC5;
        fcyl fcylVar = fcyl.a;
        switch (this.i) {
            case 0:
                fctl.b(obj);
                eqds eqdsVar2 = this.j;
                if (eqdsVar2.a.b.isEmpty()) {
                    throw new cnfx("Missing Conference URI when being added to a group.", true);
                }
                cnefVar = this.k;
                if (!cnefVar.f.a()) {
                    asrc asrcVar3 = cnefVar.c;
                    ezol ezolVar3 = this.l;
                    Instant instant3 = this.m;
                    eqfu eqfuVar = this.n;
                    this.a = asrcVar3;
                    this.b = cnefVar;
                    this.c = eqdsVar2;
                    this.d = ezolVar3;
                    this.e = instant3;
                    this.i = 4;
                    objK = cnefVar.k(eqfuVar);
                    if (objK != fcylVar) {
                        ezolVar = ezolVar3;
                        eqdsVar = eqdsVar2;
                        asrcVar = asrcVar3;
                        cnefVar2 = cnefVar;
                        instant = instant3;
                        audg audgVar = (audg) objK;
                        this.a = asrcVar;
                        this.b = null;
                        this.c = null;
                        this.d = null;
                        this.e = null;
                        this.i = 5;
                        ekrg ekrgVar = cnef.a;
                        objC3 = cnefVar2.c(eqdsVar, ezolVar, instant, audgVar, this);
                        if (objC3 != fcylVar) {
                            eiju eijuVarD = asrcVar.d((audk) objC3);
                            eijuVarD.getClass();
                            this.a = null;
                            this.i = 6;
                            objC4 = fdxs.c(eijuVarD, this);
                            break;
                        }
                    }
                } else {
                    asrc asrcVar4 = cnefVar.c;
                    ezolVar2 = this.l;
                    Instant instant4 = this.m;
                    eqfu eqfuVar2 = this.n;
                    auegVarA = auef.a((aued) auee.a.createBuilder());
                    evwnVarC = auegVarA.c();
                    this.a = auegVarA;
                    this.b = auegVarA;
                    this.c = evwnVarC;
                    this.d = instant4;
                    this.e = ezolVar2;
                    this.f = eqdsVar2;
                    this.g = cnefVar;
                    this.h = asrcVar4;
                    this.i = 1;
                    objK2 = cnefVar.k(eqfuVar2);
                    if (objK2 != fcylVar) {
                        asrcVar2 = asrcVar4;
                        instant2 = instant4;
                        auegVar = auegVarA;
                        obj2 = eqdsVar2;
                        this.a = auegVarA;
                        this.b = auegVar;
                        this.c = evwnVarC;
                        this.d = asrcVar2;
                        this.e = null;
                        this.f = null;
                        this.g = null;
                        this.h = null;
                        this.i = 2;
                        ekrg ekrgVar2 = cnef.a;
                        cnef cnefVar3 = cnefVar;
                        ezol ezolVar4 = ezolVar2;
                        objC = cnefVar3.c((eqds) obj2, ezolVar4, instant2, (audg) objK2, this);
                        if (objC != fcylVar) {
                            auegVar2 = auegVar;
                            auegVar3 = auegVarA;
                            evwnVar = evwnVarC;
                            audk audkVar = (audk) objC;
                            evwnVar.getClass();
                            audkVar.getClass();
                            aued auedVar = auegVar2.a;
                            auedVar.copyOnWrite();
                            auee aueeVar = (auee) auedVar.instance;
                            auee aueeVar2 = auee.a;
                            aueeVar.b();
                            aueeVar.b.add(audkVar);
                            eiju eijuVarE = asrcVar2.e(auegVar3.a());
                            eijuVarE.getClass();
                            this.a = null;
                            this.b = null;
                            this.c = null;
                            this.d = null;
                            this.i = 3;
                            objC2 = fdxs.c(eijuVarE, this);
                            break;
                        }
                    }
                }
                return fcylVar;
            case 1:
                Object obj3 = this.h;
                Object obj4 = this.g;
                Object obj5 = this.f;
                ezol ezolVar5 = (ezol) this.e;
                Instant instant5 = (Instant) this.d;
                evwn evwnVar2 = (evwn) this.c;
                auegVar = (aueg) this.b;
                auegVarA = (aueg) this.a;
                fctl.b(obj);
                evwnVarC = evwnVar2;
                asrcVar2 = obj3;
                instant2 = instant5;
                ezolVar2 = ezolVar5;
                cnefVar = obj4;
                objK2 = obj;
                obj2 = obj5;
                this.a = auegVarA;
                this.b = auegVar;
                this.c = evwnVarC;
                this.d = asrcVar2;
                this.e = null;
                this.f = null;
                this.g = null;
                this.h = null;
                this.i = 2;
                ekrg ekrgVar22 = cnef.a;
                cnef cnefVar32 = cnefVar;
                ezol ezolVar42 = ezolVar2;
                objC = cnefVar32.c((eqds) obj2, ezolVar42, instant2, (audg) objK2, this);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 2:
                asrc asrcVar5 = (asrc) this.d;
                evwnVar = (evwn) this.c;
                auegVar2 = (aueg) this.b;
                auegVar3 = (aueg) this.a;
                fctl.b(obj);
                asrcVar2 = asrcVar5;
                objC = obj;
                audk audkVar2 = (audk) objC;
                evwnVar.getClass();
                audkVar2.getClass();
                aued auedVar2 = auegVar2.a;
                auedVar2.copyOnWrite();
                auee aueeVar3 = (auee) auedVar2.instance;
                auee aueeVar22 = auee.a;
                aueeVar3.b();
                aueeVar3.b.add(audkVar2);
                eiju eijuVarE2 = asrcVar2.e(auegVar3.a());
                eijuVarE2.getClass();
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.i = 3;
                objC2 = fdxs.c(eijuVarE2, this);
                break;
            case 3:
                fctl.b(obj);
                objC2 = obj;
                aublVar = (aubl) objC2;
                cnef cnefVar4 = this.k;
                aublVar.getClass();
                eqds eqdsVar3 = this.j;
                this.a = aublVar;
                this.i = 7;
                aubkVar = aubk.OK;
                aubkVarB = aubk.b(aublVar.c);
                if (aubkVarB == null) {
                    aubkVarB = aubk.UNKNOWN_STATUS;
                }
                if (aubkVar != aubkVarB) {
                    ezol ezolVar6 = eqdsVar3.a.a;
                    evqs evqsVar = ezolVar6.e;
                    evqsVar.getClass();
                    if (!evqsVar.H()) {
                        eiju eijuVarC = ((cnck) cnefVar4.d.b()).c(ezolVar6.c, evqsVar);
                        eijuVarC.getClass();
                        objC5 = fdxs.c(eijuVarC, this);
                        if (objC5 != fcylVar) {
                            objC5 = fctx.a;
                            break;
                        }
                    } else {
                        ekrw ekrwVarH = cnef.a.h();
                        ekrwVarH.X(eksq.a, "BugleTachygram");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(cqnc.N, ezolVar6.c);
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramGroupHandlerChapiAdapterKt", "storeRoutingInfoToken", 356, "TachygramGroupHandlerChapiAdapterKt.kt")).q("Added to an incoming tachygram group with a missing routing info token.");
                        objC5 = fctx.a;
                        break;
                    }
                } else {
                    objC5 = fctx.a;
                    break;
                }
                break;
            case 4:
                Instant instant6 = (Instant) this.e;
                ezol ezolVar7 = (ezol) this.d;
                eqds eqdsVar4 = (eqds) this.c;
                cnef cnefVar5 = (cnef) this.b;
                asrc asrcVar6 = (asrc) this.a;
                fctl.b(obj);
                instant = instant6;
                cnefVar2 = cnefVar5;
                ezolVar = ezolVar7;
                eqdsVar = eqdsVar4;
                objK = obj;
                asrcVar = asrcVar6;
                audg audgVar2 = (audg) objK;
                this.a = asrcVar;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.i = 5;
                ekrg ekrgVar3 = cnef.a;
                objC3 = cnefVar2.c(eqdsVar, ezolVar, instant, audgVar2, this);
                if (objC3 != fcylVar) {
                }
                return fcylVar;
            case 5:
                asrc asrcVar7 = (asrc) this.a;
                fctl.b(obj);
                asrcVar = asrcVar7;
                objC3 = obj;
                eiju eijuVarD2 = asrcVar.d((audk) objC3);
                eijuVarD2.getClass();
                this.a = null;
                this.i = 6;
                objC4 = fdxs.c(eijuVarD2, this);
                break;
            case 6:
                fctl.b(obj);
                objC4 = obj;
                aublVar = (aubl) objC4;
                cnef cnefVar42 = this.k;
                aublVar.getClass();
                eqds eqdsVar32 = this.j;
                this.a = aublVar;
                this.i = 7;
                aubkVar = aubk.OK;
                aubkVarB = aubk.b(aublVar.c);
                if (aubkVarB == null) {
                }
                if (aubkVar != aubkVarB) {
                }
                break;
            default:
                aublVar = (aubl) this.a;
                fctl.b(obj);
                ekrg ekrgVar4 = cnef.a;
                aublVar.getClass();
                cnds.a(aublVar, "handleSelfAddedToGroup");
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnec(this.j, this.k, this.l, this.m, this.n, fcxyVar);
    }
}
