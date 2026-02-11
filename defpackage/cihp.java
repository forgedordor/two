package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cihp extends fcyz implements fdat {
    /* synthetic */ Object a;
    final /* synthetic */ boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cihp(boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cihp) c((cihw) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        cihv cihvVar = (cihv) ((cihw) this.a).toBuilder();
        cihvVar.getClass();
        cihvVar.copyOnWrite();
        cihw cihwVar = (cihw) cihvVar.instance;
        cihwVar.b |= 1;
        cihwVar.c = this.b;
        return cihx.a(cihvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cihp cihpVar = new cihp(this.b, fcxyVar);
        cihpVar.a = obj;
        return cihpVar;
    }
}
