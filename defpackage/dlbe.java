package defpackage;

import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlbe implements fdau {
    final /* synthetic */ ejy a;
    final /* synthetic */ dlbg b;
    final /* synthetic */ fdap c;
    final /* synthetic */ fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlbe(ejy ejyVar, dlbg dlbgVar, fdap fdapVar, fdae fdaeVar) {
        this.a = ejyVar;
        this.b = dlbgVar;
        this.c = fdapVar;
        this.d = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        Object obj4;
        final float f;
        itc itcVar;
        ics icsVar = (ics) obj;
        hml hmlVar = (hml) obj2;
        ((Number) obj3).intValue();
        icsVar.getClass();
        hmlVar.v(1208236223);
        Object objF = hmlVar.f();
        Object obj5 = hmk.a;
        if (objF == obj5) {
            objF = hob.a(fcyi.a, hmlVar);
            hmlVar.y(objF);
        }
        final fdjx fdjxVar = (fdjx) objF;
        hmlVar.v(1849434622);
        Object objF2 = hmlVar.f();
        if (objF2 == obj5) {
            hpl hplVar = new hpl(new ihz((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L)), hsi.a);
            hmlVar.y(hplVar);
            objF2 = hplVar;
        }
        final hox hoxVar = (hox) objF2;
        hmlVar.o();
        hmlVar.v(1849434622);
        Object objF3 = hmlVar.f();
        if (objF3 == obj5) {
            hpl hplVar2 = new hpl(Float.valueOf(0.0f), hsi.a);
            hmlVar.y(hplVar2);
            objF3 = hplVar2;
        }
        final hox hoxVar2 = (hox) objF3;
        hmlVar.o();
        hmlVar.v(1849434622);
        Object objF4 = hmlVar.f();
        if (objF4 == obj5) {
            hpl hplVar3 = new hpl(false, hsi.a);
            hmlVar.y(hplVar3);
            objF4 = hplVar3;
        }
        final hox hoxVar3 = (hox) objF4;
        hmlVar.o();
        final ejy ejyVar = this.a;
        boolean z = ejyVar.i() || ((Boolean) hoxVar3.a()).booleanValue();
        hmlVar.v(1139304201);
        float fFloatValue = ((Number) ddu.c(true != z ? 0.0f : 1.0f, dea.c(true != z ? 500 : 150, true != z ? 1000 : 0, null, 4), null, hmlVar, 0, 28).a()).floatValue();
        hmlVar.o();
        hmlVar.v(1473859726);
        long j = glz.a(hmlVar).q;
        final long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.38f, ije.f(j));
        hmlVar.o();
        hmlVar.v(1473863161);
        final long j2 = glz.a(hmlVar).q;
        hmlVar.o();
        hmlVar.v(1473866207);
        final long j3 = glz.a(hmlVar).a;
        hmlVar.o();
        hmlVar.v(1473869208);
        final long j4 = glz.a(hmlVar).a;
        hmlVar.o();
        hmlVar.v(1473872126);
        final long j5 = glz.a(hmlVar).b;
        hmlVar.o();
        boolean z2 = hmlVar.e(jmh.j) == kji.b;
        Object objE = hmlVar.e(jmh.e);
        final dlbg dlbgVar = this.b;
        final fdap fdapVar = this.c;
        final fdae fdaeVar = this.d;
        final kio kioVar = (kio) objE;
        hmlVar.v(-1224400529);
        boolean zD = hmlVar.D(ejyVar) | hmlVar.A(fFloatValue) | hmlVar.A(2.0f) | hmlVar.D(dlbgVar) | hmlVar.A(4.0f) | hmlVar.C(j2) | hmlVar.C(j3) | hmlVar.C(jF) | hmlVar.C(j4) | hmlVar.C(j5) | hmlVar.E(z2) | hmlVar.D(fdapVar);
        final boolean z3 = z2;
        Object objF5 = hmlVar.f();
        if (zD || objF5 == obj5) {
            f = fFloatValue;
            itcVar = null;
            obj4 = new fdap() { // from class: dlbb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj6) {
                    imw imwVar = (imw) obj6;
                    imwVar.getClass();
                    hox hoxVar4 = hoxVar;
                    if (!ihz.f(((ihz) hoxVar4.a()).a, imwVar.b())) {
                        hoxVar4.b(new ihz(imwVar.b()));
                    }
                    dlbg dlbgVar2 = dlbgVar;
                    hox hoxVar5 = hoxVar3;
                    ejy ejyVar2 = ejyVar;
                    imwVar.p();
                    boolean zBooleanValue = ((Boolean) hoxVar5.a()).booleanValue();
                    eji ejiVar = (eji) fcva.P(ejyVar2.d().i());
                    if (ejiVar != null) {
                        float f2 = f;
                        if (ejyVar2.i() || zBooleanValue || f2 > 0.0f) {
                            Float f3 = dlbgVar2.a;
                            hox hoxVar6 = hoxVar2;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (imwVar.b() & 4294967295L));
                            float fEn = imwVar.en(2.0f);
                            float f4 = fIntBitsToFloat - (fEn + fEn);
                            int iD = ejyVar2.d().d() - ejyVar2.d().i().size();
                            hoxVar6.b(Float.valueOf(Math.max(f3.floatValue() * f4, (f4 * f4) / (((ejyVar2.d().e() - ejyVar2.d().f()) / ejyVar2.d().i().size()) * r6))));
                            float f5 = iD > 0 ? ejiVar.a / iD : 1.0f;
                            boolean z4 = z3;
                            float fEn2 = (f4 + imwVar.en(2.0f)) - ((Number) hoxVar6.a()).floatValue();
                            float fEn3 = z4 ? imwVar.en(1.0f) + (imwVar.en(2.0f) / 2.0f) : ((Float.intBitsToFloat((int) (imwVar.b() >> 32)) - imwVar.en(2.0f)) - imwVar.en(1.0f)) - (imwVar.en(2.0f) / 2.0f);
                            long j6 = jF;
                            float fEn4 = imwVar.en(2.0f);
                            long jFloatToRawIntBits = Float.floatToRawIntBits(fEn3);
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fEn4);
                            float fEn5 = imwVar.en(2.0f);
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (imwVar.b() & 4294967295L));
                            float fEn6 = imwVar.en(2.0f);
                            float f6 = fIntBitsToFloat2 - (fEn6 + fEn6);
                            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fEn5);
                            long jFloatToRawIntBits4 = Float.floatToRawIntBits(f6);
                            float fEn7 = imwVar.en(1.0f);
                            imy.o(imwVar, j6, (jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), (jFloatToRawIntBits3 << 32) | (jFloatToRawIntBits4 & 4294967295L), (Float.floatToRawIntBits(imwVar.en(1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fEn7) << 32), null, f2, 208);
                            float fEn8 = z4 ? imwVar.en(1.0f) : (Float.intBitsToFloat((int) (imwVar.b() >> 32)) - imwVar.en(4.0f)) - imwVar.en(1.0f);
                            fdap fdapVar2 = fdapVar;
                            long j7 = j3;
                            long j8 = j2;
                            float f7 = f5 * fEn2;
                            if (true != zBooleanValue) {
                                j7 = j8;
                            }
                            long jFloatToRawIntBits5 = Float.floatToRawIntBits(fEn8);
                            float fEn9 = imwVar.en(4.0f);
                            float fFloatValue2 = ((Number) hoxVar6.a()).floatValue();
                            long jFloatToRawIntBits6 = Float.floatToRawIntBits(fFloatValue2) & 4294967295L;
                            float fEn10 = imwVar.en(2.0f);
                            long j9 = j7;
                            imy.o(imwVar, j9, (jFloatToRawIntBits5 << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), (Float.floatToRawIntBits(fEn9) << 32) | jFloatToRawIntBits6, (Float.floatToRawIntBits(imwVar.en(2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fEn10) << 32), null, f2, 208);
                            String str = (String) fdapVar2.invoke(ejiVar);
                            if (zBooleanValue && str != null) {
                                long j10 = j5;
                                float fEm = imwVar.em(kjm.c(45));
                                Paint paint = new Paint();
                                paint.setTextAlign(Paint.Align.CENTER);
                                paint.setTextSize(fEm);
                                paint.setColor(ijg.b(j10));
                                paint.setAntiAlias(true);
                                float fEn11 = imwVar.en(8.0f);
                                float fEn12 = imwVar.en(16.0f);
                                float fEn13 = imwVar.en(32.0f);
                                float f8 = fEm + fEn12 + fEn12;
                                float f9 = f8 / 2.0f;
                                float fMax = Math.max(paint.measureText(str) + fEn13 + fEn13, f8);
                                float fEn14 = imwVar.en(2.0f);
                                float fEn15 = z4 ? fEn8 + imwVar.en(4.0f) + fEn11 : (fEn8 - fEn11) - fMax;
                                long j11 = j4;
                                float fMax2 = Math.max(imwVar.en(2.0f), (f7 + (((Number) hoxVar6.a()).floatValue() / 2.0f)) - f8);
                                iik iikVar = new iik((byte[]) null);
                                float f10 = fEn15 + fMax;
                                float f11 = fMax2 + f8;
                                long jFloatToRawIntBits7 = Float.floatToRawIntBits(f9) << 32;
                                long jFloatToRawIntBits8 = Float.floatToRawIntBits(f9) & 4294967295L;
                                long jFloatToRawIntBits9 = Float.floatToRawIntBits(f9) << 32;
                                long jFloatToRawIntBits10 = Float.floatToRawIntBits(f9) & 4294967295L;
                                float f12 = true != z4 ? fEn14 : f9;
                                long jFloatToRawIntBits11 = Float.floatToRawIntBits(f12) << 32;
                                long jFloatToRawIntBits12 = Float.floatToRawIntBits(f12) & 4294967295L;
                                if (true != z4) {
                                    fEn14 = f9;
                                }
                                iikVar.t(new ihw(fEn15, fMax2, f10, f11, jFloatToRawIntBits8 | jFloatToRawIntBits7, jFloatToRawIntBits9 | jFloatToRawIntBits10, jFloatToRawIntBits11 | jFloatToRawIntBits12, (Float.floatToRawIntBits(fEn14) << 32) | (Float.floatToRawIntBits(fEn14) & 4294967295L)));
                                imy.h(imwVar, iikVar, j11, null, 60);
                                iid.a(imwVar.t().b()).drawText(str, fEn15 + (fMax / 2.0f), (fMax2 + f9) - ((paint.descent() + paint.ascent()) / 2.0f), paint);
                            }
                        }
                    }
                    return fctx.a;
                }
            };
            hmlVar.y(obj4);
        } else {
            obj4 = objF5;
            f = fFloatValue;
            itcVar = null;
        }
        hmlVar.o();
        ics icsVarC = ifb.c(icsVar, (fdap) obj4);
        boolean z4 = ejyVar.i() || f > 0.0f;
        final float fEn = kioVar.en(4.0f) + kioVar.en(24.0f);
        hmlVar.v(-1224400529);
        boolean zD2 = hmlVar.D(ejyVar) | hmlVar.D(kioVar) | hmlVar.A(2.0f) | hmlVar.F(fdjxVar);
        Object objF6 = hmlVar.f();
        if (zD2 || objF6 == obj5) {
            fdap fdapVar2 = new fdap() { // from class: dlbc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj6) {
                    float fFloatValue2 = ((Float) obj6).floatValue();
                    ejy ejyVar2 = ejyVar;
                    int iD = ejyVar2.d().d();
                    fdil.d(fdjxVar, null, null, new dlbd(ejyVar2, Math.min(Math.max((int) ((fFloatValue2 * iD) / ((Float.intBitsToFloat((int) (((ihz) hoxVar.a()).a & 4294967295L)) - kioVar.en(2.0f)) - ((Number) hoxVar2.a()).floatValue())), 0), iD - 1), null), 3);
                    return fctx.a;
                }
            };
            hmlVar.y(fdapVar2);
            objF6 = fdapVar2;
        }
        final fdap fdapVar3 = (fdap) objF6;
        hmlVar.o();
        final boolean z5 = z4;
        ics icsVarB = isx.b(icsVarC, itcVar, new fdap() { // from class: dlba
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj6) {
                MotionEvent motionEvent = (MotionEvent) obj6;
                motionEvent.getClass();
                boolean z6 = false;
                if (z5) {
                    fdap fdapVar4 = fdapVar3;
                    hox hoxVar4 = hoxVar3;
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        float fIntBitsToFloat = fEn;
                        hox hoxVar5 = hoxVar;
                        boolean z7 = z3;
                        float fIntBitsToFloat2 = z7 ? 0.0f : Float.intBitsToFloat((int) (((ihz) hoxVar5.a()).a >> 32)) - fIntBitsToFloat;
                        if (!z7) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (((ihz) hoxVar5.a()).a >> 32));
                        }
                        float x = motionEvent.getX();
                        if (fIntBitsToFloat2 <= x && x <= fIntBitsToFloat) {
                            fdae fdaeVar2 = fdaeVar;
                            hoxVar4.b(true);
                            fdaeVar2.invoke();
                            fdapVar4.invoke(Float.valueOf(motionEvent.getY()));
                            z6 = true;
                        }
                    } else if (action == 1) {
                        if (((Boolean) hoxVar4.a()).booleanValue()) {
                            hoxVar4.b(false);
                            z6 = true;
                        }
                    } else if (action != 2) {
                        if (action == 3) {
                        }
                    } else if (((Boolean) hoxVar4.a()).booleanValue()) {
                        fdapVar4.invoke(Float.valueOf(motionEvent.getY()));
                        z6 = true;
                    }
                }
                return Boolean.valueOf(z6);
            }
        });
        hmlVar.o();
        return icsVarB;
    }
}
