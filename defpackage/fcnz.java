package defpackage;

import io.grpc.Status;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcnz extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ fdap e;
    final /* synthetic */ fdpl f;
    final /* synthetic */ fcnq g;
    final /* synthetic */ fbsm h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcnz(fdap fdapVar, fdpl fdplVar, fcnq fcnqVar, fbsm fbsmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = fdapVar;
        this.f = fdplVar;
        this.g = fcnqVar;
        this.h = fbsmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fcnz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0007 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
    
        if (r10.a(r6, r9) != r0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        ?? r1;
        Throwable thC;
        feav feavVar;
        Object obj2;
        Throwable th;
        feav feavVar2;
        Status statusD;
        fbrg fbrgVar;
        Object obj3;
        feav feavVar3;
        feav feavVar4;
        feav feazVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        try {
        } catch (Throwable th2) {
            objA = fctl.a(th2);
            r1 = i;
        }
        if (i == 0) {
            fctl.b(obj);
            feazVar = new feaz();
            ?? atomicBoolean = new AtomicBoolean(false);
            fdap fdapVar = this.e;
            fdpl fdplVar = this.f;
            fcnq fcnqVar = this.g;
            fbsm fbsmVar = this.h;
            fdpl fdplVar2 = (fdpl) fdapVar.invoke(fdplVar);
            fcny fcnyVar = new fcny(atomicBoolean, feazVar, fcnqVar, fbsmVar);
            this.i = feazVar;
            this.a = atomicBoolean;
            this.d = 1;
            i = atomicBoolean;
        } else {
            if (i != 1) {
                if (i != 2) {
                    obj3 = this.c;
                    ?? r12 = this.b;
                    fbrgVar = (fbrg) this.a;
                    statusD = (Status) this.i;
                    fctl.b(obj);
                    feavVar4 = r12;
                    try {
                        ((fbsm) obj3).a(statusD, fbrgVar);
                        feavVar4.d();
                        return fctx.a;
                    } finally {
                    }
                }
                obj2 = this.c;
                ?? r2 = this.b;
                th = (Throwable) this.a;
                feavVar2 = (feav) this.i;
                fctl.b(obj);
                feavVar3 = r2;
                try {
                    ((fbsm) obj2).b(new fbrg());
                    feavVar3.d();
                    thC = th;
                    feavVar = feavVar2;
                    statusD = thC == null ? Status.b : thC instanceof CancellationException ? Status.c.d(thC) : Status.c(thC);
                    if (thC != null || (fbrgVar = Status.a(thC)) == null) {
                        fbrg fbrgVar2 = new fbrg();
                    }
                    fbrgVar = fbrgVar2;
                    fbsm fbsmVar2 = this.h;
                    this.i = statusD;
                    this.a = fbrgVar;
                    this.b = feavVar;
                    this.c = fbsmVar2;
                    this.d = 3;
                    if (feavVar.b(this) != fcylVar) {
                        obj3 = fbsmVar2;
                        feavVar4 = feavVar;
                        ((fbsm) obj3).a(statusD, fbrgVar);
                        feavVar4.d();
                        return fctx.a;
                    }
                    return fcylVar;
                } finally {
                }
            }
            ?? r13 = (AtomicBoolean) this.a;
            feazVar = (feav) this.i;
            fctl.b(obj);
            i = r13;
        }
        objA = fctx.a;
        r1 = i;
        thC = fctk.c(objA);
        if (thC != null || !r1.compareAndSet(false, true)) {
            feavVar = feazVar;
            statusD = thC == null ? Status.b : thC instanceof CancellationException ? Status.c.d(thC) : Status.c(thC);
            if (thC != null) {
            }
            fbrg fbrgVar22 = new fbrg();
            fbrgVar = fbrgVar22;
            fbsm fbsmVar22 = this.h;
            this.i = statusD;
            this.a = fbrgVar;
            this.b = feavVar;
            this.c = fbsmVar22;
            this.d = 3;
            if (feavVar.b(this) != fcylVar) {
            }
            return fcylVar;
        }
        obj2 = this.h;
        this.i = feazVar;
        this.a = null;
        this.b = feazVar;
        this.c = obj2;
        this.d = 2;
        if (feazVar.b(this) != fcylVar) {
            th = thC;
            feav feavVar5 = feazVar;
            feavVar2 = feavVar5;
            feavVar3 = feavVar5;
            ((fbsm) obj2).b(new fbrg());
            feavVar3.d();
            thC = th;
            feavVar = feavVar2;
            statusD = thC == null ? Status.b : thC instanceof CancellationException ? Status.c.d(thC) : Status.c(thC);
            if (thC != null) {
            }
            fbrg fbrgVar222 = new fbrg();
            fbrgVar = fbrgVar222;
            fbsm fbsmVar222 = this.h;
            this.i = statusD;
            this.a = fbrgVar;
            this.b = feavVar;
            this.c = fbsmVar222;
            this.d = 3;
            if (feavVar.b(this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fcnz fcnzVar = new fcnz(this.e, this.f, this.g, this.h, fcxyVar);
        fcnzVar.i = obj;
        return fcnzVar;
    }
}
