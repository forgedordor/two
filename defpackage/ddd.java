package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ddd extends fdbr implements fdap {
    final /* synthetic */ fdae a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddd(fdae fdaeVar) {
        super(1);
        this.a = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ((ikl) obj).r(((Boolean) this.a.invoke()).booleanValue());
        return fctx.a;
    }
}
