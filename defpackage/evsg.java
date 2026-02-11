package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evsg extends evqb {
    private final evsn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evsg(evsn evsnVar) {
        this.a = evsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evqb
    public final /* bridge */ /* synthetic */ evuh e(byte[] bArr, int i, int i2, evrr evrrVar) {
        return evsn.parsePartialFrom(this.a, bArr, i, i2, evrrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evuo
    public final /* bridge */ /* synthetic */ Object n(evqz evqzVar, evrr evrrVar) {
        return evsn.parsePartialFrom(this.a, evqzVar, evrrVar);
    }
}
