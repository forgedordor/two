package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agap implements agak {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/statemachine/RequestedOperation");
    private final afza b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agap(afza afzaVar) {
        afzaVar.getClass();
        this.b = afzaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0029 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v4, types: [fctx, java.lang.Object] */
    @Override // defpackage.agak
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, afzy afzyVar, afyz afyzVar, fcxy fcxyVar) throws Throwable {
        agao agaoVar;
        int i2;
        if (fcxyVar instanceof agao) {
            agaoVar = (agao) fcxyVar;
            int i3 = agaoVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                agaoVar.d = i3 - Integer.MIN_VALUE;
            } else {
                agaoVar = new agao(this, fcxyVar);
            }
        }
        Object obj = agaoVar.b;
        fcyl fcylVar = fcyl.a;
        int i4 = agaoVar.d;
        try {
            if (i4 == 0) {
                fctl.b(obj);
                if (!(afyzVar instanceof afyw)) {
                    throw new IllegalStateException("RequestedOperation can only be executed for targets without a result.");
                }
                ekrg ekrgVar = a;
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/navigation/statemachine/RequestedOperation", "execute", 57, "RequestedState.kt")).q("Marking navigation request as dispatched");
                this.b.d(i);
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/navigation/statemachine/RequestedOperation", "execute", 59, "RequestedState.kt")).t("Invoking navigation handler for target %s", afzyVar);
                agaoVar.a = i;
                agaoVar.d = 1;
                i2 = i;
                if (((afyw) afyzVar).a((afzv) afzyVar, agaoVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = agaoVar.a;
                fctl.b(obj);
                i2 = i5;
            }
            ((ekrd) a.h().h("com/google/android/apps/messaging/navigation/statemachine/RequestedOperation", "execute", 62, "RequestedState.kt")).q("Marking navigation request as completed");
            this.b.b(i2);
            i = fctx.a;
            return i;
        } catch (Throwable th) {
            ((ekrd) a.h().h("com/google/android/apps/messaging/navigation/statemachine/RequestedOperation", "execute", 62, "RequestedState.kt")).q("Marking navigation request as completed");
            this.b.b(i);
            throw th;
        }
    }
}
