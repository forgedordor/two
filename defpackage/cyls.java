package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cyls extends fcyz implements fdat {
    int a;
    final /* synthetic */ long b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyls(long j, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cyls) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[PHI: r1
      0x002d: PHI (r1v3 fdpm) = (r1v4 fdpm), (r1v6 fdpm) binds: [B:9:0x002b, B:6:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0038 -> B:8:0x0021). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.c;
        } else {
            if (i == 1) {
                fdpmVar = (fdpm) this.c;
                fctl.b(obj);
                this.c = fdpmVar;
                this.a = 2;
                if (fdkj.d(this.b, this) != fcylVar) {
                }
                return fcylVar;
            }
            fdpmVar = (fdpm) this.c;
            fctl.b(obj);
        }
        fctx fctxVar = fctx.a;
        this.c = fdpmVar;
        this.a = 1;
        if (fdpmVar.fO(fctxVar, this) != fcylVar) {
            this.c = fdpmVar;
            this.a = 2;
            if (fdkj.d(this.b, this) != fcylVar) {
                fctx fctxVar2 = fctx.a;
                this.c = fdpmVar;
                this.a = 1;
                if (fdpmVar.fO(fctxVar2, this) != fcylVar) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cyls cylsVar = new cyls(this.b, fcxyVar);
        cylsVar.c = obj;
        return cylsVar;
    }
}
