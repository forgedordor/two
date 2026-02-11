package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class von implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ vop c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public von(fdpm fdpmVar, Context context, vop vopVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = vopVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vom vomVar;
        alqm alqmVarG;
        if (fcxyVar instanceof vom) {
            vomVar = (vom) fcxyVar;
            int i = vomVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vomVar.b = i - Integer.MIN_VALUE;
            } else {
                vomVar = new vom(this, fcxyVar);
            }
        }
        Object obj2 = vomVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vomVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.Y((ekgb) obj);
            dihq dihqVar = null;
            String strN = (resolvedRecipient == null || (alqmVarG = resolvedRecipient.g()) == null) ? null : alqmVarG.n();
            if (strN != null) {
                String string = this.b.getString(R.string.rbm_verification_icon_content_description);
                string.getClass();
                dihqVar = new dihq(string, djrr.ez, false, false, true, false, null, false, null, new vol(this.c, strN), 996);
            }
            vomVar.b = 1;
            if (fdpmVar.fO(dihqVar, vomVar) == fcylVar) {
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
