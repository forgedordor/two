package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnej implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ dneq b;
    final /* synthetic */ dnce c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnej(fdpm fdpmVar, dneq dneqVar, dnce dnceVar) {
        this.a = fdpmVar;
        this.b = dneqVar;
        this.c = dnceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(dneb dnebVar, fcxy fcxyVar) throws Throwable {
        dnei dneiVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof dnei) {
            dneiVar = (dnei) fcxyVar;
            int i = dneiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dneiVar.d = i - Integer.MIN_VALUE;
            } else {
                dneiVar = new dnei(this, fcxyVar);
            }
        }
        Object obj = dneiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dneiVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdpm fdpmVar2 = this.a;
            dneq dneqVar = this.b;
            dnce dnceVar = this.c;
            dneiVar.a = fdpmVar2;
            dneiVar.d = 1;
            dnfa dnfaVar = dneqVar.f;
            Object objD = dnfaVar.d(dnebVar, dnfaVar.b.a(), dnceVar, 50, dneiVar);
            if (objD != fcylVar) {
                obj = objD;
                fdpmVar = fdpmVar2;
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
        Object obj2 = dneiVar.a;
        fctl.b(obj);
        fdpmVar = obj2;
        dneiVar.a = null;
        dneiVar.d = 2;
    }
}
