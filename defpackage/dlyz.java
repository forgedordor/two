package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlyz extends fcyz implements fdat {
    int a;
    final /* synthetic */ dlzc b;
    final /* synthetic */ fdjc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlyz(dlzc dlzcVar, fdjc fdjcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dlzcVar;
        this.c = fdjcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlyz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
    
        if (r8.e.fO(r1, r7) != r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dlzc dlzcVar = this.b;
            fdrw fdrwVar = new fdrw(new fdvl(dlzcVar.f, new dlyw(this.c, null)), new dlyx(null));
            dlyy dlyyVar = new dlyy(dlzcVar);
            this.a = 1;
            if (fdrwVar.a(dlyyVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        dlzc dlzcVar2 = this.b;
        dlyn dlynVar = new dlyn((byte[]) null);
        this.a = 3;
        dlzc dlzcVar3 = this.b;
        this.a = 2;
        fdiu fdiuVar = new fdiu(fcym.c(this), 1);
        fdiuVar.B();
        exkx exkxVar = dlzcVar3.h;
        if (exkxVar == null) {
            fdbq.c("processor");
            exkxVar = null;
        }
        exkxVar.e(new dlzb(dlzcVar3, fdiuVar));
        Object objM = fdiuVar.m();
        if (objM != fcylVar) {
            objM = fctx.a;
        }
        if (objM != fcylVar) {
            dlzc dlzcVar22 = this.b;
            dlyn dlynVar2 = new dlyn((byte[]) null);
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlyz(this.b, this.c, fcxyVar);
    }
}
