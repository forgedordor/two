package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ddt extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdoa c;
    final /* synthetic */ ddp d;
    final /* synthetic */ hsf e;
    final /* synthetic */ hsf f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddt(fdoa fdoaVar, ddp ddpVar, hsf hsfVar, hsf hsfVar2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdoaVar;
        this.d = ddpVar;
        this.e = hsfVar;
        this.f = hsfVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ddt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0029 -> B:9:0x002c). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fdoc fdocVarR;
        fdoc fdocVar;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            Object obj2 = this.a;
            fdjxVar = (fdjx) this.g;
            fctl.b(obj);
            fdocVar = obj2;
            if (((Boolean) obj).booleanValue()) {
                Object objB = fdocVar.b();
                Object objA = fdog.a(this.c.m());
                fdil.d(fdjxVar, null, null, new dds(objA != null ? objA : objB, this.d, this.e, this.f, null), 3);
                fdocVarR = fdocVar;
                this.g = fdjxVar;
                this.a = fdocVarR;
                this.b = 1;
                obj = fdocVarR.a(this);
                fdocVar = fdocVarR;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                if (((Boolean) obj).booleanValue()) {
                    return fctx.a;
                }
            }
        } else {
            fctl.b(obj);
            fdjxVar = (fdjx) this.g;
            fdocVarR = this.c.r();
            this.g = fdjxVar;
            this.a = fdocVarR;
            this.b = 1;
            obj = fdocVarR.a(this);
            fdocVar = fdocVarR;
            if (obj == fcylVar) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ddt ddtVar = new ddt(this.c, this.d, this.e, this.f, fcxyVar);
        ddtVar.g = obj;
        return ddtVar;
    }
}
