package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yww implements ywn {
    public final fdjx a;
    public final fcyh b;
    public final ajmh c;
    public final afzc d;
    public final ahax e;
    public final fcsu f;
    public final String g;
    private final Context h;
    private final fdpl i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yww(Context context, fdjx fdjxVar, fcyh fcyhVar, fdpl fdplVar, ajmh ajmhVar, afzc afzcVar, ahax ahaxVar, fcsu fcsuVar) {
        context.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdplVar.getClass();
        ajmhVar.getClass();
        afzcVar.getClass();
        ahaxVar.getClass();
        fcsuVar.getClass();
        this.h = context;
        this.a = fdjxVar;
        this.b = fcyhVar;
        this.i = fdplVar;
        this.c = ajmhVar;
        this.d = afzcVar;
        this.e = ahaxVar;
        this.f = fcsuVar;
        String strA = cpef.a(context);
        strA.getClass();
        this.g = strA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        yws ywsVar;
        String str;
        String strW;
        String string;
        alqm alqmVarG;
        alqj alqjVarG;
        if (fcxyVar instanceof yws) {
            ywsVar = (yws) fcxyVar;
            int i = ywsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ywsVar.c = i - Integer.MIN_VALUE;
            } else {
                ywsVar = new yws(this, fcxyVar);
            }
        }
        Object objA = ywsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ywsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdpl fdplVar = this.i;
            ywsVar.c = 1;
            objA = fdtc.a(fdplVar, ywsVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        ekgb ekgbVar = (ekgb) objA;
        ResolvedRecipient resolvedRecipient = ekgbVar.size() == 1 ? (ResolvedRecipient) fcva.N(ekgbVar) : null;
        if (resolvedRecipient == null || (alqmVarG = resolvedRecipient.g()) == null || (alqjVarG = alqmVarG.G(true)) == null || (str = alqjVarG.a) == null) {
            str = "";
        }
        if (resolvedRecipient != null && (strW = resolvedRecipient.w()) != null && (string = this.h.getString(R.string.premium_sms_options_body_saved_contact, strW, str, this.g)) != null) {
            return string;
        }
        String string2 = this.h.getString(R.string.premium_sms_options_body, str, this.g);
        string2.getClass();
        return string2;
    }
}
