package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftn extends cfta {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/net/proxy/notification/server/PersistentMessagingProxyNotificationServiceImpl");
    public final cftp a;
    private final fdjx d;
    private final fdjx e;
    private final eigp f;
    private final Map g;
    private final arrb h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cftn(fdjx fdjxVar, fdjx fdjxVar2, eigp eigpVar, Map map, arrb arrbVar, cftp cftpVar) {
        super(fdjxVar2.hE());
        fdjxVar.getClass();
        fdjxVar2.getClass();
        eigpVar.getClass();
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.f = eigpVar;
        this.g = map;
        this.h = arrbVar;
        this.a = cftpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [cftn] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // defpackage.cfta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cfsl cfslVar, fcxy fcxyVar) throws Throwable {
        cftk cftkVar;
        Throwable th;
        ?? r6;
        if (fcxyVar instanceof cftk) {
            cftkVar = (cftk) fcxyVar;
            int i = cftkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftkVar.d = i - Integer.MIN_VALUE;
            } else {
                cftkVar = new cftk(this, fcxyVar);
            }
        }
        Object obj = cftkVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cftkVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            eieh eiehVarA = this.f.a("MessagingProxyNotificationService#onIncomingInboxMessage");
            try {
                cfsv cfsvVar = cfslVar.c;
                if (cfsvVar == null) {
                    cfsvVar = cfsv.a;
                }
                ezol ezolVar = cfsvVar.c;
                if (ezolVar == null) {
                    ezolVar = ezol.a;
                }
                ezolVar.getClass();
                cftkVar.a = eiehVarA;
                cftkVar.d = 1;
                if (d(ezolVar, 2, false, cftkVar) == fcylVar) {
                    return fcylVar;
                }
                r6 = eiehVarA;
            } catch (Throwable th2) {
                th = th2;
                r6 = eiehVarA;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r6 = cftkVar.a;
            try {
                fctl.b(obj);
                r6 = r6;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r6, th);
                    throw th4;
                }
            }
        }
        cfsm cfsmVar = (cfsm) cfsn.a.createBuilder();
        cfsmVar.getClass();
        evsn evsnVarBuild = cfsmVar.build();
        evsnVarBuild.getClass();
        cfsn cfsnVar = (cfsn) evsnVarBuild;
        fczl.a(r6, null);
        return cfsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x003b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [cftn] */
    /* JADX WARN: Type inference failed for: r9v0, types: [cfsp] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // defpackage.cfta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cfsp cfspVar, fcxy fcxyVar) throws Throwable {
        cftl cftlVar;
        eieh eiehVar;
        eieh eiehVar2;
        if (fcxyVar instanceof cftl) {
            cftlVar = (cftl) fcxyVar;
            int i = cftlVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftlVar.d = i - Integer.MIN_VALUE;
            } else {
                cftlVar = new cftl(this, fcxyVar);
            }
        }
        Object obj = cftlVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cftlVar.d;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ?? r9 = cftlVar.a;
                    fctl.b(obj);
                    eiehVar2 = r9;
                    fczl.a(eiehVar2, null);
                    return obj;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r92 = cftlVar.a;
                fctl.b(obj);
                eiehVar = r92;
                cfsr cfsrVarA = cfss.a((cfsq) cfsr.a.createBuilder()).a();
                fczl.a(eiehVar, null);
                return cfsrVarA;
            }
            fctl.b(obj);
            eieh eiehVarA = this.f.a("MessagingProxyNotificationService#onPersistentConnectionError");
            try {
                if (((eoth) ((arqy) this.h).a.b()).a("bugle.refresh_phone_registration_on_unauthenticated")) {
                    fcyh fcyhVarHE = this.e.hE();
                    cftm cftmVar = new cftm(this, cfspVar, null);
                    cftlVar.a = eiehVarA;
                    cftlVar.d = 1;
                    Object objA = eicj.a(fcyhVarHE, cftmVar, cftlVar);
                    if (objA != fcylVar) {
                        obj = objA;
                        eiehVar2 = eiehVarA;
                        fczl.a(eiehVar2, null);
                        return obj;
                    }
                } else {
                    cfsv cfsvVar = cfspVar.c;
                    if (cfsvVar == null) {
                        cfsvVar = cfsv.a;
                    }
                    ezol ezolVar = cfsvVar.c;
                    if (ezolVar == null) {
                        ezolVar = ezol.a;
                    }
                    ezolVar.getClass();
                    cftlVar.a = eiehVarA;
                    cftlVar.d = 2;
                    if (d(ezolVar, 3, true, cftlVar) != fcylVar) {
                        eiehVar = eiehVarA;
                        cfsr cfsrVarA2 = cfss.a((cfsq) cfsr.a.createBuilder()).a();
                        fczl.a(eiehVar, null);
                        return cfsrVarA2;
                    }
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                cfspVar = eiehVarA;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(cfspVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ezol ezolVar, int i, boolean z, fcxy fcxyVar) throws Throwable {
        cfti cftiVar;
        if (fcxyVar instanceof cfti) {
            cftiVar = (cfti) fcxyVar;
            int i2 = cftiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cftiVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cftiVar = new cfti(this, fcxyVar);
            }
        }
        Object obj = cftiVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cftiVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            Map map = this.g;
            felm felmVarB = felm.b(ezolVar.b);
            if (felmVarB == null) {
                felmVarB = felm.UNRECOGNIZED;
            }
            fcsu fcsuVar = (fcsu) map.get(new Integer(felmVarB.a()));
            if (fcsuVar != null) {
                fcyh fcyhVarA = eicg.a(this.d.hE());
                cftj cftjVar = new cftj(null, z, fcsuVar, ezolVar, i);
                cftiVar.d = ezolVar;
                cftiVar.c = 1;
                if (fdin.a(fcyhVarA, cftjVar, cftiVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleBindChannelProxy");
                ekrd ekrdVar = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/proxy/notification/server/PersistentMessagingProxyNotificationServiceImpl", "handleTickleInternal", 105, "PersistentMessagingProxyNotificationServiceImpl.kt");
                felm felmVarB2 = felm.b(ezolVar.b);
                if (felmVarB2 == null) {
                    felmVarB2 = felm.UNRECOGNIZED;
                }
                ekrdVar.t("Failed to resolve a TachyonTickleHandler for the type: %s", felmVarB2.name());
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ezol ezolVar2 = cftiVar.d;
            fctl.b(obj);
        }
        return fctx.a;
    }
}
