package defpackage;

import android.text.TextUtils;
import com.google.android.ims.provisioning.config.ImsConfiguration;
import com.google.android.rcs.client.messaging.MessagingResult;
import com.google.android.rcs.client.messaging.RemoveUserFromGroupRequest;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfth extends eyix {
    private final eyir b;
    private final eyir c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfth(eyik eyikVar, eyik eyikVar2, eyir eyirVar, eyir eyirVar2) {
        super(eyikVar2, new eyji(dfth.class), eyikVar);
        this.b = eyje.c(eyirVar);
        this.c = eyje.c(eyirVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // defpackage.eyix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ ListenableFuture b(Object obj) {
        String str;
        List list = (List) obj;
        RemoveUserFromGroupRequest removeUserFromGroupRequest = (RemoveUserFromGroupRequest) list.get(0);
        dfvw dfvwVar = (dfvw) list.get(1);
        if (!dfvwVar.d().isPresent()) {
            efcb efcbVar = new efcb();
            efcbVar.c(dfwf.b(dfvwVar));
            efcbVar.b(removeUserFromGroupRequest.b());
            return eork.i(efcbVar.a());
        }
        Object obj2 = dfvwVar.d().get();
        dftg dftgVar = new dftg(removeUserFromGroupRequest.b());
        String strA = removeUserFromGroupRequest.c().a();
        dgwe dgweVar = (dgwe) obj2;
        ImsConfiguration imsConfigurationU = dgweVar.u();
        dgvm dgvmVar = null;
        try {
            String str2 = ((dgzn) obj2).I;
            crmx crmxVar = ((dgzn) obj2).m;
            String strL = dhjv.l(str2, imsConfigurationU, crmxVar);
            dgvm dgvmVar2 = new dgvm(((dgwe) obj2).i, ((dgzn) obj2).j, strL, ekgb.r(dhjv.l(strA, imsConfigurationU, crmxVar)), ((dgwe) obj2).aj() ? ((dgwe) obj2).l : null, ((dgzn) obj2).A, ((dgwe) obj2).ai(), true);
            dgvmVar2.e = dgweVar.al();
            dgzn dgznVar = (dgzn) obj2;
            dgvmVar2.b(new dgzk(dgznVar, strL));
            String str3 = dgznVar.y;
            if (str3 != null) {
                dgvmVar2.g = str3;
            }
            if (dgweVar.ai()) {
                String str4 = dgznVar.z;
                if (str4 == null) {
                    dhja.h(dgzn.B, "While removing participant, cannot find the Conversation-ID", new Object[0]);
                } else {
                    dgvmVar2.h = str4;
                    str = dgweVar.q;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    dgvmVar2.f = dgznVar.bh();
                    dgvmVar2.g();
                    dgvmVar = dgvmVar2;
                }
            } else {
                str = dgweVar.q;
                if (!TextUtils.isEmpty(str)) {
                    dgvmVar2.i = str;
                }
                dgvmVar2.f = dgznVar.bh();
                dgvmVar2.g();
                dgvmVar = dgvmVar2;
            }
        } catch (ebmn e) {
            dhja.h(dgzn.B, "removeParticipant: can't create ImsReference. %s", e.getMessage());
        }
        if (dgvmVar != null) {
            dgvmVar.b(dftgVar);
            return dftgVar;
        }
        efcb efcbVar2 = new efcb();
        efcbVar2.b(removeUserFromGroupRequest.b());
        effe effeVarD = MessagingResult.d();
        effeVarD.c(15);
        efcbVar2.c(effeVarD.e());
        return eork.i(efcbVar2.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyix
    protected final ListenableFuture c() {
        return eork.f(this.b.d(), this.c.d());
    }
}
