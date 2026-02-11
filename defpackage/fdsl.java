package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdsl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdsl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdsk fdskVar;
        if (fcxyVar instanceof fdsk) {
            fdskVar = (fdsk) fcxyVar;
            int i = fdskVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdskVar.c = i - Integer.MIN_VALUE;
            } else {
                fdskVar = new fdsk(this, fcxyVar);
            }
        }
        Object obj = fdskVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdskVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdpm fdpmVar = this.a;
            fdskVar.c = 1;
            if (fdpy.c(fdpmVar, fdplVar, fdskVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return fctx.a;
    }
}
