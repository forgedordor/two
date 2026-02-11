package defpackage;

import com.google.android.rcs.client.messaging.MessagingResult;
import com.google.android.rcs.client.messaging.data.Conversation;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dfqd extends eooi implements dgvo {
    private final Conversation a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfqd(Conversation conversation) {
        this.a = conversation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void a(dgvm dgvmVar) {
        dgvmVar.e(this);
        efcb efcbVar = new efcb();
        efcbVar.b(this.a);
        efcbVar.c(MessagingResult.d);
        set(efcbVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void c(dgvm dgvmVar, dgvn dgvnVar) {
        dgvmVar.e(this);
        effe effeVarD = MessagingResult.d();
        effeVarD.c(16);
        effeVarD.b(7);
        MessagingResult messagingResultE = effeVarD.e();
        efcb efcbVar = new efcb();
        efcbVar.b(this.a);
        efcbVar.c(messagingResultE);
        set(efcbVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void d(dgvm dgvmVar, int i, String str) {
        dgvmVar.e(this);
        efcb efcbVar = new efcb();
        efcbVar.b(this.a);
        efcbVar.c(dfwf.a(i));
        set(efcbVar.a());
    }

    @Override // defpackage.dgvo
    public final void e() {
    }

    @Override // defpackage.dgvo
    public final void f() {
    }
}
