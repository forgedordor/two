package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwjd extends fcyz implements fdav {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwjd(fcxy fcxyVar) {
        super(4, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdav
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        cwjd cwjdVar = new cwjd((fcxy) obj4);
        cwjdVar.a = (alzc) obj;
        cwjdVar.b = (alzc) obj2;
        cwjdVar.c = (alzc) obj3;
        return cwjdVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return new Integer(((alzc) this.a).a + ((alzc) this.b).a + ((alzc) this.c).a);
    }
}
