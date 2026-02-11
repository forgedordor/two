package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cscv extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ cscu f;
    final /* synthetic */ cscx g;
    final /* synthetic */ csch h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cscv(cscu cscuVar, cscx cscxVar, csch cschVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = cscuVar;
        this.g = cscxVar;
        this.h = cschVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cscv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x0028 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [cscu] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarB;
        ?? r3;
        Object obj2;
        Object objD;
        csch cschVar;
        cscu cscuVar;
        ?? r6;
        ?? r5;
        csdd csddVar;
        csdb csdbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        try {
            if (i == 0) {
                fctl.b(obj);
                cscu cscuVar2 = this.f;
                csch cschVar2 = this.h;
                cscx cscxVar = this.g;
                eieuVarB = cscuVar2.b();
                try {
                    this.a = eieuVarB;
                    this.b = cscuVar2;
                    this.c = cschVar2;
                    this.d = cscxVar;
                    this.e = 1;
                    objD = cscuVar2.d(cschVar2, this);
                    if (objD != fcylVar) {
                        cschVar = cschVar2;
                        obj2 = cscxVar;
                        cscuVar = cscuVar2;
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    r3 = cschVar2;
                    obj2 = cscxVar;
                    r5 = cscuVar2;
                    r6 = eieuVarB;
                    ((csed) ((cscx) obj2).e.b()).b(((csch) r3).r.a, th, r5.a(), eoeo.MESSAGE_RECEIPT, 0);
                    fctx fctxVar = fctx.a;
                    fczl.a(r6, null);
                    return fctxVar;
                }
            }
            if (i != 1) {
                csddVar = (csdd) this.a;
                fctl.b(obj);
                csdbVar = csddVar.e;
                if (csdbVar != null) {
                    ((csda) this.g.b.b()).a(this.h, csdbVar, this.f.a());
                }
                if (csddVar.d != null) {
                    csks csksVar = (csks) this.g.c.b();
                    cscu cscuVar3 = this.f;
                    csch cschVar3 = this.h;
                    csdl csdlVarA = cscuVar3.a();
                    csdlVarA.getClass();
                    cschVar3.getClass();
                    csddVar.getClass();
                    csksVar.b(csdlVarA, cschVar3.h, csddVar, 0);
                }
                return fctx.a;
            }
            obj2 = this.d;
            r3 = this.c;
            r5 = this.b;
            r6 = (Closeable) this.a;
            try {
                fctl.b(obj);
                eieuVarB = r6;
                cscuVar = r5;
                cschVar = r3;
                objD = obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ((csed) ((cscx) obj2).e.b()).b(((csch) r3).r.a, th, r5.a(), eoeo.MESSAGE_RECEIPT, 0);
                    fctx fctxVar2 = fctx.a;
                    fczl.a(r6, null);
                    return fctxVar2;
                } finally {
                }
            }
            csdd csddVar2 = (csdd) objD;
            fczl.a(eieuVarB, null);
            cseu cseuVar = (cseu) this.g.d.b();
            csev csevVar = new csev(this.h, csddVar2, this.f.a(), eoeo.MESSAGE_RECEIPT, null, false, 48);
            this.a = csddVar2;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = 2;
            if (cseuVar.b(csevVar, this) != fcylVar) {
                csddVar = csddVar2;
                csdbVar = csddVar.e;
                if (csdbVar != null) {
                }
                if (csddVar.d != null) {
                }
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            r3 = cschVar;
            r5 = cscuVar;
            r6 = eieuVarB;
            ((csed) ((cscx) obj2).e.b()).b(((csch) r3).r.a, th, r5.a(), eoeo.MESSAGE_RECEIPT, 0);
            fctx fctxVar22 = fctx.a;
            fczl.a(r6, null);
            return fctxVar22;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cscv(this.f, this.g, this.h, fcxyVar);
    }
}
