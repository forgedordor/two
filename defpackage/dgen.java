package defpackage;

import android.os.Message;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgen extends dgdq {
    final /* synthetic */ dgfg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgen(dgfg dgfgVar) {
        super(dgfgVar);
        this.b = dgfgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfna, defpackage.dfmy
    public final String a() {
        return "ReconfigurationRequiredState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    @Override // defpackage.dgdq, defpackage.dfna, defpackage.dfmy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(Message message) {
        int i = message.what;
        if (i != 4) {
            if (i == 17) {
                dgfg dgfgVar = this.b;
                dgfgVar.N(dezf.SIM_REMOVED);
                dgfgVar.w(dgfgVar.aj);
            } else {
                if (i != 7) {
                    if (i != 8) {
                        return super.e(message);
                    }
                    dgfg dgfgVar2 = this.b;
                    dgfgVar2.N(message.obj);
                    dgfgVar2.w(dgfgVar2.W);
                    return true;
                }
                if (((Boolean) dgfg.g.a()).booleanValue()) {
                    dgfg dgfgVar3 = this.b;
                    if (dgfgVar3.G.a() > 0) {
                        dhja.d(dgfgVar3.m, "Wait for backoff timer before starting registration.", new Object[0]);
                        dgfgVar3.w(dgfgVar3.ak);
                    } else {
                        dgfg dgfgVar4 = this.b;
                        dgfgVar4.w(dgfgVar4.X);
                    }
                }
            }
        }
        return true;
    }
}
