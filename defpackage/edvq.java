package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edvq implements edvw {
    private static final ekrg a = ekrg.c("com/google/android/libraries/user/profile/quickeditor/api/tiktok/TikTokAccountInfoLoader");
    private final egyt b;
    private final egbf c;
    private final egej d;
    private final edvw e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edvq(egyt egytVar, egbf egbfVar, egej egejVar, edvw edvwVar) {
        egytVar.getClass();
        egbfVar.getClass();
        egejVar.getClass();
        this.b = egytVar;
        this.c = egbfVar;
        this.d = egejVar;
        this.e = edvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[Catch: Exception -> 0x004b, TryCatch #0 {Exception -> 0x004b, blocks: (B:34:0x0083, B:35:0x008c, B:37:0x0092, B:41:0x00a5, B:43:0x00a9, B:23:0x0047, B:31:0x0062, B:28:0x0050), top: B:59:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9 A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:34:0x0083, B:35:0x008c, B:37:0x0092, B:41:0x00a5, B:43:0x00a9, B:23:0x0047, B:31:0x0062, B:28:0x0050), top: B:59:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0 A[PHI: r10
      0x00d0: PHI (r10v8 java.lang.String) = (r10v7 java.lang.String), (r10v13 java.lang.String) binds: [B:46:0x00b0, B:42:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.edvw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        edvp edvpVar;
        String str2;
        Exception e;
        egbs egbsVarB;
        Object obj;
        Object objC;
        Iterator it;
        Object next;
        egbe egbeVar;
        if (fcxyVar instanceof edvp) {
            edvpVar = (edvp) fcxyVar;
            int i = edvpVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                edvpVar.d = i - Integer.MIN_VALUE;
            } else {
                edvpVar = new edvp(this, fcxyVar);
            }
        }
        Object objC2 = edvpVar.b;
        Object obj2 = fcyl.a;
        int i2 = edvpVar.d;
        try {
        } catch (Exception e2) {
            str2 = str;
            e = e2;
        }
        if (i2 == 0) {
            fctl.b(objC2);
            ListenableFuture listenableFutureC = this.d.c(str);
            edvpVar.e = str;
            edvpVar.d = 1;
            objC2 = fdxs.c(listenableFutureC, edvpVar);
            if (objC2 == obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC2);
                return objC2;
            }
            Object obj3 = edvpVar.a;
            str2 = edvpVar.e;
            try {
                fctl.b(objC2);
                obj = obj3;
                str = str2;
                objC = objC2;
                List list = (List) objC;
                list.getClass();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (fdbq.f(((egbe) next).a(), obj)) {
                        break;
                    }
                }
                egbeVar = (egbe) next;
            } catch (Exception e3) {
                e = e3;
                ((ekrd) ((ekrd) a.h()).g(e).h("com/google/android/libraries/user/profile/quickeditor/api/tiktok/TikTokAccountInfoLoader", "load", 34, "TikTokAccountInfoLoader.kt")).q("TikTok account info load failed");
                str = str2;
                if (egbsVarB == null) {
                }
            }
            egbsVarB = egbeVar == null ? egbeVar.b() : null;
            if (egbsVarB == null) {
                edvw edvwVar = this.e;
                edvpVar.e = null;
                edvpVar.a = null;
                edvpVar.d = 3;
                Object objA = edvwVar.a(str, edvpVar);
                return objA == obj2 ? obj2 : objA;
            }
            String str3 = egbsVarB.d;
            if (str3 == null) {
                throw new IllegalArgumentException("TikTok account missing name");
            }
            egjt egjtVar = new egjt(egbsVarB);
            String str4 = egbsVarB.h;
            str4.getClass();
            return new edvv(str, str3, egjtVar, fdgn.H(str4));
        }
        str = edvpVar.e;
        fctl.b(objC2);
        obj = (efwo) objC2;
        ListenableFuture listenableFutureA = this.b.a(this.c.b(), egzr.DONT_CARE);
        listenableFutureA.getClass();
        edvpVar.e = str;
        edvpVar.a = obj;
        edvpVar.d = 2;
        objC = fdxs.c(listenableFutureA, edvpVar);
        if (objC == obj2) {
        }
        List list2 = (List) objC;
        list2.getClass();
        it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        egbeVar = (egbe) next;
        if (egbeVar == null) {
        }
        if (egbsVarB == null) {
        }
    }
}
