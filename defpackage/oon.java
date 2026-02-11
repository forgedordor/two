package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oon implements fdpm {
    final /* synthetic */ ooq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oon(ooq ooqVar) {
        this.a = ooqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r7.a.b(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fcvv fcvvVar, fcxy fcxyVar) throws Throwable {
        oom oomVar;
        if (fcxyVar instanceof oom) {
            oomVar = (oom) fcxyVar;
            int i = oomVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                oomVar.c = i - Integer.MIN_VALUE;
            } else {
                oomVar = new oom(this, fcxyVar);
            }
        }
        Object obj = oomVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oomVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ooq ooqVar = this.a;
            oomVar.d = fcvvVar;
            oomVar.c = 1;
            if (ooqVar.b.fO(fcvvVar, oomVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        fcvvVar = oomVar.d;
        fctl.b(obj);
        ooq ooqVar2 = this.a;
        oomVar.d = null;
        oomVar.c = 2;
    }
}
