package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vjz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vkb b;
    final /* synthetic */ Context c;
    final /* synthetic */ afzc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vjz(fdpm fdpmVar, vkb vkbVar, Context context, afzc afzcVar) {
        this.a = fdpmVar;
        this.b = vkbVar;
        this.c = context;
        this.d = afzcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vjy vjyVar;
        alqm alqmVarG;
        String strN;
        alqm alqmVarG2;
        if (fcxyVar instanceof vjy) {
            vjyVar = (vjy) fcxyVar;
            int i = vjyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vjyVar.b = i - Integer.MIN_VALUE;
            } else {
                vjyVar = new vjy(this, fcxyVar);
            }
        }
        Object obj2 = vjyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vjyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ekgb ekgbVar = (ekgb) obj;
            vkb vkbVar = this.b;
            dihq dihqVar = null;
            if (vkbVar.c.a()) {
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.Y(ekgbVar);
                strN = (resolvedRecipient == null || (alqmVarG2 = resolvedRecipient.g()) == null) ? null : alqmVarG2.l();
                if (strN != null) {
                    String string = this.c.getString(R.string.action_info_and_options);
                    string.getClass();
                    dihqVar = new dihq(string, null, false, true, true, false, null, false, null, new vjx(vkbVar, strN, this.d), 998);
                }
                vjyVar.b = 1;
                if (fdpmVar.fO(dihqVar, vjyVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) fcva.Y(ekgbVar);
                if (resolvedRecipient2 != null && (alqmVarG = resolvedRecipient2.g()) != null) {
                    strN = alqmVarG.n();
                }
                if (strN != null) {
                }
                vjyVar.b = 1;
                if (fdpmVar.fO(dihqVar, vjyVar) == fcylVar) {
                }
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
