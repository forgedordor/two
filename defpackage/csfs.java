package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csfs {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesFetcher");
    public final fcsu a;
    private final fcsu c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csfs(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.c = fcsuVar;
        this.a = fcsuVar2;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019c A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #13 {all -> 0x003f, blocks: (B:14:0x003a, B:85:0x0198, B:87:0x019c), top: B:112:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        csfq csfqVar;
        eieu eieuVar;
        Throwable th;
        eieu eieuVarH;
        String str;
        eieu eieuVar2;
        eieu eieuVarH2;
        String str2;
        Throwable th2;
        eieu eieuVar3;
        if (fcxyVar instanceof csfq) {
            csfqVar = (csfq) fcxyVar;
            int i = csfqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfqVar.c = i - Integer.MIN_VALUE;
            } else {
                csfqVar = new csfq(this, fcxyVar);
            }
        }
        Object objC = csfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csfqVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (!((Boolean) csfa.a.e()).booleanValue()) {
                    ekrw ekrwVarE = b.e();
                    ekrwVarE.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesFetcher", "fetchLatest", 35, "TemplatesFetcher.kt")).q("skipping fetch latest templates, disabled by flag");
                    return null;
                }
                if (!eicg.b(csfqVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("TemplatesFetcher#fetchLatest");
                str = (String) csfa.d.e();
                try {
                    if (!eicg.b(csfqVar.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieuVarH2 = eiiy.h("TemplatesFetcher#prefetchAllFileGroups");
                    try {
                        ListenableFuture listenableFutureE = ((ejly) this.c.b()).e();
                        csfqVar.e = eieuVarH;
                        csfqVar.d = str;
                        csfqVar.f = eieuVarH2;
                        csfqVar.c = 1;
                        objC = fdxs.c(listenableFutureE, csfqVar);
                        if (objC == fcylVar) {
                        }
                        return fcylVar;
                    } catch (Throwable th3) {
                        th2 = th3;
                        str2 = str;
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    eieuVar2 = eieuVarH;
                    str2 = str;
                    if (!(e instanceof IOException)) {
                    }
                    fczl.a(eieuVar2, null);
                    return null;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    String str3 = csfqVar.d;
                    eieuVar3 = csfqVar.e;
                    try {
                        try {
                            fctl.b(objC);
                            str = str3;
                        } catch (Exception e2) {
                            e = e2;
                            str2 = str3;
                            eieuVar2 = eieuVar3;
                        }
                        try {
                            Closeable closeable = (Closeable) objC;
                            try {
                                InputStream inputStream = (InputStream) closeable;
                                inputStream.getClass();
                                byte[] bArrA = fczk.a(inputStream);
                                fczl.a(closeable, null);
                                fcyh fcyhVarA = eicg.a(this.d.hE());
                                csfr csfrVar = new csfr(null, this, bArrA);
                                csfqVar.e = eieuVar3;
                                csfqVar.d = str;
                                csfqVar.c = 3;
                                objC = fdin.a(fcyhVarA, csfrVar, csfqVar);
                                if (objC != fcylVar) {
                                    eieuVar2 = eieuVar3;
                                    fczl.a(eieuVar2, null);
                                    return objC;
                                }
                                return fcylVar;
                            } finally {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            eieuVar2 = eieuVar3;
                            str2 = str;
                            if (!(e instanceof IOException)) {
                            }
                            fczl.a(eieuVar2, null);
                            return null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        eieuVar = eieuVar3;
                        throw th;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = csfqVar.d;
                    eieuVar2 = csfqVar.e;
                    try {
                        try {
                            fctl.b(objC);
                            fczl.a(eieuVar2, null);
                            return objC;
                        } catch (Exception e4) {
                            e = e4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        eieuVar = eieuVar2;
                        th = th;
                        try {
                            throw th;
                        } finally {
                            fczl.a(eieuVar, th);
                        }
                    }
                }
                if (!(e instanceof IOException)) {
                    ekrd ekrdVarA = b.a(Level.WARNING);
                    ekrdVarA.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrdVarA.g(e).h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesFetcher", "fetchLatest", 63, "TemplatesFetcher.kt")).t("failed fetching spam templates %s", str2);
                }
                fczl.a(eieuVar2, null);
                return null;
            }
            eieuVarH2 = csfqVar.f;
            String str4 = csfqVar.d;
            eieuVarH = csfqVar.e;
            try {
                fctl.b(objC);
                str = str4;
            } catch (Throwable th6) {
                th2 = th6;
                str2 = str4;
                try {
                    throw th;
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Exception e5) {
                        e = e5;
                        eieuVar2 = eieuVarH;
                    }
                }
            }
            fczl.a(eieuVarH2, null);
            ejly ejlyVar = (ejly) this.c.b();
            str.getClass();
            ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
            ejgzVar.getClass();
            ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
            ejhbVar.getClass();
            ejhd.c(str, ejhbVar);
            Object objE = csfa.e.e();
            objE.getClass();
            ejhd.b((String) objE, ejhbVar);
            ejgy.b(ejhd.a(ejhbVar), ejgzVar);
            fcyh fcyhVarB = auus.b(ejlyVar.c(ejgy.a(ejgzVar)), this.d);
            csfqVar.e = eieuVarH;
            csfqVar.d = str;
            csfqVar.f = null;
            csfqVar.c = 2;
            objC = ((fdme) fcyhVarB).hJ(csfqVar);
            if (objC != fcylVar) {
                eieuVar3 = eieuVarH;
                Closeable closeable2 = (Closeable) objC;
                InputStream inputStream2 = (InputStream) closeable2;
                inputStream2.getClass();
                byte[] bArrA2 = fczk.a(inputStream2);
                fczl.a(closeable2, null);
                fcyh fcyhVarA2 = eicg.a(this.d.hE());
                csfr csfrVar2 = new csfr(null, this, bArrA2);
                csfqVar.e = eieuVar3;
                csfqVar.d = str;
                csfqVar.c = 3;
                objC = fdin.a(fcyhVarA2, csfrVar2, csfqVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
