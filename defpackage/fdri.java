package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdri implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ fdav b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdri(fdpl fdplVar, fdav fdavVar) {
        this.a = fdplVar;
        this.b = fdavVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r11 != r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[PHI: r6 r10 r11
      0x0042: PHI (r6v1 long) = (r6v2 long), (r6v6 long) binds: [B:19:0x005a, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r10v1 fdpm) = (r10v15 fdpm), (r10v16 fdpm) binds: [B:19:0x005a, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r11v2 java.lang.Object) = (r11v8 java.lang.Object), (r11v1 java.lang.Object) binds: [B:19:0x005a, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4, types: [fdav] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0075 -> B:25:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0087 -> B:31:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdrh fdrhVar;
        long j;
        fdpm fdpmVar2;
        ?? r2;
        Object obj;
        fdpm fdpmVar3;
        if (fcxyVar instanceof fdrh) {
            fdrhVar = (fdrh) fcxyVar;
            int i = fdrhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrhVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrhVar = new fdrh(this, fcxyVar);
            }
        }
        Object objA = fdrhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrhVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            j = 0;
            fdpmVar3 = fdpmVar;
            fdrhVar.d = fdpmVar3;
            fdrhVar.e = null;
            fdrhVar.f = j;
            fdrhVar.g = 0;
            fdrhVar.b = 1;
            objA = fdrj.a(this.a, fdpmVar3, fdrhVar);
            fdpmVar2 = fdpmVar3;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = fdrhVar.f;
            obj = fdrhVar.e;
            r2 = fdrhVar.d;
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                throw ((Throwable) obj);
            }
            j++;
            boolean z = true;
            fdpmVar3 = r2;
            if (!z) {
                return fctx.a;
            }
            fdrhVar.d = fdpmVar3;
            fdrhVar.e = null;
            fdrhVar.f = j;
            fdrhVar.g = 0;
            fdrhVar.b = 1;
            objA = fdrj.a(this.a, fdpmVar3, fdrhVar);
            fdpmVar2 = fdpmVar3;
            if (objA != fcylVar) {
                r2 = fdpmVar2;
                obj = (Throwable) objA;
                if (obj == null) {
                    ?? r11 = this.b;
                    Long l = new Long(j);
                    fdrhVar.d = r2;
                    fdrhVar.e = obj;
                    fdrhVar.f = j;
                    fdrhVar.b = 2;
                    objA = r11.a(r2, obj, l, fdrhVar);
                } else {
                    z = false;
                    fdpmVar3 = r2;
                    if (!z) {
                    }
                    fdrhVar.d = fdpmVar3;
                    fdrhVar.e = null;
                    fdrhVar.f = j;
                    fdrhVar.g = 0;
                    fdrhVar.b = 1;
                    objA = fdrj.a(this.a, fdpmVar3, fdrhVar);
                    fdpmVar2 = fdpmVar3;
                    if (objA != fcylVar) {
                    }
                }
            }
            return fcylVar;
        }
        int i3 = fdrhVar.g;
        j = fdrhVar.f;
        ?? r10 = fdrhVar.d;
        fctl.b(objA);
        fdpmVar2 = r10;
        r2 = fdpmVar2;
        obj = (Throwable) objA;
        if (obj == null) {
        }
    }
}
