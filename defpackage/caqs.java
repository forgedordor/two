package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caqs extends fcyz implements fdat {
    int a;
    final /* synthetic */ caqv b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caqs(fcxy fcxyVar, caqv caqvVar) {
        super(2, fcxyVar);
        this.b = caqvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((caqs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r6.b.c(r5) == r0) goto L15;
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
        caqv caqvVar = this.b;
        caqvVar.c.d("ResetAllLocalStateRecover#recover", new caqt(caqvVar));
        this.a = 1;
        if (caqvVar.b.b(this) != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) ((cczi) cpxw.m.get()).e()).booleanValue()) {
            caqv caqvVar2 = this.b;
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        caqs caqsVar = new caqs(fcxyVar, this.b);
        caqsVar.c = obj;
        return caqsVar;
    }
}
