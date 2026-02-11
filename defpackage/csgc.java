package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csgc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore");
    public final ecjh b;
    public final AtomicReference c;
    private final eosd d;
    private final fcyh e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csgc(ecjh ecjhVar, eosd eosdVar, fcyh fcyhVar) {
        ecjhVar.getClass();
        eosdVar.getClass();
        fcyhVar.getClass();
        this.b = ecjhVar;
        this.d = eosdVar;
        this.e = fcyhVar;
        this.c = new AtomicReference(csfo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        csfw csfwVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof csfw) {
            csfwVar = (csfw) fcxyVar;
            int i = csfwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfwVar.c = i - Integer.MIN_VALUE;
            } else {
                csfwVar = new csfw(this, fcxyVar);
            }
        }
        Object obj = csfwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csfwVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csfwVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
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
        if (!eicg.b(csfwVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("TemplatesStore#current");
        try {
            csfp csfpVar = (csfp) this.c.get();
            if (csfpVar instanceof csfn) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore", "current$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_util_spam_fuzzymatching_templates_store_AUTO_DEPS_ORIGINAL", 76, "TemplatesStore.kt")).t("cache hit! returning templates at version %s", ((csfn) csfpVar).a);
                fczl.a(eieuVarH, null);
                return csfpVar;
            }
            fcyh fcyhVar = this.e;
            csfx csfxVar = new csfx(this, null);
            csfwVar.d = eieuVarH;
            csfwVar.c = 1;
            Object objA = fdin.a(fcyhVar, csfxVar, csfwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarH;
            obj = objA;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        csfy csfyVar;
        if (fcxyVar instanceof csfy) {
            csfyVar = (csfy) fcxyVar;
            int i = csfyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfyVar.c = i - Integer.MIN_VALUE;
            } else {
                csfyVar = new csfy(this, fcxyVar);
            }
        }
        Object objA = csfyVar.a;
        Object obj = fcyl.a;
        int i2 = csfyVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            csfyVar.c = 1;
            objA = a(csfyVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((csfn) objA).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(final ezba ezbaVar, fcxy fcxyVar) throws Throwable {
        csfz csfzVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof csfz) {
            csfzVar = (csfz) fcxyVar;
            int i = csfzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfzVar.c = i - Integer.MIN_VALUE;
            } else {
                csfzVar = new csfz(this, fcxyVar);
            }
        }
        Object obj = csfzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csfzVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(csfzVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("TemplatesStore#updateTemplates");
            try {
                ecjh ecjhVar = this.b;
                final fdap fdapVar = new fdap() { // from class: csfu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ezba ezbaVar2 = (ezba) obj2;
                        String str = ezbaVar2.b;
                        str.getClass();
                        ezba ezbaVar3 = ezbaVar;
                        String str2 = ezbaVar3.b;
                        str2.getClass();
                        if (str.compareTo(str2) > 0) {
                            ekrw ekrwVarH = csgc.a.h();
                            ekrwVarH.X(eksq.a, "BugleSpam");
                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore", "updateTemplates$lambda$2$lambda$0", 51, "TemplatesStore.kt")).D("ignoring the new spam templates, current %s, new %s. Version too old", str, str2);
                            return ezbaVar2;
                        }
                        ekrw ekrwVarH2 = csgc.a.h();
                        ekrwVarH2.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore", "updateTemplates$lambda$2$lambda$0", 60, "TemplatesStore.kt")).D("replacing spam templates from version %s to %s", str, str2);
                        return ezbaVar3;
                    }
                };
                ListenableFuture listenableFutureB = ecjhVar.b(new ejvr() { // from class: csfv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        return fdapVar.invoke(obj2);
                    }
                }, this.d);
                csfzVar.d = eieuVarH;
                csfzVar.c = 1;
                if (fdxs.c(listenableFutureB, csfzVar) == fcylVar) {
                    return fcylVar;
                }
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
            eieuVar = csfzVar.d;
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
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TemplatesStore", "updateTemplates", 67, "TemplatesStore.kt")).q("invalidating the spam templates cache");
        this.c.set(csfo.a);
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        csga csgaVar;
        if (fcxyVar instanceof csga) {
            csgaVar = (csga) fcxyVar;
            int i = csgaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csgaVar.c = i - Integer.MIN_VALUE;
            } else {
                csgaVar = new csga(this, fcxyVar);
            }
        }
        Object objA = csgaVar.a;
        Object obj = fcyl.a;
        int i2 = csgaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            csgaVar.c = 1;
            objA = a(csgaVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((csfn) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        csgb csgbVar;
        if (fcxyVar instanceof csgb) {
            csgbVar = (csgb) fcxyVar;
            int i = csgbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csgbVar.c = i - Integer.MIN_VALUE;
            } else {
                csgbVar = new csgb(this, fcxyVar);
            }
        }
        Object objA = csgbVar.a;
        Object obj = fcyl.a;
        int i2 = csgbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            csgbVar.c = 1;
            objA = a(csgbVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((csfn) objA).c;
    }
}
