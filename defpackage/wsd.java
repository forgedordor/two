package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wsd extends fcyz implements fdat {
    int a;
    final /* synthetic */ wsf b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsd(fcxy fcxyVar, wsf wsfVar) {
        super(2, fcxyVar);
        this.b = wsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wsd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r4.b.a((defpackage.fdlr) r5, r4) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        wsf wsfVar = this.b;
        this.a = 1;
        obj = wsfVar.c.f(wsfVar.a, wsfVar.e.a, wsfVar.d);
        if (obj != fcylVar) {
        }
        return fcylVar;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wsd wsdVar = new wsd(fcxyVar, this.b);
        wsdVar.c = obj;
        return wsdVar;
    }
}
