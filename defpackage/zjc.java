package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zjc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zjj b;
    final /* synthetic */ MessageId c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zjc(fdpm fdpmVar, zjj zjjVar, MessageId messageId) {
        this.a = fdpmVar;
        this.b = zjjVar;
        this.c = messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zjb zjbVar;
        if (fcxyVar instanceof zjb) {
            zjbVar = (zjb) fcxyVar;
            int i = zjbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zjbVar.b = i - Integer.MIN_VALUE;
            } else {
                zjbVar = new zjb(this, fcxyVar);
            }
        }
        Object obj2 = zjbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zjbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ziu ziuVarA = this.b.a((String) obj, this.c);
            zjbVar.b = 1;
            if (fdpmVar.fO(ziuVarA, zjbVar) == fcylVar) {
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
