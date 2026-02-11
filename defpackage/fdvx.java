package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdvx implements fdpm {
    final /* synthetic */ fdlr a;
    final /* synthetic */ febb b;
    final /* synthetic */ fdxf c;
    final /* synthetic */ fdos d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdvx(fdlr fdlrVar, febb febbVar, fdos fdosVar, fdxf fdxfVar) {
        this.a = fdlrVar;
        this.b = febbVar;
        this.d = fdosVar;
        this.c = fdxfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdvw fdvwVar;
        fdpl fdplVar2;
        if (fcxyVar instanceof fdvw) {
            fdvwVar = (fdvw) fcxyVar;
            int i = fdvwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdvwVar.d = i - Integer.MIN_VALUE;
            } else {
                fdvwVar = new fdvw(this, fcxyVar);
            }
        }
        Object obj = fdvwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fdvwVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar = this.a;
            if (fdlrVar != null) {
                fdlw.g(fdlrVar);
            }
            febb febbVar = this.b;
            fdvwVar.a = fdplVar;
            fdvwVar.d = 1;
            fdplVar2 = fdplVar;
            if (febbVar.g(fdvwVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = fdvwVar.a;
            fctl.b(obj);
            fdplVar2 = obj2;
        }
        fdil.d(this.d, null, null, new fdvv(fdplVar2, this.c, this.b, null), 3);
        return fctx.a;
    }
}
