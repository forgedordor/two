package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vhp implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vhr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vhp(fdpm fdpmVar, vhr vhrVar) {
        this.a = fdpmVar;
        this.b = vhrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vho vhoVar;
        dihq dihqVar;
        if (fcxyVar instanceof vho) {
            vhoVar = (vho) fcxyVar;
            int i = vhoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vhoVar.b = i - Integer.MIN_VALUE;
            } else {
                vhoVar = new vho(this, fcxyVar);
            }
        }
        Object obj2 = vhoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vhoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            vhr vhrVar = this.b;
            if (vhrVar.c instanceof PenpalBotConversationId) {
                dihqVar = null;
            } else {
                String string = vhrVar.b.getString(R.string.delete_message_action);
                string.getClass();
                dihqVar = new dihq(string, djrr.aG, false, false, false, false, null, false, null, new vhi(vhrVar, zqwVar), 1020);
            }
            vhoVar.b = 1;
            if (fdpmVar.fO(dihqVar, vhoVar) == fcylVar) {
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
