package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccme extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new ccmd(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(basd basdVar) {
        ap(new dqpj("mls_processed_results.rcs_message_id", 1, basd.d(basdVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        ap(new dqpj("mls_processed_results.self_identity", 1, String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(ccnk ccnkVar) {
        ap(new dqty("mls_processed_results.stage", 1, Integer.valueOf(ccnkVar == null ? 0 : ccnkVar.ordinal())));
    }
}
