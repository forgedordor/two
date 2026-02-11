package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dngx {
    private static final ekrg a = ekrg.c("com/google/android/libraries/compose/core/mdd/MddUtil");
    private final dtsl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dngx(dtsl dtslVar) {
        dtslVar.getClass();
        this.b = dtslVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, dtpd dtpdVar, fcxy fcxyVar) throws Throwable {
        dngv dngvVar;
        dtpd dtpdVar2;
        if (fcxyVar instanceof dngv) {
            dngvVar = (dngv) fcxyVar;
            int i = dngvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dngvVar.d = i - Integer.MIN_VALUE;
            } else {
                dngvVar = new dngv(this, fcxyVar);
            }
        }
        Object objC = dngvVar.b;
        Object obj = fcyl.a;
        int i2 = dngvVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            dtsl dtslVar = this.b;
            dtpz dtpzVarF = dtqa.f();
            dtpzVarF.b(str);
            ListenableFuture listenableFutureE = dtslVar.e(dtpzVarF.a());
            listenableFutureE.getClass();
            dngvVar.e = str;
            dngvVar.a = dtpdVar;
            dngvVar.d = 1;
            objC = fdxs.c(listenableFutureE, dngvVar);
            dtpdVar2 = dtpdVar;
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        Object obj2 = dngvVar.a;
        str = dngvVar.e;
        fctl.b(objC);
        dtpdVar2 = obj2;
        dtma dtmaVar = (dtma) objC;
        if (dtmaVar != null) {
            return dtmaVar;
        }
        dngvVar.e = null;
        dngvVar.a = null;
        dngvVar.d = 2;
        Object objB = b(str, dtpdVar2, dngvVar);
        return objB == obj ? obj : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r8 != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, dtpd dtpdVar, fcxy fcxyVar) throws Throwable {
        dngw dngwVar;
        if (fcxyVar instanceof dngw) {
            dngwVar = (dngw) fcxyVar;
            int i = dngwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dngwVar.c = i - Integer.MIN_VALUE;
            } else {
                dngwVar = new dngw(this, fcxyVar);
            }
        }
        Object objC = dngwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dngwVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureA = dtpdVar.a(this.b);
                listenableFutureA.getClass();
                dngwVar.d = str;
                dngwVar.c = 1;
                if (fdxs.c(listenableFutureA, dngwVar) == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = dngwVar.d;
                fctl.b(objC);
                return (dtma) objC;
            }
            str = dngwVar.d;
            fctl.b(objC);
            dngwVar.d = str;
            dngwVar.c = 2;
            dtsl dtslVar = this.b;
            dtoy dtoyVarN = dtoz.n();
            dtoyVarN.c(str);
            dtoyVarN.b(dtnd.a);
            objC = fdxs.c(dtslVar.c(dtoyVarN.a()), dngwVar);
        } catch (dtox e) {
            if (e.a == dtow.GROUP_NOT_FOUND_ERROR) {
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/libraries/compose/core/mdd/MddUtil", "tryDownloadFileGroup", 34, "MddUtil.kt")).t("No such file group exists: %s.", str);
                return null;
            }
            ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/libraries/compose/core/mdd/MddUtil", "tryDownloadFileGroup", 40, "MddUtil.kt")).t("Download failed for file group: %s.", str);
            return null;
        }
    }
}
