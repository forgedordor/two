package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cmdm extends fcyz implements fdat {
    final /* synthetic */ cmdo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmdm(cmdo cmdoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = cmdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cmdm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        final cmdo cmdoVar = this.a;
        eieu eieuVarH = eiiy.h("ScreenDetectionListener.registerDisplayListener");
        try {
            fczl.a(eieuVarH, null);
            this.a.a();
            return fctx.a;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cmdm(this.a, fcxyVar);
    }
}
