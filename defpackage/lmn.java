package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class lmn {
    private final feav a = new feaz();
    public final fdjc c = new fdjd();

    protected abstract Object a(fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        lmm lmmVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        if (fcxyVar instanceof lmm) {
            lmmVar = (lmm) fcxyVar;
            int i = lmmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmmVar.c = i - Integer.MIN_VALUE;
            } else {
                lmmVar = new lmm(this, fcxyVar);
            }
        }
        Object obj = lmmVar.a;
        Object obj2 = fcyl.a;
        int i2 = lmmVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.c.y()) {
                    return fctx.a;
                }
                feavVar = this.a;
                lmmVar.d = (feaz) feavVar;
                lmmVar.c = 1;
                if (feavVar.b(lmmVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = lmmVar.d;
                try {
                    fctl.b(obj);
                    ((fdme) this.c).R(fctx.a);
                    feavVar2.d();
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = lmmVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            if (this.c.y()) {
                fctx fctxVar = fctx.a;
                feavVar.d();
                return fctxVar;
            }
            lmmVar.d = (feaz) feavVar;
            lmmVar.c = 2;
            if (a(lmmVar) != obj2) {
                feavVar2 = feavVar;
                ((fdme) this.c).R(fctx.a);
                feavVar2.d();
                return fctx.a;
            }
            return obj2;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }
}
