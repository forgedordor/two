package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvct {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dvcu dvcuVar, fcxy fcxyVar) throws Throwable {
        dvcr dvcrVar;
        Executor executor;
        Object objC;
        dvcu dvcuVar2;
        afp afpVar;
        if (fcxyVar instanceof dvcr) {
            dvcrVar = (dvcr) fcxyVar;
            int i = dvcrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dvcrVar.d = i - Integer.MIN_VALUE;
            } else {
                dvcrVar = new dvcr(this, fcxyVar);
            }
        }
        Object objC2 = dvcrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dvcrVar.d;
        if (i2 == 0) {
            fctl.b(objC2);
            executor = dvcuVar.c;
            aic aicVar = new aic(dvcuVar.a, dvcuVar.b);
            aicVar.b(executor);
            ListenableFuture listenableFutureA = aie.a(aicVar.a());
            dvcrVar.e = dvcuVar;
            dvcrVar.a = executor;
            dvcrVar.d = 1;
            objC = fdxs.c(listenableFutureA, dvcrVar);
            if (objC != fcylVar) {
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
            afpVar = (afp) dvcrVar.a;
            dvcuVar2 = dvcrVar.e;
            fctl.b(objC2);
            afp afpVar2 = (afp) objC2;
            dvbr dvbrVar = dvca.a;
            afpVar.getClass();
            afpVar2.getClass();
            dvcrVar.e = null;
            dvcrVar.a = null;
            dvcrVar.d = 3;
            Executor executor2 = dvcuVar2.c;
            Object objA = dvbrVar.a(afpVar, afpVar2, dvcuVar2.d, dvcrVar);
            return objA != fcylVar ? fcylVar : objA;
        }
        Executor executor3 = (Executor) dvcrVar.a;
        dvcu dvcuVar3 = dvcrVar.e;
        fctl.b(objC2);
        executor = executor3;
        dvcuVar = dvcuVar3;
        objC = objC2;
        afp afpVar3 = (afp) objC;
        aia aiaVarF = afpVar3.f();
        if (!aiaVarF.a("LIST_FILTER_QUERY_LANGUAGE") || !aiaVarF.a("VERBATIM_SEARCH")) {
            afpVar3.getClass();
            Executor executor4 = dvcuVar.c;
            return new dvbp(afpVar3);
        }
        Context context = dvcuVar.a;
        String str = dvcuVar.b;
        aic aicVar2 = new aic(context, "__G3_TS__google_messages_app_search_platform_db");
        aicVar2.b(executor);
        ListenableFuture listenableFutureA2 = aie.a(aicVar2.a());
        dvcrVar.e = dvcuVar;
        dvcrVar.a = afpVar3;
        dvcrVar.d = 2;
        objC2 = fdxs.c(listenableFutureA2, dvcrVar);
        if (objC2 != fcylVar) {
            dvcuVar2 = dvcuVar;
            afpVar = afpVar3;
            afp afpVar22 = (afp) objC2;
            dvbr dvbrVar2 = dvca.a;
            afpVar.getClass();
            afpVar22.getClass();
            dvcrVar.e = null;
            dvcrVar.a = null;
            dvcrVar.d = 3;
            Executor executor22 = dvcuVar2.c;
            Object objA2 = dvbrVar2.a(afpVar, afpVar22, dvcuVar2.d, dvcrVar);
            if (objA2 != fcylVar) {
            }
        }
    }
}
