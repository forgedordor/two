package defpackage;

import android.database.sqlite.SQLiteException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avjh extends fcyz implements fdat {
    int a;
    final /* synthetic */ avjj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avjh(avjj avjjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = avjjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avjh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        if (r5.d(r2, r1, r4) == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (SQLiteException e) {
            if (!((Boolean) this.b.c.b()).booleanValue()) {
                throw e;
            }
            ((eksl) ((eksl) avjj.a.j()).g(e)).q("Caught SQLiteException when enqueueing to WorkManager.");
        }
        if (i == 0) {
            fctl.b(obj);
            aviz avizVar = avjc.a;
            avjj avjjVar = this.b;
            egsh egshVar = avjjVar.b;
            cmfo cmfoVar = (cmfo) avjjVar.d.b();
            this.a = 1;
            if (avizVar.d(egshVar, cmfoVar, this) == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        avkf avkfVar = avki.a;
        avjj avjjVar2 = this.b;
        egsh egshVar2 = avjjVar2.b;
        cmfo cmfoVar2 = (cmfo) avjjVar2.d.b();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avjh(this.b, fcxyVar);
    }
}
