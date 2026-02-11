package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qpx extends qxc {
    final /* synthetic */ qxc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qpx(qxc qxcVar) {
        this.a = qxcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qxc
    public final /* bridge */ /* synthetic */ Object a(qxb qxbVar) {
        Float f = (Float) this.a.a(qxbVar);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
