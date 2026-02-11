package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csfj implements ehwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplateFetcherSynclet");
    private final fcsu b;
    private final fcsu c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csfj(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new csfi(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #0 {all -> 0x0155, blocks: (B:50:0x0118, B:52:0x011c, B:58:0x0137, B:43:0x00c9, B:45:0x00e6, B:48:0x0104, B:34:0x007f, B:36:0x0090, B:39:0x00ae), top: B:70:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0137 A[Catch: all -> 0x0155, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0155, blocks: (B:50:0x0118, B:52:0x011c, B:58:0x0137, B:43:0x00c9, B:45:0x00e6, B:48:0x0104, B:34:0x007f, B:36:0x0090, B:39:0x00ae), top: B:70:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        csfh csfhVar;
        eieu eieuVarH;
        String str;
        ezba ezbaVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof csfh) {
            csfhVar = (csfh) fcxyVar;
            int i = csfhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfhVar.c = i - Integer.MIN_VALUE;
            } else {
                csfhVar = new csfh(this, fcxyVar);
            }
        }
        Object objA = csfhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csfhVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                String str2 = csfhVar.d;
                eieu eieuVar2 = csfhVar.e;
                try {
                    fctl.b(objA);
                    str = str2;
                    eieuVarH = eieuVar2;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVarH = eieuVar2;
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eieuVar = csfhVar.e;
                    try {
                        fctl.b(objA);
                        fctx fctxVar = fctx.a;
                        fczl.a(eieuVar, null);
                        return fctxVar;
                    } catch (Throwable th3) {
                        th = th3;
                        eieuVarH = eieuVar;
                        th = th;
                        throw th;
                    }
                }
                String str3 = csfhVar.d;
                eieu eieuVar3 = csfhVar.e;
                try {
                    fctl.b(objA);
                    str = str3;
                    eieuVarH = eieuVar3;
                    ezbaVar = (ezba) objA;
                    if (ezbaVar != null) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplateFetcherSynclet", "refreshFromMddIfNewerAlreadyDownloaded", 68, "TemplateFetcherSynclet.kt")).t("couldn't get templates for %s", str);
                        fczl.a(eieuVarH, null);
                        return fctx.a;
                    }
                    csgc csgcVar = (csgc) this.b.b();
                    csfhVar.e = eieuVarH;
                    csfhVar.d = null;
                    csfhVar.c = 3;
                    if (csgcVar.c(ezbaVar, csfhVar) != fcylVar) {
                        eieuVar = eieuVarH;
                        fctx fctxVar2 = fctx.a;
                        fczl.a(eieuVar, null);
                        return fctxVar2;
                    }
                    return fcylVar;
                } catch (Throwable th4) {
                    th = th4;
                    eieuVarH = eieuVar3;
                }
            }
            try {
                throw th;
            } catch (Throwable th5) {
                fczl.a(eieuVarH, th);
                throw th5;
            }
        }
        fctl.b(objA);
        if (!eicg.b(csfhVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieuVarH = eiiy.h("TemplateFetcherSynclet#refreshFromMddIfNewerAlreadyDownloaded");
        try {
            String str4 = (String) csfa.d.e();
            str4.getClass();
            if (str4.length() == 0) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplateFetcherSynclet", "refreshFromMddIfNewerAlreadyDownloaded", 52, "TemplateFetcherSynclet.kt")).q("skipping, no target file");
                fctx fctxVar3 = fctx.a;
                fczl.a(eieuVarH, null);
                return fctxVar3;
            }
            csgc csgcVar2 = (csgc) this.b.b();
            csfhVar.e = eieuVarH;
            csfhVar.d = str4;
            csfhVar.c = 1;
            Object objD = csgcVar2.d(csfhVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
            str = str4;
            objA = objD;
        } catch (Throwable th6) {
            th = th6;
            th = th;
            throw th;
        }
        str.getClass();
        if (((String) objA).compareTo((String) fcva.N(fdgn.S(str, new String[]{"."}, 0, 6))) >= 0) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplateFetcherSynclet", "refreshFromMddIfNewerAlreadyDownloaded", 58, "TemplateFetcherSynclet.kt")).q("skipping, latest version already available");
            fctx fctxVar4 = fctx.a;
            fczl.a(eieuVarH, null);
            return fctxVar4;
        }
        csfs csfsVar = (csfs) this.c.b();
        csfhVar.e = eieuVarH;
        csfhVar.d = str;
        csfhVar.c = 2;
        objA = csfsVar.a(csfhVar);
        if (objA != fcylVar) {
            ezbaVar = (ezba) objA;
            if (ezbaVar != null) {
            }
        }
        return fcylVar;
    }
}
