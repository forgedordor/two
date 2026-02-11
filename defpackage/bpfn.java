package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpfn extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new bpfm(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        ap(new dqpj("emergency_sessions.emergency_destination", 1, String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(amrb amrbVar) {
        ap(new dqty("emergency_sessions.type", 1, Integer.valueOf(amrbVar == null ? 0 : amrbVar.ordinal())));
    }
}
