package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class itl implements ire, kio, fcxy {
    public fdis a;
    final /* synthetic */ ito b;
    private final /* synthetic */ ito c;
    private final fcxy d;
    private iru e = iru.b;
    private final fcyh f = fcyi.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public itl(ito itoVar, fcxy fcxyVar) {
        this.b = itoVar;
        this.c = itoVar;
        this.d = fcxyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ire
    public final long a() {
        ito itoVar = this.b;
        long jH = kin.h(itoVar, itoVar.b().g());
        long j = itoVar.h;
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jH >> 32)) - ((int) (j >> 32))) / 2.0f;
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (jH & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax2) & 4294967295L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ire
    public final long b() {
        return this.b.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float ed() {
        return this.c.ed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float ee() {
        return this.c.ee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float eg(long j) {
        return kix.a(this.c, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float eh(float f) {
        return kin.a(this.c, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float el(int i) {
        return kin.b(this.c, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float em(long j) {
        return kin.c(this.c, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float en(float f) {
        return kin.d(this.c, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int eo(long j) {
        return kin.e(this.c, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final int ep(float f) {
        return kin.f(this.c, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long eq(long j) {
        return kin.g(this.c, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long er(long j) {
        return kin.h(this.c, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final long es(float f) {
        return kix.b(this.c, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final long et(float f) {
        return kin.i(this.c, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ire
    public final irs p() {
        return this.b.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ire
    public final jou q() {
        return this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ire
    public final Object r(iru iruVar, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        this.e = iruVar;
        this.a = fdiuVar;
        return fdiuVar.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x001f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [fdlr] */
    /* JADX WARN: Type inference failed for: r7v4, types: [fdlr] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [fdat] */
    @Override // defpackage.ire
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        iti itiVar;
        fdis fdisVar;
        if (fcxyVar instanceof iti) {
            itiVar = (iti) fcxyVar;
            int i = itiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                itiVar.d = i - Integer.MIN_VALUE;
            } else {
                itiVar = new iti(this, fcxyVar);
            }
        }
        Object objA = itiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = itiVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (j <= 0 && (fdisVar = this.a) != null) {
                    fdisVar.w(fctl.a(new irv(j)));
                }
                fdlr fdlrVarD = fdil.d(this.b.E(), null, null, new itj(j, this, null), 3);
                itiVar.a = fdlrVarD;
                itiVar.d = 1;
                objA = fdatVar.a(this, itiVar);
                j = fdlrVarD;
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = itiVar.a;
                fctl.b(objA);
                j = obj;
            }
            return objA;
        } finally {
            j.t(irf.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ire
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        itk itkVar;
        if (fcxyVar instanceof itk) {
            itkVar = (itk) fcxyVar;
            int i = itkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                itkVar.c = i - Integer.MIN_VALUE;
            } else {
                itkVar = new itk(this, fcxyVar);
            }
        }
        Object obj = itkVar.a;
        Object obj2 = fcyl.a;
        int i2 = itkVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            itkVar.c = 1;
            Object objS = s(j, fdatVar, itkVar);
            return objS == obj2 ? obj2 : objS;
        } catch (irv unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxy
    public final fcyh u() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v(irs irsVar, iru iruVar) {
        fdis fdisVar;
        if (iruVar != this.e || (fdisVar = this.a) == null) {
            return;
        }
        this.a = null;
        fdisVar.w(irsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcxy
    public final void w(Object obj) {
        ito itoVar = this.b;
        synchronized (itoVar.g) {
            itoVar.f.m(this);
        }
        this.d.w(obj);
    }
}
