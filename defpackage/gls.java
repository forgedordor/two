package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gls extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ dgi c;
    final /* synthetic */ List d;
    final /* synthetic */ hri e;
    final /* synthetic */ hrg f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gls(ddp ddpVar, dgi dgiVar, List list, hri hriVar, hrg hrgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = dgiVar;
        this.d = list;
        this.e = hriVar;
        this.f = hrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((gls) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        if (r10.e(r2, r9) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        gls glsVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            glsVar = this;
            if (i != 1) {
                hrg hrgVar = glsVar.f;
                hrgVar.h((hrgVar.c() + 90.0f) % 360.0f);
            }
            return fctx.a;
        }
        ddp ddpVar = this.b;
        Float f = new Float(1.0f);
        dgi dgiVar = this.c;
        this.a = 1;
        glsVar = this;
        obj = ddp.k(ddpVar, f, dgiVar, null, glsVar, 12);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((ddx) obj).a == 2) {
            hri hriVar = glsVar.e;
            hriVar.i((hriVar.c() + 1) % glsVar.d.size());
            ddp ddpVar2 = glsVar.b;
            Float f2 = new Float(0.0f);
            glsVar.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new gls(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
