package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aait extends fcyz implements fdat {
    int a;
    final /* synthetic */ aaiu b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aait(aaiu aaiuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aaiuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aait) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r1.fO(r5, r4) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.c;
            final aaiu aaiuVar = this.b;
            fdap fdapVar = new fdap() { // from class: aaiq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    aaio aaioVar = (aaio) obj2;
                    long j = aaioVar.c;
                    aaiu aaiuVar2 = aaiuVar;
                    boolean z = false;
                    if (j <= 0) {
                        auvw.k(aaiuVar2.a, null, null, new aais(aaiuVar2, null), 3);
                    } else {
                        long j2 = aaioVar.b;
                        long jLongValue = ((Number) aaiuVar2.d.b()).longValue();
                        long j3 = aaioVar.c;
                        Object objB = aaiuVar2.e.b();
                        objB.getClass();
                        long jLongValue2 = j3 + ((Number) objB).longValue();
                        long epochMilli = aaiuVar2.c.f().toEpochMilli();
                        if (j2 < jLongValue && jLongValue2 < epochMilli) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            };
            this.c = fdpmVar;
            this.a = 1;
            obj = crrj.a(aaiuVar.b, fdapVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.c;
        fctl.b(obj);
        this.c = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aait aaitVar = new aait(this.b, fcxyVar);
        aaitVar.c = obj;
        return aaitVar;
    }
}
