package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdqz implements fdpl {
    final /* synthetic */ fdat a;
    final /* synthetic */ fdpl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdqz(fdat fdatVar, fdpl fdplVar) {
        this.a = fdatVar;
        this.b = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r7.a(r2, r0) != r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdqy fdqyVar;
        Throwable th;
        fdxb fdxbVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof fdqy) {
            fdqyVar = (fdqy) fcxyVar;
            int i = fdqyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdqyVar.b = i - Integer.MIN_VALUE;
            } else {
                fdqyVar = new fdqy(this, fcxyVar);
            }
        }
        Object obj = fdqyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdqyVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdxb fdxbVar2 = new fdxb(fdpmVar, fdqyVar.u());
            try {
                fdat fdatVar = this.a;
                fdqyVar.d = fdpmVar;
                fdqyVar.e = fdxbVar2;
                fdqyVar.b = 1;
                if (fdatVar.a(fdxbVar2, fdqyVar) != fcylVar) {
                    fdpmVar2 = fdpmVar;
                    fdxbVar = fdxbVar2;
                    fdxbVar.f();
                    fdpl fdplVar = this.b;
                    fdqyVar.d = null;
                    fdqyVar.e = null;
                    fdqyVar.b = 2;
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                fdxbVar = fdxbVar2;
                fdxbVar.f();
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fdxbVar = fdqyVar.e;
        Object obj2 = fdqyVar.d;
        try {
            fctl.b(obj);
            fdpmVar2 = obj2;
            fdxbVar.f();
            fdpl fdplVar2 = this.b;
            fdqyVar.d = null;
            fdqyVar.e = null;
            fdqyVar.b = 2;
        } catch (Throwable th3) {
            th = th3;
            fdxbVar.f();
            throw th;
        }
    }
}
