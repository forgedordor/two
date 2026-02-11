package defpackage;

import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwnn extends cayv {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler");
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fdjx h;
    private final fcyh i;
    private final fcyh j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwnn(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2) {
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.a = fcsuVar3;
        this.b = fcsuVar4;
        this.c = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fdjxVar;
        this.i = fcyhVar;
        this.j = fcyhVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Instant o() {
        Instant instantF = ((cogw) this.e.b()).f();
        instantF.getClass();
        return instantF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("FtdDataCleanUpWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = bwne.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        bwne bwneVar = (bwne) evuhVar;
        bwneVar.getClass();
        return auvw.c(this.h, fcyi.a, fdjz.a, new bwnk(bwneVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        bwnf bwnfVar;
        if (fcxyVar instanceof bwnf) {
            bwnfVar = (bwnf) fcxyVar;
            int i = bwnfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnfVar.c = i - Integer.MIN_VALUE;
            } else {
                bwnfVar = new bwnf(this, fcxyVar);
            }
        }
        Object objA = bwnfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwnfVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarE = d.e();
            ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "cleanUpPendingDecryptedMessages", 154, "FtdDataCleanUpWorkHandler.kt")).q("Deleting old decrypted messages.");
            Instant instantF = ((cogw) this.e.b()).f();
            instantF.getClass();
            Instant instantMinus = instantF.minus(Duration.ofDays(((Number) bwbv.k.e()).intValue()));
            fcyh fcyhVar = this.i;
            bwng bwngVar = new bwng(this, instantMinus, null);
            bwnfVar.c = 1;
            objA = fdin.a(fcyhVar, bwngVar, bwnfVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        int iIntValue = ((Number) objA).intValue();
        if (iIntValue > 0) {
            ekrw ekrwVarH = d.h();
            ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "cleanUpPendingDecryptedMessages", 165, "FtdDataCleanUpWorkHandler.kt")).r("Deleted pending decrypted messages: %d.", iIntValue);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e6, code lost:
    
        if (r14 != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(aubq aubqVar, fcxy fcxyVar) throws Throwable {
        bwnh bwnhVar;
        if (fcxyVar instanceof bwnh) {
            bwnhVar = (bwnh) fcxyVar;
            int i = bwnhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnhVar.c = i - Integer.MIN_VALUE;
            } else {
                bwnhVar = new bwnh(this, fcxyVar);
            }
        }
        Object objA = bwnhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwnhVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (!bwbv.e() && !bwbv.f()) {
                    ekrw ekrwVarE = d.e();
                    ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "deleteOldOneTimeKeys", 95, "FtdDataCleanUpWorkHandler.kt")).q("FTD data clean up is disabled, skipping.");
                    return cbcw.i();
                }
                bwnhVar.d = aubqVar;
                bwnhVar.c = 1;
                objA = fdin.a(this.j, new bwni(this, aubqVar, null), bwnhVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                Integer num = (Integer) objA;
                ekrw ekrwVarH = d.h();
                ekrwVarH.X(eksq.a, "BugleE2eeEtouffee");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "deleteOldOneTimeKeys", 114, "FtdDataCleanUpWorkHandler.kt");
                num.getClass();
                ekrdVar.r("Removed OTK count: %d", num.intValue());
                return cbcw.i();
            }
            aubqVar = bwnhVar.d;
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                ekrw ekrwVarJ = d.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                ekrdVar2.X(cqnc.I, aubqVar.d);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "deleteOldOneTimeKeys", 103, "FtdDataCleanUpWorkHandler.kt")).q("Identity is not RCS enabled, can not delete OTK.");
                return cbcw.m();
            }
            eiju eijuVarB = ((bvut) this.f.b()).b(aubqVar.d, o().minus(Duration.ofDays(((Number) bwbv.i.e()).intValue())).toEpochMilli());
            bwnhVar.d = null;
            bwnhVar.c = 2;
            objA = fdxs.c(eijuVarB, bwnhVar);
        } catch (fbtf e) {
            ekrw ekrwVarJ2 = d.j();
            ekrwVarJ2.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "deleteOldOneTimeKeys", 117, "FtdDataCleanUpWorkHandler.kt")).q("Failed to delete outdated old time keys.");
            return cbcw.k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(bwne bwneVar, fcxy fcxyVar) throws Throwable {
        bwnj bwnjVar;
        aubq aubqVar;
        if (fcxyVar instanceof bwnj) {
            bwnjVar = (bwnj) fcxyVar;
            int i = bwnjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnjVar.c = i - Integer.MIN_VALUE;
            } else {
                bwnjVar = new bwnj(this, fcxyVar);
            }
        }
        Object obj = bwnjVar.a;
        Object obj2 = fcyl.a;
        int i2 = bwnjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            bwnjVar.d = bwneVar;
            bwnjVar.c = 1;
            if (k(bwnjVar) != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            bwneVar = bwnjVar.d;
            fctl.b(obj);
            aubqVar = bwneVar.c;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            bwnjVar.d = null;
            bwnjVar.c = 3;
            Object objL = l(aubqVar, bwnjVar);
            return objL != obj2 ? obj2 : objL;
        }
        bwneVar = bwnjVar.d;
        fctl.b(obj);
        bwnjVar.d = bwneVar;
        bwnjVar.c = 2;
        if (n(bwnjVar) != obj2) {
            aubqVar = bwneVar.c;
            if (aubqVar == null) {
            }
            aubqVar.getClass();
            bwnjVar.d = null;
            bwnjVar.c = 3;
            Object objL2 = l(aubqVar, bwnjVar);
            if (objL2 != obj2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(fcxy fcxyVar) throws Throwable {
        bwnl bwnlVar;
        if (fcxyVar instanceof bwnl) {
            bwnlVar = (bwnl) fcxyVar;
            int i = bwnlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnlVar.c = i - Integer.MIN_VALUE;
            } else {
                bwnlVar = new bwnl(this, fcxyVar);
            }
        }
        Object objA = bwnlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwnlVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarE = d.e();
            ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/ftd/FtdDataCleanUpWorkHandler", "removePendingMessageCutoff", 131, "FtdDataCleanUpWorkHandler.kt")).q("Removing pending message cutoff");
            long epochMilli = o().minus(Duration.ofDays(((Number) bwbv.j.e()).intValue())).toEpochMilli();
            fcyh fcyhVar = this.i;
            bwnm bwnmVar = new bwnm(this, epochMilli, null);
            bwnlVar.c = 1;
            objA = fdin.a(fcyhVar, bwnmVar, bwnlVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        int iIntValue = ((Number) objA).intValue();
        if (iIntValue > 0) {
            ((ains) this.g.b()).e("Bugle.Etouffee.OutdatedPendingMessages.Removed.Count", iIntValue);
        }
        return fctx.a;
    }
}
