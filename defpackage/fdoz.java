package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdoz implements fdpl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdoy fdoyVar;
        Throwable th;
        fdxb fdxbVar;
        if (fcxyVar instanceof fdoy) {
            fdoyVar = (fdoy) fcxyVar;
            int i = fdoyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdoyVar.c = i - Integer.MIN_VALUE;
            } else {
                fdoyVar = new fdoy(this, fcxyVar);
            }
        }
        Object obj = fdoyVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdoyVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdxbVar = fdoyVar.d;
            try {
                fctl.b(obj);
                fdxbVar.f();
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                fdxbVar.f();
                throw th;
            }
        }
        fctl.b(obj);
        fdxb fdxbVar2 = new fdxb(fdpmVar, fdoyVar.u());
        try {
            fdoyVar.d = fdxbVar2;
            fdoyVar.c = 1;
            if (b(fdxbVar2, fdoyVar) == obj2) {
                return obj2;
            }
            fdxbVar = fdxbVar2;
            fdxbVar.f();
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            fdxbVar = fdxbVar2;
            fdxbVar.f();
            throw th;
        }
    }

    public abstract Object b(fdpm fdpmVar, fcxy fcxyVar);
}
