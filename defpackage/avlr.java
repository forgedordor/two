package defpackage;

import android.os.Build;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avlr {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncEligibilityChecker");
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avlr(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        avlq avlqVar;
        if (fcxyVar instanceof avlq) {
            avlqVar = (avlq) fcxyVar;
            int i = avlqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avlqVar.c = i - Integer.MIN_VALUE;
            } else {
                avlqVar = new avlq(this, fcxyVar);
            }
        }
        Object objA = avlqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avlqVar.c;
        boolean z = false;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                avdr avdrVar = (avdr) this.c.b();
                avlqVar.c = 1;
                objA = avdrVar.a(avlqVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            Boolean bool = (Boolean) objA;
            if (!bool.booleanValue()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncEligibilityChecker", "hasWorkProfileContacts", 49, "WorkProfileContactsSyncEligibilityChecker.kt")).q("Does not have Managed Work Profile contacts to sync.");
            }
            if (bool.booleanValue()) {
                z = true;
            }
        } catch (egrk e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleContacts");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncEligibilityChecker", "hasWorkProfileContacts", 56, "WorkProfileContactsSyncEligibilityChecker.kt")).q("Failed to check for Managed Work Profile contact directory.");
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(fcxy fcxyVar) {
        if (((avbt) this.b.b()).a()) {
            if (Build.VERSION.SDK_INT >= 34) {
                return a(fcxyVar);
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncEligibilityChecker", "meetsAndroidApiLevelRequirements", 41, "WorkProfileContactsSyncEligibilityChecker.kt")).q("Fails minimum API level requirements for Managed Work Profile syncing.");
        }
        return false;
    }
}
