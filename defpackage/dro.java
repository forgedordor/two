package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dro {
    public static final fdap a = new fdap() { // from class: dre
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            return true;
        }
    };
    public static final fdap b = new fdap() { // from class: drf
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Integer) obj).intValue();
            return Float.valueOf(Float.NaN);
        }
    };
    private static final dep c = new dep(new dri());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dzo a(dsd dsdVar, final kio kioVar, fdap fdapVar, ddz ddzVar) {
        return new ean(new drh(dsdVar, fdapVar, new fdae() { // from class: drg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Float.valueOf(kioVar.en(125.0f));
            }
        }), c, ddzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fdae fdaeVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        drj drjVar;
        if (fcxyVar instanceof drj) {
            drjVar = (drj) fcxyVar;
            int i = drjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                drjVar.b = i - Integer.MIN_VALUE;
            } else {
                drjVar = new drj(fcxyVar);
            }
        }
        Object obj = drjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = drjVar.b;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                drn drnVar = new drn(fdaeVar, fdatVar, null);
                drjVar.b = 1;
                if (fdjy.a(drnVar, drjVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (dra unused) {
        }
        return fctx.a;
    }
}
