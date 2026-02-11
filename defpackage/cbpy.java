package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbpy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/ditto/DittoMapiAdapter");
    public final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbpy(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v19, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (r14 != r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Conversation conversation, epes epesVar, fcxy fcxyVar) throws Throwable {
        cbpx cbpxVar;
        Conversation conversation2;
        Conversation conversation3;
        aoer aoerVar;
        aoer aoerVarH;
        if (fcxyVar instanceof cbpx) {
            cbpxVar = (cbpx) fcxyVar;
            int i = cbpxVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpxVar.e = i - Integer.MIN_VALUE;
            } else {
                cbpxVar = new cbpx(this, fcxyVar);
            }
        }
        Object objA = cbpxVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cbpxVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            cfkt cfktVar = (cfkt) this.c.b();
            cbpxVar.a = conversation;
            cbpxVar.e = 1;
            objA = cfktVar.a(epesVar, cbpxVar);
            conversation2 = conversation;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = cbpxVar.a;
            fctl.b(objA);
            conversation2 = obj;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleDitto");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/ditto/DittoMapiAdapter", "setActiveSelfIdentity", 72, "DittoMapiAdapter.kt")).q("Failed to set active self identity.");
                }
                objA.getClass();
                return objA;
            }
            Object obj2 = cbpxVar.b;
            Object obj3 = cbpxVar.a;
            fctl.b(objA);
            aoerVar = obj2;
            conversation3 = obj3;
            aoerVarH = ((ajlk) objA).h();
            if (!fdbq.f(aoerVarH == null ? aoerVarH.h() : null, aoerVar.h())) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/ditto/DittoMapiAdapter", "setActiveSelfIdentity", 79, "DittoMapiAdapter.kt")).q("Not setting active self identity as this self identity is already the active one.");
                return true;
            }
            eiju eijuVarX = ((ajln) this.b.b()).x(conversation3.d(), aoerVar);
            eijuVarX.getClass();
            cbpxVar.a = null;
            cbpxVar.b = null;
            cbpxVar.e = 3;
            objA = fdxs.c(eijuVarX, cbpxVar);
        }
        aoer aoerVar2 = (aoer) objA;
        if (aoerVar2 == null) {
            throw new IllegalStateException("Subscription ID is not valid.");
        }
        eiju eijuVarB = conversation2.h().b();
        eijuVarB.getClass();
        cbpxVar.a = conversation2;
        cbpxVar.b = aoerVar2;
        cbpxVar.e = 2;
        objA = fdxs.c(eijuVarB, cbpxVar);
        if (objA != fcylVar) {
            conversation3 = conversation2;
            aoerVar = aoerVar2;
            aoerVarH = ((ajlk) objA).h();
            if (!fdbq.f(aoerVarH == null ? aoerVarH.h() : null, aoerVar.h())) {
            }
        }
        return fcylVar;
    }
}
