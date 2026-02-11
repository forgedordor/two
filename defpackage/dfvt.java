package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfvt implements dfvy {
    private final dgtw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfvt(dgtw dgtwVar) {
        this.a = dgtwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfvy
    public final dhat createIncomingSession(ebqr ebqrVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfvy
    public final dham createOutgoingSession(String str) {
        return this.a.createOutgoingSession(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfvy
    public final dham createOutgoingSlmSession(String str) {
        return this.a.createOutgoingSlmSession(str);
    }
}
