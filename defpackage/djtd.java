package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class djtd implements fdat {
    final /* synthetic */ dhk a;
    final /* synthetic */ dew b;
    final /* synthetic */ int c;
    final /* synthetic */ Object d;
    final /* synthetic */ fdau e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djtd(dhk dhkVar, dew dewVar, int i, Object obj, fdau fdauVar) {
        this.a = dhkVar;
        this.b = dewVar;
        this.c = i;
        this.d = obj;
        this.e = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015d  */
    /* JADX WARN: Type inference failed for: r3v1, types: [dew, java.lang.Object] */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Object objE;
        float f;
        boolean zD;
        Object objF;
        boolean zD2;
        Object objF2;
        int i;
        fdat fdatVar;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dhk dhkVar = this.a;
            djta djtaVar = new djta(this.b);
            int i2 = this.c;
            Object obj3 = this.d;
            dib dibVar = diu.a;
            if (dhkVar.t()) {
                hmlVar.v(1666852333);
                hmlVar.o();
                objE = dhkVar.e();
            } else {
                hmlVar.v(1666598288);
                boolean zD3 = hmlVar.D(dhkVar);
                objE = hmlVar.f();
                if (zD3 || objE == hmk.a) {
                    hzg hzgVarA = hzf.a();
                    fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                    hzg hzgVarB = hzf.b(hzgVarA);
                    try {
                        Object objE2 = dhkVar.e();
                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                        hmlVar.y(objE2);
                        objE = objE2;
                    } catch (Throwable th) {
                        hzf.e(hzgVarA, hzgVarB, fdapVarK);
                        throw th;
                    }
                }
                hmlVar.o();
            }
            hmlVar.v(-1871807376);
            if (i2 != 0) {
                f = 1.0f;
                hmlVar.o();
                Float fValueOf = Float.valueOf(f);
                zD = hmlVar.D(dhkVar);
                objF = hmlVar.f();
                if (zD || objF == hmk.a) {
                    djtb djtbVar = new djtb(dhkVar);
                    hxn hxnVar = hrp.a;
                    objF = new hnt(djtbVar, null);
                    hmlVar.y(objF);
                }
                Object objA = ((hsf) objF).a();
                hmlVar.v(-1871807376);
                float f2 = (i2 == 0 || fdbq.f(objA, obj3)) ? 1.0f : 0.0f;
                hmlVar.o();
                Float fValueOf2 = Float.valueOf(f2);
                zD2 = hmlVar.D(dhkVar);
                objF2 = hmlVar.f();
                if (!zD2 || objF2 == hmk.a) {
                    djtc djtcVar = new djtc(dhkVar);
                    hxn hxnVar2 = hrp.a;
                    objF2 = new hnt(djtcVar, null);
                    hmlVar.y(objF2);
                }
                ics icsVarA = ien.a(ics.e, ((Number) dhy.f(dhkVar, fValueOf, fValueOf2, djtaVar.a(((hsf) objF2).a(), hmlVar, 0), dibVar, hmlVar, 0).a()).floatValue());
                fdau fdauVar = this.e;
                Object obj4 = this.d;
                ixm ixmVarA = ecz.a(ibw.a, false);
                long jB = hmg.b(hmlVar);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarN = hmlVar.N();
                ics icsVarB = icj.b(hmlVar, icsVarA);
                fdae fdaeVar = jbb.a;
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                    hmlVar.z();
                } else {
                    hmlVar.j(fdaeVar);
                }
                i = (int) j;
                hsk.b(hmlVar, ixmVarA, jbb.e);
                hsk.b(hmlVar, hxiVarN, jbb.d);
                fdatVar = jbb.f;
                if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i))) {
                    Integer numValueOf = Integer.valueOf(i);
                    hmlVar.y(numValueOf);
                    hmlVar.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVar, icsVarB, jbb.c);
                fdauVar.a(obj4, hmlVar, 0);
                hmlVar.n();
            } else if (fdbq.f(objE, obj3)) {
                i2 = 0;
                f = 1.0f;
                hmlVar.o();
                Float fValueOf3 = Float.valueOf(f);
                zD = hmlVar.D(dhkVar);
                objF = hmlVar.f();
                if (zD) {
                }
            } else {
                f = 0.0f;
                i2 = 0;
                hmlVar.o();
                Float fValueOf32 = Float.valueOf(f);
                zD = hmlVar.D(dhkVar);
                objF = hmlVar.f();
                if (zD) {
                    djtb djtbVar2 = new djtb(dhkVar);
                    hxn hxnVar3 = hrp.a;
                    objF = new hnt(djtbVar2, null);
                    hmlVar.y(objF);
                    Object objA2 = ((hsf) objF).a();
                    hmlVar.v(-1871807376);
                    if (i2 == 0) {
                        hmlVar.o();
                        Float fValueOf22 = Float.valueOf(f2);
                        zD2 = hmlVar.D(dhkVar);
                        objF2 = hmlVar.f();
                        if (!zD2) {
                            djtc djtcVar2 = new djtc(dhkVar);
                            hxn hxnVar22 = hrp.a;
                            objF2 = new hnt(djtcVar2, null);
                            hmlVar.y(objF2);
                            ics icsVarA2 = ien.a(ics.e, ((Number) dhy.f(dhkVar, fValueOf32, fValueOf22, djtaVar.a(((hsf) objF2).a(), hmlVar, 0), dibVar, hmlVar, 0).a()).floatValue());
                            fdau fdauVar2 = this.e;
                            Object obj42 = this.d;
                            ixm ixmVarA2 = ecz.a(ibw.a, false);
                            long jB2 = hmg.b(hmlVar);
                            long j2 = jB2 ^ (jB2 >>> 32);
                            hxi hxiVarN2 = hmlVar.N();
                            ics icsVarB2 = icj.b(hmlVar, icsVarA2);
                            fdae fdaeVar2 = jbb.a;
                            hmlVar.M();
                            hmlVar.x();
                            if (hmlVar.H()) {
                            }
                            i = (int) j2;
                            hsk.b(hmlVar, ixmVarA2, jbb.e);
                            hsk.b(hmlVar, hxiVarN2, jbb.d);
                            fdatVar = jbb.f;
                            if (!hmlVar.H()) {
                                Integer numValueOf2 = Integer.valueOf(i);
                                hmlVar.y(numValueOf2);
                                hmlVar.h(numValueOf2, fdatVar);
                                hsk.b(hmlVar, icsVarB2, jbb.c);
                                fdauVar2.a(obj42, hmlVar, 0);
                                hmlVar.n();
                            }
                        }
                    }
                }
            }
        }
        return fctx.a;
    }
}
