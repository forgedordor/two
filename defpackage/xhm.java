package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xhm {
    static final /* synthetic */ xhm a = new xhm();
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/ShortcutHandler$Companion");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private xhm() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(lwn lwnVar, String str, afzc afzcVar, String str2, fdae fdaeVar, fcxy fcxyVar) {
        if (!fdbq.f(lwnVar.b(str), true)) {
            return null;
        }
        fdaeVar.invoke();
        lwnVar.d(str, false);
        return afzcVar.f(new agfi(str2), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(lwn lwnVar, String str, afzc afzcVar, String str2, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        xhl xhlVar;
        Intent intent;
        if (fcxyVar instanceof xhl) {
            xhlVar = (xhl) fcxyVar;
            int i = xhlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xhlVar.c = i - Integer.MIN_VALUE;
            } else {
                xhlVar = new xhl(this, fcxyVar);
            }
        }
        xhl xhlVar2 = xhlVar;
        Object objB = xhlVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xhlVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            xhlVar2.c = 1;
            objB = b(lwnVar, str, afzcVar, str2, fdaeVar, xhlVar2);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        adh adhVar = (adh) objB;
        if (adhVar == null || (intent = adhVar.b) == null) {
            return null;
        }
        if (adhVar.a != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
