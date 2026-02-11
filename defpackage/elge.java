package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class elge implements fdap {
    private final feav a = new feaz();
    private elgg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elge(fdap fdapVar) {
        this.b = new elgf(fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        elgd elgdVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        Object obj;
        if (fcxyVar instanceof elgd) {
            elgdVar = (elgd) fcxyVar;
            int i = elgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                elgdVar.c = i - Integer.MIN_VALUE;
            } else {
                elgdVar = new elgd(this, fcxyVar);
            }
        }
        Object obj2 = elgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = elgdVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                feavVar = this.a;
                elgdVar.d = (feaz) feavVar;
                elgdVar.c = 1;
                if (feavVar.b(elgdVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = elgdVar.d;
                try {
                    fctl.b(obj2);
                    this.b = new elgc(obj2);
                    feav feavVar3 = feavVar2;
                    obj = obj2;
                    feavVar = feavVar3;
                    feavVar.d();
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = elgdVar.d;
            fctl.b(obj2);
            feavVar = feazVar;
            elgg elggVar = this.b;
            if (elggVar instanceof elgc) {
                obj = ((elgc) elggVar).a;
                feavVar.d();
                return obj;
            }
            if (!(elggVar instanceof elgf)) {
                throw new fctg();
            }
            fdap fdapVar = ((elgf) elggVar).a;
            elgdVar.d = (feaz) feavVar;
            elgdVar.c = 2;
            Object objInvoke = fdapVar.invoke(elgdVar);
            if (objInvoke != fcylVar) {
                feavVar2 = feavVar;
                obj2 = objInvoke;
                this.b = new elgc(obj2);
                feav feavVar32 = feavVar2;
                obj = obj2;
                feavVar = feavVar32;
                feavVar.d();
                return obj;
            }
            return fcylVar;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        fcxy fcxyVar = (fcxy) obj;
        elgg elggVar = this.b;
        if (elggVar instanceof elgc) {
            return ((elgc) elggVar).a;
        }
        if (elggVar instanceof elgf) {
            return a(fcxyVar);
        }
        throw new fctg();
    }
}
