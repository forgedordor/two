package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuos {
    public static final egyj a = new egyb("CHAT_IDENTITY_SETTINGS_SELECTION_DATASERVICE_KEY");
    public final fdjx b;
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuos(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.c = context;
        this.b = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cupi b(String str, String str2, String str3, int i) {
        Intent intentK = ((aijh) this.d.b()).k(this.c, i, str2);
        intentK.getClass();
        return new cupi(str, str2, str3, intentK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cuor cuorVar;
        String strQ;
        if (fcxyVar instanceof cuor) {
            cuorVar = (cuor) fcxyVar;
            int i = cuorVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cuorVar.c = i - Integer.MIN_VALUE;
            } else {
                cuorVar = new cuor(this, fcxyVar);
            }
        }
        Object objC = cuorVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cuorVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.e.b()).a().b();
            eijuVarB.getClass();
            cuorVar.c = 1;
            objC = fdxs.c(eijuVarB, cuorVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb<aoer> ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
        for (aoer aoerVar : ekgbVar) {
            aoerVar.getClass();
            String strP = aoerVar.p();
            if (strP == null || strP.length() == 0) {
                strP = this.c.getString(R.string.sim_settings_unknown_number);
                strP.getClass();
            }
            if (aoerVar.q().length() == 0) {
                strQ = this.c.getString(R.string.sim_settings_unknown_name);
                strQ.getClass();
            } else {
                strQ = aoerVar.q();
            }
            arrayList.add(b(aoerVar.h().b(), strQ, strP, aoerVar.b()));
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        String string = this.c.getString(R.string.advanced_settings_activity_title);
        string.getClass();
        return fcva.b(b("0", string, "", ((crny) this.f.b()).f()));
    }
}
