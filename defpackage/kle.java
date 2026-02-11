package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kle extends fdbr implements fdat {
    public static final kle a = new kle();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kle() {
        super(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        kio kioVar = (kio) obj2;
        klr klrVarA = kli.a((jcr) obj);
        if (kioVar != klrVarA.k) {
            klrVarA.k = kioVar;
            fdap fdapVar = klrVarA.l;
            if (fdapVar != null) {
                fdapVar.invoke(kioVar);
            }
        }
        return fctx.a;
    }
}
