package defpackage;

import defpackage.ucf;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ucg extends fcyz implements fdat {
    int a;
    final /* synthetic */ ucf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucg(ucf ucfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ucfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ucg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.a(r4) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                ucf ucfVar = this.b;
                ((eksl) ucfVar.c.h()).q("CmsDailySynclet retrieving linked account.");
                eiju eijuVarA = ((axky) ucfVar.a.b()).a();
                this.a = 1;
                obj = fdxs.c(eijuVarA, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            obj.getClass();
            efwo efwoVar = (efwo) obj;
            ucf ucfVar2 = this.b;
            ((eksl) ucfVar2.c.h()).q("CmsDailySynclet running tasks.");
            ucm ucmVarD = ((ucf.a) ehlh.a(ucfVar2.b, ucf.a.class, efwoVar)).d();
            this.a = 2;
        } catch (axlg unused) {
            ((eksl) this.b.c.h()).q("CmsDailySynclet retrieving linked account failed. Aborting.");
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ucg(this.b, fcxyVar);
    }
}
