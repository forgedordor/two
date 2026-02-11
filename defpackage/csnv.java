package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csnv implements cscu {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/strangerdanger/StrangerDangerSpamProtection");
    public static final cczv b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcyh f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzzf dzzfVar = cdag.b;
        ewtl ewtlVar = (ewtl) ewtm.a.createBuilder();
        ewtlVar.a(30);
        ewtlVar.a(30);
        ewtlVar.a(30);
        b = cdag.t(dzzfVar, "stranger_danger_recheck_delay_array_seconds", ewtlVar.build(), new dzze() { // from class: csnn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzze
            public final Object a(byte[] bArr) {
                return (ewtm) evsn.parseFrom(ewtm.a, bArr);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csnv(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("StrangerDangerSpamProtection.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu c() {
        return eiiy.a("StrangerDangerSpamProtection.reclassify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object d(csch cschVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f), new csnr(null, this, cschVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object e(csch cschVar, int i, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f), new csnt(null, this, cschVar, i), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ boolean f() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(csch cschVar, eoeo eoeoVar, Integer num, fcxy fcxyVar) {
        csnq csnqVar;
        if (fcxyVar instanceof csnq) {
            csnqVar = (csnq) fcxyVar;
            int i = csnqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csnqVar.c = i - Integer.MIN_VALUE;
            } else {
                csnqVar = new csnq(this, fcxyVar);
            }
        }
        csnq csnqVar2 = csnqVar;
        Object objB = csnqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csnqVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            csek csekVar = (csek) this.d.b();
            csdl csdlVar = csdl.f;
            Integer num2 = new Integer(num != null ? num.intValue() : 0);
            Integer num3 = new Integer(1);
            csnqVar2.c = 1;
            objB = csek.b(csekVar, cschVar, csdlVar, eoeoVar, num2, false, num3, null, csnqVar2, 144);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return Boolean.valueOf(!((Boolean) objB).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(csch cschVar, String str, int i, fcxy fcxyVar) {
        csnu csnuVar;
        if (fcxyVar instanceof csnu) {
            csnuVar = (csnu) fcxyVar;
            int i2 = csnuVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csnuVar.d = i2 - Integer.MIN_VALUE;
            } else {
                csnuVar = new csnu(this, fcxyVar);
            }
        }
        Object objA = csnuVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = csnuVar.d;
        try {
            if (i3 == 0) {
                fctl.b(objA);
                csrb csrbVar = (csrb) this.c.b();
                csnuVar.e = cschVar;
                csnuVar.a = i;
                csnuVar.d = 1;
                objA = fdin.a(eicg.a(csrbVar.e), new csqx(null, str, csrbVar), csnuVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = csnuVar.a;
                cschVar = csnuVar.e;
                fctl.b(objA);
            }
            ezti eztiVar = (ezti) objA;
            if (eztiVar == null) {
                return null;
            }
            String str2 = eztiVar.c;
            str2.getClass();
            String str3 = str2.length() > 0 ? eztiVar.c : null;
            int iA = felu.a(eztiVar.b);
            return new csnp(iA != 0 ? iA : 1, str3);
        } catch (Throwable th) {
            ((csed) this.e.b()).b(cschVar.r.a, th, csdl.f, eoeo.RECLASSIFICATION, i);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(csch cschVar, String str, int i, fcxy fcxyVar) {
        csns csnsVar;
        if (fcxyVar instanceof csns) {
            csnsVar = (csns) fcxyVar;
            int i2 = csnsVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csnsVar.c = i2 - Integer.MIN_VALUE;
            } else {
                csnsVar = new csns(this, fcxyVar);
            }
        }
        Object objA = csnsVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = csnsVar.c;
        try {
            if (i3 == 0) {
                fctl.b(objA);
                csrb csrbVar = (csrb) this.c.b();
                cspj cspjVar = cschVar.r;
                csnsVar.d = cschVar;
                csnsVar.c = 1;
                objA = fdin.a(eicg.a(csrbVar.e), new csqw(null, str, csrbVar, i, cspjVar), csnsVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cschVar = csnsVar.d;
                fctl.b(objA);
            }
            ezsq ezsqVar = (ezsq) objA;
            if (ezsqVar == null) {
                return null;
            }
            String str2 = ezsqVar.c;
            str2.getClass();
            String str3 = str2.length() > 0 ? ezsqVar.c : null;
            int iA = felu.a(ezsqVar.b);
            return new csnp(iA != 0 ? iA : 1, str3);
        } catch (Throwable th) {
            ((csed) this.e.b()).b(cschVar.r.a, th, csdl.f, eoeo.MESSAGE_RECEIPT, 0);
            return null;
        }
    }
}
