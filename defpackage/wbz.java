package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wcf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wbz(fdpm fdpmVar, wcf wcfVar) {
        this.a = fdpmVar;
        this.b = wcfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wby wbyVar;
        String string;
        if (fcxyVar instanceof wby) {
            wbyVar = (wby) fcxyVar;
            int i = wbyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wbyVar.b = i - Integer.MIN_VALUE;
            } else {
                wbyVar = new wby(this, fcxyVar);
            }
        }
        Object obj2 = wbyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wbyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String strM = ((ajlk) obj).m();
            if (strM != null) {
                string = this.b.a.getString(R.string.direct_send_header_title, strM);
            } else {
                string = null;
            }
            wbyVar.b = 1;
            if (fdpmVar.fO(string, wbyVar) == fcylVar) {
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
