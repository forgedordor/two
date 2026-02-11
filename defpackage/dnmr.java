package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnmr extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnmw b;
    final /* synthetic */ String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnmr(dnmw dnmwVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnmwVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnmr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r4 == r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        CharSequence charSequenceA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            dnkf dnkfVar = (dnkf) obj;
            if (dnkfVar == null || (charSequenceA = dnkfVar.a()) == null) {
                return null;
            }
            return charSequenceA.toString();
        }
        dnmw dnmwVar = this.b;
        String str = this.c;
        this.a = 1;
        obj = dnmwVar.b.e(str, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        dnmj dnmjVar = (dnmj) obj;
        if (dnmjVar == null) {
            return null;
        }
        dnmw dnmwVar2 = this.b;
        this.a = 2;
        obj = dnmwVar2.c.a(dnmjVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnmr(this.b, this.c, fcxyVar);
    }
}
