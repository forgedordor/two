package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlzh extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ dlzk c;
    final /* synthetic */ dlzl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlzh(dlzk dlzkVar, dlzl dlzlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dlzkVar;
        this.d = dlzlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlzh) c((Exception) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r5.j.a(r3, r1, r4) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Exception exc;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            exc = (Exception) this.b;
            dlxt dlxtVar = this.c.e;
            if (dlxtVar == null) {
                fdbq.c("audioGraph");
                dlxtVar = null;
            }
            this.b = exc;
            this.a = 1;
            if (dlxtVar.b(this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        exc = (Exception) this.b;
        fctl.b(obj);
        dlzl dlzlVar = this.d;
        dlzk dlzkVar = this.c;
        this.b = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dlzh dlzhVar = new dlzh(this.c, this.d, fcxyVar);
        dlzhVar.b = obj;
        return dlzhVar;
    }
}
