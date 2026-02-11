package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jdj extends fdbr implements fdae {
    final /* synthetic */ jdm a;
    final /* synthetic */ long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdj(jdm jdmVar, long j) {
        super(0);
        this.a = jdmVar;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* bridge */ /* synthetic */ Object invoke() {
        jdf jdfVarC = this.a.q().C();
        jdfVarC.getClass();
        jdfVarC.e(this.b);
        return fctx.a;
    }
}
