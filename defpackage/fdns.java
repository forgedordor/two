package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class fdns extends fdbo implements fdau {
    public static final fdns a = new fdns();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdns() {
        super(3, fdnw.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        return defpackage.fctx.a;
     */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        fdoh fdohVar;
        fdnw fdnwVar = (fdnw) obj;
        fear fearVar = (fear) obj2;
        fdoh fdohVar2 = (fdoh) fdnwVar.d.a;
        while (true) {
            if (fdnwVar.y()) {
                fearVar.i(fdny.l);
                break;
            }
            long jB = fdnwVar.b.b();
            long j = fdny.b;
            long j2 = jB / j;
            int i = (int) (jB % j);
            if (fdohVar2.b != j2) {
                fdoh fdohVarS = fdnwVar.s(j2, fdohVar2);
                if (fdohVarS != null) {
                    fdohVar = fdohVarS;
                } else {
                    continue;
                }
            } else {
                fdohVar = fdohVar2;
            }
            Object objN = fdnwVar.n(fdohVar, i, jB, fearVar);
            fdoh fdohVar3 = fdohVar;
            if (objN == fdny.m) {
                fdne fdneVar = fearVar instanceof fdne ? (fdne) fearVar : null;
                if (fdneVar != null) {
                    fdnw.D(fdneVar, fdohVar3, i);
                }
            } else if (objN == fdny.o) {
                if (jB < fdnwVar.h()) {
                    fdohVar3.p();
                }
                fdohVar2 = fdohVar3;
            } else {
                if (objN == fdny.n) {
                    throw new IllegalStateException("unexpected");
                }
                fdohVar3.p();
                fearVar.i(objN);
            }
        }
    }
}
