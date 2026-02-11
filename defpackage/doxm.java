package defpackage;

import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class doxm extends fcyz implements fdat {
    int a;
    final /* synthetic */ doxo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doxm(doxo doxoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = doxoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((doxm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (defpackage.fdpy.a(r8, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (defpackage.fdpy.a(r8, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
    
        if (r2.a(r3, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            doxo doxoVar = this.b;
            doxi doxiVar = doxoVar.e;
            if (doxiVar == null) {
                fdbq.c("views");
                doxiVar = null;
            }
            boolean zBj = doxoVar.bj();
            RecyclerView recyclerView = doxiVar.b;
            if (zBj && doxoVar.gC()) {
                fdua fduaVar = new fdua(dphw.c(recyclerView), (fdvc) doxoVar.aR.a(), new doxj(doxoVar, recyclerView, null));
                this.a = 1;
            } else if (doxoVar.gC()) {
                fdua fduaVar2 = new fdua(dphw.c(recyclerView), doxoVar.aW(), new doxk(doxoVar, recyclerView, null));
                this.a = 2;
            } else {
                fdpl fdplVarC = dphw.c(recyclerView);
                doxl doxlVar = new doxl(doxoVar, recyclerView);
                this.a = 3;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new doxm(this.b, fcxyVar);
    }
}
