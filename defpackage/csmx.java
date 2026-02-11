package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csmx implements csms {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/spam/spatula/datastore/SpatulaAccountDataServiceImpl");
    public final fcsu a;
    private final fdjx c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csmx(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.c = fdjxVar;
        this.a = fcsuVar;
        this.d = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[Catch: all -> 0x002f, TryCatch #3 {all -> 0x002f, blocks: (B:13:0x002b, B:33:0x008c, B:34:0x0095, B:36:0x009b, B:38:0x00a8), top: B:59:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        csmt csmtVar;
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        Integer num;
        Iterator it;
        Object next;
        if (fcxyVar instanceof csmt) {
            csmtVar = (csmt) fcxyVar;
            int i = csmtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csmtVar.c = i - Integer.MIN_VALUE;
            } else {
                csmtVar = new csmt(this, fcxyVar);
            }
        }
        Object obj = csmtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csmtVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(csmtVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("SpatulaAccountDataServiceImpl.getActiveUser");
            try {
                fcyh fcyhVarHE = this.c.hE();
                csmu csmuVar = new csmu(this, null);
                csmtVar.e = eieuVarH;
                csmtVar.c = 1;
                Object objA = eicj.a(fcyhVarHE, csmuVar, csmtVar);
                if (objA != fcylVar) {
                    eieuVar2 = eieuVarH;
                    obj = objA;
                }
                return fcylVar;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = csmtVar.d;
            eieuVar = csmtVar.e;
            try {
                fctl.b(obj);
                obj.getClass();
                it = ((Iterable) obj).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = it.next();
                        int iA = ((efwo) next).a();
                        if (num != null && iA == num.intValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                fczl.a(eieuVar, null);
                return next;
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
        eieuVar2 = csmtVar.e;
        try {
            fctl.b(obj);
        } catch (Throwable th5) {
            th = th5;
            eieuVar = eieuVar2;
            throw th;
        }
        Integer num2 = (Integer) obj;
        ListenableFuture listenableFutureE = ((egbf) this.d.b()).e();
        csmtVar.e = eieuVar2;
        csmtVar.d = num2;
        csmtVar.c = 2;
        Object objC = fdxs.c(listenableFutureE, csmtVar);
        if (objC != fcylVar) {
            num = num2;
            obj = objC;
            eieuVar = eieuVar2;
            obj.getClass();
            it = ((Iterable) obj).iterator();
            while (true) {
                if (!it.hasNext()) {
                }
            }
            fczl.a(eieuVar, null);
            return next;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csms
    public final void b(efwo efwoVar) {
        auvw.k(this.c, null, null, new csmw(this, efwoVar, null), 3);
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/spatula/datastore/SpatulaAccountDataServiceImpl", "setActiveUser", 61, "SpatulaAccountDataServiceImpl.kt")).r("Setting active user to AccountId=%s", efwoVar.a());
    }
}
