package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class goe extends fcyz implements fdau {
    /* synthetic */ float a;
    final /* synthetic */ fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goe(fdap fdapVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        goe goeVar = new goe(this.b, (fcxy) obj3);
        goeVar.a = fFloatValue;
        return goeVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        this.b.invoke(new Float(this.a));
        return fctx.a;
    }
}
