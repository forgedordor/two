package defpackage;

import android.os.Message;
import android.telephony.ims.SipDelegateConnection;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgbm extends dgbb {
    final /* synthetic */ dgbn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgbm(dgbn dgbnVar) {
        super(dgbnVar);
        this.b = dgbnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(SipDelegateConnection sipDelegateConnection) {
        if (sipDelegateConnection != null) {
            this.b.y.destroySipDelegate(sipDelegateConnection, 2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfna, defpackage.dfmy
    public final String a() {
        return "TerminatedState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbb, defpackage.dfna, defpackage.dfmy
    public final void b() {
        super.b();
        dgbn dgbnVar = this.b;
        f(dgbnVar.D);
        dgbnVar.x.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgbb, defpackage.dfna, defpackage.dfmy
    public final boolean e(Message message) {
        if (message.what != 1) {
            return false;
        }
        dhja.r(this.b.i, "Race condition detected: connection created after transitioning to terminated.", new Object[0]);
        f((SipDelegateConnection) message.obj);
        return true;
    }
}
