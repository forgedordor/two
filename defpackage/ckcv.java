package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckcv {
    public final fdjx a;
    public final aiqu b;
    private final fcyh c;
    private final cogw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckcv(fcyh fcyhVar, fdjx fdjxVar, aiqu aiquVar, cogw cogwVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        this.c = fcyhVar;
        this.a = fdjxVar;
        this.b = aiquVar;
        this.d = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageId messageId, fcxy fcxyVar) throws Throwable {
        ckcq ckcqVar;
        if (fcxyVar instanceof ckcq) {
            ckcqVar = (ckcq) fcxyVar;
            int i = ckcqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckcqVar.c = i - Integer.MIN_VALUE;
            } else {
                ckcqVar = new ckcq(this, fcxyVar);
            }
        }
        Object objA = ckcqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckcqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            messageId.getClass();
            MessageIdType messageIdTypeC = ((amgc) messageId).c();
            messageIdTypeC.getClass();
            ckcqVar.c = 1;
            objA = fdin.a(eicg.a(this.c), new ckcr(null, messageIdTypeC), ckcqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Instant instant = (Instant) objA;
        if (instant != null) {
            return Duration.between(instant, this.d.f());
        }
        return null;
    }
}
