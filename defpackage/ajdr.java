package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajdr extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajdy b;
    final /* synthetic */ boolean c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajdr(fcxy fcxyVar, ajdy ajdyVar, boolean z) {
        super(2, fcxyVar);
        this.b = ajdyVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajdr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r1.d(r5, r2, r4) == r0) goto L15;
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
        ajdy ajdyVar = this.b;
        this.a = 1;
        obj = ajdyVar.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Integer num = (Integer) obj;
        if (num != null) {
            ajdy ajdyVar2 = this.b;
            boolean z = this.c;
            int iIntValue = num.intValue();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ajdr ajdrVar = new ajdr(fcxyVar, this.b, this.c);
        ajdrVar.d = obj;
        return ajdrVar;
    }
}
