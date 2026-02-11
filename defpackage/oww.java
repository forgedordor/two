package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oww {
    private final owz a;
    private final feav b = new feaz();
    private fdlr c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oww(owz owzVar) {
        this.a = owzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdlr fdlrVar, fcxy fcxyVar) throws Throwable {
        owu owuVar;
        feav feavVar;
        if (fcxyVar instanceof owu) {
            owuVar = (owu) fcxyVar;
            int i = owuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                owuVar.d = i - Integer.MIN_VALUE;
            } else {
                owuVar = new owu(this, fcxyVar);
            }
        }
        Object obj = owuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = owuVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.b;
            owuVar.a = fdlrVar;
            owuVar.e = (feaz) feavVar;
            owuVar.d = 1;
            if (feavVar.b(owuVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = owuVar.e;
            Object obj2 = owuVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            fdlrVar = obj2;
        }
        try {
            if (fdlrVar == this.c) {
                this.c = null;
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (r2.o(r0) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdlr fdlrVar, fcxy fcxyVar) throws Throwable {
        owv owvVar;
        feav feavVar;
        Throwable th;
        feav feavVar2;
        fdlr fdlrVar2;
        if (fcxyVar instanceof owv) {
            owvVar = (owv) fcxyVar;
            int i = owvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                owvVar.d = i - Integer.MIN_VALUE;
            } else {
                owvVar = new owv(this, fcxyVar);
            }
        }
        Object obj = owvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = owvVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.b;
                owvVar.a = fdlrVar;
                owvVar.e = (feaz) feavVar;
                owvVar.d = 1;
                if (feavVar.b(owvVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = owvVar.e;
                Object obj2 = owvVar.a;
                try {
                    fctl.b(obj);
                    fdlrVar2 = obj2;
                    this.c = fdlrVar2;
                    feavVar2.d();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = owvVar.e;
            Object obj3 = owvVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            fdlrVar = obj3;
            fdlr fdlrVar3 = this.c;
            if (fdlrVar3 != null) {
                fdlrVar3.v();
            }
            if (fdlrVar3 != null) {
                fdlrVar3.t(new owt(this.a));
            }
            if (fdlrVar3 != null) {
                owvVar.a = fdlrVar;
                owvVar.e = (feaz) feavVar;
                owvVar.d = 2;
            }
            fdlrVar2 = fdlrVar;
            feavVar2 = feavVar;
            this.c = fdlrVar2;
            feavVar2.d();
            return true;
        } catch (Throwable th3) {
            feav feavVar3 = feavVar;
            th = th3;
            feavVar2 = feavVar3;
            feavVar2.d();
            throw th;
        }
    }
}
