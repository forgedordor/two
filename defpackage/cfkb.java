package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfkb extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cfmy d;
    final /* synthetic */ cfjs e;
    final /* synthetic */ epnf f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfkb(cfmy cfmyVar, cfjs cfjsVar, epnf epnfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cfmyVar;
        this.e = cfjsVar;
        this.f = epnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfkb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Type inference failed for: r13v17, types: [bvqv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v8, types: [bvqv, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Exception exc;
        Object obj3;
        Object obj4;
        cect cectVar;
        Object obj5;
        Object obj6;
        eiju eijuVarG;
        Object obj7;
        eiju eijuVarG2;
        Object obj8;
        Object obj9;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            cfmy cfmyVar = this.d;
            eoxe eoxeVar = ((cfjg) cfmyVar).a;
            obj2 = eoxeVar.b;
            obj2.getClass();
            epby epbyVarB = epby.b(eoxeVar.c);
            if (epbyVarB == null) {
                epbyVarB = epby.UNRECOGNIZED;
            }
            epby epbyVar = epbyVarB;
            epbyVar.getClass();
            try {
                Object objE = bvfd.a.e();
                objE.getClass();
                long jLongValue = ((Number) objE).longValue();
                cfka cfkaVar = new cfka(this.e, cfmyVar, this.f, null);
                this.a = obj2;
                this.b = epbyVar;
                this.c = 1;
                obj = fdna.a(jLongValue, cfkaVar, this);
                if (obj != fcylVar) {
                    obj6 = epbyVar;
                }
            } catch (cect e) {
                cectVar = e;
                obj5 = epbyVar;
                ceco cecoVar = (ceco) this.e.d.b();
                this.a = obj2;
                this.b = obj5;
                this.c = 3;
                obj = cecoVar.g(cectVar, this);
                if (obj != fcylVar) {
                    obj9 = obj2;
                    cfjs cfjsVar = this.e;
                    fcti fctiVar = (fcti) obj;
                    ewyb ewybVarL = cfjs.l((epby) obj5);
                    ceco cecoVar2 = (ceco) cfjsVar.d.b();
                    String str = this.f.c;
                    str.getClass();
                    return cecoVar2.n(str, (String) obj9, (epnh) fctiVar.a, ewybVarL, 2, (exuy) fctiVar.b);
                }
                return fcylVar;
            } catch (fdmx unused) {
                obj4 = epbyVar;
                ((eksl) cfjs.a.j()).q("CreateGaiaPairingResponse timeout");
                eijuVarG2 = this.e.b.get().g(bvqq.ERROR_TIME_OUT);
                this.a = obj2;
                this.b = obj4;
                this.c = 2;
                if (fdxs.c(eijuVarG2, this) != fcylVar) {
                    obj8 = obj2;
                    cfjs cfjsVar2 = this.e;
                    cfjsVar2.c.b(cecq.g);
                    String str2 = this.f.c;
                    str2.getClass();
                    return cfjs.m(cfjsVar2, str2, (String) obj8, epnh.VERIFICATION_TIMED_OUT, exmt.DEADLINE_EXCEEDED, (epby) obj4);
                }
                return fcylVar;
            } catch (Exception e2) {
                exc = e2;
                obj3 = epbyVar;
                ((eksl) ((eksl) cfjs.a.j()).g(exc)).q("UNKNOWN_EXCEPTION");
                eijuVarG = this.e.b.get().g(bvqq.ERROR_UKEY2);
                this.a = obj2;
                this.b = obj3;
                this.c = 4;
                if (fdxs.c(eijuVarG, this) != fcylVar) {
                    obj7 = obj2;
                    cfjs cfjsVar3 = this.e;
                    cfjsVar3.c.b(cecq.a);
                    String str3 = this.f.c;
                    str3.getClass();
                    return cfjs.m(cfjsVar3, str3, (String) obj7, epnh.UNKNOWN, exmt.INTERNAL, (epby) obj3);
                }
                return fcylVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                obj4 = this.b;
                obj8 = this.a;
                fctl.b(obj);
                cfjs cfjsVar22 = this.e;
                cfjsVar22.c.b(cecq.g);
                String str22 = this.f.c;
                str22.getClass();
                return cfjs.m(cfjsVar22, str22, (String) obj8, epnh.VERIFICATION_TIMED_OUT, exmt.DEADLINE_EXCEEDED, (epby) obj4);
            }
            if (i != 3) {
                obj3 = this.b;
                obj7 = this.a;
                fctl.b(obj);
                cfjs cfjsVar32 = this.e;
                cfjsVar32.c.b(cecq.a);
                String str32 = this.f.c;
                str32.getClass();
                return cfjs.m(cfjsVar32, str32, (String) obj7, epnh.UNKNOWN, exmt.INTERNAL, (epby) obj3);
            }
            obj5 = this.b;
            obj9 = this.a;
            fctl.b(obj);
            cfjs cfjsVar4 = this.e;
            fcti fctiVar2 = (fcti) obj;
            ewyb ewybVarL2 = cfjs.l((epby) obj5);
            ceco cecoVar22 = (ceco) cfjsVar4.d.b();
            String str4 = this.f.c;
            str4.getClass();
            return cecoVar22.n(str4, (String) obj9, (epnh) fctiVar2.a, ewybVarL2, 2, (exuy) fctiVar2.b);
        }
        obj6 = this.b;
        obj2 = this.a;
        try {
            fctl.b(obj);
        } catch (cect e3) {
            cectVar = e3;
            obj5 = obj6;
            ceco cecoVar3 = (ceco) this.e.d.b();
            this.a = obj2;
            this.b = obj5;
            this.c = 3;
            obj = cecoVar3.g(cectVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        } catch (fdmx unused2) {
            obj4 = obj6;
            ((eksl) cfjs.a.j()).q("CreateGaiaPairingResponse timeout");
            eijuVarG2 = this.e.b.get().g(bvqq.ERROR_TIME_OUT);
            this.a = obj2;
            this.b = obj4;
            this.c = 2;
            if (fdxs.c(eijuVarG2, this) != fcylVar) {
            }
            return fcylVar;
        } catch (Exception e4) {
            exc = e4;
            obj3 = obj6;
            ((eksl) ((eksl) cfjs.a.j()).g(exc)).q("UNKNOWN_EXCEPTION");
            eijuVarG = this.e.b.get().g(bvqq.ERROR_UKEY2);
            this.a = obj2;
            this.b = obj3;
            this.c = 4;
            if (fdxs.c(eijuVarG, this) != fcylVar) {
            }
            return fcylVar;
        }
        return (Optional) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cfkb(this.d, this.e, this.f, fcxyVar);
    }
}
