package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ook implements fdpm {
    final /* synthetic */ fdcg a;
    final /* synthetic */ fdpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ook(fdcg fdcgVar, fdpm fdpmVar) {
        this.a = fdcgVar;
        this.b = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fcvv fcvvVar, fcxy fcxyVar) throws Throwable {
        ooj oojVar;
        if (fcxyVar instanceof ooj) {
            oojVar = (ooj) fcxyVar;
            int i = oojVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                oojVar.c = i - Integer.MIN_VALUE;
            } else {
                oojVar = new ooj(this, fcxyVar);
            }
        }
        Object obj = oojVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oojVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fcvvVar.getClass();
            if (fcvvVar.a > this.a.a) {
                fdpm fdpmVar = this.b;
                Object obj2 = fcvvVar.b;
                oojVar.d = fcvvVar;
                oojVar.c = 1;
                if (fdpmVar.fO(obj2, oojVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fcvvVar = oojVar.d;
        fctl.b(obj);
        this.a.a = fcvvVar.a;
        return fctx.a;
    }
}
