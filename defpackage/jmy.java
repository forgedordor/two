package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jmy extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ fdoa d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmy(fdoa fdoaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = fdoaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jmy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:5:0x000a, B:12:0x0026, B:14:0x002e, B:9:0x0018, B:8:0x0013), top: B:23:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:12:0x0026). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdoc fdocVarR;
        fdoa fdoaVar;
        fdoa fdoaVar2;
        fdoc fdocVar;
        fcyl fcylVar = fcyl.a;
        try {
            if (this.c != 0) {
                Object obj2 = this.b;
                Object obj3 = this.a;
                fctl.b(obj);
                fdocVar = obj2;
                fdoaVar2 = obj3;
                if (((Boolean) obj).booleanValue()) {
                    jna.b.set(false);
                    hzf.f();
                    fdocVarR = fdocVar;
                    fdoaVar = fdoaVar2;
                    this.a = fdoaVar;
                    this.b = fdocVarR;
                    this.c = 1;
                    obj = fdocVarR.a(this);
                    fdocVar = fdocVarR;
                    fdoaVar2 = fdoaVar;
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        fdok.a(fdoaVar2, null);
                        return fctx.a;
                    }
                }
            } else {
                fctl.b(obj);
                fdoa fdoaVar3 = this.d;
                fdocVarR = fdoaVar3.r();
                fdoaVar = fdoaVar3;
                this.a = fdoaVar;
                this.b = fdocVarR;
                this.c = 1;
                obj = fdocVarR.a(this);
                fdocVar = fdocVarR;
                fdoaVar2 = fdoaVar;
                if (obj == fcylVar) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new jmy(this.d, fcxyVar);
    }
}
