package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdve extends fdvo implements fduf, fdpl, fdww {
    private final fdhz a;
    private int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdve(Object obj) {
        this.a = new fdhz(obj, fdia.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean i(Object obj, Object obj2) {
        int i;
        fdvq[] fdvqVarArr;
        fdzi fdziVar;
        synchronized (this) {
            fdhz fdhzVar = this.a;
            Object obj3 = fdhzVar.a;
            if (obj != null && !fdbq.f(obj3, obj)) {
                return false;
            }
            if (fdbq.f(obj3, obj2)) {
                return true;
            }
            fdhzVar.c(obj2);
            int i2 = this.b;
            if ((i2 & 1) != 0) {
                this.b = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.b = i3;
            fdvq[] fdvqVarArr2 = this.d;
            while (true) {
                fdvh[] fdvhVarArr = (fdvh[]) fdvqVarArr2;
                if (fdvhVarArr != null) {
                    for (fdvh fdvhVar : fdvhVarArr) {
                        if (fdvhVar != null) {
                            while (true) {
                                AtomicReference atomicReference = fdvhVar.a;
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (fdziVar = fdvf.b)) {
                                    fdzi fdziVar2 = fdvf.a;
                                    if (obj4 != fdziVar2) {
                                        if (fdvg.a(atomicReference, obj4, fdziVar2)) {
                                            ((fdiu) obj4).w(fctx.a);
                                            break;
                                        }
                                    } else {
                                        if (fdvg.a(atomicReference, obj4, fdziVar)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.b;
                    if (i == i3) {
                        this.b = i3 + 1;
                        return true;
                    }
                    fdvqVarArr = this.d;
                }
                fdvqVarArr2 = fdvqVarArr;
                i3 = i;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:55:0x00e9) to fix multi-entry loop: BACK_EDGE: B:55:0x00e9 -> B:32:0x0081 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0081 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r14 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        if (defpackage.fdbq.f(r13, r14) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0081, code lost:
    
        if (r14 == r1) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:32:0x0081, B:47:0x00bb], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:36:0x008c, B:38:0x0092], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:38:0x0092, B:36:0x008c], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:38:0x0092, B:45:0x00aa], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:47:0x00bb, B:32:0x0081], limit reached: 58 */
    /* JADX WARN: Path cross not found for [B:54:0x00e7, B:55:0x00e9], limit reached: 58 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x0032, B:32:0x0081, B:34:0x0087, B:36:0x008c, B:45:0x00aa, B:47:0x00bb, B:49:0x00d7, B:50:0x00dc, B:52:0x00e2, B:54:0x00e7, B:38:0x0092, B:42:0x0099, B:19:0x0046, B:22:0x004e, B:31:0x0072, B:27:0x005f, B:29:0x0063), top: B:60:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x0032, B:32:0x0081, B:34:0x0087, B:36:0x008c, B:45:0x00aa, B:47:0x00bb, B:49:0x00d7, B:50:0x00dc, B:52:0x00e2, B:54:0x00e7, B:38:0x0092, B:42:0x0099, B:19:0x0046, B:22:0x004e, B:31:0x0072, B:27:0x005f, B:29:0x0063), top: B:60:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x0032, B:32:0x0081, B:34:0x0087, B:36:0x008c, B:45:0x00aa, B:47:0x00bb, B:49:0x00d7, B:50:0x00dc, B:52:0x00e2, B:54:0x00e7, B:38:0x0092, B:42:0x0099, B:19:0x0046, B:22:0x004e, B:31:0x0072, B:27:0x005f, B:29:0x0063), top: B:60:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v0, types: [fdve, fdvo] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [fdlr] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [fdlr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [fdpm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b9 -> B:32:0x0081). Please report as a decompilation issue!!! */
    @Override // defpackage.fduj, defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdvd fdvdVar;
        fdvh fdvhVar;
        fdpm fdpmVar2;
        ?? r2;
        ?? r8;
        Object obj;
        Object andSet;
        Object obj2;
        if (fcxyVar instanceof fdvd) {
            fdvdVar = (fdvd) fcxyVar;
            int i = fdvdVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdvdVar.f = i - Integer.MIN_VALUE;
            } else {
                fdvdVar = new fdvd(this, fcxyVar);
            }
        }
        Object obj3 = fdvdVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = fdvdVar.f;
        try {
            if (i2 == 0) {
                fctl.b(obj3);
                fdvhVar = (fdvh) n();
                boolean z = fdpmVar instanceof fdvj;
                fdpmVar2 = fdpmVar;
                if (z) {
                    fdvdVar.a = fdpmVar;
                    fdvdVar.g = fdvhVar;
                    fdvdVar.f = 1;
                    Object objB = ((fdvj) fdpmVar).b(fdvdVar);
                    fdpmVar2 = fdpmVar;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        obj = fdvdVar.c;
                        Object obj4 = fdvdVar.b;
                        fdvhVar = fdvdVar.g;
                        Object obj5 = fdvdVar.a;
                        fctl.b(obj3);
                        r2 = obj4;
                        r8 = obj5;
                        AtomicReference atomicReference = fdvhVar.a;
                        fdzi fdziVar = fdvf.a;
                        andSet = atomicReference.getAndSet(fdziVar);
                        andSet.getClass();
                        boolean z2 = fdkb.a;
                        if (andSet != fdvf.b) {
                        }
                        Object obj6 = this.a.a;
                        if (r2 != 0) {
                        }
                        if (obj != null) {
                        }
                        if (obj6 != fdwz.a) {
                        }
                        fdvdVar.a = r8;
                        fdvdVar.g = fdvhVar;
                        fdvdVar.b = r2;
                        fdvdVar.c = obj6;
                        fdvdVar.f = 2;
                        if (r8.fO(obj2, fdvdVar) != fcylVar) {
                        }
                        return fcylVar;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = fdvdVar.c;
                    r2 = fdvdVar.b;
                    fdvhVar = fdvdVar.g;
                    r8 = fdvdVar.a;
                    fctl.b(obj3);
                    Object obj62 = this.a.a;
                    if (r2 != 0) {
                        fdlw.g(r2);
                    }
                    if (obj != null) {
                        r2 = r2;
                        r8 = r8;
                    }
                    obj2 = obj62 != fdwz.a ? null : obj62;
                    fdvdVar.a = r8;
                    fdvdVar.g = fdvhVar;
                    fdvdVar.b = r2;
                    fdvdVar.c = obj62;
                    fdvdVar.f = 2;
                    if (r8.fO(obj2, fdvdVar) != fcylVar) {
                        obj = obj62;
                        r2 = r2;
                        r8 = r8;
                        AtomicReference atomicReference2 = fdvhVar.a;
                        fdzi fdziVar2 = fdvf.a;
                        andSet = atomicReference2.getAndSet(fdziVar2);
                        andSet.getClass();
                        boolean z22 = fdkb.a;
                        if (andSet != fdvf.b) {
                            fdvdVar.a = r8;
                            fdvdVar.g = fdvhVar;
                            fdvdVar.b = r2;
                            fdvdVar.c = obj;
                            fdvdVar.f = 3;
                            fdiu fdiuVar = new fdiu(fcym.c(fdvdVar), 1);
                            fdiuVar.B();
                            if (!fdvg.a(atomicReference2, fdziVar2, fdiuVar)) {
                                fdiuVar.w(fctx.a);
                            }
                            Object objM = fdiuVar.m();
                            if (objM == fcylVar) {
                                fdvdVar.getClass();
                            }
                            if (objM != fcylVar) {
                            }
                            if (fctx.a != fcylVar) {
                            }
                        }
                        Object obj622 = this.a.a;
                        if (r2 != 0) {
                        }
                        if (obj != null) {
                        }
                        if (obj622 != fdwz.a) {
                        }
                        fdvdVar.a = r8;
                        fdvdVar.g = fdvhVar;
                        fdvdVar.b = r2;
                        fdvdVar.c = obj622;
                        fdvdVar.f = 2;
                        if (r8.fO(obj2, fdvdVar) != fcylVar) {
                        }
                    }
                    return fcylVar;
                }
                fdvhVar = fdvdVar.g;
                ?? r13 = fdvdVar.a;
                fctl.b(obj3);
                fdpmVar2 = r13;
            }
            r2 = (fdlr) fdvdVar.u().get(fdlr.c);
            r8 = fdpmVar2;
            obj = null;
            Object obj6222 = this.a.a;
            if (r2 != 0) {
            }
            if (obj != null) {
            }
            if (obj6222 != fdwz.a) {
            }
            fdvdVar.a = r8;
            fdvdVar.g = fdvhVar;
            fdvdVar.b = r2;
            fdvdVar.c = obj6222;
            fdvdVar.f = 2;
            if (r8.fO(obj2, fdvdVar) != fcylVar) {
            }
            return fcylVar;
        } catch (Throwable th) {
            o(fdvhVar);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduf, defpackage.fdvc
    public final Object c() {
        fdzi fdziVar = fdwz.a;
        Object obj = this.a.a;
        if (obj == fdziVar) {
            return null;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduj
    public final List d() {
        return fcva.b(c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue
    public final void e() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduf
    public final void f(Object obj) {
        if (obj == null) {
            obj = fdwz.a;
        }
        i(null, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue, defpackage.fdpm
    public final Object fO(Object obj, fcxy fcxyVar) {
        f(obj);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduf
    public final boolean g(Object obj, Object obj2) {
        if (obj == null) {
            obj = fdwz.a;
        }
        if (obj2 == null) {
            obj2 = fdwz.a;
        }
        return i(obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue
    public final boolean h(Object obj) {
        f(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdww
    public final fdpl hM(fcyh fcyhVar, int i, int i2) {
        return fdvf.b(this, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvo
    public final /* synthetic */ fdvq j() {
        return new fdvh();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvo
    public final /* bridge */ /* synthetic */ fdvq[] m() {
        return new fdvh[2];
    }
}
