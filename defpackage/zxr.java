package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zxr implements fdpm {
    final /* synthetic */ gun a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zxr(gun gunVar) {
        this.a = gunVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(aafw aafwVar, fcxy fcxyVar) throws Throwable {
        zxq zxqVar;
        if (fcxyVar instanceof zxq) {
            zxqVar = (zxq) fcxyVar;
            int i = zxqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zxqVar.c = i - Integer.MIN_VALUE;
            } else {
                zxqVar = new zxq(this, fcxyVar);
            }
        }
        zxq zxqVar2 = zxqVar;
        Object objC = zxqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zxqVar2.c;
        if (i2 == 0) {
            fctl.b(objC);
            gun gunVar = this.a;
            String str = aafwVar.b;
            String str2 = aafwVar.c;
            boolean z = aafwVar.d;
            int i3 = aafwVar.g;
            zxqVar2.d = aafwVar;
            zxqVar2.c = 1;
            objC = gunVar.c(str, str2, z, i3, zxqVar2);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aafwVar = zxqVar2.d;
            fctl.b(objC);
        }
        int iOrdinal = ((gvc) objC).ordinal();
        if (iOrdinal == 0) {
            aafwVar.e.invoke();
        } else {
            if (iOrdinal != 1) {
                throw new fctg();
            }
            aafwVar.f.invoke();
        }
        return fctx.a;
    }
}
