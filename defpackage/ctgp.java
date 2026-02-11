package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctgp extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctgq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctgp(ctgq ctgqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctgqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctgp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r13 != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        r13 = (defpackage.csmb) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r13.b == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
    
        if (r13.a == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ac, code lost:
    
        return java.lang.Boolean.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c8, code lost:
    
        if (r13 == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cf, code lost:
    
        if (((defpackage.abzu) r13) != defpackage.abzu.YES) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d2, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d7, code lost:
    
        return java.lang.Boolean.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r1 != 4) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            if (!crtr.e()) {
                return false;
            }
            ListenableFuture listenableFutureA = this.b.b.a();
            listenableFutureA.getClass();
            this.a = 1;
            obj = fdxs.c(listenableFutureA, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    return false;
                }
                cslj csljVar = (cslj) this.b.d.b();
                this.a = 3;
                obj = csljVar.c(this);
                if (obj != fcylVar) {
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
            if (i != 3) {
            }
            if (((Boolean) obj).booleanValue()) {
                return false;
            }
            if (crtr.c()) {
                ctgq ctgqVar = this.b;
                csmf csmfVar = (csmf) ctgqVar.c.b();
                this.a = 4;
                obj = csmfVar.c(ctgqVar.e, this);
            } else {
                ctgq ctgqVar2 = this.b;
                eiju eijuVarA = ((abzv) ctgqVar2.f.b()).a(ctgqVar2.e, etfy.a.a);
                this.a = 5;
                obj = fdxs.c(eijuVarA, this);
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (((ctgv) obj).b > 0) {
            return false;
        }
        csmf csmfVar2 = (csmf) this.b.c.b();
        this.a = 2;
        obj = csmfVar2.d(this);
        if (obj != fcylVar) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctgp(this.b, fcxyVar);
    }
}
