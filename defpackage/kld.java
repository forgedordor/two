package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kld extends fdbr implements fdat {
    public static final kld a = new kld();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kld() {
        super(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        ics icsVar = (ics) obj2;
        klr klrVarA = kli.a((jcr) obj);
        if (icsVar != klrVarA.i) {
            klrVarA.i = icsVar;
            fdap fdapVar = klrVarA.j;
            if (fdapVar != null) {
                fdapVar.invoke(icsVar);
            }
        }
        return fctx.a;
    }
}
