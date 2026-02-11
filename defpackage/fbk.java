package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fbk implements fdau {
    final /* synthetic */ iiy a;
    final /* synthetic */ faj b;
    final /* synthetic */ kew c;
    final /* synthetic */ kel d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbk(iiy iiyVar, faj fajVar, kew kewVar, kel kelVar) {
        this.a = iiyVar;
        this.b = fajVar;
        this.c = kewVar;
        this.d = kelVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        Object objC;
        ics icsVar = (ics) obj;
        hml hmlVar = (hml) obj2;
        ((Number) obj3).intValue();
        hmlVar.v(-84507373);
        boolean zBooleanValue = ((Boolean) hmlVar.e(jmh.r)).booleanValue();
        boolean zE = hmlVar.E(zBooleanValue);
        Object objF = hmlVar.f();
        if (zE || objF == hmk.a) {
            objF = new ffl(zBooleanValue);
            hmlVar.y(objF);
        }
        final iiy iiyVar = this.a;
        final ffl fflVar = (ffl) objF;
        boolean z = true;
        if ((iiyVar instanceof ikt) && ((ikt) iiyVar).a == 16) {
            z = false;
        }
        if (((jpb) hmlVar.e(jmh.o)).d()) {
            final faj fajVar = this.b;
            if (fajVar.p()) {
                final kew kewVar = this.c;
                long j = kewVar.c;
                if (jyo.i(j) && z) {
                    hmlVar.v(-707487993);
                    juo juoVar = kewVar.b;
                    jyo jyoVar = new jyo(j);
                    boolean zF = hmlVar.F(fflVar);
                    Object objF2 = hmlVar.f();
                    if (zF || objF2 == hmk.a) {
                        objF2 = new fbj(fflVar, null);
                        hmlVar.y(objF2);
                    }
                    hob.f(juoVar, jyoVar, (fdat) objF2, hmlVar);
                    boolean zF2 = hmlVar.F(fflVar);
                    final kel kelVar = this.d;
                    boolean zF3 = zF2 | hmlVar.F(kelVar) | hmlVar.D(kewVar) | hmlVar.F(fajVar) | hmlVar.D(iiyVar);
                    Object objF3 = hmlVar.f();
                    if (zF3 || objF3 == hmk.a) {
                        Object obj4 = new fdap() { // from class: fbi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                jyi jyiVar;
                                imw imwVar = (imw) obj5;
                                imwVar.p();
                                float fC = fflVar.c.c();
                                if (fC != 0.0f) {
                                    faj fajVar2 = fajVar;
                                    int iA = kelVar.a(jyo.e(kewVar.c));
                                    fda fdaVarD = fajVar2.d();
                                    ihu ihuVar = (fdaVarD == null || (jyiVar = fdaVarD.a) == null) ? new ihu(0.0f, 0.0f, 0.0f, 0.0f) : jyiVar.n(iA);
                                    float fFloor = (float) Math.floor(imwVar.en(2.0f));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (imwVar.b() >> 32));
                                    float fC2 = fddu.c(fFloor, 1.0f);
                                    float f = fC2 / 2.0f;
                                    int i = ((int) fC2) % 2;
                                    double dC = fddu.c(fddu.d(ihuVar.b + f, fIntBitsToFloat - f), f);
                                    float fFloor2 = i == 1 ? ((float) Math.floor(dC)) + 0.5f : (float) Math.rint(dC);
                                    imy.g(imwVar, iiyVar, (Float.floatToRawIntBits(fFloor2) << 32) | (Float.floatToRawIntBits(ihuVar.c) & 4294967295L), (Float.floatToRawIntBits(ihuVar.e) & 4294967295L) | (Float.floatToRawIntBits(fFloor2) << 32), fC2, fC, 432);
                                }
                                return fctx.a;
                            }
                        };
                        hmlVar.y(obj4);
                        objF3 = obj4;
                    }
                    objC = ifb.c(icsVar, (fdap) objF3);
                    hmlVar.o();
                } else {
                    hmlVar.v(-705474233);
                    hmlVar.o();
                    objC = ics.e;
                }
            }
        }
        hmlVar.o();
        return objC;
    }
}
