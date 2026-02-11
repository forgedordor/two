package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agas implements agak {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/statemachine/RequestedWithResultOperation");
    private final afza b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agas(afza afzaVar) {
        afzaVar.getClass();
        this.b = afzaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0025 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v16, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.agak
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, afzy afzyVar, afyz afyzVar, fcxy fcxyVar) throws Throwable {
        agar agarVar;
        if (fcxyVar instanceof agar) {
            agarVar = (agar) fcxyVar;
            int i2 = agarVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                agarVar.e = i2 - Integer.MIN_VALUE;
            } else {
                agarVar = new agar(this, fcxyVar);
            }
        }
        Object objB = agarVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = agarVar.e;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(objB);
                    if (!(afyzVar instanceof afyy)) {
                        throw new IllegalStateException("RequestedWithResultOperation can only be executed for targets with a result.");
                    }
                    this.b.d(i);
                    agarVar.b = afyzVar;
                    agarVar.a = i;
                    agarVar.e = 1;
                    objB = ((afyy) afyzVar).b((afzx) afzyVar, agarVar);
                    afyzVar = afyzVar;
                    if (objB == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = agarVar.a;
                    Object obj = agarVar.b;
                    fctl.b(objB);
                    afyzVar = obj;
                }
                this.b.c(i, objB);
            } catch (CancellationException e) {
                if (!(afyzVar instanceof afyx)) {
                    throw e;
                }
                ((ekrd) ((ekrd) a.e()).g(e).h("com/google/android/apps/messaging/navigation/statemachine/RequestedWithResultOperation", "execute", 69, "RequestedWithResultState.kt")).q("Ignoring cancellation exception from NavigationHandler#navigate to allow resuming navigation.");
                return fctx.a;
            }
        } catch (Exception e2) {
            ((ekrd) ((ekrd) a.e()).g(e2).h("com/google/android/apps/messaging/navigation/statemachine/RequestedWithResultOperation", "execute", 82, "RequestedWithResultState.kt")).q("Navigation handler or navigation completion threw, completing navigation with failure.");
            this.b.c(i, fctl.a(e2));
        }
        return fctx.a;
    }
}
