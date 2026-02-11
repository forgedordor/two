package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class izj extends fdbr implements fdat {
    final /* synthetic */ izl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public izj(izl izlVar) {
        super(2);
        this.a = izlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        iwy iwyVarA = this.a.a();
        ((jcr) obj).h(new iwt(iwyVarA, (fdat) obj2, iwyVarA.o));
        return fctx.a;
    }
}
