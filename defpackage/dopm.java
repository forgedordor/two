package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dopm {
    private final Context a;
    private final dopb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dopm(Context context, dopb dopbVar) {
        context.getClass();
        this.a = context;
        this.b = dopbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dlsu dlsuVar, fcxy fcxyVar) throws Throwable {
        dopl doplVar;
        String str;
        if (fcxyVar instanceof dopl) {
            doplVar = (dopl) fcxyVar;
            int i = doplVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doplVar.c = i - Integer.MIN_VALUE;
            } else {
                doplVar = new dopl(this, fcxyVar);
            }
        }
        Object objA = doplVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doplVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                try {
                    Integer numValueOf = Integer.valueOf(this.a.getPackageManager().getApplicationEnabledSetting("com.google.android.apps.photos"));
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        dopb dopbVar = this.b;
                        doplVar.c = 1;
                        objA = dopbVar.a(dlsuVar, doplVar);
                        if (objA == fcylVar) {
                            return fcylVar;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
                return dooy.NOT_INSTALLED;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            eahb eahbVar = (eahb) objA;
            int iOrdinal = eahbVar.ordinal();
            if (iOrdinal == 1) {
                return dooy.ACCOUNT_NOT_SIGNED_IN;
            }
            if (iOrdinal == 2) {
                return dooy.ONBOARDING_INCOMPLETE;
            }
            if (iOrdinal == 3) {
                return null;
            }
            throw new IllegalStateException(a.l(eahbVar, "Unhandled account state "));
        } catch (dooc e) {
            if (e instanceof doob) {
                return dooy.SERVICE_NOT_AVAILABLE;
            }
            if ((e instanceof dony) && (str = e.a) != null && fdgn.G(str, "Invalid account name provided: ", false)) {
                return dooy.ACCOUNT_NOT_SIGNED_IN;
            }
            throw e;
        }
    }
}
