package defpackage;

import com.google.android.gms.duokit.GetApiAvailabilityResponse;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csye {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/video/SafeDuoKitClientKt");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(dcsx dcsxVar, fcxy fcxyVar) throws Throwable {
        csyd csydVar;
        int i;
        if (fcxyVar instanceof csyd) {
            csydVar = (csyd) fcxyVar;
            int i2 = csydVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csydVar.b = i2 - Integer.MIN_VALUE;
            } else {
                csydVar = new csyd(fcxyVar);
            }
        }
        Object objC = csydVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = csydVar.b;
        try {
            if (i3 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureA = drgi.a(dcsxVar.f());
                csydVar.b = 1;
                objC = fdxs.c(listenableFutureA, csydVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            i = ((GetApiAvailabilityResponse) objC).a;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/video/SafeDuoKitClientKt", "safeApiProviderAvailability", 16, "SafeDuoKitClient.kt")).t("Error calling getApiAvailabilityAsync. API availability unknown", e);
            i = 0;
        }
        return new Integer(i);
    }
}
