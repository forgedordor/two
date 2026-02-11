package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class otf implements fdpm {
    final /* synthetic */ owr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public otf(owr owrVar) {
        this.a = owrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(osg osgVar, fcxy fcxyVar) throws Throwable {
        ote oteVar;
        if (fcxyVar instanceof ote) {
            oteVar = (ote) fcxyVar;
            int i = oteVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                oteVar.c = i - Integer.MIN_VALUE;
            } else {
                oteVar = new ote(this, fcxyVar);
            }
        }
        Object obj = oteVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oteVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                owr owrVar = this.a;
                oteVar.c = 1;
                if (owrVar.a(osgVar, oteVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (fdom unused) {
        }
        return fctx.a;
    }
}
