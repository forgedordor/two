package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agaf implements agak {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation");
    private final afza b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agaf(afza afzaVar) {
        afzaVar.getClass();
        this.b = afzaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.agak
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, afzy afzyVar, afyz afyzVar, fcxy fcxyVar) throws Throwable {
        agae agaeVar;
        if (fcxyVar instanceof agae) {
            agaeVar = (agae) fcxyVar;
            int i2 = agaeVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                agaeVar.d = i2 - Integer.MIN_VALUE;
            } else {
                agaeVar = new agae(this, fcxyVar);
            }
        }
        Object objA = agaeVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = agaeVar.d;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(objA);
                    if (!(afyzVar instanceof afyy)) {
                        throw new IllegalStateException("DispatchedWithResultOperation can only be executed for targets with a result.");
                    }
                    if (this.c) {
                        ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation", "execute", 66, "DispatchedWithResultState.kt")).q("Previously resumed navigation, disregarding dispatched state.");
                        return fctx.a;
                    }
                    this.c = true;
                    if (!(afyzVar instanceof afyx)) {
                        throw new IllegalStateException("Navigation handler does not support resuming, failing navigation.");
                    }
                    ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation", "execute", 75, "DispatchedWithResultState.kt")).q("Resuming navigation.");
                    afzyVar.getClass();
                    agaeVar.a = i;
                    agaeVar.d = 1;
                    objA = ((afyx) afyzVar).a((afzx) afzyVar, agaeVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = agaeVar.a;
                    fctl.b(objA);
                }
                ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation", "execute", 91, "DispatchedWithResultState.kt")).q("Completing resumed navigation.");
                this.b.c(i, objA);
            } catch (CancellationException e) {
                ((ekrd) ((ekrd) a.e()).g(e).h("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation", "execute", 86, "DispatchedWithResultState.kt")).q("Ignoring cancellation exception from NavigationHandler#resumeNavigation to allow resuming navigation.");
                return fctx.a;
            }
        } catch (Exception e2) {
            ((ekrd) ((ekrd) a.e()).g(e2).h("com/google/android/apps/messaging/navigation/statemachine/DispatchedWithResultOperation", "execute", 102, "DispatchedWithResultState.kt")).q("Navigation handler or navigation completion threw, completing navigation with failure.");
            this.b.c(i, fctl.a(e2));
        }
        return fctx.a;
    }
}
