package defpackage;

import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daut implements dauj {
    public static final egyj a = new egyb("WELCOME_FLOW_V1_DATA");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl");
    public final fdjx c;
    public final efwo d;
    public final ea e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daut(fdjx fdjxVar, efwo efwoVar, ea eaVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9) {
        fdjxVar.getClass();
        efwoVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar9.getClass();
        this.c = fdjxVar;
        this.d = efwoVar;
        this.e = eaVar;
        this.f = fcsuVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.n = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fcsuVar8;
        this.k = fcsuVar9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dauj
    public final void a(Callable callable) {
        ((ehbb) this.l.b()).g(R.id.welcome_flow_v1_launch_local_subscription, new daup(this), new daus(callable, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dauq dauqVar;
        if (fcxyVar instanceof dauq) {
            dauqVar = (dauq) fcxyVar;
            int i = dauqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dauqVar.c = i - Integer.MIN_VALUE;
            } else {
                dauqVar = new dauq(this, fcxyVar);
            }
        }
        Object objC = dauqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dauqVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = ((egyt) this.n.b()).a(((egbf) this.m.b()).b(), egzr.FEW_SECONDS);
            listenableFutureA.getClass();
            dauqVar.c = 1;
            objC = fdxs.c(listenableFutureA, dauqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (fdbq.f(((egbe) it.next()).b().k, "google")) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        daur daurVar;
        if (fcxyVar instanceof daur) {
            daurVar = (daur) fcxyVar;
            int i = daurVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daurVar.c = i - Integer.MIN_VALUE;
            } else {
                daurVar = new daur(this, fcxyVar);
            }
        }
        Object objC = daurVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = daurVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureC = ((egbf) this.m.b()).c(this.d);
            daurVar.c = 1;
            objC = fdxs.c(listenableFutureC, daurVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(fdbq.f(((egbe) objC).b().k, "pseudonymous"));
    }
}
