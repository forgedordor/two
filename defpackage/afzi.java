package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afzi implements afzd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl");
    public final afza b;
    public final lvc c;
    private final fdjx d;
    private final Map e;
    private final Map f;
    private boolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afzi(afza afzaVar, fdjx fdjxVar, lvc lvcVar, Map map, Map map2) {
        afzaVar.getClass();
        fdjxVar.getClass();
        lvcVar.getClass();
        this.b = afzaVar;
        this.d = fdjxVar;
        this.c = lvcVar;
        this.e = map;
        this.f = map2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzd
    public final void a() {
        ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl", "initialize", 33, "NavigationRouterControllerImpl.kt")).q("Initializing navigation controller.");
        if (this.g) {
            return;
        }
        auvw.k(this.d, null, null, new afzh(this, null), 3);
        this.g = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzd
    public final void b(afzy afzyVar, boolean z) {
        ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl", "setCanNavigateToTarget", 56, "NavigationRouterControllerImpl.kt")).D("%s navigation to target: %s.", true != z ? "Disabling" : "Enabling", afzyVar);
        this.b.e(afzyVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(afzu afzuVar, fcxy fcxyVar) throws Throwable {
        afze afzeVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof afze) {
            afzeVar = (afze) fcxyVar;
            int i = afzeVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                afzeVar.e = i - Integer.MIN_VALUE;
            } else {
                afzeVar = new afze(this, fcxyVar);
            }
        }
        Object obj3 = afzeVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = afzeVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            agak agakVar = (agak) this.f.get(afzuVar.getClass());
            if (agakVar == null) {
                ((ekrd) a.f().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl", "handleUpdatedState", 63, "NavigationRouterControllerImpl.kt")).t("No navigation operation for state %s", afzuVar);
                return fctx.a;
            }
            ((ekrd) a.h().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl", "handleUpdatedState", 65, "NavigationRouterControllerImpl.kt")).D("Invoking operation %s for state %s", agakVar, afzuVar);
            afzeVar.a = afzuVar;
            afzeVar.b = agakVar;
            afzeVar.e = 1;
            afzy afzyVarB = afzuVar.b();
            afyz afyzVar = (afyz) this.e.get(afzyVarB.getClass());
            if (afyzVar == null) {
                Class<?> cls = afzyVarB.getClass();
                int i3 = fdcj.a;
                throw new IllegalStateException("A navigation handler has not been provided for ".concat(String.valueOf(new fdbi(cls).c())));
            }
            Object objA = agakVar.a(afzuVar.a(), afzuVar.b(), afyzVar, afzeVar);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = afzuVar;
            obj2 = agakVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = afzeVar.b;
            obj = afzeVar.a;
            fctl.b(obj3);
        }
        ((ekrd) a.f().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl", "handleUpdatedState", 67, "NavigationRouterControllerImpl.kt")).D("Finished invoking operation %s for state %s", obj2, obj);
        return fctx.a;
    }
}
