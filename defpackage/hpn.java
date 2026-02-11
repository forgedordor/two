package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hpn implements hoq {
    public final hol a = new hol();
    private final hoq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hpn(hoq hoqVar) {
        this.b = hoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0071 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [fdap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [fdap] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [hoq] */
    @Override // defpackage.hoq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        hpm hpmVar;
        Object objM;
        if (fcxyVar instanceof hpm) {
            hpmVar = (hpm) fcxyVar;
            int i = hpmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hpmVar.d = i - Integer.MIN_VALUE;
            } else {
                hpmVar = new hpm(this, fcxyVar);
            }
        }
        Object obj = hpmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = hpmVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            hol holVar = this.a;
            hpmVar.a = fdapVar;
            hpmVar.d = 1;
            if (holVar.a()) {
                objM = fctx.a;
            } else {
                fdiu fdiuVar = new fdiu(fcym.c(hpmVar), 1);
                fdiuVar.B();
                synchronized (holVar.a) {
                    holVar.b.add(fdiuVar);
                }
                fdiuVar.d(new hok(holVar, fdiuVar));
                objM = fdiuVar.m();
                if (objM != fcyl.a) {
                    objM = fctx.a;
                }
            }
            if (objM != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fdapVar = hpmVar.a;
        fctl.b(obj);
        ?? r8 = this.b;
        hpmVar.a = null;
        hpmVar.d = 2;
        Object objA = r8.a(fdapVar, hpmVar);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final <R> R fold(R r, fdat<? super R, ? super fcyf, ? extends R> fdatVar) {
        return (R) fcye.a(this, r, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyf, defpackage.fcyh
    public final <E extends fcyf> E get(fcyg<E> fcygVar) {
        return (E) fcye.b(this, fcygVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyf
    public final /* synthetic */ fcyg getKey() {
        return hoq.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final fcyh minusKey(fcyg<?> fcygVar) {
        return fcye.c(this, fcygVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final fcyh plus(fcyh fcyhVar) {
        return fcye.d(this, fcyhVar);
    }
}
