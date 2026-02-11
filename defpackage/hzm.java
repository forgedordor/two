package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hzm extends fcyy implements fdat {
    Object a;
    int b;
    int c;
    int d;
    final /* synthetic */ hzn e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hzm(hzn hznVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.e = hznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((hzm) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:37:0x00e2) to fix multi-entry loop: BACK_EDGE: B:37:0x00e2 -> B:38:0x00e3 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006f, code lost:
    
        if (r14.a(r15, r20) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a6, code lost:
    
        if (r12.a(r4, r20) != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e3, code lost:
    
        r2 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x006f -> B:16:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008f -> B:26:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a6 -> B:26:0x00a8). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        fdex fdexVar2;
        int length;
        Object obj2;
        int i;
        long j;
        fdex fdexVar3;
        int i2;
        long j2;
        fdex fdexVar4;
        int i3;
        fcyl fcylVar = fcyl.a;
        int i4 = this.d;
        long j3 = 0;
        if (i4 == 0) {
            fctl.b(obj);
            fdexVar = (fdex) this.f;
            long[] jArr = this.e.e;
            if (jArr != null) {
                fdexVar2 = fdexVar;
                length = jArr.length;
                obj2 = jArr;
                i = 0;
                if (i < length) {
                }
            }
            j = 1;
            if (this.e.c != 0) {
            }
            j2 = j3;
            if (this.e.b != j2) {
            }
            return fctx.a;
        }
        if (i4 == 1) {
            length = this.c;
            i = this.b;
            obj2 = this.a;
            fdexVar2 = (fdex) this.f;
            fctl.b(obj);
            i++;
            if (i < length) {
                fdexVar = fdexVar2;
                j = 1;
                if (this.e.c != 0) {
                    fdexVar3 = fdexVar;
                    i2 = 0;
                    if (i2 < 64) {
                    }
                }
                j2 = j3;
                if (this.e.b != j2) {
                }
                return fctx.a;
            }
            Long l = new Long(((long[]) obj2)[i]);
            this.f = fdexVar2;
            this.a = obj2;
            this.b = i;
            this.c = length;
            this.d = 1;
        } else {
            if (i4 != 2) {
                int i5 = this.b;
                fdexVar4 = (fdex) this.f;
                fctl.b(obj);
                j2 = 0;
                j = 1;
                i3 = i5 + 1;
                if (i3 < 64) {
                    hzn hznVar = this.e;
                    if (((j << i3) & hznVar.b) != j2) {
                        Long l2 = new Long(hznVar.d + i3 + 64);
                        this.f = fdexVar4;
                        this.a = null;
                        this.b = i3;
                        this.d = 3;
                        if (fdexVar4.a(l2, this) != fcylVar) {
                            i5 = i3;
                        }
                        return fcylVar;
                    }
                    i3 = i5 + 1;
                    if (i3 < 64) {
                    }
                }
                return fctx.a;
            }
            i2 = this.b;
            fdexVar3 = (fdex) this.f;
            fctl.b(obj);
            long j4 = 0;
            j = 1;
            i2++;
            j3 = j4;
            if (i2 < 64) {
                hzn hznVar2 = this.e;
                j4 = j3;
                if ((hznVar2.c & (j << i2)) != j4) {
                    Long l3 = new Long(hznVar2.d + i2);
                    this.f = fdexVar3;
                    this.a = null;
                    this.b = i2;
                    this.d = 2;
                }
                i2++;
                j3 = j4;
                if (i2 < 64) {
                    fdexVar = fdexVar3;
                    j2 = j3;
                    if (this.e.b != j2) {
                        fdexVar4 = fdexVar;
                        i3 = 0;
                        if (i3 < 64) {
                        }
                    }
                    return fctx.a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        hzm hzmVar = new hzm(this.e, fcxyVar);
        hzmVar.f = obj;
        return hzmVar;
    }
}
