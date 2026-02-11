package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdqv implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdqv(fdpl fdplVar, fdat fdatVar) {
        this.a = fdplVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0020 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
    
        if (r8 != r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [fdpm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [fdxb] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v7, types: [fdxb] */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdqu fdquVar;
        fdpm fdpmVar2;
        fdce fdceVar;
        if (fcxyVar instanceof fdqu) {
            fdquVar = (fdqu) fcxyVar;
            int i = fdquVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdquVar.b = i - Integer.MIN_VALUE;
            } else {
                fdquVar = new fdqu(this, fcxyVar);
            }
        }
        Object obj = fdquVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdquVar.b;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdce fdceVar2 = new fdce();
                fdceVar2.a = true;
                fdpl fdplVar = this.a;
                fdqx fdqxVar = new fdqx(fdceVar2, fdpmVar);
                fdquVar.d = fdpmVar;
                fdquVar.e = fdceVar2;
                fdquVar.b = 1;
                if (fdplVar.a(fdqxVar, fdquVar) != fcylVar) {
                    fdpmVar2 = fdpmVar;
                    fdceVar = fdceVar2;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdxb fdxbVar = (fdxb) fdquVar.d;
                fctl.b(obj);
                fdpmVar = fdxbVar;
                return fctx.a;
            }
            fdceVar = fdquVar.e;
            ?? r2 = fdquVar.d;
            fctl.b(obj);
            fdpmVar2 = r2;
            if (fdceVar.a) {
                fdxb fdxbVar2 = new fdxb(fdpmVar2, fdquVar.u());
                fdat fdatVar = this.b;
                fdquVar.d = fdxbVar2;
                fdquVar.e = null;
                fdquVar.b = 2;
                Object objA = fdatVar.a(fdxbVar2, fdquVar);
                fdpmVar = fdxbVar2;
            }
            return fctx.a;
        } finally {
            fdpmVar.f();
        }
    }
}
