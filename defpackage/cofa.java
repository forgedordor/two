package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cofa extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler");
    public final cogi b;
    public final fcsu c;
    private final fdjx d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cofa(fdjx fdjxVar, cogi cogiVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.d = fdjxVar;
        this.b = cogiVar;
        this.c = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cbcw m(String str, fdae fdaeVar) {
        try {
            fdaeVar.invoke();
            return cbcw.i();
        } catch (coer e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleTelephony");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler", "runTelephonyDatabaseUpdateWork", 132, "TelephonyDatabaseUpdateWorkItemHandler.kt")).t("Telephony Database update failed due to insufficient permissions. Cancelling work: %s", str);
            return cbcw.k();
        } catch (Exception e2) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleTelephony");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e2).h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler", "runTelephonyDatabaseUpdateWork", 141, "TelephonyDatabaseUpdateWorkItemHandler.kt")).t("Telephony Database update failed. Scheduling retry for work: %s", str);
            return cbcw.m();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(1);
        caxzVarL.f(pza.b);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("TelephonyDatabaseUpdateWorkItemHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = ewtf.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ewtf ewtfVar = (ewtf) evuhVar;
        ewtfVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new coez(ewtfVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r9.d(r2) == r4) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        coex coexVar;
        if (fcxyVar instanceof coex) {
            coexVar = (coex) fcxyVar;
            int i = coexVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coexVar.c = i - Integer.MIN_VALUE;
            } else {
                coexVar = new coex(this, fcxyVar);
            }
        }
        Object obj = coexVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coexVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (((asfe) this.e.b()).a()) {
                cbcw cbcwVarM = m("attemptTextPartCharsetUpdate", new fdae() { // from class: coev
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        this.a.b.o();
                        return fctx.a;
                    }
                });
                if (fdbq.f(cbcwVarM, cbcw.i())) {
                    cogm cogmVar = (cogm) this.c.b();
                    coexVar.d = (caxq) cbcwVarM;
                    coexVar.c = 1;
                    if (cogmVar.d(coexVar) != fcylVar) {
                    }
                }
                return cbcwVarM;
            }
            try {
                this.b.o();
                cogm cogmVar2 = (cogm) this.c.b();
                coexVar.c = 2;
            } catch (coer e) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleTelephony");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler", "attemptTextPartCharsetUpdate", 93, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("Telephony Database update failed due to insufficient permissions. Cancelling work.");
                return cbcw.k();
            } catch (Exception e2) {
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleTelephony");
                ((ekrd) ((ekrd) ekrwVarJ2).g(e2).h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler", "attemptTextPartCharsetUpdate", 96, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("Telephony Database update failed. Scheduling retry.");
                return cbcw.m();
            }
            return fcylVar;
        }
        if (i2 == 1) {
            caxq caxqVar = coexVar.d;
            fctl.b(obj);
            return caxqVar;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        coey coeyVar;
        if (fcxyVar instanceof coey) {
            coeyVar = (coey) fcxyVar;
            int i = coeyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coeyVar.c = i - Integer.MIN_VALUE;
            } else {
                coeyVar = new coey(this, fcxyVar);
            }
        }
        Object obj = coeyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coeyVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            caxq caxqVar = coeyVar.d;
            fctl.b(obj);
            return caxqVar;
        }
        fctl.b(obj);
        cbcw cbcwVarM = m("attemptUpdateForMessagesInThreadZero", new fdae() { // from class: coew
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cogh coghVar = (cogh) this.a.b;
                coghVar.n();
                cogd cogdVar = new cogd(coghVar, null);
                fdjx fdjxVar = coghVar.e;
                auvw.m(fdjxVar, null, cogdVar, 3);
                coghVar.n();
                auvw.m(fdjxVar, null, new coga(coghVar, null), 3);
                return fctx.a;
            }
        });
        if (fdbq.f(cbcwVarM, cbcw.i())) {
            cogm cogmVar = (cogm) this.c.b();
            coeyVar.d = (caxq) cbcwVarM;
            coeyVar.c = 1;
            if (cogmVar.c(coeyVar) == fcylVar) {
                return fcylVar;
            }
        }
        return cbcwVarM;
    }
}
