package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class aixw extends fcyz implements fdat {
    /* synthetic */ Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aixw(fcxy fcxyVar) {
        super(2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aixw) c((aiya) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: aiyb.a(aixz):aiya */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        aixz aixzVar = (aixz) ((aiya) this.a).toBuilder();
        aixzVar.getClass();
        aixzVar.copyOnWrite();
        aiya aiyaVar = (aiya) aixzVar.instance;
        aiyaVar.b |= 1;
        aiyaVar.c = true;
        return aiyb.a(aixzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aixw aixwVar = new aixw(fcxyVar);
        aixwVar.a = obj;
        return aixwVar;
    }
}
