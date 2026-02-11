package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aflq implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ aflt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aflq(fdpm fdpmVar, aflt afltVar) {
        this.a = fdpmVar;
        this.b = afltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aflp aflpVar;
        if (fcxyVar instanceof aflp) {
            aflpVar = (aflp) fcxyVar;
            int i = aflpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aflpVar.b = i - Integer.MIN_VALUE;
            } else {
                aflpVar = new aflp(this, fcxyVar);
            }
        }
        Object obj2 = aflpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aflpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Context context = this.b.a;
            String string = context.getResources().getString(R.string.message_details_top_bar_title);
            string.getClass();
            dlnp dlnpVar = new dlnp(string, null, null, false, null, null, null, 254);
            String string2 = context.getResources().getString(R.string.go_back_button);
            string2.getClass();
            dloh dlohVar = new dloh(dlnpVar, new dihq(string2, djrr.q, false, false, false, false, null, false, null, new afls((dihq) obj), 1020), null, false, false, null, null, 124);
            aflpVar.b = 1;
            if (fdpmVar.fO(dlohVar, aflpVar) == fcylVar) {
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
