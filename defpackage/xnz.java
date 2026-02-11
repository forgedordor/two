package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xnz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xog b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xnz(fdpm fdpmVar, xog xogVar) {
        this.a = fdpmVar;
        this.b = xogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xny xnyVar;
        dlls dllsVar;
        String string;
        int length;
        if (fcxyVar instanceof xny) {
            xnyVar = (xny) fcxyVar;
            int i = xnyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xnyVar.b = i - Integer.MIN_VALUE;
            } else {
                xnyVar = new xny(this, fcxyVar);
            }
        }
        Object obj2 = xnyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xnyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                final xog xogVar = this.b;
                int iO = 0;
                if (((eoth) ((aqty) xogVar.d).a.b()).a("bugle.emergency_location_toolstone_voice_access_fix")) {
                    string = xogVar.a.getString(R.string.emergency_toolstone_location_permission_v2);
                    string.getClass();
                    length = string.length();
                } else {
                    Context context = xogVar.a;
                    String string2 = context.getString(R.string.emergency_toolstone_location_permission_link);
                    string2.getClass();
                    string = context.getString(R.string.emergency_toolstone_location_permission, string2);
                    string.getClass();
                    iO = fdgn.O(string, string2, 0, false, 6);
                    length = string2.length() + iO;
                }
                String str = string;
                dllsVar = new dlls("EmergencyLocationToolstoneId", str, null, fcva.b(new diin(dijs.h, iO, length, str, new fdap() { // from class: xnx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        xog xogVar2 = xogVar;
                        auvw.k(xogVar2.b, null, null, new xob(xogVar2, null), 3);
                        return true;
                    }
                })), null, 16);
            } else {
                dllsVar = null;
            }
            xnyVar.b = 1;
            if (fdpmVar.fO(dllsVar, xnyVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
