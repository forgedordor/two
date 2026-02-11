package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdqt implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ fdau b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdqt(fdpl fdplVar, fdau fdauVar) {
        this.a = fdplVar;
        this.b = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdqs fdqsVar;
        fdxb fdxbVar;
        Throwable th;
        fdxb fdxbVar2;
        if (fcxyVar instanceof fdqs) {
            fdqsVar = (fdqs) fcxyVar;
            int i = fdqsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdqsVar.b = i - Integer.MIN_VALUE;
            } else {
                fdqsVar = new fdqs(this, fcxyVar);
            }
        }
        Object obj = fdqsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdqsVar.b;
        try {
        } catch (Throwable th2) {
            fdvm fdvmVar = new fdvm(th2);
            fdau fdauVar = this.b;
            fdqsVar.d = th2;
            fdqsVar.b = 2;
            if (fdra.a(fdvmVar, fdauVar, th2, fdqsVar) != fcylVar) {
                throw th2;
            }
        }
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdpl fdplVar = this.a;
                fdqsVar.d = fdpmVar;
                fdqsVar.b = 1;
                if (fdplVar.a(fdpmVar, fdqsVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    Throwable th3 = (Throwable) fdqsVar.d;
                    fctl.b(obj);
                    throw th3;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdxbVar2 = (fdxb) fdqsVar.d;
                try {
                    fctl.b(obj);
                    fdxbVar2.f();
                    return fctx.a;
                } catch (Throwable th4) {
                    th = th4;
                    fdxbVar2.f();
                    throw th;
                }
            }
            fdpmVar = (fdpm) fdqsVar.d;
            fctl.b(obj);
            fdau fdauVar2 = this.b;
            fdqsVar.d = fdxbVar;
            fdqsVar.b = 3;
            if (fdauVar2.a(fdxbVar, null, fdqsVar) != fcylVar) {
                fdxbVar2 = fdxbVar;
                fdxbVar2.f();
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th5) {
            th = th5;
            fdxbVar2 = fdxbVar;
            fdxbVar2.f();
            throw th;
        }
        fdxbVar = new fdxb(fdpmVar, fdqsVar.u());
    }
}
