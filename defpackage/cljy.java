package defpackage;

import com.google.android.apps.messaging.shared.datamodel.action.common.Action;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cljy implements clhb {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl");
    private final aypy b;
    private final clkd c;
    private final clox d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cljy(aypy aypyVar, clkd clkdVar, clox cloxVar) {
        aypyVar.getClass();
        cloxVar.getClass();
        this.b = aypyVar;
        this.c = clkdVar;
        this.d = cloxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(clng clngVar, fcxy fcxyVar) throws Throwable {
        cljv cljvVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cljv) {
            cljvVar = (cljv) fcxyVar;
            int i = cljvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cljvVar.c = i - Integer.MIN_VALUE;
            } else {
                cljvVar = new cljv(this, fcxyVar);
            }
        }
        Object obj = cljvVar.a;
        Object obj2 = fcyl.a;
        int i2 = cljvVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cljvVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                clnh clnhVar = (clnh) clni.a.createBuilder();
                clnhVar.getClass();
                cloo clooVar = (cloo) cloq.a.createBuilder();
                clooVar.getClass();
                clor.b(clop.SUCCESS, clooVar);
                cloq cloqVarA = clor.a(clooVar);
                clnhVar.copyOnWrite();
                clni clniVar = (clni) clnhVar.instance;
                clniVar.c = cloqVarA;
                clniVar.b |= 1;
                evsn evsnVarBuild = clnhVar.build();
                evsnVarBuild.getClass();
                return (clni) evsnVarBuild;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSatellite");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrz ekrzVar = cqnc.ac;
        clmj clmjVar = clngVar.e;
        if (clmjVar == null) {
            clmjVar = clmj.a;
        }
        ekrdVar.X(ekrzVar, new baro(clmjVar.c));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onReceiveSatelliteMessage", 61, "IncomingSatelliteApiImpl.kt")).q("Calling IncomingSatelliteMessageProcessor");
        eieu eieuVarH = eiiy.h("IncomingSatelliteMessageProcessor#processIncomingMessage");
        try {
            clkd clkdVar = this.c;
            cljvVar.d = eieuVarH;
            cljvVar.c = 1;
            Object objA = fdin.a(eicg.a(clkdVar.a), new clkb(null, clkdVar, clngVar), cljvVar);
            if (objA != obj2) {
                objA = fctx.a;
            }
            if (objA == obj2) {
                return obj2;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            clnh clnhVar2 = (clnh) clni.a.createBuilder();
            clnhVar2.getClass();
            cloo clooVar2 = (cloo) cloq.a.createBuilder();
            clooVar2.getClass();
            clor.b(clop.SUCCESS, clooVar2);
            cloq cloqVarA2 = clor.a(clooVar2);
            clnhVar2.copyOnWrite();
            clni clniVar2 = (clni) clnhVar2.instance;
            clniVar2.c = cloqVarA2;
            clniVar2.b |= 1;
            evsn evsnVarBuild2 = clnhVar2.build();
            evsnVarBuild2.getClass();
            return (clni) evsnVarBuild2;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x00d8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x0027 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18, types: [clnk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [cljw, fcxy] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [clnk] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [clox] */
    @Override // defpackage.clhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(clnk clnkVar, fcxy fcxyVar) throws Throwable {
        ?? cljwVar;
        clod clodVar;
        cloc clocVarB;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof cljw) {
            cljw cljwVar2 = (cljw) fcxyVar;
            int i = cljwVar2.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cljwVar2.c = i - Integer.MIN_VALUE;
                cljwVar = cljwVar2;
            } else {
                cljwVar = new cljw(this, fcxyVar);
            }
        }
        Object obj = cljwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cljwVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = cljwVar.e;
                cljwVar = cljwVar.d;
                try {
                    fctl.b(obj);
                    fczl.a(eieuVar, null);
                    clnl clnlVar = (clnl) clnm.a.createBuilder();
                    clnlVar.getClass();
                    cloo clooVar = (cloo) cloq.a.createBuilder();
                    clooVar.getClass();
                    clor.b(clop.SUCCESS, clooVar);
                    clnn.b(clor.a(clooVar), clnlVar);
                    return clnn.a(clnlVar);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(eieuVar, th);
                        throw th3;
                    }
                }
            }
            fctl.b(obj);
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onReceiveSessionStatusUpdate", 98, "IncomingSatelliteApiImpl.kt");
            clod clodVar2 = clnkVar.c;
            if (clodVar2 == null) {
                clodVar2 = clod.a;
            }
            cloc clocVarB2 = cloc.b(clodVar2.c);
            if (clocVarB2 == null) {
                clocVarB2 = cloc.UNRECOGNIZED;
            }
            ekrdVar.t("Calling SatelliteSessionManager with new status: %s", clocVarB2.name());
            clod clodVar3 = clnkVar.c;
            if (clodVar3 == null) {
                clodVar3 = clod.a;
            }
            clodVar3.getClass();
            cloc clocVarB3 = cloc.b(clodVar3.c);
            if (clocVarB3 == null) {
                clocVarB3 = cloc.UNRECOGNIZED;
            }
            switch (clocVarB3) {
                case SESSION_STATUS_UNKNOWN:
                case UNRECOGNIZED:
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(eksq.a, "BugleSatellite");
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onReceiveSessionStatusUpdate", 106, "IncomingSatelliteApiImpl.kt");
                    clod clodVar4 = clnkVar.c;
                    if (clodVar4 == null) {
                        clodVar4 = clod.a;
                    }
                    cloc clocVarB4 = cloc.b(clodVar4.c);
                    if (clocVarB4 == null) {
                        clocVarB4 = cloc.UNRECOGNIZED;
                    }
                    ekrdVar2.r("Rejecting unsupported session status update: %s", clocVarB4.a());
                    clnl clnlVar2 = (clnl) clnm.a.createBuilder();
                    clnlVar2.getClass();
                    cloo clooVar2 = (cloo) cloq.a.createBuilder();
                    clooVar2.getClass();
                    clor.b(clop.FAILURE, clooVar2);
                    clnn.b(clor.a(clooVar2), clnlVar2);
                    return clnn.a(clnlVar2);
                case SESSION_STATUS_OFF:
                case SESSION_STATUS_DEMO:
                case SESSION_STATUS_NON_EMERGENCY:
                case SESSION_STATUS_EMERGENCY:
                case SESSION_STATUS_DISABLING:
                case SESSION_STATUS_ENDING_EMERGENCY:
                case SESSION_STATUS_NON_STARGATE_SESSION:
                    try {
                        eieu eieuVarH = eiiy.h("SatelliteSessionManager#updateAndProcessSessionStatusChange");
                        try {
                            ?? r2 = this.d;
                            clod clodVar5 = clnkVar.c;
                            if (clodVar5 == null) {
                                clodVar5 = clod.a;
                            }
                            clodVar5.getClass();
                            cljwVar.d = clnkVar;
                            cljwVar.e = eieuVarH;
                            cljwVar.c = 1;
                            if (r2.d(clodVar5, cljwVar) == fcylVar) {
                                return fcylVar;
                            }
                            eieuVar = eieuVarH;
                            fczl.a(eieuVar, null);
                            clnl clnlVar3 = (clnl) clnm.a.createBuilder();
                            clnlVar3.getClass();
                            cloo clooVar3 = (cloo) cloq.a.createBuilder();
                            clooVar3.getClass();
                            clor.b(clop.SUCCESS, clooVar3);
                            clnn.b(clor.a(clooVar3), clnlVar3);
                            return clnn.a(clnlVar3);
                        } catch (Throwable th4) {
                            cljwVar = clnkVar;
                            eieuVar = eieuVarH;
                            th = th4;
                            throw th;
                        }
                    } catch (IllegalArgumentException e) {
                        cljwVar = clnkVar;
                        e = e;
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleSatellite");
                        ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onReceiveSessionStatusUpdate", 121, "IncomingSatelliteApiImpl.kt");
                        clodVar = cljwVar.c;
                        if (clodVar == null) {
                            clodVar = clod.a;
                        }
                        clocVarB = cloc.b(clodVar.c);
                        if (clocVarB == null) {
                            clocVarB = cloc.UNRECOGNIZED;
                        }
                        ekrdVar3.t("Unable to process OnReceiveSatelliteMessageRequest for new status: %s", clocVarB.name());
                        clnl clnlVar4 = (clnl) clnm.a.createBuilder();
                        clnlVar4.getClass();
                        cloo clooVar4 = (cloo) cloq.a.createBuilder();
                        clooVar4.getClass();
                        clor.b(clop.FAILURE, clooVar4);
                        clnn.b(clor.a(clooVar4), clnlVar4);
                        return clnn.a(clnlVar4);
                    }
                default:
                    throw new fctg();
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            ekrw ekrwVarJ22 = a.j();
            ekrwVarJ22.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar32 = (ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onReceiveSessionStatusUpdate", 121, "IncomingSatelliteApiImpl.kt");
            clodVar = cljwVar.c;
            if (clodVar == null) {
            }
            clocVarB = cloc.b(clodVar.c);
            if (clocVarB == null) {
            }
            ekrdVar32.t("Unable to process OnReceiveSatelliteMessageRequest for new status: %s", clocVarB.name());
            clnl clnlVar42 = (clnl) clnm.a.createBuilder();
            clnlVar42.getClass();
            cloo clooVar42 = (cloo) cloq.a.createBuilder();
            clooVar42.getClass();
            clor.b(clop.FAILURE, clooVar42);
            clnn.b(clor.a(clooVar42), clnlVar42);
            return clnn.a(clnlVar42);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(clnq clnqVar, fcxy fcxyVar) throws Throwable {
        cljx cljxVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cljx) {
            cljxVar = (cljx) fcxyVar;
            int i = cljxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cljxVar.c = i - Integer.MIN_VALUE;
            } else {
                cljxVar = new cljx(this, fcxyVar);
            }
        }
        Object obj = cljxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cljxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clmj clmjVar = clnqVar.c;
            if (clmjVar == null) {
                clmjVar = clmj.a;
            }
            baro baroVar = new baro(clmjVar.c);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.ac, baroVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/incoming/IncomingSatelliteApiImpl", "onSentSatelliteMessage", 78, "IncomingSatelliteApiImpl.kt")).q("Calling ProcessSentMessageActionFactory");
            aypy aypyVar = this.b;
            int i3 = clnqVar.d;
            int iA = clnp.a(i3);
            if (iA == 0) {
                iA = 1;
            }
            int i4 = iA - 2;
            int i5 = 5;
            if (i4 != 0 && i4 == 1) {
                i5 = 0;
            }
            int iA2 = clnp.a(i3);
            if (iA2 == 0) {
                iA2 = 1;
            }
            int i6 = iA2 - 2;
            clop clopVar = i6 != 0 ? i6 != 1 ? i6 != 2 ? clop.UNRECOGNIZED : clop.FAILURE : clop.SUCCESS : clop.CODE_UNSPECIFIED;
            clopVar.getClass();
            Action actionF = aypyVar.f(baroVar, i5, clopVar.a());
            eieu eieuVarH = eiiy.h("IncomingSatelliteApiImpl.startAction");
            try {
                eiju eijuVarP = actionF.p();
                eijuVarP.getClass();
                cljxVar.d = eieuVarH;
                cljxVar.c = 1;
                Object objC = fdxs.c(eijuVarP, cljxVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cljxVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        fczl.a(eieuVar, null);
        clnr clnrVar = (clnr) clns.a.createBuilder();
        clnrVar.getClass();
        cloo clooVar = (cloo) cloq.a.createBuilder();
        clooVar.getClass();
        clor.b(clop.SUCCESS, clooVar);
        cloq cloqVarA = clor.a(clooVar);
        clnrVar.copyOnWrite();
        clns clnsVar = (clns) clnrVar.instance;
        clnsVar.c = cloqVarA;
        clnsVar.b |= 1;
        evsn evsnVarBuild = clnrVar.build();
        evsnVarBuild.getClass();
        return (clns) evsnVarBuild;
    }
}
