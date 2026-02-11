package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzwa implements caar {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/upload/CmsMediaUploadWorkItemProcessor");
    private final fcsu b;
    private final cogw c;
    private final fcsu d;
    private final apou e;

    /* compiled from: PG */
    public interface a {
        bzrq cc();

        bztj ce();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzwa(Context context, fcsu fcsuVar, fcsu fcsuVar2, cogw cogwVar, fcsu fcsuVar3, apou apouVar) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        cogwVar.getClass();
        fcsuVar3.getClass();
        apouVar.getClass();
        this.b = fcsuVar2;
        this.c = cogwVar;
        this.d = fcsuVar3;
        this.e = apouVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((byjb) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Instant instant, fcxy fcxyVar) throws Throwable {
        bzwc bzwcVar;
        if (fcxyVar instanceof bzwc) {
            bzwcVar = (bzwc) fcxyVar;
            int i = bzwcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzwcVar.c = i - Integer.MIN_VALUE;
            } else {
                bzwcVar = new bzwc(this, fcxyVar);
            }
        }
        Object objC = bzwcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzwcVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Instant instantF = this.c.f();
            instantF.getClass();
            final evrj evrjVarA = evxd.a(eooc.a(instantF, instant));
            final aurx aurxVar = (aurx) this.d.b();
            eiju eijuVarI = aurxVar.p().i(new eooz() { // from class: auoc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    final evrj evrjVarA2 = evwz.a(evwz.c((evrj) obj).plus(evwz.c(evrjVarA)));
                    return aurxVar.B(new Function() { // from class: auqv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            aumg aumgVar = (aumg) obj2;
                            cqce cqceVar = aurx.a;
                            aumgVar.copyOnWrite();
                            aumq aumqVar = (aumq) aumgVar.instance;
                            aumq aumqVar2 = aumq.a;
                            evrj evrjVar = evrjVarA2;
                            evrjVar.getClass();
                            aumqVar.P = evrjVar;
                            aumqVar.c |= 1024;
                            return aumgVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                }
            }, aurxVar.f);
            bzwcVar.c = 1;
            objC = fdxs.c(eijuVarI, bzwcVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(byjb byjbVar, fcxy fcxyVar) throws Throwable {
        bzwd bzwdVar;
        evvp evvpVarC;
        Object objC;
        long j;
        byjb byjbVar2 = byjbVar;
        if (fcxyVar instanceof bzwd) {
            bzwdVar = (bzwd) fcxyVar;
            int i = bzwdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzwdVar.d = i - Integer.MIN_VALUE;
            } else {
                bzwdVar = new bzwd(this, fcxyVar);
            }
        }
        Object obj = bzwdVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bzwdVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            byiy byiyVar = byjbVar2.i;
            if (byiyVar == null) {
                byiyVar = byiy.a;
            }
            int iB = byja.b(byiyVar.d);
            if (iB != 0 && iB == 2) {
                return fctx.a;
            }
            evvpVarC = evxc.c(this.c.f().toEpochMilli());
            evvpVarC.getClass();
            Instant instantD = evxd.d(evvpVarC);
            evvp evvpVar = byjbVar2.h;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            long millis = eooc.a(instantD, evxd.d(evvpVar)).toMillis();
            byiy byiyVar2 = byjbVar2.i;
            if (byiyVar2 == null) {
                byiyVar2 = byiy.a;
            }
            double d = (byiyVar2.c / millis) * 1000.0d;
            emcy emcyVar = (emcy) emcz.a.createBuilder();
            emcyVar.getClass();
            emly.g(3, emcyVar);
            byiy byiyVar3 = byjbVar2.i;
            if (byiyVar3 == null) {
                byiyVar3 = byiy.a;
            }
            emly.f(byiyVar3.c, emcyVar);
            emly.d(millis, emcyVar);
            emly.c(d, emcyVar);
            emly.e(emec.MEDIA_BACKUP, emcyVar);
            emly.b(true, emcyVar);
            ((aukz) this.b.b()).o(emly.a(emcyVar));
            eiju eijuVarP = ((aurx) this.d.b()).p();
            bzwdVar.e = byjbVar2;
            bzwdVar.f = evvpVarC;
            bzwdVar.a = millis;
            bzwdVar.d = 1;
            objC = fdxs.c(eijuVarP, bzwdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            j = millis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = bzwdVar.a;
            evvp evvpVar2 = bzwdVar.f;
            byjb byjbVar3 = bzwdVar.e;
            fctl.b(obj);
            evvpVarC = evvpVar2;
            byjbVar2 = byjbVar3;
            objC = obj;
        }
        objC.getClass();
        long millis2 = evxd.c((evrj) objC).toMillis();
        byiy byiyVar4 = byjbVar2.i;
        if (byiyVar4 == null) {
            byiyVar4 = byiy.a;
        }
        double d2 = (byiyVar4.c / millis2) * 1000.0d;
        emcy emcyVar2 = (emcy) emcz.a.createBuilder();
        emcyVar2.getClass();
        emly.g(3, emcyVar2);
        byiy byiyVar5 = byjbVar2.i;
        if (byiyVar5 == null) {
            byiyVar5 = byiy.a;
        }
        emly.f(byiyVar5.c, emcyVar2);
        emly.d(millis2, emcyVar2);
        emly.c(d2, emcyVar2);
        emly.e(emec.MEDIA_BACKUP, emcyVar2);
        emly.b(false, emcyVar2);
        ((aukz) this.b.b()).o(emly.a(emcyVar2));
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/upload/CmsMediaUploadWorkItemProcessor", "logMediaUploadStageEvent", 169, "CmsMediaUploadWorkItemProcessor.kt");
        evvp evvpVar3 = byjbVar2.h;
        if (evvpVar3 == null) {
            evvpVar3 = evvp.a;
        }
        evvpVar3.getClass();
        Instant instantD2 = evxd.d(evvpVar3);
        evvpVarC.getClass();
        Instant instantD3 = evxd.d(evvpVarC);
        byiy byiyVar6 = byjbVar2.i;
        if (byiyVar6 == null) {
            byiyVar6 = byiy.a;
        }
        ekrdVar.K("CMS initial backup media upload completed: started at %s and ended at %s. %s files were uploaded with a user-perceived duration of %s ms and a work duration of %s ms.", instantD2, instantD3, new Integer(byiyVar6.c), new Long(j), new Long(millis2));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return e((a) obj, (byjb) obj2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fe, code lost:
    
        if (defpackage.fdxs.c(r1, r3) != r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0198, code lost:
    
        if (defpackage.fdxs.c(r5, r3) != r4) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01af, code lost:
    
        if (b(r1, r3) == r4) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01bd, code lost:
    
        if (c(r1, r3) != r4) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(a aVar, byjb byjbVar, fcxy fcxyVar) throws Throwable {
        bzwe bzweVar;
        Instant instantF;
        a aVar2;
        Object objC;
        byjb byjbVar2;
        Instant instant;
        byjb byjbVar3 = byjbVar;
        if (fcxyVar instanceof bzwe) {
            bzweVar = (bzwe) fcxyVar;
            int i = bzweVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzweVar.e = i - Integer.MIN_VALUE;
            } else {
                bzweVar = new bzwe(this, fcxyVar);
            }
        }
        Object obj = bzweVar.c;
        Object obj2 = fcyl.a;
        int i2 = bzweVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(obj);
                return cbcw.i();
            }
            if (i2 == 2) {
                fctl.b(obj);
                return cbcw.i();
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return cbcw.i();
                }
                instant = (Instant) bzweVar.b;
                byjbVar2 = (byjb) bzweVar.a;
                fctl.b(obj);
                if (byjbVar2.f) {
                    instant.getClass();
                    bzweVar.a = null;
                    bzweVar.b = null;
                    bzweVar.f = null;
                    bzweVar.e = 5;
                }
                return cbcw.i();
            }
            Instant instant2 = bzweVar.f;
            byjb byjbVar4 = (byjb) bzweVar.b;
            aVar2 = (a) bzweVar.a;
            fctl.b(obj);
            instantF = instant2;
            byjbVar3 = byjbVar4;
            objC = obj;
            if (fdbq.f(((bzrp) objC).a, new qan())) {
                eiju eijuVarB = aVar2.cc().b(byjbVar3);
                bzweVar.a = byjbVar3;
                bzweVar.b = instantF;
                bzweVar.f = null;
                bzweVar.e = 4;
            }
            byjbVar2 = byjbVar3;
            instant = instantF;
            if (byjbVar2.f) {
            }
            return cbcw.i();
        }
        fctl.b(obj);
        byiy byiyVar = byjbVar3.i;
        if (byiyVar == null) {
            byiyVar = byiy.a;
        }
        int iB = byja.b(byiyVar.d);
        if (iB == 0 || iB != 2) {
            byiy byiyVar2 = byjbVar3.i;
            if (byiyVar2 == null) {
                byiyVar2 = byiy.a;
            }
            int iB2 = byja.b(byiyVar2.d);
            if (iB2 == 0 || iB2 != 3) {
                if (this.e.a()) {
                    boolean z = byjbVar3.j;
                    evvp evvpVar = byjbVar3.h;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    evvpVar.getClass();
                    if (z) {
                        long epochMilli = this.c.f().toEpochMilli() - evxd.d(evvpVar).toEpochMilli();
                        if (epochMilli > ((Number) cpyl.O.e()).longValue()) {
                            ekrw ekrwVarH = a.h();
                            ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/upload/CmsMediaUploadWorkItemProcessor", "shouldStopForegroundService", 193, "CmsMediaUploadWorkItemProcessor.kt")).s("Media backup has been running as a Foreground Service for %s ms, should move to a Background Service.", epochMilli);
                            eiju eijuVarA = aVar.cc().a();
                            bzweVar.e = 2;
                        }
                    }
                }
                instantF = this.c.f();
                cpyj cpyjVarA = cpyj.a(byjbVar3.d);
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleCmsMediaBackup");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/upload/CmsMediaUploadWorkItemProcessor", "processCmsWorkItem", 91, "CmsMediaUploadWorkItemProcessor.kt")).D("Uploading media of type = %s and Target ID = %s to CMS.", cpyjVarA, byjbVar3.e);
                pzn pznVar = new pzn();
                pznVar.g("account_id_key", byjbVar3.c);
                pznVar.g("media_upload_type_key", byjbVar3.d);
                pznVar.e("target_id_key", byjbVar3.e);
                pznVar.f("is_initial_sync", byjbVar3.f);
                pznVar.g("attempt_count_key", byjbVar3.g);
                eiju eijuVarB2 = aVar.ce().b(pznVar.a());
                eijuVarB2.getClass();
                aVar2 = aVar;
                bzweVar.a = aVar2;
                bzweVar.b = byjbVar3;
                bzweVar.f = instantF;
                bzweVar.e = 3;
                objC = fdxs.c(eijuVarB2, bzweVar);
                if (objC != obj2) {
                    if (fdbq.f(((bzrp) objC).a, new qan())) {
                    }
                    byjbVar2 = byjbVar3;
                    instant = instantF;
                    if (byjbVar2.f) {
                    }
                    return cbcw.i();
                }
            }
            return obj2;
        }
        bzweVar.e = 1;
    }
}
