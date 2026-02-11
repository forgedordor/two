package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rkf implements rlq {
    private final rkb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rkf(rkb rkbVar) {
        this.a = rkbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlq
    public final /* bridge */ /* synthetic */ rlp a(Object obj, int i, int i2, rex rexVar) {
        byte[] bArr = (byte[]) obj;
        return new rlp(new ruq(bArr), new rkc(bArr, this.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlq
    public final /* bridge */ /* synthetic */ boolean b(Object obj) {
        return true;
    }
}
