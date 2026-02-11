package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfqp implements cfpr, cfpx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTextMessageDelegate");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfqp(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfpx
    public final Object a(cfpw cfpwVar, cfpm cfpmVar, fcxy fcxyVar) throws Throwable {
        Object objC = c(cfpwVar, cfpmVar, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfpr
    public final Object b(cfpw cfpwVar, cfpm cfpmVar, fcxy fcxyVar) throws Throwable {
        Object objC = c(cfpwVar, cfpmVar, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e7 A[Catch: Exception -> 0x0124, TryCatch #1 {Exception -> 0x0124, blocks: (B:29:0x00e3, B:31:0x00e7, B:33:0x00ee), top: B:56:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109 A[Catch: Exception -> 0x003a, TRY_ENTER, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:37:0x0109, B:38:0x010b, B:40:0x010f, B:42:0x0114, B:41:0x0112), top: B:54:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:37:0x0109, B:38:0x010b, B:40:0x010f, B:42:0x0114, B:41:0x0112), top: B:54:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:37:0x0109, B:38:0x010b, B:40:0x010f, B:42:0x0114, B:41:0x0112), top: B:54:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v1, types: [cfqn] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cfpw cfpwVar, cfpm cfpmVar, fcxy fcxyVar) throws Throwable {
        cfqo cfqoVar;
        cfpm cfpmVar2;
        Object objO;
        cfpw cfpwVar2;
        cfpm cfpmVar3;
        cfqn cfqnVar;
        basd basdVar;
        aoer aoerVar;
        cfpw cfpwVar3;
        eiju eijuVarAc;
        final cfpw cfpwVar4 = cfpwVar;
        if (fcxyVar instanceof cfqo) {
            cfqoVar = (cfqo) fcxyVar;
            int i = cfqoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqoVar.d = i - Integer.MIN_VALUE;
            } else {
                cfqoVar = new cfqo(this, fcxyVar);
            }
        }
        cfqo cfqoVar2 = cfqoVar;
        Object obj = cfqoVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqoVar2.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDittoRcs");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTextMessageDelegate", "handleReflectedMessageInternal", 35, "ReflectedTextMessageDelegate.kt");
            String str = cfpwVar4.a;
            ekrdVar.t("Handling text message. rcsMessageId= %s.", str);
            cfra cfraVar = (cfra) this.b.b();
            ezol ezolVar = cfpwVar4.b;
            emfv emfvVar = emfv.TEXT;
            cfqoVar2.e = cfpwVar4;
            cfpmVar2 = cfpmVar;
            cfqoVar2.f = cfpmVar2;
            cfqoVar2.d = 1;
            objO = cfra.o(cfraVar, str, ezolVar, null, emfvVar, cfqoVar2, 4);
            if (objO != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cfpmVar3 = cfqoVar2.f;
                cfpwVar3 = cfqoVar2.e;
                try {
                    fctl.b(obj);
                    ((cfra) this.b.b()).k(cfpwVar3.a, (cfpmVar3 != null ? cfpmVar3.a : null) == null ? emfy.REPLY : emfy.BASIC_MESSAGE, emfv.TEXT);
                    return fctx.a;
                } catch (Exception e) {
                    e = e;
                    ((cfra) this.b.b()).p(cfpwVar3.a, emfy.BASIC_MESSAGE, emfv.TEXT, true == (e instanceof cfpn) ? 8 : 19);
                    throw new cfpt("Handling text message. Import Message Failed.", e);
                }
            }
            basd basdVar2 = cfqoVar2.h;
            cfqn cfqnVar2 = cfqoVar2.g;
            Object obj2 = cfqoVar2.a;
            cfpm cfpmVar4 = cfqoVar2.f;
            cfpwVar2 = cfqoVar2.e;
            fctl.b(obj);
            basdVar = basdVar2;
            cfqnVar = cfqnVar2;
            cfpmVar3 = cfpmVar4;
            aoerVar = obj2;
            try {
                eijuVarAc = ((alza) obj).ac(aoerVar, cfqnVar, basdVar, cfpwVar2.d, cfpmVar3 == null ? cfpmVar3.a : null);
                cfqoVar2.e = cfpwVar2;
                cfqoVar2.f = cfpmVar3;
                cfqoVar2.a = null;
                cfqoVar2.g = null;
                cfqoVar2.h = null;
                cfqoVar2.d = 3;
                if (fdxs.c(eijuVarAc, cfqoVar2) != fcylVar) {
                    cfpwVar3 = cfpwVar2;
                    if (cfpmVar3 != null) {
                    }
                    ((cfra) this.b.b()).k(cfpwVar3.a, (cfpmVar3 != null ? cfpmVar3.a : null) == null ? emfy.REPLY : emfy.BASIC_MESSAGE, emfv.TEXT);
                    return fctx.a;
                }
                return fcylVar;
            } catch (Exception e2) {
                e = e2;
                cfpwVar3 = cfpwVar2;
                ((cfra) this.b.b()).p(cfpwVar3.a, emfy.BASIC_MESSAGE, emfv.TEXT, true == (e instanceof cfpn) ? 8 : 19);
                throw new cfpt("Handling text message. Import Message Failed.", e);
            }
        }
        cfpm cfpmVar5 = cfqoVar2.f;
        cfpw cfpwVar5 = cfqoVar2.e;
        fctl.b(obj);
        cfpmVar2 = cfpmVar5;
        cfpwVar4 = cfpwVar5;
        objO = obj;
        aoer aoerVar2 = (aoer) objO;
        ?? r10 = new amwf() { // from class: cfqn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.amwf
            public final /* synthetic */ ekgb a() {
                int i3 = ekgb.d;
                return ekoe.a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.amwf, defpackage.amvr
            public final /* synthetic */ String b() {
                return "text/plain";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.amwf
            public final String c() {
                return cfpwVar4.e.E();
            }
        };
        String str2 = cfpwVar4.a;
        basd basdVarA = basd.a(str2);
        cfra cfraVar2 = (cfra) this.b.b();
        emfv emfvVar2 = emfv.TEXT;
        cfqoVar2.e = cfpwVar4;
        cfqoVar2.f = cfpmVar2;
        cfqoVar2.a = aoerVar2;
        cfqoVar2.g = r10;
        cfqoVar2.h = basdVarA;
        cfqoVar2.d = 2;
        Object objD = cfraVar2.d(aoerVar2, cfpwVar4.c, str2, emfy.BASIC_MESSAGE, emfvVar2, cfqoVar2);
        if (objD != fcylVar) {
            cfpwVar2 = cfpwVar4;
            cfpmVar3 = cfpmVar2;
            obj = objD;
            cfqnVar = r10;
            basdVar = basdVarA;
            aoerVar = aoerVar2;
            eijuVarAc = ((alza) obj).ac(aoerVar, cfqnVar, basdVar, cfpwVar2.d, cfpmVar3 == null ? cfpmVar3.a : null);
            cfqoVar2.e = cfpwVar2;
            cfqoVar2.f = cfpmVar3;
            cfqoVar2.a = null;
            cfqoVar2.g = null;
            cfqoVar2.h = null;
            cfqoVar2.d = 3;
            if (fdxs.c(eijuVarAc, cfqoVar2) != fcylVar) {
            }
        }
        return fcylVar;
    }
}
