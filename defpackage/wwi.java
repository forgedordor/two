package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wwi implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wwi(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wwh wwhVar;
        if (fcxyVar instanceof wwh) {
            wwhVar = (wwh) fcxyVar;
            int i = wwhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wwhVar.b = i - Integer.MIN_VALUE;
            } else {
                wwhVar = new wwh(this, fcxyVar);
            }
        }
        Object obj2 = wwhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wwhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            MessageId messageId = ((vvw) obj).e;
            wwhVar.b = 1;
            if (fdpmVar.fO(messageId, wwhVar) == fcylVar) {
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
