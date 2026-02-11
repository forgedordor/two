package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wtu implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wtx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wtu(fdpm fdpmVar, wtx wtxVar) {
        this.a = fdpmVar;
        this.b = wtxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wtt wttVar;
        djdh djdhVar;
        if (fcxyVar instanceof wtt) {
            wttVar = (wtt) fcxyVar;
            int i = wttVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wttVar.b = i - Integer.MIN_VALUE;
            } else {
                wttVar = new wtt(this, fcxyVar);
            }
        }
        Object obj2 = wttVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wttVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((ajlt) obj) == null) {
                this.b.b();
                djdhVar = null;
            } else {
                wtx wtxVar = this.b;
                Context context = wtxVar.a;
                String string = context.getString(R.string.draft_edit_message_header);
                string.getClass();
                djdhVar = new djdh(string, context.getString(R.string.dismiss_edit_button_content_description), null, new wts(wtxVar), 4);
            }
            wttVar.b = 1;
            if (fdpmVar.fO(djdhVar, wttVar) == fcylVar) {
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
