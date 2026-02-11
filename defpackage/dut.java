package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dut extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ duu d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dut(duu duuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = duuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dut) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (r13.q(r12) != r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050 A[PHI: r1
      0x0050: PHI (r1v18 fdjx) = (r1v2 fdjx), (r1v3 fdjx), (r1v8 fdjx), (r1v13 fdjx), (r1v25 fdjx), (r1v27 fdjx) binds: [B:18:0x0048, B:47:0x00f2, B:44:0x00e1, B:49:0x00f5, B:11:0x0022, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3 A[Catch: CancellationException -> 0x00e4, PHI: r1 r8
      0x00b3: PHI (r1v5 java.lang.Object) = (r1v10 java.lang.Object), (r1v23 java.lang.Object) binds: [B:34:0x00b1, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r8v1 fdjx) = (r8v2 fdjx), (r8v15 fdjx) binds: [B:34:0x00b1, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {CancellationException -> 0x00e4, blocks: (B:33:0x009d, B:35:0x00b3, B:37:0x00bb, B:40:0x00cf, B:42:0x00d3, B:14:0x002c), top: B:53:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb A[Catch: CancellationException -> 0x00e4, TryCatch #0 {CancellationException -> 0x00e4, blocks: (B:33:0x009d, B:35:0x00b3, B:37:0x00bb, B:40:0x00cf, B:42:0x00d3, B:14:0x002c), top: B:53:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf A[Catch: CancellationException -> 0x00e4, TryCatch #0 {CancellationException -> 0x00e4, blocks: (B:33:0x009d, B:35:0x00b3, B:37:0x00bb, B:40:0x00cf, B:42:0x00d3, B:14:0x002c), top: B:53:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00e1 -> B:19:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f2 -> B:19:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00f5 -> B:19:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fdjx fdjxVar2;
        Object obj2;
        Object obj3;
        duu duuVar;
        dus dusVar;
        Object fdciVar;
        fdjx fdjxVar3;
        Object obj4;
        dti dtiVar;
        Object obj5;
        Object obj6;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.e;
        } else if (i == 1) {
            obj6 = this.b;
            obj4 = this.a;
            fdjxVar3 = (fdjx) this.e;
            fctl.b(obj);
            Object obj7 = obj6;
            dtiVar = (dti) obj;
            fdciVar = obj7;
            ((fdci) fdciVar).a = dtiVar;
            obj5 = ((fdci) obj4).a;
            if (obj5 instanceof dtg) {
                this.e = fdjxVar3;
                this.a = obj4;
                this.b = null;
                this.c = 2;
                if (this.d.v((dtg) obj5, this) != fcylVar) {
                    obj2 = obj4;
                    fdjxVar2 = fdjxVar3;
                    duuVar = this.d;
                    dusVar = new dus((fdci) obj2, duuVar, null);
                    this.e = fdjxVar2;
                    this.a = obj2;
                    this.c = 3;
                    if (duuVar.e(dusVar, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            fdjxVar = fdjxVar3;
        } else {
            if (i == 2) {
                obj2 = this.a;
                fdjxVar2 = (fdjx) this.e;
                fctl.b(obj);
                duuVar = this.d;
                dusVar = new dus((fdci) obj2, duuVar, null);
                this.e = fdjxVar2;
                this.a = obj2;
                this.c = 3;
                if (duuVar.e(dusVar, this) != fcylVar) {
                    obj3 = ((fdci) obj2).a;
                    if (obj3 instanceof dth) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                obj2 = this.a;
                fdjxVar2 = (fdjx) this.e;
                try {
                    fctl.b(obj);
                } catch (CancellationException unused) {
                    fdjxVar = fdjxVar2;
                    this.e = fdjxVar;
                    this.a = null;
                    this.c = 6;
                    if (this.d.q(this) != fcylVar) {
                        if (fdjy.g(fdjxVar)) {
                        }
                    }
                    return fcylVar;
                }
                obj3 = ((fdci) obj2).a;
                if (obj3 instanceof dth) {
                    duu duuVar2 = this.d;
                    obj3.getClass();
                    this.e = fdjxVar2;
                    this.a = null;
                    this.c = 4;
                    if (duuVar2.z((dth) obj3, this) != fcylVar) {
                        fdjxVar = fdjxVar2;
                    }
                    return fcylVar;
                }
                if (obj3 instanceof dte) {
                    duu duuVar3 = this.d;
                    this.e = fdjxVar2;
                    this.a = null;
                    this.c = 5;
                }
                fdjxVar = fdjxVar2;
            } else if (i == 4 || i == 5) {
                fdjxVar = (fdjx) this.e;
                try {
                    fctl.b(obj);
                } catch (CancellationException unused2) {
                    this.e = fdjxVar;
                    this.a = null;
                    this.c = 6;
                    if (this.d.q(this) != fcylVar) {
                    }
                    return fcylVar;
                }
            } else {
                fdjxVar = (fdjx) this.e;
                fctl.b(obj);
            }
        }
        if (fdjy.g(fdjxVar)) {
            return fctx.a;
        }
        fdciVar = new fdci();
        fdoa fdoaVar = this.d.h;
        if (fdoaVar != null) {
            this.e = fdjxVar;
            this.a = fdciVar;
            this.b = fdciVar;
            this.c = 1;
            Object objI = fdoaVar.i(this);
            if (objI != fcylVar) {
                fdjxVar3 = fdjxVar;
                obj6 = fdciVar;
                obj = objI;
                obj4 = obj6;
                Object obj72 = obj6;
                dtiVar = (dti) obj;
                fdciVar = obj72;
                ((fdci) fdciVar).a = dtiVar;
                obj5 = ((fdci) obj4).a;
                if (obj5 instanceof dtg) {
                }
            }
            return fcylVar;
        }
        obj4 = fdciVar;
        fdjxVar3 = fdjxVar;
        dtiVar = null;
        ((fdci) fdciVar).a = dtiVar;
        obj5 = ((fdci) obj4).a;
        if (obj5 instanceof dtg) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dut dutVar = new dut(this.d, fcxyVar);
        dutVar.e = obj;
        return dutVar;
    }
}
