package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwcl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwcl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cwck cwckVar;
        if (fcxyVar instanceof cwck) {
            cwckVar = (cwck) fcxyVar;
            int i = cwckVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwckVar.b = i - Integer.MIN_VALUE;
            } else {
                cwckVar = new cwck(this, fcxyVar);
            }
        }
        Object obj2 = cwckVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cwckVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            cwckVar.b = 1;
            if (this.a.fO((ResolvedRecipient) ((Recipient) obj), cwckVar) == fcylVar) {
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
