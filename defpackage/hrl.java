package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hrl extends iay {
    public Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hrl(long j, Object obj) {
        super(j);
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final /* bridge */ /* synthetic */ iay a(long j) {
        return new hrl(hzt.b().v(), this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iay
    public final void b(iay iayVar) {
        iayVar.getClass();
        this.a = ((hrl) iayVar).a;
    }
}
