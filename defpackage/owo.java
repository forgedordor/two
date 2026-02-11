package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class owo extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdpm c;
    final /* synthetic */ fdat d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owo(fdpm fdpmVar, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdpmVar;
        this.d = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((owo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0060 -> B:8:0x003b). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVarD;
        fdoc fdocVar;
        fdoc fdocVarR;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.e;
            fdoa fdoaVarA = fdod.a(0, 0, 6);
            fdlrVarD = fdil.d(fdjxVar, null, null, new own(fdoaVarA, this.d, null), 3);
            fdocVarR = fdoaVarA.r();
        } else {
            if (i == 1) {
                Object obj2 = this.a;
                fdlrVarD = (fdlr) this.e;
                fctl.b(obj);
                fdocVar = obj2;
                if (((Boolean) obj).booleanValue()) {
                    fdlrVarD.t(null);
                    return fctx.a;
                }
                Object objB = fdocVar.b();
                fdpm fdpmVar = this.c;
                this.e = fdlrVarD;
                this.a = fdocVar;
                this.b = 2;
                fdocVarR = fdocVar;
                if (fdpmVar.fO(objB, this) != fcylVar) {
                }
                return fcylVar;
            }
            Object obj3 = this.a;
            fdlrVarD = (fdlr) this.e;
            fctl.b(obj);
            fdocVarR = obj3;
        }
        this.e = fdlrVarD;
        this.a = fdocVarR;
        this.b = 1;
        obj = fdocVarR.a(this);
        fdocVar = fdocVarR;
        if (obj != fcylVar) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        owo owoVar = new owo(this.c, this.d, fcxyVar);
        owoVar.e = obj;
        return owoVar;
    }
}
