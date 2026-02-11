package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vje implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vjg b;
    final /* synthetic */ Context c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vje(fdpm fdpmVar, vjg vjgVar, Context context) {
        this.a = fdpmVar;
        this.b = vjgVar;
        this.c = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: djrr */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vjd vjdVar;
        if (fcxyVar instanceof vjd) {
            vjdVar = (vjd) fcxyVar;
            int i = vjdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vjdVar.b = i - Integer.MIN_VALUE;
            } else {
                vjdVar = new vjd(this, fcxyVar);
            }
        }
        Object obj2 = vjdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vjdVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            List list = zqwVar.a;
            if (list.size() == 1 && ((ajlt) fcva.X(list)).u()) {
                vjg vjgVar = this.b;
                String string = this.c.getString(R.string.message_context_menu_forward_message);
                string.getClass();
                boolean z = vjgVar.a instanceof PenpalBotConversationId;
                dihqVar = new dihq(string, z ? djrr.bo : null, false, !z, true, false, null, false, null, new vjc(vjgVar, zqwVar), 996);
            }
            vjdVar.b = 1;
            if (fdpmVar.fO(dihqVar, vjdVar) == fcylVar) {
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
