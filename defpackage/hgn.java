package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hgn {
    public final fdae a;
    public final fdap b;
    public final hje c = new hje();
    public final dvi d = new hgm(this);
    public final hsf e;
    public final hox f;
    public final hrg g;
    public final hgj h;
    private final fdap i;
    private final fdae j;
    private final hox k;
    private final hsf l;
    private final hox m;
    private final hrg n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hgn(Object obj, fdap fdapVar, fdae fdaeVar, fdae fdaeVar2, fdap fdapVar2) {
        this.i = fdapVar;
        this.j = fdaeVar;
        this.a = fdaeVar2;
        this.b = fdapVar2;
        hsi hsiVar = hsi.a;
        this.k = new hpl(obj, hsiVar);
        fdae fdaeVar3 = new fdae() { // from class: hfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hgn hgnVar = this.a;
                Object objI = hgnVar.i();
                if (objI != null) {
                    return objI;
                }
                float fB = hgnVar.b();
                return !Float.isNaN(fB) ? hgnVar.g(fB, hgnVar.h(), 0.0f) : hgnVar.h();
            }
        };
        hxn hxnVar = hrp.a;
        this.l = new hnt(fdaeVar3, null);
        this.e = new hnt(new fdae() { // from class: hfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hgn hgnVar = this.a;
                Object objI = hgnVar.i();
                if (objI != null) {
                    return objI;
                }
                float fB = hgnVar.b();
                if (Float.isNaN(fB)) {
                    return hgnVar.h();
                }
                Object objH = hgnVar.h();
                hjj hjjVarP = hgnVar.p();
                float fB2 = hjjVarP.b(objH);
                if (fB2 != fB && !Float.isNaN(fB2)) {
                    if (fB2 < fB) {
                        Object objD = hjjVarP.d(fB, true);
                        if (objD != null) {
                            return objD;
                        }
                    } else {
                        Object objD2 = hjjVarP.d(fB, false);
                        if (objD2 != null) {
                            return objD2;
                        }
                    }
                }
                return objH;
            }
        }, null);
        this.n = new hpf(Float.NaN);
        new hnt(new fdae() { // from class: hfz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                hgn hgnVar = this.a;
                float fB = hgnVar.p().b(hgnVar.h());
                float fB2 = hgnVar.p().b(hgnVar.e.a()) - fB;
                float fAbs = Math.abs(fB2);
                float f = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float fD = (hgnVar.d() - fB) / fB2;
                    if (fD < 1.0E-6f) {
                        f = 0.0f;
                    } else if (fD <= 0.999999f) {
                        f = fD;
                    }
                }
                return Float.valueOf(f);
            }
        }, hsiVar);
        this.g = new hpf(0.0f);
        this.m = new hpl(null, hsiVar);
        this.f = new hpl(new hjj(fcvp.a), hsiVar);
        this.h = new hgj(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(float f) {
        float fC = c(f);
        float fB = Float.isNaN(b()) ? 0.0f : b();
        n(fC);
        return fC - fB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b() {
        return this.n.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c(float f) {
        float fB = (Float.isNaN(b()) ? 0.0f : b()) + f;
        float fA = p().a();
        Float fK = fcva.K(p().a.values());
        return fddu.e(fB, fA, fK != null ? fK.floatValue() : Float.NaN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float d() {
        if (Float.isNaN(b())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dod dodVar, fdau fdauVar, fcxy fcxyVar) throws Throwable {
        hgb hgbVar;
        Object objC;
        if (fcxyVar instanceof hgb) {
            hgbVar = (hgb) fcxyVar;
            int i = hgbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                hgbVar.c = i - Integer.MIN_VALUE;
            } else {
                hgbVar = new hgb(this, fcxyVar);
            }
        }
        Object obj = hgbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = hgbVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                hje hjeVar = this.c;
                hge hgeVar = new hge(this, fdauVar, null);
                hgbVar.c = 1;
                if (hjeVar.a(dodVar, hgeVar, hgbVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            if (objC != null && Math.abs(b() - p().b(objC)) <= 0.5f && ((Boolean) this.b.invoke(objC)).booleanValue()) {
                l(objC);
            }
            return fctx.a;
        } finally {
            objC = p().c(b());
            if (objC != null && Math.abs(b() - p().b(objC)) <= 0.5f && ((Boolean) this.b.invoke(objC)).booleanValue()) {
                l(objC);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Object obj, dod dodVar, fdav fdavVar, fcxy fcxyVar) throws Throwable {
        hgf hgfVar;
        Object objC;
        if (fcxyVar instanceof hgf) {
            hgfVar = (hgf) fcxyVar;
            int i = hgfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                hgfVar.c = i - Integer.MIN_VALUE;
            } else {
                hgfVar = new hgf(this, fcxyVar);
            }
        }
        Object obj2 = hgfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = hgfVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                if (!p().e(obj)) {
                    l(obj);
                    return fctx.a;
                }
                hje hjeVar = this.c;
                hgi hgiVar = new hgi(this, obj, fdavVar, null);
                hgfVar.c = 1;
                if (hjeVar.a(dodVar, hgiVar, hgfVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
            }
            if (objC != null && Math.abs(b() - p().b(objC)) <= 0.5f && ((Boolean) this.b.invoke(objC)).booleanValue()) {
                l(objC);
            }
            return fctx.a;
        } finally {
            m(null);
            objC = p().c(b());
            if (objC != null && Math.abs(b() - p().b(objC)) <= 0.5f && ((Boolean) this.b.invoke(objC)).booleanValue()) {
                l(objC);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(float f, Object obj, float f2) {
        hjj hjjVarP = p();
        float fB = hjjVarP.b(obj);
        float fFloatValue = ((Number) this.j.invoke()).floatValue();
        if (fB != f && !Float.isNaN(fB)) {
            if (fB < f) {
                if (f2 >= fFloatValue) {
                    Object objD = hjjVarP.d(f, true);
                    objD.getClass();
                    return objD;
                }
                Object objD2 = hjjVarP.d(f, true);
                objD2.getClass();
                if (f >= Math.abs(fB + Math.abs(((Number) this.i.invoke(Float.valueOf(Math.abs(hjjVarP.b(objD2) - fB)))).floatValue()))) {
                    return objD2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objD3 = hjjVarP.d(f, false);
                    objD3.getClass();
                    return objD3;
                }
                Object objD4 = hjjVarP.d(f, false);
                objD4.getClass();
                float fAbs = Math.abs(fB - Math.abs(((Number) this.i.invoke(Float.valueOf(Math.abs(fB - hjjVarP.b(objD4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objD4;
                }
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h() {
        return this.k.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i() {
        return this.m.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j() {
        return this.l.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object k(float f, fcxy fcxyVar) {
        Object objH = h();
        Object objG = g(d(), objH, f);
        if (((Boolean) this.b.invoke(objG)).booleanValue()) {
            Object objB = hfw.b(this, objG, f, fcxyVar);
            if (objB == fcyl.a) {
                return objB;
            }
        } else {
            Object objB2 = hfw.b(this, objH, f, fcxyVar);
            if (objB2 == fcyl.a) {
                return objB2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Object obj) {
        this.k.b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(Object obj) {
        this.m.b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(float f) {
        this.n.h(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        return i() != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hjj p() {
        return (hjj) this.f.a();
    }
}
