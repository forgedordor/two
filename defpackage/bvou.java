package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvou extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bvot c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvou(bvot bvotVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bvotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvou) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x0007 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r1.f(r5, r4) == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.b;
        try {
            try {
            } catch (Throwable th) {
                throw ((bvpp) r1).initCause(th);
            }
        } catch (bvpp e) {
            this.c.g("Bugle.Gaia.Pairing.Disabled.When.Setting.Up.Qr.Failure.Count", e);
        } catch (Throwable th2) {
            this.c.h("Bugle.Gaia.Pairing.Disabled.When.Setting.Up.Qr.Failure.Count", th2);
        }
        if (r1 == 0) {
            fctl.b(obj);
            bvpp bvppVar = new bvpp(6);
            eiju eijuVarE = ((bvll) this.c.a.b()).e();
            this.a = bvppVar;
            this.b = 1;
            obj = fdxs.c(eijuVarE, this);
            r1 = bvppVar;
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (r1 != 1) {
            fctl.b(obj);
            ((ains) this.c.c.b()).c("Bugle.Gaia.Pairing.Disabled.When.Setting.Up.Qr.Success.Count");
            return fctx.a;
        }
        Object obj2 = this.a;
        fctl.b(obj);
        r1 = obj2;
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            bvot bvotVar = this.c;
            this.a = null;
            this.b = 2;
        }
        this.c.e.p("Gaia pairing already inactive");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvou(this.c, fcxyVar);
    }
}
