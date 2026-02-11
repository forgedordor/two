package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfiq implements cfho {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/net/handler/bindhandler/GaiaDittoBindSessionStateListener");
    public final ceov a;
    public final Object b;
    private final efwo d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfiq(efwo efwoVar, ceov ceovVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar3.getClass();
        this.d = efwoVar;
        this.a = ceovVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.b = new Object();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfho
    public final void a() {
        ceov ceovVar = this.a;
        ceovVar.b(this.b);
        ceovVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfho
    public final void b() {
        Object objB = this.g.b();
        objB.getClass();
        auvh.i(auvw.c((fdjx) objB, fcyi.a, fdjz.a, new cfip(this, null)), new Consumer() { // from class: cfin
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (bool.booleanValue()) {
                    cfiq cfiqVar = this.a;
                    ceov ceovVar = cfiqVar.a;
                    ceovVar.g(null);
                    ceovVar.f(cfiqVar.b);
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) {
        cfio cfioVar;
        if (fcxyVar instanceof cfio) {
            cfioVar = (cfio) fcxyVar;
            int i = cfioVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfioVar.c = i - Integer.MIN_VALUE;
            } else {
                cfioVar = new cfio(this, fcxyVar);
            }
        }
        Object objC = cfioVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfioVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureC = ((egbf) this.e.b()).c(this.d);
                cfioVar.c = 1;
                objC = fdxs.c(listenableFutureC, cfioVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            egbe egbeVar = (egbe) objC;
            String str = fdbq.f(egbeVar.b().k, "pseudonymous") ? null : egbeVar.b().g;
            if (str != null && str.length() != 0) {
                return Boolean.valueOf(((bvkr) this.f.b()).p(Optional.of(str)));
            }
            return false;
        } catch (Throwable th) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/net/handler/bindhandler/GaiaDittoBindSessionStateListener", "checkIfGaiaPairingExists", 83, "GaiaDittoBindSessionStateListener.kt")).q("Not able to check if any active Gaia paired device");
            return false;
        }
    }
}
