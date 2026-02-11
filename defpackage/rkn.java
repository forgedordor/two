package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rkn implements rlq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlq
    public final rlp a(Object obj, int i, int i2, rex rexVar) {
        return new rlp(new ruq(obj), new rkk(obj.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rlq
    public final boolean b(Object obj) {
        return obj.toString().startsWith("data:image");
    }
}
