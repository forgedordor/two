package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class btqx extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new btqw(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Optional optional) {
        ap(new dqpj("restore_workflow_executions.session_id", 1, basg.b(optional)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(aiaf aiafVar) {
        ap(new dqty("restore_workflow_executions.status", 1, Integer.valueOf(aiafVar == null ? 0 : aiafVar.q)));
    }
}
