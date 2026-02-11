package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xkf extends fcyz implements fdau {
    /* synthetic */ Object a;
    /* synthetic */ boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xkf(fcxy fcxyVar) {
        super(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        xkf xkfVar = new xkf((fcxy) obj3);
        xkfVar.a = (Integer) obj;
        xkfVar.b = zBooleanValue;
        return xkfVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return this.b ? (Integer) xks.a.e() : this.a;
    }
}
