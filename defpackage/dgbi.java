package defpackage;

import android.os.Message;
import android.telephony.ims.DelegateRegistrationState;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgbi extends dgbk {
    final /* synthetic */ dgbn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgbi(dgbn dgbnVar) {
        super(dgbnVar);
        this.b = dgbnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbk, defpackage.dfna, defpackage.dfmy
    public final String a() {
        return "ReceiveFeatureTagsState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbk, defpackage.dgbb, defpackage.dfna, defpackage.dfmy
    public final boolean e(Message message) {
        if (message.what != 5) {
            return super.e(message);
        }
        dgbn dgbnVar = this.b;
        dgbnVar.L((DelegateRegistrationState) message.obj);
        dgbnVar.D();
        return true;
    }
}
