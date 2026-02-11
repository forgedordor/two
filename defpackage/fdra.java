package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class fdra {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpm fdpmVar, fdau fdauVar, Throwable th, fcxy fcxyVar) throws Throwable {
        fdqr fdqrVar;
        if (fcxyVar instanceof fdqr) {
            fdqrVar = (fdqr) fcxyVar;
            int i = fdqrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdqrVar.c = i - Integer.MIN_VALUE;
            } else {
                fdqrVar = new fdqr(fcxyVar);
            }
        }
        Object obj = fdqrVar.b;
        Object obj2 = fcyl.a;
        int i2 = fdqrVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdqrVar.a = th;
                fdqrVar.c = 1;
                Object objA = fdauVar.a(fdpmVar, th, fdqrVar);
                th = th;
                if (objA == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = fdqrVar.a;
                fctl.b(obj);
                th = obj3;
            }
            return fctx.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                fcsw.a(th2, th);
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(fdpm fdpmVar) {
        if (fdpmVar instanceof fdvm) {
            throw ((fdvm) fdpmVar).a;
        }
    }
}
