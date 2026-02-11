package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdwn extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    final /* synthetic */ fdpl[] f;
    final /* synthetic */ fdae g;
    final /* synthetic */ fdau h;
    final /* synthetic */ fdpm i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdwn(fdpl[] fdplVarArr, fdae fdaeVar, fdau fdauVar, fdpm fdpmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = fdplVarArr;
        this.g = fdaeVar;
        this.h = fdauVar;
        this.i = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fdwn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:25:0x00a5) to fix multi-entry loop: BACK_EDGE: B:25:0x00a5 -> B:13:0x0062 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0062 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0062, code lost:
    
        if (r6 != 0) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:13:0x0062, B:26:0x00a7], limit reached: 39 */
    /* JADX WARN: Path cross not found for [B:25:0x00a5, B:23:0x0096], limit reached: 39 */
    /* JADX WARN: Path cross not found for [B:28:0x00b1, B:31:0x00c8], limit reached: 39 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081 A[LOOP:0: B:18:0x0081->B:38:?, LOOP_START, PHI: r6 r15
      0x0081: PHI (r6v5 int) = (r6v4 int), (r6v6 int) binds: [B:17:0x007f, B:38:?] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r15v7 fcvv) = (r15v6 fcvv), (r15v14 fcvv) binds: [B:17:0x007f, B:38:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [fdoa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [fdoa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c5 -> B:13:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e1 -> B:13:0x0062). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        byte[] bArr;
        int i;
        int i2;
        ?? r8;
        Object[] objArr;
        Object obj2;
        fcvv fcvvVar;
        fcyl fcylVar = fcyl.a;
        int i3 = this.e;
        if (i3 == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.j;
            fdpl[] fdplVarArr = this.f;
            int length = fdplVarArr.length;
            if (length != 0) {
                Object[] objArr2 = new Object[length];
                fcur.d(objArr2, fdwz.b, 0, objArr2.length);
                fdoa fdoaVarA = fdod.a(length, 0, 6);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                for (int i4 = 0; i4 < length; i4++) {
                    fdil.d(fdjxVar, null, null, new fdwm(fdplVarArr, i4, atomicInteger, fdoaVarA, null), 3);
                }
                bArr = new byte[length];
                i = length;
                i2 = 0;
                r8 = fdoaVarA;
                objArr = objArr2;
            }
            return fctx.a;
        }
        if (i3 == 1) {
            i2 = this.d;
            i = this.c;
            Object obj3 = this.b;
            Object obj4 = this.a;
            objArr = (Object[]) this.j;
            fctl.b(obj);
            obj2 = ((fdog) obj).b;
            bArr = obj3;
            r8 = obj4;
            fcvvVar = (fcvv) fdog.a(obj2);
            if (fcvvVar != null) {
                while (true) {
                    int i5 = fcvvVar.a;
                    Object obj5 = objArr[i5];
                    objArr[i5] = fcvvVar.b;
                    if (obj5 == fdwz.b) {
                        i--;
                    }
                    byte[] bArr2 = bArr;
                    if (bArr2[i5] != i2) {
                        bArr2[i5] = (byte) i2;
                        fcvvVar = (fcvv) fdog.a(r8.m());
                        if (fcvvVar != null) {
                        }
                    }
                    if (i == 0) {
                        Object[] objArr3 = (Object[]) this.g.invoke();
                        if (objArr3 == null) {
                            fdau fdauVar = this.h;
                            fdpm fdpmVar = this.i;
                            this.j = objArr;
                            this.a = r8;
                            this.b = bArr;
                            this.c = 0;
                            this.d = i2;
                            this.e = 2;
                            if (fdauVar.a(fdpmVar, objArr, this) != fcylVar) {
                                break;
                            }
                        } else {
                            fcur.x(objArr, objArr3, 0, 0, 14);
                            fdau fdauVar2 = this.h;
                            fdpm fdpmVar2 = this.i;
                            this.j = objArr;
                            this.a = r8;
                            this.b = bArr;
                            this.c = 0;
                            this.d = i2;
                            this.e = 3;
                            if (fdauVar2.a(fdpmVar2, objArr3, this) != fcylVar) {
                                break;
                            }
                        }
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        i2 = this.d;
        i = this.c;
        bArr = this.b;
        r8 = this.a;
        objArr = (Object[]) this.j;
        fctl.b(obj);
        this.j = objArr;
        this.a = r8;
        this.b = bArr;
        this.c = i;
        byte b = (byte) (i2 + 1);
        this.d = b;
        this.e = 1;
        Object objJ = r8.j(this);
        if (objJ != fcylVar) {
            i2 = b;
            obj2 = objJ;
            bArr = bArr;
            r8 = r8;
            fcvvVar = (fcvv) fdog.a(obj2);
            if (fcvvVar != null) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fdwn fdwnVar = new fdwn(this.f, this.g, this.h, this.i, fcxyVar);
        fdwnVar.j = obj;
        return fdwnVar;
    }
}
