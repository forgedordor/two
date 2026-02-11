package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlqn implements dwn, kio {
    public boolean a;
    public boolean b;
    public final feav c = new feaz();
    private final /* synthetic */ kio d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlqn(kio kioVar) {
        this.d = kioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dlqk dlqkVar;
        if (fcxyVar instanceof dlqk) {
            dlqkVar = (dlqk) fcxyVar;
            int i = dlqkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlqkVar.c = i - Integer.MIN_VALUE;
            } else {
                dlqkVar = new dlqk(this, fcxyVar);
            }
        }
        Object objB = dlqkVar.a;
        Object obj = fcyl.a;
        int i2 = dlqkVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dlqkVar.c = 1;
            objB = b(dlqkVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            return fctx.a;
        }
        throw new dvo(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlqm dlqmVar;
        if (fcxyVar instanceof dlqm) {
            dlqmVar = (dlqm) fcxyVar;
            int i = dlqmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlqmVar.c = i - Integer.MIN_VALUE;
            } else {
                dlqmVar = new dlqm(this, fcxyVar);
            }
        }
        Object obj = dlqmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlqmVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!this.a && !this.b) {
                feav feavVar = this.c;
                dlqmVar.c = 1;
                if (feavVar.b(dlqmVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(this.a);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.c.d();
        return Boolean.valueOf(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float ed() {
        return this.d.ed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float ee() {
        return this.d.ee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float eg(long j) {
        return kix.a(this.d, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float eh(float f) {
        return kin.a(this.d, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float el(int i) {
        return kin.b(this.d, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float em(long j) {
        return kin.c(this.d, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float en(float f) {
        return kin.d(this.d, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int eo(long j) {
        return kin.e(this.d, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int ep(float f) {
        return kin.f(this.d, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long eq(long j) {
        return kin.g(this.d, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long er(long j) {
        return kin.h(this.d, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final long es(float f) {
        return kix.b(this.d, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long et(float f) {
        return kin.i(this.d, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fcxy fcxyVar) throws Throwable {
        dlql dlqlVar;
        if (fcxyVar instanceof dlql) {
            dlqlVar = (dlql) fcxyVar;
            int i = dlqlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlqlVar.c = i - Integer.MIN_VALUE;
            } else {
                dlqlVar = new dlql(this, fcxyVar);
            }
        }
        Object obj = dlqlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlqlVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feav feavVar = this.c;
            dlqlVar.c = 1;
            if (feavVar.b(dlqlVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.a = false;
        this.b = false;
        return fctx.a;
    }
}
