package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dwr implements dwn, kio {
    private final /* synthetic */ kio a;
    private boolean b;
    private boolean c;
    private final feav d = new feaz();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwr(kio kioVar) {
        this.a = kioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dwo dwoVar;
        if (fcxyVar instanceof dwo) {
            dwoVar = (dwo) fcxyVar;
            int i = dwoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwoVar.c = i - Integer.MIN_VALUE;
            } else {
                dwoVar = new dwo(this, fcxyVar);
            }
        }
        Object objB = dwoVar.a;
        Object obj = fcyl.a;
        int i2 = dwoVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dwoVar.c = 1;
            objB = b(dwoVar);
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
        dwq dwqVar;
        if (fcxyVar instanceof dwq) {
            dwqVar = (dwq) fcxyVar;
            int i = dwqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwqVar.c = i - Integer.MIN_VALUE;
            } else {
                dwqVar = new dwq(this, fcxyVar);
            }
        }
        Object obj = dwqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dwqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!this.b && !this.c) {
                feav feavVar = this.d;
                dwqVar.c = 1;
                if (feavVar.b(dwqVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(this.b);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.d.d();
        return Boolean.valueOf(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float ed() {
        return this.a.ed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float ee() {
        return this.a.ee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float eg(long j) {
        return kix.a(this.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float eh(float f) {
        return kin.a(this.a, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float el(int i) {
        return kin.b(this.a, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float em(long j) {
        return kin.c(this.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float en(float f) {
        return kin.d(this.a, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int eo(long j) {
        return kin.e(this.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int ep(float f) {
        return kin.f(this.a, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long eq(long j) {
        return kin.g(this.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long er(long j) {
        return kin.h(this.a, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final long es(float f) {
        return kix.b(this.a, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long et(float f) {
        return kin.i(this.a, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fcxy fcxyVar) throws Throwable {
        dwp dwpVar;
        if (fcxyVar instanceof dwp) {
            dwpVar = (dwp) fcxyVar;
            int i = dwpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dwpVar.c = i - Integer.MIN_VALUE;
            } else {
                dwpVar = new dwp(this, fcxyVar);
            }
        }
        Object obj = dwpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dwpVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feav feavVar = this.d;
            dwpVar.c = 1;
            if (feavVar.b(dwpVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.b = false;
        this.c = false;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        this.c = true;
        feav feavVar = this.d;
        if (feavVar.a()) {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r() {
        this.b = true;
        feav feavVar = this.d;
        if (feavVar.a()) {
            feavVar.d();
        }
    }
}
