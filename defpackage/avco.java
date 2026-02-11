package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avco implements cldt, cldy, cldw {
    public static final eksp a = eksp.c("BugleContacts");
    public final fdjx b;
    public final fcsu c;
    public final crnp d;
    public final fcsu e;
    public final fcsu f;
    public final AtomicBoolean g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avco(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, crnp crnpVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        crnpVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        this.b = fdjxVar;
        this.h = fcsuVar;
        this.i = fcsuVar2;
        this.c = fcsuVar3;
        this.d = crnpVar;
        this.j = fcsuVar4;
        this.e = fcsuVar5;
        this.k = fcsuVar6;
        this.f = fcsuVar7;
        this.l = fcsuVar8;
        this.m = fcsuVar9;
        this.g = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        if (r12 != r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e0, code lost:
    
        if (r12 != r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010e, code lost:
    
        if (r12 != r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0166, code lost:
    
        if (r11.b(r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0190, code lost:
    
        if (r11.b(r0) == r1) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, fcxy fcxyVar) throws Throwable {
        avcl avclVar;
        avde avdeVar;
        avde avdeVar2;
        avdd avddVar;
        int i;
        if (fcxyVar instanceof avcl) {
            avclVar = (avcl) fcxyVar;
            int i2 = avclVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avclVar.d = i2 - Integer.MIN_VALUE;
            } else {
                avclVar = new avcl(this, fcxyVar);
            }
        }
        Object objC = avclVar.b;
        fcyl fcylVar = fcyl.a;
        switch (avclVar.d) {
            case 0:
                fctl.b(objC);
                if (((avbt) this.j.b()).a()) {
                    eiju eijuVarH = ((cmfo) this.h.b()).h();
                    avclVar.a = z;
                    avclVar.d = 1;
                    objC = fdxs.c(eijuVarH, avclVar);
                    if (objC != fcylVar) {
                        avdeVar = (avde) objC;
                        if (avdeVar.c < 7) {
                            fcsu fcsuVar = this.f;
                            if (((Boolean) fcsuVar.b()).booleanValue() && !avdeVar.g) {
                                cmfo cmfoVar = (cmfo) this.h.b();
                                final fdap fdapVar = new fdap() { // from class: avcc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        avde avdeVar3 = (avde) obj;
                                        avda avdaVar = (avda) avdeVar3.toBuilder();
                                        avdaVar.copyOnWrite();
                                        ((avde) avdaVar.instance).c = 7;
                                        avdd avddVar2 = avdeVar3.d;
                                        if (avddVar2 == null) {
                                            avddVar2 = avdd.a;
                                        }
                                        avco avcoVar = this.a;
                                        avdb avdbVar = (avdb) avddVar2.toBuilder();
                                        avdbVar.copyOnWrite();
                                        ((avdd) avdbVar.instance).c = avdc.a(2);
                                        avdaVar.copyOnWrite();
                                        avde avdeVar4 = (avde) avdaVar.instance;
                                        avdd avddVar3 = (avdd) avdbVar.build();
                                        avddVar3.getClass();
                                        avdeVar4.d = avddVar3;
                                        avdeVar4.b |= 1;
                                        if (((Boolean) avcoVar.f.b()).booleanValue()) {
                                            avdaVar.copyOnWrite();
                                            avde avdeVar5 = (avde) avdaVar.instance;
                                            avdeVar5.b |= 8;
                                            avdeVar5.g = true;
                                        }
                                        return (avde) avdaVar.build();
                                    }
                                };
                                eiju eijuVarJ = cmfoVar.j(new ejvr() { // from class: avcd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar = avco.a;
                                        return fdapVar.invoke(obj);
                                    }
                                });
                                avclVar.a = z;
                                avclVar.d = 2;
                                objC = fdxs.c(eijuVarJ, avclVar);
                                break;
                            } else if (!((Boolean) fcsuVar.b()).booleanValue() && avdeVar.g) {
                                cmfo cmfoVar2 = (cmfo) this.h.b();
                                final fdap fdapVar2 = new fdap() { // from class: avce
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        eksp ekspVar = avco.a;
                                        avda avdaVar = (avda) ((avde) obj).toBuilder();
                                        avdaVar.copyOnWrite();
                                        avde avdeVar3 = (avde) avdaVar.instance;
                                        avdeVar3.b |= 8;
                                        avdeVar3.g = false;
                                        return (avde) avdaVar.build();
                                    }
                                };
                                eiju eijuVarJ2 = cmfoVar2.j(new ejvr() { // from class: avcf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar = avco.a;
                                        return fdapVar2.invoke(obj);
                                    }
                                });
                                avclVar.a = z;
                                avclVar.d = 3;
                                objC = fdxs.c(eijuVarJ2, avclVar);
                                break;
                            }
                            avde avdeVar3 = avdeVar;
                            boolean z2 = z;
                            avdeVar2 = avdeVar3;
                            avddVar = avdeVar2.d;
                            if (avddVar == null) {
                                avddVar = avdd.a;
                            }
                            int iB = avdc.b(avddVar.c);
                            i = (iB != 0 ? iB : 1) - 2;
                            if (i == 0) {
                                if (z2) {
                                    ((avjf) this.c.b()).c();
                                }
                                avgv avgvVar = (avgv) this.i.b();
                                avclVar.d = 4;
                                break;
                            } else if (i != 3) {
                                avgv avgvVar2 = (avgv) this.i.b();
                                avclVar.e = avdeVar2;
                                avclVar.d = 6;
                                objC = avgvVar2.a(avclVar);
                                break;
                            } else if (z2) {
                                ((avjf) this.c.b()).c();
                                avgv avgvVar3 = (avgv) this.i.b();
                                avclVar.d = 5;
                                break;
                            } else {
                                ((avjf) this.c.b()).b();
                            }
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            case 1:
                z = avclVar.a;
                fctl.b(objC);
                avdeVar = (avde) objC;
                if (avdeVar.c < 7) {
                }
                return fctx.a;
            case 2:
                z = avclVar.a;
                fctl.b(objC);
                avdeVar = (avde) objC;
                avde avdeVar32 = avdeVar;
                boolean z22 = z;
                avdeVar2 = avdeVar32;
                avddVar = avdeVar2.d;
                if (avddVar == null) {
                }
                int iB2 = avdc.b(avddVar.c);
                i = (iB2 != 0 ? iB2 : 1) - 2;
                if (i == 0) {
                }
                break;
            case 3:
                z = avclVar.a;
                fctl.b(objC);
                avdeVar = (avde) objC;
                avde avdeVar322 = avdeVar;
                boolean z222 = z;
                avdeVar2 = avdeVar322;
                avddVar = avdeVar2.d;
                if (avddVar == null) {
                }
                int iB22 = avdc.b(avddVar.c);
                i = (iB22 != 0 ? iB22 : 1) - 2;
                if (i == 0) {
                }
                break;
            case 4:
            case 5:
                fctl.b(objC);
                return fctx.a;
            case 6:
                avdeVar2 = avclVar.e;
                fctl.b(objC);
                if (!((Boolean) objC).booleanValue()) {
                    eksl ekslVar = (eksl) a.h();
                    avdd avddVar2 = avdeVar2.d;
                    if (avddVar2 == null) {
                        avddVar2 = avdd.a;
                    }
                    int iB3 = avdc.b(avddVar2.c);
                    if (iB3 != 0) {
                        String str = iB3 != 2 ? iB3 != 3 ? iB3 != 4 ? iB3 != 5 ? "UNRECOGNIZED" : "COMPLETED" : "SCHEDULED" : "INITIALIZING" : "UNSCHEDULED";
                        ekslVar.t("Import state is %s, will not schedule import or sync", str);
                    }
                }
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldt
    public final void b() {
        auvw.k(this.b, null, null, new avch(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldy
    public final void c() {
        auvw.k(this.b, null, null, new avck(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldw
    public final eiju d(boolean z) {
        if (z) {
            auvw.k(this.b, null, null, new avcj(this, null), 3);
        } else {
            ((eksl) a.h()).q("Default SMS app is not bugle.");
            auvw.k(this.b, null, null, new avci(this, null), 3);
        }
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        avcm avcmVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof avcm) {
            avcmVar = (avcm) fcxyVar;
            int i = avcmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avcmVar.c = i - Integer.MIN_VALUE;
            } else {
                avcmVar = new avcm(this, fcxyVar);
            }
        }
        Object obj = avcmVar.a;
        Object obj2 = fcyl.a;
        int i2 = avcmVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avcmVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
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
        if (!eicg.b(avcmVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("ContactsSyncScheduler#scheduleOneOffImport");
        try {
            avcmVar.d = eieuVarH;
            avcmVar.c = 1;
            if (a(true, avcmVar) == obj2) {
                return obj2;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(fcxy fcxyVar) {
        if (((avbt) this.j.b()).a()) {
            egsj egsjVarN = egsn.n(avby.class);
            egsjVarN.g(new egsb("ContactsSyncPeriodicImportScheduler", pzy.c));
            pzh pzhVar = new pzh();
            pzhVar.a = true;
            egsjVarN.d(pzhVar.a());
            Object objB = this.k.b();
            objB.getClass();
            egsjVarN.e(new egrz(new egsa(((Number) objB).longValue(), TimeUnit.HOURS), ejud.a));
            egsn egsnVarH = egsjVarN.h();
            ((eksl) a.h()).q("Enqueueing periodic contacts import work.");
            Object objC = fdxs.c(((egsh) this.e.b()).c(egsnVarH), fcxyVar);
            if (objC == fcyl.a) {
                return objC;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a8, code lost:
    
        if (defpackage.fdxs.c(r8, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        avcn avcnVar;
        if (fcxyVar instanceof avcn) {
            avcnVar = (avcn) fcxyVar;
            int i = avcnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avcnVar.c = i - Integer.MIN_VALUE;
            } else {
                avcnVar = new avcn(this, fcxyVar);
            }
        }
        Object objB = avcnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avcnVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            avlr avlrVar = (avlr) this.m.b();
            avcnVar.c = 1;
            objB = avlrVar.b(avcnVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return fctx.a;
        }
        fctl.b(objB);
        if (((Boolean) objB).booleanValue()) {
            egsj egsjVarN = egsn.n(avmk.class);
            egsjVarN.g(new egsb("WorkProfileContactsPeriodicSync", pzy.c));
            Object objB2 = this.l.b();
            objB2.getClass();
            egsjVarN.e(new egrz(new egsa(((Number) objB2).longValue(), TimeUnit.HOURS), ejud.a));
            egsn egsnVarH = egsjVarN.h();
            ((eksl) a.h()).q("Enqueueing work profile contacts sync work.");
            ListenableFuture listenableFutureC = ((egsh) this.e.b()).c(egsnVarH);
            avcnVar.c = 2;
        }
        return fctx.a;
    }
}
