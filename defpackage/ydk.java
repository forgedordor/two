package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ydk extends fcyz implements fdat {
    /* synthetic */ boolean a;
    final /* synthetic */ yek b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydk(yek yekVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = yekVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ydk) c(bool, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        if (this.a) {
            ((ains) this.b.F.b()).c("Bugle.App.ScrollToBottom.Shown.Count");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ydk ydkVar = new ydk(this.b, fcxyVar);
        ydkVar.a = ((Boolean) obj).booleanValue();
        return ydkVar;
    }
}
