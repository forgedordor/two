package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acew extends fcyz implements fdat {
    int a;
    final /* synthetic */ acex b;
    final /* synthetic */ efwo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acew(acex acexVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = acexVar;
        this.c = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((acew) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r4 == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i != 1) {
            }
            return fctx.a;
        }
        cgte cgteVar = (cgte) this.b.h.b();
        efwo efwoVar = this.c;
        this.a = 1;
        obj = cgteVar.h(efwoVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            acex acexVar = this.b;
            this.a = 2;
            obj = acexVar.j.g(this);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new acew(this.b, this.c, fcxyVar);
    }
}
