package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caag implements caap {
    private static final cqce a = cqce.g("BugleCms", "CmsInitialSyncErrorHandler");
    private final bzmy b;
    private final cpmi c;
    private final aukz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caag(bzmy bzmyVar, cpmi cpmiVar, aukz aukzVar) {
        this.b = bzmyVar;
        this.c = cpmiVar;
        this.d = aukzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caap
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, cayy cayyVar, caas caasVar, Exception exc, fcxy fcxyVar) {
        return b((bzzy) obj, obj2, cayyVar, exc, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bb, code lost:
    
        if (defpackage.fdxs.c(r13, r1) == r2) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bzzy bzzyVar, Object obj, cayy cayyVar, Exception exc, fcxy fcxyVar) throws Throwable {
        caaf caafVar;
        int i;
        bzzy bzzyVar2;
        if (fcxyVar instanceof caaf) {
            caafVar = (caaf) fcxyVar;
            int i2 = caafVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                caafVar.d = i2 - Integer.MIN_VALUE;
            } else {
                caafVar = new caaf(this, fcxyVar);
            }
        }
        Object obj2 = caafVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = caafVar.d;
        if (i3 == 0) {
            fctl.b(obj2);
            a.n("CMS sync encountered a permanent failure and will halt");
            if (obj instanceof cang) {
                aukz aukzVar = this.d;
                cank cankVarB = cank.b(((cang) obj).e);
                if (cankVarB == null) {
                    cankVarB = cank.NONE;
                }
                cankVarB.getClass();
                int iOrdinal = cankVarB.ordinal();
                if (iOrdinal != 0) {
                    int i4 = 5;
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            i = 3;
                            if (iOrdinal == 3) {
                                i = 4;
                            } else if (iOrdinal != 4) {
                                if (iOrdinal != 5) {
                                    throw new fctg();
                                }
                                i = 2;
                            }
                        } else {
                            i4 = 6;
                        }
                    }
                    i = i4;
                } else {
                    i = 1;
                }
                aukzVar.w(i, ((caxm) cayyVar.a()).c - 1, exc == null ? new RuntimeException("Error info lost.") : exc, 3, null);
            }
            eiju eijuVarB = this.b.b(1);
            caafVar.a = bzzyVar;
            caafVar.d = 1;
            bzzyVar2 = bzzyVar;
            if (fdxs.c(eijuVarB, caafVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = caafVar.a;
        fctl.b(obj2);
        bzzyVar2 = obj3;
        eiju eijuVarC = this.c.c(bzzyVar2.gd(), 1);
        caafVar.a = null;
        caafVar.d = 2;
    }
}
