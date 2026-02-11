package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class idc extends fdbr implements fdap {
    final /* synthetic */ iyl a;
    final /* synthetic */ idd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idc(iyl iylVar, idd iddVar) {
        super(1);
        this.a = iylVar;
        this.b = iddVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ((iyk) obj).s(this.a, 0, 0, this.b.a);
        return fctx.a;
    }
}
