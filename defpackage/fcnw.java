package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcnw extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ AtomicBoolean c;
    final /* synthetic */ fbsm d;
    final /* synthetic */ fdoa e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcnw(AtomicBoolean atomicBoolean, fbsm fbsmVar, fdoa fdoaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = atomicBoolean;
        this.d = fbsmVar;
        this.e = fdoaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fcnw) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050 A[Catch: Exception -> 0x0068, TryCatch #0 {Exception -> 0x0068, blocks: (B:6:0x000f, B:23:0x0062, B:15:0x0039, B:18:0x0048, B:20:0x0050, B:9:0x001a, B:14:0x0033), top: B:34:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005f -> B:7:0x0012). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        fdpm fdpmVar;
        fdpm fdpmVar2;
        fdoc fdocVar;
        fdoc fdocVarR;
        Object objA;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdpmVar = (fdpm) this.f;
                if (!this.c.compareAndSet(false, true)) {
                    throw new IllegalStateException("requests flow can only be collected once");
                }
                this.d.g(1);
                fdocVarR = this.e.r();
                this.f = fdpmVar;
                this.a = fdocVarR;
                this.b = 1;
                objA = fdocVarR.a(this);
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                Object obj2 = this.a;
                fdpmVar2 = (fdpm) this.f;
                fctl.b(obj);
                fdoc fdocVar2 = obj2;
                fdpmVar = fdpmVar2;
                this.d.g(1);
                fdocVarR = fdocVar2;
                this.f = fdpmVar;
                this.a = fdocVarR;
                this.b = 1;
                objA = fdocVarR.a(this);
                if (objA != fcylVar) {
                    fdpmVar2 = fdpmVar;
                    obj = objA;
                    fdocVar = fdocVarR;
                    if (((Boolean) obj).booleanValue()) {
                        return fctx.a;
                    }
                    Object objB = fdocVar.b();
                    this.f = fdpmVar2;
                    this.a = fdocVar;
                    this.b = 2;
                    fdocVar2 = fdocVar;
                    if (fdpmVar2.fO(objB, this) == fcylVar) {
                    }
                    fdpmVar = fdpmVar2;
                    this.d.g(1);
                    fdocVarR = fdocVar2;
                    this.f = fdpmVar;
                    this.a = fdocVarR;
                    this.b = 1;
                    objA = fdocVarR.a(this);
                    if (objA != fcylVar) {
                    }
                }
                return fcylVar;
            }
            Object obj3 = this.a;
            fdpmVar2 = (fdpm) this.f;
            fctl.b(obj);
            fdocVar = obj3;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Exception e) {
            this.e.t(fdle.a("Exception thrown while collecting requests", e));
            this.d.g(1);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fcnw fcnwVar = new fcnw(this.c, this.d, this.e, fcxyVar);
        fcnwVar.f = obj;
        return fcnwVar;
    }
}
