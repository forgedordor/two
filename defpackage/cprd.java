package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Iterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cprd {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager");
    public final cprj a;
    public final dqsn b;
    public final fdjx c;
    private final cpmc e;
    private final aurx f;
    private final ahwd g;
    private final apoy h;
    private final fcyh i;
    private final fcsu j;
    private final egbf k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cprd(cprj cprjVar, cpmc cpmcVar, aurx aurxVar, ahwd ahwdVar, apoy apoyVar, dqsn dqsnVar, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, egbf egbfVar) {
        cprjVar.getClass();
        cpmcVar.getClass();
        aurxVar.getClass();
        ahwdVar.getClass();
        dqsnVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        egbfVar.getClass();
        this.a = cprjVar;
        this.e = cpmcVar;
        this.f = aurxVar;
        this.g = ahwdVar;
        this.h = apoyVar;
        this.b = dqsnVar;
        this.c = fdjxVar;
        this.i = fcyhVar;
        this.j = fcsuVar;
        this.k = egbfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void g(String str) {
        ekrw ekrwVarH = d.h();
        ekrwVarH.X(eksq.a, "BugleCms");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.S, "CmsDeltaSyncManager");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logClearBugleDbFields", 309, "CmsDeltaSyncManager.kt")).t("Clearing BugleDb %s.", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        cpqu cpquVar;
        if (fcxyVar instanceof cpqu) {
            cpquVar = (cpqu) fcxyVar;
            int i = cpquVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpquVar.c = i - Integer.MIN_VALUE;
            } else {
                cpquVar = new cpqu(this, fcxyVar);
            }
        }
        Object objC = cpquVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpquVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            cpmc cpmcVar = this.e;
            evrv evrvVar = (evrv) evrw.a.createBuilder();
            evrvVar.getClass();
            evrx.b(evrvVar);
            evrvVar.a("box_devices");
            eiju eijuVarK = cpmcVar.k(evrx.a(evrvVar));
            eijuVarK.getClass();
            cpquVar.d = str;
            cpquVar.c = 1;
            objC = fdxs.c(eijuVarK, cpquVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cpquVar.d;
            fctl.b(objC);
        }
        eqiz eqizVar = (eqiz) objC;
        ekrw ekrwVarH = d.h();
        ekrwVarH.X(eksq.a, "BugleCms");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.S, "CmsDeltaSyncManager");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "backupDeviceIdNotMatchBoxDeviceIdForD2d", 252, "CmsDeltaSyncManager.kt")).D("The box's current devices: %s, local priorToDeviceId: %s", eqizVar.f, str);
        evtg evtgVar = eqizVar.f;
        evtgVar.getClass();
        if (!evtgVar.isEmpty()) {
            Iterator<E> it = evtgVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                eqjb eqjbVar = (eqjb) it.next();
                int iA = eqjd.a(eqjbVar.c);
                if (iA != 0 && iA == 3 && fdbq.f(eqjbVar.b, str)) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, fcxy fcxyVar) throws Throwable {
        cpqw cpqwVar;
        if (fcxyVar instanceof cpqw) {
            cpqwVar = (cpqw) fcxyVar;
            int i = cpqwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpqwVar.c = i - Integer.MIN_VALUE;
            } else {
                cpqwVar = new cpqw(this, fcxyVar);
            }
        }
        Object obj = cpqwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cpqwVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (z) {
                g("CMS backup fields");
                fcyh fcyhVarA = eicg.a(this.i);
                cpqv cpqvVar = new cpqv(null, this);
                cpqwVar.c = 1;
                if (fdin.a(fcyhVarA, cpqvVar, cpqwVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        g("CmsSettings delta sync fields");
        this.f.D();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
    
        if (b(true, r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d6, code lost:
    
        if (b(false, r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        cpqy cpqyVar;
        if (fcxyVar instanceof cpqy) {
            cpqyVar = (cpqy) fcxyVar;
            int i = cpqyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cpqyVar.c = i - Integer.MIN_VALUE;
            } else {
                cpqyVar = new cpqy(this, fcxyVar);
            }
        }
        Object objD = cpqyVar.a;
        Object obj = fcyl.a;
        int i2 = cpqyVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            if (!this.h.a()) {
                ekrw ekrwVarH = d.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.S, "CmsDeltaSyncManager");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "clearBugleDbFieldsIfNeeded", 99, "CmsDeltaSyncManager.kt")).q("Flag EnableOptimizedRestoreWithD2d and EnableOptimizedRestoreWithReOptIn Off.");
                return fctx.a;
            }
            ekrw ekrwVarH2 = d.h();
            ekrwVarH2.X(eksq.a, "BugleCms");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrdVar2.X(cqnc.S, "CmsDeltaSyncManager");
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "clearCmsFieldsForPreviousSelfParticipant", 316, "CmsDeltaSyncManager.kt")).q("Clearing cms_id for self participant");
            bsbs bsbsVarF = ParticipantsTable.f();
            bsbsVarF.ap("CmsDeltaSyncManager#clearCmsFieldsForPreviousSelfParticipant");
            bsbsVarF.h();
            bsbsVarF.a.putNull("cms_life_cycle");
            bsbsVarF.U(new Function() { // from class: cpqs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bsbx bsbxVar = (bsbx) obj2;
                    bsbxVar.d("jp9X+fl6KgDQnk8We2BWp6YRyEN0wVBtaIvQCMzMyK4=");
                    return bsbxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsbsVarF.b().e();
            cpqyVar.c = 1;
            objD = d(efwoVar, cpqyVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return fctx.a;
        }
        fctl.b(objD);
        switch (((cpqt) objD).ordinal()) {
            case 2:
                cpqyVar.c = 2;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                cpqyVar.c = 3;
                break;
            default:
                ekrw ekrwVarH3 = d.h();
                ekrwVarH3.X(eksq.a, "BugleCms");
                ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                ekrdVar3.X(cqnc.S, "CmsDeltaSyncManager");
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "clearBugleDbFieldsIfNeeded", 126, "CmsDeltaSyncManager.kt")).q("Do not clear BugleDb fields.");
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0132, code lost:
    
        if (r1 != r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c9, code lost:
    
        if (r1 != r3) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b5 A[PHI: r1 r4 r9
      0x01b5: PHI (r1v54 java.lang.Object) = (r1v49 java.lang.Object), (r1v58 java.lang.Object) binds: [B:80:0x01b3, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r4v29 evvp) = (r4v25 evvp), (r4v31 evvp) binds: [B:80:0x01b3, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r9v9 java.lang.Object) = (r9v8 java.lang.Object), (r9v12 java.lang.Object) binds: [B:80:0x01b3, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        cpra cpraVar;
        efwo efwoVar2;
        Object objC;
        aumq aumqVar;
        String str;
        evvp evvpVar;
        evvp evvpVar2;
        int i;
        evvp evvpVar3;
        evvp evvpVar4;
        evvp evvpVar5;
        evvp evvpVar6;
        cpqt cpqtVar;
        evvp evvpVar7;
        String str2;
        aumq aumqVar2;
        evvp evvpVar8;
        Object obj;
        Object objF;
        if (fcxyVar instanceof cpra) {
            cpraVar = (cpra) fcxyVar;
            int i2 = cpraVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cpraVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cpraVar = new cpra(this, fcxyVar);
            }
        }
        Object objC2 = cpraVar.c;
        Object obj2 = fcyl.a;
        switch (cpraVar.e) {
            case 0:
                fctl.b(objC2);
                eiju eijuVarK = this.f.k();
                efwoVar2 = efwoVar;
                cpraVar.a = efwoVar2;
                cpraVar.e = 1;
                objC2 = fdxs.c(eijuVarK, cpraVar);
                if (objC2 != obj2) {
                    aumq aumqVar3 = (aumq) objC2;
                    ListenableFuture listenableFutureC = this.k.c(efwoVar2);
                    cpraVar.a = aumqVar3;
                    cpraVar.e = 2;
                    objC = fdxs.c(listenableFutureC, cpraVar);
                    if (objC != obj2) {
                        aumqVar = aumqVar3;
                        objC2 = objC;
                        str = ((egbe) objC2).b().c;
                        str.getClass();
                        evvpVar = aumqVar.I;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        evvpVar2 = aumqVar.M;
                        if (evvpVar2 == null) {
                            evvpVar2 = evvp.a;
                        }
                        evvp evvpVar9 = evxc.a;
                        i = evxb.a(evvpVar, evvpVar2) <= 0 ? 1 : 0;
                        if (i == 0) {
                            evvpVar3 = aumqVar.I;
                            if (evvpVar3 == null) {
                                evvpVar3 = evvp.a;
                            }
                        } else {
                            evvpVar3 = aumqVar.M;
                            if (evvpVar3 == null) {
                                evvpVar3 = evvp.a;
                            }
                        }
                        evvpVar4 = evvpVar3;
                        evvpVar4.getClass();
                        ekrw ekrwVarH = d.h();
                        ekrwVarH.X(eksq.a, "BugleCms");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(cqnc.S, "CmsDeltaSyncManager");
                        ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "getDeltaSyncEligibility", 217, "CmsDeltaSyncManager.kt");
                        evvpVar5 = aumqVar.I;
                        if (evvpVar5 == null) {
                            evvpVar5 = evvp.a;
                        }
                        String strH = evxc.h(evvpVar5);
                        evvpVar6 = aumqVar.M;
                        if (evvpVar6 == null) {
                            evvpVar6 = evvp.a;
                        }
                        ekrdVar2.D("D2D timestamp: %s; Opt out timestamp: %s.", strH, evxc.h(evvpVar6));
                        if (!fdbq.f(evvpVar4, evxc.c)) {
                            cpqtVar = cpqt.f;
                            ekrw ekrwVarH2 = d.h();
                            ekrwVarH2.X(eksq.a, "BugleCms");
                            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                            ekrdVar3.X(cqnc.S, "CmsDeltaSyncManager");
                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                            ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                            return cpqtVar;
                        }
                        if (i != 0) {
                            ahwd ahwdVar = this.g;
                            cpraVar.a = aumqVar;
                            cpraVar.f = str;
                            cpraVar.g = evvpVar4;
                            cpraVar.b = 1;
                            cpraVar.e = 3;
                            objC2 = ahwdVar.h(cpraVar);
                            break;
                        } else {
                            if (i != 0) {
                                evvpVar7 = evvpVar4;
                                if (fdbq.f(str, aumqVar.K)) {
                                }
                                ekrw ekrwVarH22 = d.h();
                                ekrwVarH22.X(eksq.a, "BugleCms");
                                ekrd ekrdVar32 = (ekrd) ekrwVarH22;
                                ekrdVar32.X(cqnc.S, "CmsDeltaSyncManager");
                                ((ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                                ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                                return cpqtVar;
                            }
                            ahwd ahwdVar2 = this.g;
                            cpraVar.a = aumqVar;
                            cpraVar.f = str;
                            cpraVar.g = evvpVar4;
                            cpraVar.b = 1;
                            cpraVar.e = 4;
                            objC2 = ahwdVar2.g(cpraVar);
                            if (objC2 != obj2) {
                                evvpVar7 = evvpVar4;
                                str2 = str;
                                aumqVar2 = aumqVar;
                                if (!((Boolean) objC2).booleanValue()) {
                                    cpqtVar = cpqt.c;
                                    ekrw ekrwVarH222 = d.h();
                                    ekrwVarH222.X(eksq.a, "BugleCms");
                                    ekrd ekrdVar322 = (ekrd) ekrwVarH222;
                                    ekrdVar322.X(cqnc.S, "CmsDeltaSyncManager");
                                    ((ekrd) ekrdVar322.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                                    ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                                    return cpqtVar;
                                }
                                aumqVar = aumqVar2;
                                str = str2;
                                if (fdbq.f(str, aumqVar.K)) {
                                    cpqtVar = cpqt.d;
                                } else if (i != 0) {
                                    String str3 = aumqVar.J;
                                    str3.getClass();
                                    if (str3.length() != 0) {
                                        String str4 = aumqVar.J;
                                        str4.getClass();
                                        cpraVar.a = evvpVar7;
                                        cpraVar.f = null;
                                        cpraVar.g = null;
                                        cpraVar.e = 5;
                                        objC2 = a(str4, cpraVar);
                                        if (objC2 != obj2) {
                                            evvpVar8 = evvpVar7;
                                            if (((Boolean) objC2).booleanValue()) {
                                                cpqtVar = cpqt.g;
                                            }
                                            cpraVar.a = evvpVar8;
                                            obj = null;
                                            cpraVar.f = null;
                                            cpraVar.g = null;
                                            cpraVar.e = 6;
                                            objF = f(evvpVar8, cpraVar);
                                            if (objF != obj2) {
                                                if (((Boolean) objF).booleanValue()) {
                                                    cpraVar.a = obj;
                                                    cpraVar.e = 7;
                                                    objC2 = e(evvpVar8, cpraVar);
                                                    break;
                                                } else {
                                                    cpqtVar = cpqt.h;
                                                }
                                            }
                                        }
                                    } else {
                                        cpqtVar = cpqt.e;
                                    }
                                } else {
                                    evvpVar8 = evvpVar7;
                                    cpraVar.a = evvpVar8;
                                    obj = null;
                                    cpraVar.f = null;
                                    cpraVar.g = null;
                                    cpraVar.e = 6;
                                    objF = f(evvpVar8, cpraVar);
                                    if (objF != obj2) {
                                    }
                                }
                                ekrw ekrwVarH2222 = d.h();
                                ekrwVarH2222.X(eksq.a, "BugleCms");
                                ekrd ekrdVar3222 = (ekrd) ekrwVarH2222;
                                ekrdVar3222.X(cqnc.S, "CmsDeltaSyncManager");
                                ((ekrd) ekrdVar3222.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                                ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                                return cpqtVar;
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                efwoVar2 = (efwo) cpraVar.a;
                fctl.b(objC2);
                aumq aumqVar32 = (aumq) objC2;
                ListenableFuture listenableFutureC2 = this.k.c(efwoVar2);
                cpraVar.a = aumqVar32;
                cpraVar.e = 2;
                objC = fdxs.c(listenableFutureC2, cpraVar);
                if (objC != obj2) {
                }
                return obj2;
            case 2:
                aumq aumqVar4 = (aumq) cpraVar.a;
                fctl.b(objC2);
                aumqVar = aumqVar4;
                str = ((egbe) objC2).b().c;
                str.getClass();
                evvpVar = aumqVar.I;
                if (evvpVar == null) {
                }
                evvpVar2 = aumqVar.M;
                if (evvpVar2 == null) {
                }
                evvp evvpVar92 = evxc.a;
                if (evxb.a(evvpVar, evvpVar2) <= 0) {
                }
                if (i == 0) {
                }
                evvpVar4 = evvpVar3;
                evvpVar4.getClass();
                ekrw ekrwVarH3 = d.h();
                ekrwVarH3.X(eksq.a, "BugleCms");
                ekrd ekrdVar4 = (ekrd) ekrwVarH3;
                ekrdVar4.X(cqnc.S, "CmsDeltaSyncManager");
                ekrd ekrdVar22 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "getDeltaSyncEligibility", 217, "CmsDeltaSyncManager.kt");
                evvpVar5 = aumqVar.I;
                if (evvpVar5 == null) {
                }
                String strH2 = evxc.h(evvpVar5);
                evvpVar6 = aumqVar.M;
                if (evvpVar6 == null) {
                }
                ekrdVar22.D("D2D timestamp: %s; Opt out timestamp: %s.", strH2, evxc.h(evvpVar6));
                if (!fdbq.f(evvpVar4, evxc.c)) {
                }
                break;
            case 3:
                i = cpraVar.b;
                evvpVar4 = cpraVar.g;
                str = cpraVar.f;
                aumqVar = (aumq) cpraVar.a;
                fctl.b(objC2);
                if (!((Boolean) objC2).booleanValue()) {
                    cpqtVar = cpqt.b;
                    ekrw ekrwVarH22222 = d.h();
                    ekrwVarH22222.X(eksq.a, "BugleCms");
                    ekrd ekrdVar32222 = (ekrd) ekrwVarH22222;
                    ekrdVar32222.X(cqnc.S, "CmsDeltaSyncManager");
                    ((ekrd) ekrdVar32222.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                    ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                    return cpqtVar;
                }
                if (i != 0) {
                }
                break;
            case 4:
                i = cpraVar.b;
                evvpVar7 = cpraVar.g;
                str2 = cpraVar.f;
                aumqVar2 = (aumq) cpraVar.a;
                fctl.b(objC2);
                if (!((Boolean) objC2).booleanValue()) {
                }
                break;
            case 5:
                evvpVar8 = (evvp) cpraVar.a;
                fctl.b(objC2);
                if (((Boolean) objC2).booleanValue()) {
                }
                cpraVar.a = evvpVar8;
                obj = null;
                cpraVar.f = null;
                cpraVar.g = null;
                cpraVar.e = 6;
                objF = f(evvpVar8, cpraVar);
                if (objF != obj2) {
                }
                return obj2;
            case 6:
                evvpVar8 = (evvp) cpraVar.a;
                fctl.b(objC2);
                objF = objC2;
                obj = null;
                if (((Boolean) objF).booleanValue()) {
                }
                break;
            case 7:
                fctl.b(objC2);
                cpqtVar = ((Boolean) objC2).booleanValue() ? cpqt.i : cpqt.a;
                ekrw ekrwVarH222222 = d.h();
                ekrwVarH222222.X(eksq.a, "BugleCms");
                ekrd ekrdVar322222 = (ekrd) ekrwVarH222222;
                ekrdVar322222.X(cqnc.S, "CmsDeltaSyncManager");
                ((ekrd) ekrdVar322222.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "logEligibility", 299, "CmsDeltaSyncManager.kt")).t("DeltaSyncEligibility: %s", cpqtVar.name());
                ((ains) this.j.b()).e("Bugle.Cms.OptimizedRestore.DeltaSyncEligibility.Counts", cpqtVar.j);
                return cpqtVar;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(evvp evvpVar, fcxy fcxyVar) throws Throwable {
        cprb cprbVar;
        Instant instantD;
        if (fcxyVar instanceof cprb) {
            cprbVar = (cprb) fcxyVar;
            int i = cprbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cprbVar.c = i - Integer.MIN_VALUE;
            } else {
                cprbVar = new cprb(this, fcxyVar);
            }
        }
        Object objC = cprbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cprbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            instantD = evxd.d(evvpVar);
            eiju eijuVarL = this.e.l();
            cprbVar.d = instantD;
            cprbVar.c = 1;
            objC = fdxs.c(eijuVarL, cprbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instantD = cprbVar.d;
            fctl.b(objC);
        }
        objC.getClass();
        Instant instantD2 = evxd.d((evvp) objC);
        Object objE = cpyl.L.e();
        objE.getClass();
        return instantD2.isAfter(instantD.b(((Number) objE).longValue(), ChronoUnit.DAYS));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(evvp evvpVar, fcxy fcxyVar) throws Throwable {
        cprc cprcVar;
        if (fcxyVar instanceof cprc) {
            cprcVar = (cprc) fcxyVar;
            int i = cprcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cprcVar.c = i - Integer.MIN_VALUE;
            } else {
                cprcVar = new cprc(this, fcxyVar);
            }
        }
        Object objC = cprcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cprcVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarV = this.e.v();
            cprcVar.d = evvpVar;
            cprcVar.c = 1;
            objC = fdxs.c(eijuVarV, cprcVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evvpVar = cprcVar.d;
            fctl.b(objC);
        }
        Optional optional = (Optional) objC;
        final fdap fdapVar = new fdap() { // from class: cpqq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return evxc.h((evvp) obj);
            }
        };
        String str = (String) optional.map(new Function() { // from class: cpqr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("empty");
        ekrw ekrwVarH = d.h();
        ekrwVarH.X(eksq.a, "BugleCms");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.S, "CmsDeltaSyncManager");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/cloudstore/CmsDeltaSyncManager", "resetBoxAfterDeltaSyncTimestamp", 270, "CmsDeltaSyncManager.kt")).D("ResetBox timestamp: %s, Delta sync timestamp: %s", str, evxc.h(evvpVar));
        return Boolean.valueOf(optional.isPresent() && evxb.a((evvp) optional.get(), evvpVar) > 0);
    }
}
