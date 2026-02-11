package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmfk extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ dmhi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmfk(ddp ddpVar, dmhi dmhiVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = dmhiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmfk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r11.f(r10) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmfk dmfkVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            dmfkVar = this;
            if (i == 1) {
            }
            return fctx.a;
        }
        ddp ddpVar = this.b;
        Float f = new Float(0.0f);
        dia diaVarC = dea.c(BasePaymentResult.ERROR_REQUEST_FAILED, 0, dev.d, 2);
        this.a = 1;
        dmfkVar = this;
        if (ddp.k(ddpVar, f, diaVarC, null, dmfkVar, 12) != fcylVar) {
        }
        return fcylVar;
        dmgo dmgoVar = ((dmgw) dmfkVar.c).a;
        dmfkVar.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmfk(this.b, this.c, fcxyVar);
    }
}
