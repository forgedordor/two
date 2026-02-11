package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmcs extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new cmcr(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(dqxe dqxeVar) {
        ap(new dqpk("scheduled_send.conversation_id", 1, dqxeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        ap(new dqpj("scheduled_send._id", 1, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(cmct cmctVar) {
        ap(new dqty("scheduled_send.status", 1, Integer.valueOf(cmctVar == null ? 0 : cmctVar.ordinal())));
    }
}
