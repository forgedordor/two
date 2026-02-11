package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kbb {
    public final cuz b;
    public final kgm c;
    private final Object d = null;
    public final cub a = new cub(16);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kbb() {
        long[] jArr = cvp.a;
        this.b = new cuz((byte[]) null);
        this.c = new kgm();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void a(kbb kbbVar, kbh kbhVar, Object obj) {
        kaz kazVar = new kaz(kbhVar);
        synchronized (kbbVar.c) {
            if (obj == null) {
                cuz cuzVar = kbbVar.b;
                Object obj2 = kbbVar.d;
                cuzVar.e(kazVar, new kay(null));
            } else {
                kbbVar.a.d(kazVar, new kay(obj));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(kbh kbhVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        kba kbaVar;
        kaz kazVar;
        if (fcxyVar instanceof kba) {
            kbaVar = (kba) fcxyVar;
            int i = kbaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                kbaVar.c = i - Integer.MIN_VALUE;
            } else {
                kbaVar = new kba(this, fcxyVar);
            }
        }
        Object obj = kbaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = kbaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            kaz kazVar2 = new kaz(kbhVar);
            synchronized (this.c) {
                kay kayVar = (kay) this.a.c(kazVar2);
                if (kayVar == null) {
                    kayVar = (kay) this.b.f(kazVar2);
                }
                if (kayVar != null) {
                    return kayVar.a;
                }
                kbaVar.d = kazVar2;
                kbaVar.c = 1;
                Object objInvoke = fdapVar.invoke(kbaVar);
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
                obj = objInvoke;
                kazVar = kazVar2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kazVar = kbaVar.d;
            fctl.b(obj);
        }
        synchronized (this.c) {
            if (obj == null) {
                this.b.e(kazVar, new kay(null));
            } else {
                this.a.d(kazVar, new kay(obj));
            }
        }
        return obj;
    }
}
