package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ffj extends fcyz implements fdat {
    int a;
    final /* synthetic */ fdlr b;
    final /* synthetic */ ffl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffj(fdlr fdlrVar, ffl fflVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fdlrVar;
        this.c = fflVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ffj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:7:0x0014, B:28:0x0062, B:23:0x004b, B:25:0x0053, B:8:0x0018, B:9:0x001c, B:21:0x0045, B:22:0x004a, B:16:0x0033, B:18:0x003c), top: B:35:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005f -> B:28:0x0062). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdlr fdlrVar = this.b;
                if (fdlrVar != null) {
                    this.a = 1;
                    if (fdlw.a(fdlrVar, this) != fcylVar) {
                    }
                    return fcylVar;
                }
                this.a = 3;
                if (fdkj.c(500L, this) != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                if (i == 2) {
                    fctl.b(obj);
                    throw new fcta();
                }
                if (i == 3) {
                    fctl.b(obj);
                    this.c.a(0.0f);
                    this.a = 4;
                    if (fdkj.c(500L, this) == fcylVar) {
                    }
                    this.c.a(1.0f);
                    this.a = 3;
                    if (fdkj.c(500L, this) != fcylVar) {
                    }
                    return fcylVar;
                }
                fctl.b(obj);
                this.c.a(1.0f);
                this.a = 3;
                if (fdkj.c(500L, this) != fcylVar) {
                    this.c.a(0.0f);
                    this.a = 4;
                    if (fdkj.c(500L, this) == fcylVar) {
                    }
                    this.c.a(1.0f);
                    this.a = 3;
                    if (fdkj.c(500L, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
            ffl fflVar = this.c;
            fflVar.a(1.0f);
            if (!fflVar.a) {
                this.a = 2;
                if (fdkj.b(this) == fcylVar) {
                }
                throw new fcta();
            }
            this.a = 3;
            if (fdkj.c(500L, this) != fcylVar) {
            }
            return fcylVar;
        } catch (Throwable th) {
            this.c.a(0.0f);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ffj(this.b, this.c, fcxyVar);
    }
}
