package defpackage;

import defpackage.bvot;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvow extends fcyz implements fdat {
    int a;
    final /* synthetic */ efwo b;
    final /* synthetic */ bvot c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvow(efwo efwoVar, bvot bvotVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = efwoVar;
        this.c = bvotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvow) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r8 == r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (bvpp e) {
            this.c.g("Bugle.Gaia.Pairing.Disabled.When.Turning.On.Fi.Failure.Count", e);
        } catch (Throwable th) {
            this.c.h("Bugle.Gaia.Pairing.Disabled.When.Turning.On.Fi.Failure.Count", th);
        }
        if (i == 0) {
            fctl.b(obj);
            bvpo bvpoVar = bvpp.a;
            efwo efwoVar = this.b;
            bvov bvovVar = new bvov(this.c, null);
            this.a = 1;
            obj = bvpoVar.a(efwoVar, 4, bvovVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                bvot bvotVar = this.c;
                ((ains) bvotVar.c.b()).c("Bugle.Gaia.Pairing.Disabled.When.Turning.On.Fi.Success.Count");
                bvotVar.e.p("Successfully disabled Gaia device pairing");
            }
            return fctx.a;
        }
        fctl.b(obj);
        eiju eijuVarJ = ((bvot.a) obj).aI().j(5);
        this.a = 2;
        obj = fdxs.c(eijuVarJ, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvow(this.b, this.c, fcxyVar);
    }
}
