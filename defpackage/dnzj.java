package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnzj extends fcyz implements fdat {
    int a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ dnzl e;
    final /* synthetic */ dnzg f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnzj(dnzl dnzlVar, dnzg dnzgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = dnzlVar;
        this.f = dnzgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnzj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002f -> B:11:0x0032). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        int i;
        fdoc fdocVarR;
        fdoc fdocVar;
        fcyl fcylVar = fcyl.a;
        if (this.d != 0) {
            i = this.a;
            Object obj3 = this.c;
            obj2 = this.b;
            fctl.b(obj);
            fdocVar = obj3;
            if (((Boolean) obj).booleanValue()) {
                dnzm dnzmVar = (dnzm) fdocVar.b();
                if (obj2 != null) {
                    i++;
                    dnzl dnzlVar = this.e;
                    Duration duration = dnzmVar.a;
                    dnzm dnzmVar2 = (dnzm) obj2;
                    Duration duration2 = dnzmVar2.a;
                    rcl rclVarA = dnzlVar.a();
                    duration.minus(duration2).getClass();
                    rclVarA.c = Math.round(((int) r5.toMillis()) / 10.0f);
                    dnzlVar.a().b(this.f.a(dnzmVar2.b));
                }
                obj2 = dnzmVar;
                fdocVarR = fdocVar;
                this.b = obj2;
                this.c = fdocVarR;
                this.a = i;
                this.d = 1;
                obj = fdocVarR.a(this);
                fdocVar = fdocVarR;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                if (((Boolean) obj).booleanValue()) {
                    if (obj2 != null) {
                        i++;
                        this.e.a().b(this.f.a(((dnzm) obj2).b));
                    }
                    return new Integer(i);
                }
            }
        } else {
            fctl.b(obj);
            fdoa fdoaVar = this.e.d;
            if (fdoaVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            obj2 = null;
            i = 0;
            fdocVarR = fdoaVar.r();
            this.b = obj2;
            this.c = fdocVarR;
            this.a = i;
            this.d = 1;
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
        return new dnzj(this.e, this.f, fcxyVar);
    }
}
