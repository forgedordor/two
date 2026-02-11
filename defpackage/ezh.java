package defpackage;

import android.content.res.Resources;
import androidx.compose.foundation.text.handwriting.StylusHandwritingElement;
import androidx.compose.foundation.text.input.internal.CoreTextFieldSemanticsModifier;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import com.android.vcard.VCardConfig;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ezh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final ics icsVar, final fmx fmxVar, final fdat fdatVar, hml hmlVar, final int i) throws Resources.NotFoundException {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2036174316);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fmxVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
        }
        if (hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            ixm ixmVarA = ecz.a(ibw.a, true);
            long jB = hmg.b(hmlVarC);
            long j = (jB >>> 32) ^ jB;
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVar);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            int i4 = (int) j;
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar2 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
                Integer numValueOf = Integer.valueOf(i4);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar2);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            exx.c(fmxVar, fdatVar, hmlVarC, (i2 >> 3) & 126);
            hmlVarC.n();
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eyf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) throws Resources.NotFoundException {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    fmx fmxVar2 = fmxVar;
                    int i5 = i;
                    ezh.a(icsVar2, fmxVar2, fdatVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final fmx fmxVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        fda fdaVarD;
        jyi jyiVar;
        faj fajVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(626339208);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fmxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if (!hmlVarC.J((i2 & 19) != 18, i2 & 1)) {
            hmlVarC.s();
        } else if (z) {
            hmlVarC.v(1529773779);
            faj fajVar2 = fmxVar.d;
            jyi jyiVar2 = null;
            if (fajVar2 != null && (fdaVarD = fajVar2.d()) != null && (jyiVar = fdaVarD.a) != null && (fajVar = fmxVar.d) != null && !fajVar.l) {
                jyiVar2 = jyiVar;
            }
            if (jyiVar2 == null) {
                hmlVarC.v(1530097325);
            } else {
                hmlVarC.v(1530097326);
                if (jyo.i(fmxVar.f().c)) {
                    hmlVarC.v(2110858574);
                    ((hmw) hmlVarC).ab();
                } else {
                    hmlVarC.v(2109807240);
                    int iA = fmxVar.b.a(jyo.e(fmxVar.f().c));
                    int iA2 = fmxVar.b.a(jyo.a(fmxVar.f().c));
                    int iT = jyiVar2.t(iA);
                    int iT2 = jyiVar2.t(Math.max(iA2 - 1, 0));
                    faj fajVar3 = fmxVar.d;
                    if (fajVar3 == null || !((Boolean) fajVar3.i.a()).booleanValue()) {
                        hmlVarC.v(2110489550);
                        ((hmw) hmlVarC).ab();
                    } else {
                        hmlVarC.v(2110225275);
                        fnb.b(true, iT, fmxVar, hmlVarC, ((i2 << 6) & 896) | 6);
                        ((hmw) hmlVarC).ab();
                    }
                    faj fajVar4 = fmxVar.d;
                    if (fajVar4 == null || !((Boolean) fajVar4.j.a()).booleanValue()) {
                        hmlVarC.v(2110836750);
                        ((hmw) hmlVarC).ab();
                    } else {
                        hmlVarC.v(2110573436);
                        fnb.b(false, iT2, fmxVar, hmlVarC, ((i2 << 6) & 896) | 6);
                        ((hmw) hmlVarC).ab();
                    }
                    ((hmw) hmlVarC).ab();
                }
                faj fajVar5 = fmxVar.d;
                if (fajVar5 != null) {
                    if (!fdbq.f(fmxVar.p.a(), fmxVar.f().a())) {
                        fajVar5.m(false);
                    }
                    if (fajVar5.p()) {
                        if (fajVar5.r()) {
                            fmxVar.s();
                        } else {
                            fmxVar.l();
                        }
                    }
                }
            }
            ((hmw) hmlVarC).ab();
            ((hmw) hmlVarC).ab();
        } else {
            hmlVarC.v(1989076714);
            ((hmw) hmlVarC).ab();
            fmxVar.l();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eye
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fmx fmxVar2 = fmxVar;
                    int i4 = i;
                    ezh.b(fmxVar2, z, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final fmx fmxVar, hml hmlVar, final int i) {
        int i2;
        juo juoVarE;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1436003720);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fmxVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if (hmlVarC.J((i2 & 3) != 2, i2 & 1)) {
            faj fajVar = fmxVar.d;
            if (fajVar == null || !((Boolean) fajVar.k.a()).booleanValue() || (juoVarE = fmxVar.e()) == null || juoVarE.a() <= 0) {
                hmlVarC.v(-2111022710);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(-2112330631);
                boolean zD = hmlVarC.D(fmxVar);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (zD || objS == hmk.a) {
                    objS = new fmh(fmxVar);
                    hmwVar.af(objS);
                }
                fbh fbhVar = (fbh) objS;
                kio kioVar = (kio) hmlVarC.e(jmh.e);
                int iA = fmxVar.b.a(jyo.e(fmxVar.f().c));
                faj fajVar2 = fmxVar.d;
                fda fdaVarD = fajVar2 != null ? fajVar2.d() : null;
                fdaVarD.getClass();
                jyi jyiVar = fdaVarD.a;
                ihu ihuVarN = jyiVar.n(fddu.i(iA, 0, jyiVar.a.a.a()));
                final long jFloatToRawIntBits = (Float.floatToRawIntBits(ihuVarN.b + (kioVar.en(2.0f) / 2.0f)) << 32) | (4294967295L & Float.floatToRawIntBits(ihuVarN.e));
                boolean zC = hmlVarC.C(jFloatToRawIntBits);
                Object objS2 = hmwVar.S();
                if (zC || objS2 == hmk.a) {
                    objS2 = new eza(jFloatToRawIntBits);
                    hmwVar.af(objS2);
                }
                fih fihVar = (fih) objS2;
                ico icoVar = ics.e;
                boolean zF = hmlVarC.F(fbhVar) | hmlVarC.F(fmxVar);
                Object objS3 = hmwVar.S();
                if (zF || objS3 == hmk.a) {
                    objS3 = new ezf(fbhVar, fmxVar);
                    hmwVar.af(objS3);
                }
                ics icsVarA = itf.a(icoVar, fbhVar, (PointerInputEventHandler) objS3);
                boolean zC2 = hmlVarC.C(jFloatToRawIntBits);
                Object objS4 = hmwVar.S();
                if (zC2 || objS4 == hmk.a) {
                    objS4 = new fdap() { // from class: eyc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ((jto) obj).e(fjy.a, new fjx(ezl.a, jFloatToRawIntBits, 2, true));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS4);
                }
                evv.c(fihVar, jsh.c(icsVarA, false, (fdap) objS4), 0L, hmlVarC, 0);
                hmwVar.ab();
            }
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eyd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    ezh.c(fmxVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(faj fajVar) {
        kfl kflVar = fajVar.c;
        if (kflVar != null) {
            fajVar.p.invoke(kew.b(fajVar.b.a, null, 0L, 3));
            while (true) {
                key keyVar = kflVar.a;
                AtomicReference atomicReference = keyVar.b;
                if (atomicReference.compareAndSet(kflVar, null)) {
                    keyVar.a.f();
                    break;
                } else if (atomicReference.get() != kflVar) {
                    break;
                }
            }
        }
        fajVar.c = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(faj fajVar, kew kewVar, kel kelVar) {
        kfl kflVar;
        ivy ivyVarE;
        hzg hzgVarA = hzf.a();
        fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
        hzg hzgVarB = hzf.b(hzgVarA);
        try {
            fda fdaVarD = fajVar.d();
            if (fdaVarD != null && (kflVar = fajVar.c) != null && (ivyVarE = fajVar.e()) != null) {
                final fbf fbfVar = fajVar.a;
                jyi jyiVar = fdaVarD.a;
                if (fajVar.p()) {
                    int iA = kelVar.a(jyo.c(kewVar.c));
                    fdae fdaeVar = new fdae() { // from class: fbm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fbf fbfVar2 = fbfVar;
                            return new kjg(fbp.a(fbfVar2.b, fbfVar2.e, fbfVar2.f, fbp.a, 1));
                        }
                    };
                    String str = fbp.a;
                    ihu ihuVarM = iA < jyiVar.a.a.a() ? jyiVar.m(iA) : iA != 0 ? jyiVar.m(iA - 1) : new ihu(0.0f, 0.0f, 1.0f, (int) (((kjg) fdaeVar.invoke()).a & 4294967295L));
                    float f = ihuVarM.b;
                    float f2 = ihuVarM.c;
                    long j = ivyVarE.j((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
                    ihu ihuVarA = ihv.a((Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(ihuVarM.d - f) << 32) | (4294967295L & Float.floatToRawIntBits(ihuVarM.e - f2)));
                    if (kflVar.a()) {
                        kflVar.b.b(ihuVarA);
                    }
                }
            }
        } finally {
            hzf.e(hzgVarA, hzgVarB, fdapVarK);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(key keyVar, faj fajVar, kew kewVar, kdy kdyVar, kel kelVar) {
        fajVar.c = fbo.c(keyVar, kewVar, fajVar.b, kdyVar, fajVar.p, fajVar.q);
        e(fajVar, kewVar, kelVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(hsf hsfVar) {
        return ((Boolean) hsfVar.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0581 A[PHI: r10 r20 r27
      0x0581: PHI (r10v13 kdy) = (r10v6 kdy), (r10v14 kdy) binds: [B:268:0x057f, B:265:0x0570] A[DONT_GENERATE, DONT_INLINE]
      0x0581: PHI (r20v9 boolean) = (r20v3 boolean), (r20v11 boolean) binds: [B:268:0x057f, B:265:0x0570] A[DONT_GENERATE, DONT_INLINE]
      0x0581: PHI (r27v8 key) = (r27v3 key), (r27v9 key) binds: [B:268:0x057f, B:265:0x0570] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0637 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x08e0  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final kew kewVar, final fdap fdapVar, final ics icsVar, final jyq jyqVar, final kfp kfpVar, final fdap fdapVar2, final ebk ebkVar, final iiy iiyVar, final boolean z, int i, final int i2, final kdy kdyVar, final fad fadVar, final boolean z2, final fdau fdauVar, hml hmlVar, final int i3, final int i4) {
        int i5;
        int i6;
        boolean z3;
        int i7;
        boolean z4;
        int i8;
        int i9;
        boolean z5;
        ?? r19;
        boolean z6;
        final int i10;
        hml hmlVar2;
        final boolean z7;
        int i11;
        int i12;
        final dwm dwmVar;
        int i13;
        boolean zB;
        Object objS;
        fcu fcuVar;
        int i14;
        int i15;
        fcu fcuVar2;
        hml hmlVar3;
        Object obj;
        int i16;
        igr igrVar;
        ffy ffyVar;
        kio kioVar;
        kbi kbiVar;
        jpb jpbVar;
        key keyVar;
        hmw hmwVar;
        boolean z8;
        juo juoVar;
        kel kelVar;
        jyq jyqVar2;
        boolean z9;
        kdp kdpVar;
        kfl kflVar;
        jyo jyoVar;
        boolean z10;
        boolean z11;
        kew kewVarB;
        Object objS2;
        Object obj2;
        fdy fdyVar;
        Object objS3;
        hml hmlVar4;
        Object objS4;
        Object objS5;
        int i17;
        kdy kdyVar2;
        boolean z12;
        key keyVar2;
        boolean zF;
        Object obj3;
        fdap fdapVar3;
        final kdy kdyVar3;
        ico icoVar;
        final faj fajVar;
        igr igrVar2;
        iga igaVar;
        fdy fdyVar2;
        int i18;
        hml hmlVar5;
        final key keyVar3;
        final kew kewVar2;
        boolean z13;
        eug eugVar;
        kel kelVar2;
        faj fajVar2;
        boolean z14;
        boolean z15;
        Object eypVar;
        igr igrVar3;
        ics icsVar2;
        final faj fajVar3;
        ebk ebkVar2;
        hsf hsfVar;
        key keyVar4;
        boolean zF2;
        Object objS6;
        boolean zF3;
        Object objS7;
        final kel kelVar3;
        boolean zF4;
        Object objS8;
        final jpb jpbVar2;
        boolean zF5;
        Object objS9;
        final kel kelVar4;
        jpb jpbVar3;
        final faj fajVar4;
        final fmx fmxVar;
        final key keyVar5;
        boolean zF6;
        Object objS10;
        boolean zF7;
        boolean z16;
        Object objS11;
        final boolean z17;
        boolean zG;
        final ffy ffyVar2;
        boolean zE;
        Object objS12;
        ics icsVarA;
        final long j;
        boolean zF8;
        Object objS13;
        boolean z18;
        int i19 = i;
        hml hmlVarC = hmlVar.c(31062401);
        if ((i3 & 6) == 0) {
            i5 = (true != hmlVarC.D(kewVar) ? 2 : 4) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i5 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i5 |= true != hmlVarC.D(jyqVar) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i5 |= true != hmlVarC.D(kfpVar) ? 8192 : 16384;
        }
        if ((i3 & 196608) == 0) {
            i6 = 196608;
            int i20 = i5;
            z3 = true;
            i7 = i20 | (true != hmlVarC.F(fdapVar2) ? 65536 : 131072);
        } else {
            int i21 = i5;
            i6 = 196608;
            z3 = true;
            i7 = i21;
        }
        if ((i3 & 1572864) == 0) {
            i7 |= z3 != hmlVarC.D(ebkVar) ? 524288 : 1048576;
        }
        if ((i3 & 12582912) == 0) {
            i7 |= true != hmlVarC.D(iiyVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((i3 & 100663296) == 0) {
            i7 |= true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((i3 & 805306368) == 0) {
            i7 |= true != hmlVarC.B(i19) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i4 & 6) == 0) {
            z4 = true;
            i8 = i4 | (true == hmlVarC.B(i2) ? 4 : 2);
        } else {
            z4 = true;
            i8 = i4;
        }
        int i22 = i8;
        if ((i4 & 48) == 0) {
            i8 = i22 | (z4 == hmlVarC.D(kdyVar) ? 32 : 16);
        }
        if ((i4 & 384) == 0) {
            int i23 = i8;
            z5 = true;
            i9 = i23 | (true == hmlVarC.D(fadVar) ? 256 : 128);
        } else {
            i9 = i8;
            z5 = true;
        }
        if ((i4 & 3072) == 0) {
            i9 |= z5 == hmlVarC.E(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            r19 = 0;
            z6 = true;
            i9 |= true != hmlVarC.E(false) ? 8192 : 16384;
        } else {
            r19 = 0;
            z6 = true;
        }
        if ((i4 & i6) == 0) {
            i9 |= z6 == hmlVarC.F(fdauVar) ? 131072 : 65536;
        }
        int i24 = i9 | 1572864;
        if (hmlVarC.J(((306783379 & i7) == 306783378 && (i24 & 599187) == 599186) ? r19 : true, i7 & 1)) {
            hmlVarC.t();
            if ((i3 & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS14 = hmwVar2.S();
            Object obj4 = hmk.a;
            if (objS14 == obj4) {
                objS14 = new igr();
                hmwVar2.af(objS14);
            }
            igr igrVar4 = (igr) objS14;
            Object objS15 = hmwVar2.S();
            if (objS15 == obj4) {
                objS15 = new fes();
                hmwVar2.af(objS15);
            }
            ffy ffyVar3 = (ffy) objS15;
            Object objS16 = hmwVar2.S();
            if (objS16 == obj4) {
                objS16 = new key(ffyVar3);
                hmwVar2.af(objS16);
            }
            key keyVar6 = (key) objS16;
            kio kioVar2 = (kio) hmlVarC.e(jmh.e);
            kbi kbiVar2 = (kbi) hmlVarC.e(jmh.g);
            long j2 = ((fnp) hmlVarC.e(fnr.a)).b;
            iga igaVar2 = (iga) hmlVarC.e(jmh.f);
            jpb jpbVar4 = (jpb) hmlVarC.e(jmh.o);
            jmj jmjVar = (jmj) hmlVarC.e(jmh.k);
            if (i19 != 1) {
                i11 = i19;
            } else if (z || !kdyVar.b) {
                i19 = 1;
                i11 = 1;
            } else {
                dwmVar = dwm.b;
                i12 = 1;
                i13 = 1;
                hmlVarC.v(-213743954);
                Object[] objArr = new Object[1];
                objArr[r19] = dwmVar;
                hyr hyrVar = fcu.a;
                zB = hmlVarC.B(dwmVar.ordinal());
                objS = hmwVar2.S();
                if (!zB || objS == obj4) {
                    objS = new fdae() { // from class: eyi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return new fcu(dwmVar);
                        }
                    };
                    hmwVar2.af(objS);
                }
                int i25 = i7;
                ?? r8 = r19;
                fcuVar = (fcu) hxy.b(objArr, hyrVar, (fdae) objS, hmlVarC, r8 == true ? 1 : 0);
                hmwVar2.ab();
                if (fcuVar.c() == dwmVar) {
                    throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(dwmVar == dwm.a ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
                }
                boolean z19 = (i25 & 14) == 4 ? true : r8 == true ? 1 : 0;
                boolean z20 = (i25 & 57344) == 16384 ? true : r8 == true ? 1 : 0;
                Object objS17 = hmwVar2.S();
                if ((z19 || z20) || objS17 == obj4) {
                    kfm kfmVarA = fea.a(kfpVar, kewVar.b);
                    jyo jyoVar2 = kewVar.d;
                    i14 = 57344;
                    if (jyoVar2 != null) {
                        kel kelVar5 = kfmVarA.b;
                        long j3 = jyoVar2.b;
                        int iA = kelVar5.a(jyo.e(j3));
                        int iA2 = kelVar5.a(jyo.a(j3));
                        int iMin = Math.min(iA, iA2);
                        int iMax = Math.max(iA, iA2);
                        jul julVar = new jul(kfmVarA.a);
                        julVar.d(new jxx(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61439), iMin, iMax);
                        objS17 = new kfm(julVar.b(), kelVar5);
                    } else {
                        objS17 = kfmVarA;
                    }
                    hmwVar2.af(objS17);
                } else {
                    i14 = 57344;
                }
                kfm kfmVar = (kfm) objS17;
                juo juoVar2 = kfmVar.a;
                kel kelVar6 = kfmVar.b;
                hpx hpxVarD = hmg.d(hmlVarC);
                boolean zD = hmlVarC.D(jmjVar);
                Object objS18 = hmwVar2.S();
                if (zD || objS18 == obj4) {
                    i15 = i12;
                    fcuVar2 = fcuVar;
                    hmlVar3 = hmlVarC;
                    obj = obj4;
                    i16 = i24;
                    igrVar = igrVar4;
                    ffyVar = ffyVar3;
                    kioVar = kioVar2;
                    kbiVar = kbiVar2;
                    jpbVar = jpbVar4;
                    keyVar = keyVar6;
                    hmwVar = hmwVar2;
                    z8 = false;
                    juoVar = juoVar2;
                    kelVar = kelVar6;
                    jyqVar2 = jyqVar;
                    z9 = z;
                    objS18 = new faj(new fbf(juoVar, jyqVar2, z9, kioVar, kbiVar, fcvo.a), hpxVarD, jmjVar);
                    hmwVar.af(objS18);
                } else {
                    z9 = z;
                    i15 = i12;
                    hmwVar = hmwVar2;
                    juoVar = juoVar2;
                    fcuVar2 = fcuVar;
                    hmlVar3 = hmlVarC;
                    obj = obj4;
                    i16 = i24;
                    igrVar = igrVar4;
                    ffyVar = ffyVar3;
                    kioVar = kioVar2;
                    kbiVar = kbiVar2;
                    jpbVar = jpbVar4;
                    keyVar = keyVar6;
                    z8 = false;
                    jyqVar2 = jyqVar;
                    kelVar = kelVar6;
                }
                juo juoVar3 = kewVar.b;
                faj fajVar5 = (faj) objS18;
                fajVar5.o = fdapVar;
                fajVar5.t = j2;
                fab fabVar = fajVar5.m;
                fabVar.a = fadVar;
                fabVar.b = igaVar2;
                fajVar5.h = juoVar3;
                fbf fbfVar = fajVar5.a;
                juo juoVar4 = fbfVar.a;
                fcvo fcvoVar = fcvo.a;
                if (fdbq.f(juoVar4, juoVar) && fdbq.f(fbfVar.b, jyqVar2) && fbfVar.c == z9) {
                    int i26 = fbfVar.d;
                    if (!khx.a(1, 1) || !fdbq.f(fbfVar.e, kioVar) || !fdbq.f(fbfVar.g, fcvoVar) || fbfVar.f != kbiVar) {
                    }
                    kio kioVar3 = kioVar;
                    if (fajVar5.a != fbfVar) {
                    }
                    fajVar5.a = fbfVar;
                    kdpVar = fajVar5.b;
                    kflVar = fajVar5.c;
                    jyoVar = kewVar.d;
                    boolean zF9 = fdbq.f(jyoVar, kdpVar.b.e());
                    if (fdbq.f(kdpVar.a.b.b, juoVar3.b)) {
                    }
                    if (jyoVar != null) {
                    }
                    if (z11) {
                        kdpVar.b.f();
                        kewVarB = kew.b(kewVar, null, 0L, 3);
                        kew kewVar3 = kdpVar.a;
                        kdpVar.a = kewVarB;
                        if (kflVar != null) {
                        }
                        objS2 = hmwVar.S();
                        obj2 = obj;
                        if (objS2 == obj2) {
                        }
                        fdyVar = (fdy) objS2;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (fdyVar.e) {
                        }
                    }
                } else {
                    fbfVar = new fbf(juoVar, jyqVar2, z9, kioVar, kbiVar, fcvoVar);
                    kio kioVar32 = kioVar;
                    if (fajVar5.a != fbfVar) {
                        fajVar5.l = true;
                    }
                    fajVar5.a = fbfVar;
                    kdpVar = fajVar5.b;
                    kflVar = fajVar5.c;
                    jyoVar = kewVar.d;
                    boolean zF92 = fdbq.f(jyoVar, kdpVar.b.e());
                    if (fdbq.f(kdpVar.a.b.b, juoVar3.b)) {
                        kdpVar.b = new kdq(juoVar3, kewVar.c);
                        z10 = z8;
                        z11 = true;
                    } else {
                        long j4 = kdpVar.a.c;
                        long j5 = kewVar.c;
                        if (jyo.h(j4, j5)) {
                            z10 = z8;
                            z11 = z10;
                        } else {
                            kdpVar.b.j(jyo.d(j5), jyo.c(j5));
                            z11 = z8;
                            z10 = true;
                        }
                    }
                    if (jyoVar != null) {
                        kdpVar.b.f();
                    } else {
                        long j6 = jyoVar.b;
                        if (!jyo.i(j6)) {
                            kdpVar.b.i(jyo.d(j6), jyo.c(j6));
                        }
                    }
                    if (z11 && (z10 || zF92)) {
                        kewVarB = kewVar;
                    } else {
                        kdpVar.b.f();
                        kewVarB = kew.b(kewVar, null, 0L, 3);
                    }
                    kew kewVar32 = kdpVar.a;
                    kdpVar.a = kewVarB;
                    if (kflVar != null) {
                        kflVar.b(kewVar32, kewVarB);
                    }
                    objS2 = hmwVar.S();
                    obj2 = obj;
                    if (objS2 == obj2) {
                        objS2 = new fdy();
                        hmwVar.af(objS2);
                    }
                    fdyVar = (fdy) objS2;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (fdyVar.e) {
                        fdyVar.d = Long.valueOf(jCurrentTimeMillis2);
                        fdyVar.b(kewVar);
                        objS3 = hmwVar.S();
                        if (objS3 != obj2) {
                            hmlVar4 = hmlVar3;
                            objS3 = hob.a(fcyi.a, hmlVar4);
                            hmwVar.af(objS3);
                        } else {
                            hmlVar4 = hmlVar3;
                        }
                        final fdjx fdjxVar = (fdjx) objS3;
                        objS4 = hmwVar.S();
                        if (objS4 == obj2) {
                            objS4 = new eug();
                            hmwVar.af(objS4);
                        }
                        final eug eugVar2 = (eug) objS4;
                        objS5 = hmwVar.S();
                        if (objS5 == obj2) {
                            objS5 = new fmx(fdyVar);
                            hmwVar.af(objS5);
                        }
                        final fmx fmxVar2 = (fmx) objS5;
                        final kel kelVar7 = kelVar;
                        fmxVar2.b = kelVar7;
                        fmxVar2.f = kfpVar;
                        fdap fdapVar4 = fajVar5.p;
                        fmxVar2.c = fdapVar4;
                        fmxVar2.d = fajVar5;
                        fmxVar2.e.b(kewVar);
                        fmxVar2.s = (jgu) hmlVar4.e(jmh.c);
                        fmxVar2.h = fdjxVar;
                        fmxVar2.t = (jkd) hmlVar4.e(jmh.l);
                        fmxVar2.i = (iqa) hmlVar4.e(jmh.h);
                        igr igrVar5 = igrVar;
                        fmxVar2.j = igrVar5;
                        fmxVar2.k.b(true);
                        fmxVar2.l.b(Boolean.valueOf(z2));
                        ico icoVar2 = ics.e;
                        boolean zF10 = hmlVar4.F(fajVar5);
                        int i27 = i16;
                        boolean z21 = (i27 & 7168) != 2048 ? true : z8;
                        boolean z22 = zF10 | z21;
                        boolean z23 = (i27 & i14) != 16384 ? true : z8;
                        key keyVar7 = keyVar;
                        boolean zF11 = z22 | z23 | hmlVar4.F(keyVar7);
                        i17 = (i27 & 112) ^ 48;
                        if (i17 <= 32) {
                            kdyVar2 = kdyVar;
                            if (hmlVar4.D(kdyVar2)) {
                                z12 = zF11;
                                keyVar2 = keyVar7;
                            }
                            zF = z | z12 | z19 | hmlVar4.F(kelVar7) | hmlVar4.F(fdjxVar) | hmlVar4.F(eugVar2) | hmlVar4.F(fmxVar2);
                            Object objS19 = hmwVar.S();
                            if (zF || objS19 == obj2) {
                                fdapVar3 = fdapVar4;
                                kdyVar3 = kdyVar2;
                                icoVar = icoVar2;
                                fajVar = fajVar5;
                                igrVar2 = igrVar5;
                                igaVar = igaVar2;
                                fdyVar2 = fdyVar;
                                i18 = i17;
                                hmlVar5 = hmlVar4;
                                keyVar3 = keyVar2;
                                obj3 = new fdap() { // from class: eyj
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj5) {
                                        fda fdaVarD;
                                        faj fajVar6 = fajVar;
                                        igx igxVar = (igx) obj5;
                                        if (fajVar6.p() != igxVar.b()) {
                                            kel kelVar8 = kelVar7;
                                            kew kewVar4 = kewVar;
                                            fajVar6.d.b(Boolean.valueOf(igxVar.b()));
                                            if (fajVar6.p() && z2) {
                                                ezh.f(keyVar3, fajVar6, kewVar4, kdyVar3, kelVar8);
                                            } else {
                                                ezh.d(fajVar6);
                                            }
                                            if (igxVar.b() && (fdaVarD = fajVar6.d()) != null) {
                                                fdil.d(fdjxVar, null, null, new eyx(eugVar2, kewVar4, fajVar6, fdaVarD, kelVar8, null), 3);
                                            }
                                            if (!igxVar.b()) {
                                                fmxVar2.i(null);
                                            }
                                        }
                                        return fctx.a;
                                    }
                                };
                                kewVar2 = kewVar;
                                fmxVar2 = fmxVar2;
                                z13 = z2;
                                eugVar = eugVar2;
                                kelVar2 = kelVar7;
                                hmwVar.af(obj3);
                            } else {
                                fdapVar3 = fdapVar4;
                                kdyVar3 = kdyVar2;
                                icoVar = icoVar2;
                                z13 = z2;
                                obj3 = objS19;
                                igrVar2 = igrVar5;
                                eugVar = eugVar2;
                                igaVar = igaVar2;
                                kewVar2 = kewVar;
                                fajVar = fajVar5;
                                i18 = i17;
                                kelVar2 = kelVar7;
                                fdyVar2 = fdyVar;
                                hmlVar5 = hmlVar4;
                                keyVar3 = keyVar2;
                            }
                            ics icsVarA2 = dme.a(ifo.a(igt.a(icoVar, igrVar2), (fdap) obj3), z13, ebkVar);
                            hsf hsfVarA = hsc.a(Boolean.valueOf(z13), hmlVar5);
                            fctx fctxVar = fctx.a;
                            boolean zD2 = hmlVar5.D(hsfVarA) | hmlVar5.F(fajVar) | hmlVar5.F(keyVar3) | hmlVar5.F(fmxVar2);
                            if (i18 > 32 || !hmlVar5.D(kdyVar3)) {
                                fajVar2 = fajVar;
                                if ((i27 & 48) != 32) {
                                    z14 = z8;
                                }
                                z15 = zD2 | z14;
                                Object objS20 = hmwVar.S();
                                if (z15 || objS20 == obj2) {
                                    igrVar3 = igrVar2;
                                    icsVar2 = icsVarA2;
                                    fajVar3 = fajVar2;
                                    ebkVar2 = ebkVar;
                                    eypVar = new eyp(fajVar3, hsfVarA, keyVar3, fmxVar2, kdyVar3, null);
                                    hsfVar = hsfVarA;
                                    keyVar4 = keyVar3;
                                    hmwVar.af(eypVar);
                                } else {
                                    eypVar = objS20;
                                    keyVar4 = keyVar3;
                                    hsfVar = hsfVarA;
                                    igrVar3 = igrVar2;
                                    icsVar2 = icsVarA2;
                                    fajVar3 = fajVar2;
                                    ebkVar2 = ebkVar;
                                }
                                hob.g(fctxVar, (fdat) eypVar, hmlVar5);
                                zF2 = hmlVar5.F(fajVar3);
                                objS6 = hmwVar.S();
                                if (!zF2 || objS6 == obj2) {
                                    objS6 = new fdap() { // from class: eyk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            fajVar3.i(((Boolean) obj5).booleanValue());
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS6);
                                }
                                ics icsVarB = fjw.b(icoVar, (fdap) objS6);
                                zF3 = hmlVar5.F(fajVar3) | z23 | z21 | hmlVar5.F(kelVar2) | hmlVar5.F(fmxVar2);
                                objS7 = hmwVar.S();
                                if (!zF3 || objS7 == obj2) {
                                    kelVar3 = kelVar2;
                                    final igr igrVar6 = igrVar3;
                                    fdap fdapVar5 = new fdap() { // from class: eyl
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            faj fajVar6 = fajVar3;
                                            ihs ihsVar = (ihs) obj5;
                                            ezh.i(fajVar6, igrVar6);
                                            if (fajVar6.p() && z2) {
                                                if (fajVar6.c() != ezm.b) {
                                                    fda fdaVarD = fajVar6.d();
                                                    if (fdaVarD != null) {
                                                        kel kelVar8 = kelVar3;
                                                        long j7 = ihsVar.a;
                                                        kdp kdpVar2 = fajVar6.b;
                                                        fdap fdapVar6 = fajVar6.p;
                                                        int iB = kelVar8.b(fdaVarD.a(j7, true));
                                                        kew kewVar4 = kdpVar2.a;
                                                        long jA = jyp.a(iB, iB);
                                                        long j8 = jyo.a;
                                                        fdapVar6.invoke(kew.b(kewVar4, null, jA, 5));
                                                        if (fajVar6.a.a.a() > 0) {
                                                            fajVar6.h(ezm.c);
                                                        }
                                                    }
                                                } else {
                                                    fmxVar2.i(ihsVar);
                                                }
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(fdapVar5);
                                    objS7 = fdapVar5;
                                } else {
                                    kelVar3 = kelVar2;
                                }
                                fdap fdapVar6 = (fdap) objS7;
                                if (z2) {
                                    icsVarB = icj.g(icsVarB, new fcl(fdapVar6, ebkVar2));
                                }
                                ics icsVarA3 = fjw.a(icsVarB, fmxVar2.r, fmxVar2.q).a(new PointerHoverIconModifierElement(irz.b));
                                zF4 = hmlVar5.F(fajVar3) | z19 | hmlVar5.F(kelVar3);
                                objS8 = hmwVar.S();
                                if (!zF4 || objS8 == obj2) {
                                    objS8 = new fdap() { // from class: eym
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x00d8 */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r7v1 */
                                        /* JADX WARN: Type inference failed for: r7v2 */
                                        /* JADX WARN: Type inference failed for: r7v4 */
                                        /* JADX WARN: Type inference failed for: r7v6 */
                                        /* JADX WARN: Type inference failed for: r7v7 */
                                        /* JADX WARN: Type inference failed for: r7v8 */
                                        /* JADX WARN: Type inference failed for: r7v9 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) throws Throwable {
                                            ijb ijbVar;
                                            faj fajVar6 = fajVar3;
                                            imz imzVar = (imz) obj5;
                                            fda fdaVarD = fajVar6.d();
                                            if (fdaVarD != null) {
                                                kel kelVar8 = kelVar3;
                                                ijb ijbVarB = imzVar.t().b();
                                                long jB = fajVar6.b();
                                                long jA = fajVar6.a();
                                                ikb ikbVar = fajVar6.s;
                                                long j7 = fajVar6.t;
                                                boolean zI = jyo.i(jB);
                                                jyi jyiVar = fdaVarD.a;
                                                if (!zI) {
                                                    ikbVar.k(j7);
                                                    fbo.a(ijbVarB, jB, kelVar8, jyiVar, ikbVar);
                                                } else if (jyo.i(jA)) {
                                                    long j8 = kewVar2.c;
                                                    if (!jyo.i(j8)) {
                                                        ikbVar.k(j7);
                                                        fbo.a(ijbVarB, j8, kelVar8, jyiVar, ikbVar);
                                                    }
                                                } else {
                                                    ije ijeVar = new ije(jyiVar.a.b.f());
                                                    if (ijeVar.i == 16) {
                                                        ijeVar = null;
                                                    }
                                                    long j9 = ijeVar != null ? ijeVar.i : ije.a;
                                                    ikbVar.k(ijg.f(ije.d(j9), ije.c(j9), ije.b(j9), ije.a(j9) * 0.2f, ije.f(j9)));
                                                    fbo.a(ijbVarB, jA, kelVar8, jyiVar, ikbVar);
                                                }
                                                boolean z24 = false;
                                                if (jyiVar.r() && !khx.a(jyiVar.a.f, 3)) {
                                                    z24 = true;
                                                }
                                                boolean z25 = z24;
                                                ?? r7 = ikbVar;
                                                if (z25) {
                                                    long j10 = jyiVar.c;
                                                    r7 = 4294967295;
                                                    ihu ihuVarA = ihv.a(0L, (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32));
                                                    ijbVarB.l();
                                                    ijbVarB.s(ihuVarA);
                                                }
                                                jxx jxxVar = jyiVar.a.b.b;
                                                khl khlVar = jxxVar.m;
                                                if (khlVar == null) {
                                                    khlVar = khl.a;
                                                }
                                                khl khlVar2 = khlVar;
                                                iko ikoVar = jxxVar.n;
                                                if (ikoVar == null) {
                                                    ikoVar = iko.a;
                                                }
                                                iko ikoVar2 = ikoVar;
                                                ina inaVar = jxxVar.p;
                                                if (inaVar == null) {
                                                    inaVar = inc.a;
                                                }
                                                ina inaVar2 = inaVar;
                                                try {
                                                    iiy iiyVarC = jxxVar.c();
                                                    try {
                                                        if (iiyVarC != null) {
                                                            khs khsVar = jxxVar.a;
                                                            ijb ijbVar2 = ijbVarB;
                                                            jvc.p(jyiVar.b, ijbVar2, iiyVarC, khsVar != khr.a ? khsVar.a() : 1.0f, ikoVar2, khlVar2, inaVar2);
                                                            ijbVar = ijbVar2;
                                                            r7 = ijbVar2;
                                                        } else {
                                                            khs khsVar2 = jxxVar.a;
                                                            ijb ijbVar3 = ijbVarB;
                                                            jvc.o(jyiVar.b, ijbVar3, khsVar2 != khr.a ? khsVar2.b() : ije.a, ikoVar2, khlVar2, inaVar2);
                                                            ijbVar = ijbVar3;
                                                            r7 = ijbVar3;
                                                        }
                                                        if (z25) {
                                                            ijbVar.j();
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        ijbVarB = r7;
                                                        if (z25) {
                                                            ijbVarB.j();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS8);
                                }
                                ics icsVarA4 = ifb.a(icoVar, (fdap) objS8);
                                jpbVar2 = jpbVar;
                                zF5 = hmlVar5.F(fajVar3) | z21 | hmlVar5.D(jpbVar2) | hmlVar5.F(fmxVar2) | z19 | hmlVar5.F(kelVar3);
                                objS9 = hmwVar.S();
                                if (!zF5 || objS9 == obj2) {
                                    kelVar4 = kelVar3;
                                    final kew kewVar4 = kewVar2;
                                    fdap fdapVar7 = new fdap() { // from class: exy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            kfl kflVar2;
                                            ivy ivyVar;
                                            ivy ivyVar2;
                                            faj fajVar6 = fajVar3;
                                            ivy ivyVar3 = (ivy) obj5;
                                            fajVar6.f = ivyVar3;
                                            fda fdaVarD = fajVar6.d();
                                            if (fdaVarD != null) {
                                                fdaVarD.b = ivyVar3;
                                            }
                                            if (z2) {
                                                kew kewVar5 = kewVar4;
                                                fmx fmxVar3 = fmxVar2;
                                                if (fajVar6.c() == ezm.b) {
                                                    if (fajVar6.r() && jpbVar2.d()) {
                                                        fmxVar3.s();
                                                    } else {
                                                        fmxVar3.l();
                                                    }
                                                    fajVar6.o(fnb.a(fmxVar3, true));
                                                    fajVar6.n(fnb.a(fmxVar3, false));
                                                    fajVar6.l(jyo.i(kewVar5.c));
                                                } else if (fajVar6.c() == ezm.c) {
                                                    fajVar6.l(fnb.a(fmxVar3, true));
                                                }
                                                kel kelVar8 = kelVar4;
                                                ezh.e(fajVar6, kewVar5, kelVar8);
                                                fda fdaVarD2 = fajVar6.d();
                                                if (fdaVarD2 != null && (kflVar2 = fajVar6.c) != null && fajVar6.p() && (ivyVar = fdaVarD2.b) != null && ivyVar.u() && (ivyVar2 = fdaVarD2.c) != null) {
                                                    jyi jyiVar = fdaVarD2.a;
                                                    fbn fbnVar = new fbn(ivyVar);
                                                    ihu ihuVarB = flh.b(ivyVar);
                                                    ihu ihuVarO = ivyVar.o(ivyVar2, false);
                                                    if (kflVar2.a()) {
                                                        kflVar2.b.h(kewVar5, kelVar8, jyiVar, fbnVar, ihuVarB, ihuVarO);
                                                    }
                                                }
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    jpbVar3 = jpbVar2;
                                    hmwVar.af(fdapVar7);
                                    objS9 = fdapVar7;
                                } else {
                                    jpbVar3 = jpbVar2;
                                    kelVar4 = kelVar3;
                                }
                                ics icsVarA5 = ixy.a(icoVar, (fdap) objS9);
                                fajVar4 = fajVar3;
                                fmxVar = fmxVar2;
                                keyVar5 = keyVar4;
                                CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = new CoreTextFieldSemanticsModifier(kfmVar, kewVar, fajVar4, z2, kfpVar instanceof ken, kelVar4, fmxVar, kdyVar, igrVar3);
                                ics icsVarG = (!z2 && jpbVar3.d() && jyo.i(fajVar4.b()) && jyo.i(fajVar4.a())) ? icj.g(icoVar, new fbk(iiyVar, fajVar4, kewVar, kelVar4)) : icoVar;
                                zF6 = hmlVar5.F(fmxVar);
                                objS10 = hmwVar.S();
                                if (!zF6 || objS10 == obj2) {
                                    objS10 = new fdap() { // from class: exz
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            return new eyy(fmxVar);
                                        }
                                    };
                                    hmwVar.af(objS10);
                                }
                                hob.c(fmxVar, (fdap) objS10, hmlVar5);
                                zF7 = hmlVar5.F(fajVar4) | hmlVar5.F(keyVar5);
                                z16 = ((i18 > 32 || !hmlVar5.D(kdyVar)) && (i27 & 48) != 32) ? z8 : true;
                                objS11 = hmwVar.S();
                                if ((zF7 | z19 | z16) || objS11 == obj2) {
                                    objS11 = new fdap() { // from class: eya
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            faj fajVar6 = fajVar4;
                                            if (fajVar6.p()) {
                                                kdy kdyVar4 = kdyVar;
                                                fajVar6.c = fbo.c(keyVar5, kewVar, fajVar6.b, kdyVar4, fajVar6.p, fajVar6.q);
                                            }
                                            return new eyz();
                                        }
                                    };
                                    hmwVar.af(objS11);
                                }
                                hob.c(kdyVar, (fdap) objS11, hmlVar5);
                                int i28 = i15;
                                kel kelVar8 = kelVar4;
                                ics icsVarG2 = icj.g(icoVar, new fcd(fajVar4, fmxVar, kewVar, i28 != 1 ? true : z8, kelVar8, fdyVar2, fdapVar3, kdyVar.f));
                                int i29 = kdyVar.e;
                                z17 = (!ked.b(i29, 7) || ked.b(i29, 8)) ? z8 : true;
                                zG = g(hsfVar);
                                ffyVar2 = ffyVar;
                                zE = hmlVar5.E(z17) | hmlVar5.F(ffyVar2);
                                objS12 = hmwVar.S();
                                if (!zE || objS12 == obj2) {
                                    objS12 = new fdae() { // from class: eyb
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            if (z17) {
                                                ffyVar2.e();
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS12);
                                }
                                fdae fdaeVar = (fdae) objS12;
                                if (zG || !fek.a) {
                                    icsVarA = icoVar;
                                } else {
                                    icsVarA = (z17 ? new StylusHoverIconModifierElement(fdv.a, feg.a) : icoVar).a(new StylusHandwritingElement(fdaeVar));
                                }
                                j = ((ije) hmlVar5.e(ewb.a)).i;
                                zF8 = hmlVar5.F(fajVar4) | hmlVar5.C(j);
                                objS13 = hmwVar.S();
                                if (!zF8 || objS13 == obj2) {
                                    objS13 = new fdap() { // from class: eyg
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            faj fajVar6 = fajVar4;
                                            imz imzVar = (imz) obj5;
                                            if (((Boolean) fajVar6.n.a()).booleanValue() || fajVar6.q()) {
                                                imzVar.r(j, 0L, (126 & 4) != 0 ? imy.c(imzVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                                            }
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS13);
                                }
                                fcu fcuVar3 = fcuVar2;
                                ics icsVarA6 = ixy.a(icj.g(iqk.b(iqk.b(icsVar.a(ifb.a(icoVar, (fdap) objS13)).a(new LegacyAdaptingPlatformTextInputModifier(ffyVar2, fajVar4, fmxVar)).a(icsVarA).a(icsVar2), new fbq(igaVar, fajVar4)), new ezg(fajVar4, fmxVar)).a(icsVarG2), new fcq(fcuVar3, z2, ebkVar)).a(icsVarA3).a(coreTextFieldSemanticsModifier), new eyw(fajVar4));
                                if (z2) {
                                    z18 = z8;
                                } else {
                                    z18 = (fajVar4.p() && fajVar4.s() && jpbVar3.d()) ? true : z8;
                                    z8 = true;
                                }
                                hmlVar2 = hmlVar5;
                                a(icsVarA6, fmxVar, hxe.d(-814563849, new eyv(fdauVar, fajVar4, jyqVar, i2, i28, fcuVar3, kewVar, kfpVar, icsVarG, icsVarA4, icsVarA5, (z18 || !dnr.a()) ? icoVar : icj.g(icoVar, new fnm(fmxVar)), eugVar, fmxVar, z18, fdapVar2, kelVar8, kioVar32), hmlVar2), hmlVar2, 384);
                                i10 = i13;
                                z7 = z8;
                            } else {
                                fajVar2 = fajVar;
                            }
                            z14 = true;
                            z15 = zD2 | z14;
                            Object objS202 = hmwVar.S();
                            if (z15) {
                                igrVar3 = igrVar2;
                                icsVar2 = icsVarA2;
                                fajVar3 = fajVar2;
                                ebkVar2 = ebkVar;
                                eypVar = new eyp(fajVar3, hsfVarA, keyVar3, fmxVar2, kdyVar3, null);
                                hsfVar = hsfVarA;
                                keyVar4 = keyVar3;
                                hmwVar.af(eypVar);
                                hob.g(fctxVar, (fdat) eypVar, hmlVar5);
                                zF2 = hmlVar5.F(fajVar3);
                                objS6 = hmwVar.S();
                                if (!zF2) {
                                    objS6 = new fdap() { // from class: eyk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            fajVar3.i(((Boolean) obj5).booleanValue());
                                            return fctx.a;
                                        }
                                    };
                                    hmwVar.af(objS6);
                                    ics icsVarB2 = fjw.b(icoVar, (fdap) objS6);
                                    zF3 = hmlVar5.F(fajVar3) | z23 | z21 | hmlVar5.F(kelVar2) | hmlVar5.F(fmxVar2);
                                    objS7 = hmwVar.S();
                                    if (zF3) {
                                        kelVar3 = kelVar2;
                                        final igr igrVar62 = igrVar3;
                                        fdap fdapVar52 = new fdap() { // from class: eyl
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj5) {
                                                faj fajVar6 = fajVar3;
                                                ihs ihsVar = (ihs) obj5;
                                                ezh.i(fajVar6, igrVar62);
                                                if (fajVar6.p() && z2) {
                                                    if (fajVar6.c() != ezm.b) {
                                                        fda fdaVarD = fajVar6.d();
                                                        if (fdaVarD != null) {
                                                            kel kelVar82 = kelVar3;
                                                            long j7 = ihsVar.a;
                                                            kdp kdpVar2 = fajVar6.b;
                                                            fdap fdapVar62 = fajVar6.p;
                                                            int iB = kelVar82.b(fdaVarD.a(j7, true));
                                                            kew kewVar42 = kdpVar2.a;
                                                            long jA = jyp.a(iB, iB);
                                                            long j8 = jyo.a;
                                                            fdapVar62.invoke(kew.b(kewVar42, null, jA, 5));
                                                            if (fajVar6.a.a.a() > 0) {
                                                                fajVar6.h(ezm.c);
                                                            }
                                                        }
                                                    } else {
                                                        fmxVar2.i(ihsVar);
                                                    }
                                                }
                                                return fctx.a;
                                            }
                                        };
                                        hmwVar.af(fdapVar52);
                                        objS7 = fdapVar52;
                                        fdap fdapVar62 = (fdap) objS7;
                                        if (z2) {
                                        }
                                        ics icsVarA32 = fjw.a(icsVarB2, fmxVar2.r, fmxVar2.q).a(new PointerHoverIconModifierElement(irz.b));
                                        zF4 = hmlVar5.F(fajVar3) | z19 | hmlVar5.F(kelVar3);
                                        objS8 = hmwVar.S();
                                        if (!zF4) {
                                            objS8 = new fdap() { // from class: eym
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x00d8 */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Type inference failed for: r7v1 */
                                                /* JADX WARN: Type inference failed for: r7v2 */
                                                /* JADX WARN: Type inference failed for: r7v4 */
                                                /* JADX WARN: Type inference failed for: r7v6 */
                                                /* JADX WARN: Type inference failed for: r7v7 */
                                                /* JADX WARN: Type inference failed for: r7v8 */
                                                /* JADX WARN: Type inference failed for: r7v9 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj5) throws Throwable {
                                                    ijb ijbVar;
                                                    faj fajVar6 = fajVar3;
                                                    imz imzVar = (imz) obj5;
                                                    fda fdaVarD = fajVar6.d();
                                                    if (fdaVarD != null) {
                                                        kel kelVar82 = kelVar3;
                                                        ijb ijbVarB = imzVar.t().b();
                                                        long jB = fajVar6.b();
                                                        long jA = fajVar6.a();
                                                        ikb ikbVar = fajVar6.s;
                                                        long j7 = fajVar6.t;
                                                        boolean zI = jyo.i(jB);
                                                        jyi jyiVar = fdaVarD.a;
                                                        if (!zI) {
                                                            ikbVar.k(j7);
                                                            fbo.a(ijbVarB, jB, kelVar82, jyiVar, ikbVar);
                                                        } else if (jyo.i(jA)) {
                                                            long j8 = kewVar2.c;
                                                            if (!jyo.i(j8)) {
                                                                ikbVar.k(j7);
                                                                fbo.a(ijbVarB, j8, kelVar82, jyiVar, ikbVar);
                                                            }
                                                        } else {
                                                            ije ijeVar = new ije(jyiVar.a.b.f());
                                                            if (ijeVar.i == 16) {
                                                                ijeVar = null;
                                                            }
                                                            long j9 = ijeVar != null ? ijeVar.i : ije.a;
                                                            ikbVar.k(ijg.f(ije.d(j9), ije.c(j9), ije.b(j9), ije.a(j9) * 0.2f, ije.f(j9)));
                                                            fbo.a(ijbVarB, jA, kelVar82, jyiVar, ikbVar);
                                                        }
                                                        boolean z24 = false;
                                                        if (jyiVar.r() && !khx.a(jyiVar.a.f, 3)) {
                                                            z24 = true;
                                                        }
                                                        boolean z25 = z24;
                                                        ?? r7 = ikbVar;
                                                        if (z25) {
                                                            long j10 = jyiVar.c;
                                                            r7 = 4294967295;
                                                            ihu ihuVarA = ihv.a(0L, (Float.floatToRawIntBits((int) (j10 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32));
                                                            ijbVarB.l();
                                                            ijbVarB.s(ihuVarA);
                                                        }
                                                        jxx jxxVar = jyiVar.a.b.b;
                                                        khl khlVar = jxxVar.m;
                                                        if (khlVar == null) {
                                                            khlVar = khl.a;
                                                        }
                                                        khl khlVar2 = khlVar;
                                                        iko ikoVar = jxxVar.n;
                                                        if (ikoVar == null) {
                                                            ikoVar = iko.a;
                                                        }
                                                        iko ikoVar2 = ikoVar;
                                                        ina inaVar = jxxVar.p;
                                                        if (inaVar == null) {
                                                            inaVar = inc.a;
                                                        }
                                                        ina inaVar2 = inaVar;
                                                        try {
                                                            iiy iiyVarC = jxxVar.c();
                                                            try {
                                                                if (iiyVarC != null) {
                                                                    khs khsVar = jxxVar.a;
                                                                    ijb ijbVar2 = ijbVarB;
                                                                    jvc.p(jyiVar.b, ijbVar2, iiyVarC, khsVar != khr.a ? khsVar.a() : 1.0f, ikoVar2, khlVar2, inaVar2);
                                                                    ijbVar = ijbVar2;
                                                                    r7 = ijbVar2;
                                                                } else {
                                                                    khs khsVar2 = jxxVar.a;
                                                                    ijb ijbVar3 = ijbVarB;
                                                                    jvc.o(jyiVar.b, ijbVar3, khsVar2 != khr.a ? khsVar2.b() : ije.a, ikoVar2, khlVar2, inaVar2);
                                                                    ijbVar = ijbVar3;
                                                                    r7 = ijbVar3;
                                                                }
                                                                if (z25) {
                                                                    ijbVar.j();
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                ijbVarB = r7;
                                                                if (z25) {
                                                                    ijbVarB.j();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    }
                                                    return fctx.a;
                                                }
                                            };
                                            hmwVar.af(objS8);
                                            ics icsVarA42 = ifb.a(icoVar, (fdap) objS8);
                                            jpbVar2 = jpbVar;
                                            zF5 = hmlVar5.F(fajVar3) | z21 | hmlVar5.D(jpbVar2) | hmlVar5.F(fmxVar2) | z19 | hmlVar5.F(kelVar3);
                                            objS9 = hmwVar.S();
                                            if (zF5) {
                                                kelVar4 = kelVar3;
                                                final kew kewVar42 = kewVar2;
                                                fdap fdapVar72 = new fdap() { // from class: exy
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj5) {
                                                        kfl kflVar2;
                                                        ivy ivyVar;
                                                        ivy ivyVar2;
                                                        faj fajVar6 = fajVar3;
                                                        ivy ivyVar3 = (ivy) obj5;
                                                        fajVar6.f = ivyVar3;
                                                        fda fdaVarD = fajVar6.d();
                                                        if (fdaVarD != null) {
                                                            fdaVarD.b = ivyVar3;
                                                        }
                                                        if (z2) {
                                                            kew kewVar5 = kewVar42;
                                                            fmx fmxVar3 = fmxVar2;
                                                            if (fajVar6.c() == ezm.b) {
                                                                if (fajVar6.r() && jpbVar2.d()) {
                                                                    fmxVar3.s();
                                                                } else {
                                                                    fmxVar3.l();
                                                                }
                                                                fajVar6.o(fnb.a(fmxVar3, true));
                                                                fajVar6.n(fnb.a(fmxVar3, false));
                                                                fajVar6.l(jyo.i(kewVar5.c));
                                                            } else if (fajVar6.c() == ezm.c) {
                                                                fajVar6.l(fnb.a(fmxVar3, true));
                                                            }
                                                            kel kelVar82 = kelVar4;
                                                            ezh.e(fajVar6, kewVar5, kelVar82);
                                                            fda fdaVarD2 = fajVar6.d();
                                                            if (fdaVarD2 != null && (kflVar2 = fajVar6.c) != null && fajVar6.p() && (ivyVar = fdaVarD2.b) != null && ivyVar.u() && (ivyVar2 = fdaVarD2.c) != null) {
                                                                jyi jyiVar = fdaVarD2.a;
                                                                fbn fbnVar = new fbn(ivyVar);
                                                                ihu ihuVarB = flh.b(ivyVar);
                                                                ihu ihuVarO = ivyVar.o(ivyVar2, false);
                                                                if (kflVar2.a()) {
                                                                    kflVar2.b.h(kewVar5, kelVar82, jyiVar, fbnVar, ihuVarB, ihuVarO);
                                                                }
                                                            }
                                                        }
                                                        return fctx.a;
                                                    }
                                                };
                                                jpbVar3 = jpbVar2;
                                                hmwVar.af(fdapVar72);
                                                objS9 = fdapVar72;
                                                ics icsVarA52 = ixy.a(icoVar, (fdap) objS9);
                                                fajVar4 = fajVar3;
                                                fmxVar = fmxVar2;
                                                keyVar5 = keyVar4;
                                                CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier2 = new CoreTextFieldSemanticsModifier(kfmVar, kewVar, fajVar4, z2, kfpVar instanceof ken, kelVar4, fmxVar, kdyVar, igrVar3);
                                                if (!z2) {
                                                    zF6 = hmlVar5.F(fmxVar);
                                                    objS10 = hmwVar.S();
                                                    if (!zF6) {
                                                        objS10 = new fdap() { // from class: exz
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdap
                                                            public final Object invoke(Object obj5) {
                                                                return new eyy(fmxVar);
                                                            }
                                                        };
                                                        hmwVar.af(objS10);
                                                        hob.c(fmxVar, (fdap) objS10, hmlVar5);
                                                        zF7 = hmlVar5.F(fajVar4) | hmlVar5.F(keyVar5);
                                                        if (i18 > 32) {
                                                            objS11 = hmwVar.S();
                                                            if (zF7 | z19 | z16) {
                                                                objS11 = new fdap() { // from class: eya
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // defpackage.fdap
                                                                    public final Object invoke(Object obj5) {
                                                                        faj fajVar6 = fajVar4;
                                                                        if (fajVar6.p()) {
                                                                            kdy kdyVar4 = kdyVar;
                                                                            fajVar6.c = fbo.c(keyVar5, kewVar, fajVar6.b, kdyVar4, fajVar6.p, fajVar6.q);
                                                                        }
                                                                        return new eyz();
                                                                    }
                                                                };
                                                                hmwVar.af(objS11);
                                                                hob.c(kdyVar, (fdap) objS11, hmlVar5);
                                                                int i282 = i15;
                                                                kel kelVar82 = kelVar4;
                                                                ics icsVarG22 = icj.g(icoVar, new fcd(fajVar4, fmxVar, kewVar, i282 != 1 ? true : z8, kelVar82, fdyVar2, fdapVar3, kdyVar.f));
                                                                int i292 = kdyVar.e;
                                                                if (ked.b(i292, 7)) {
                                                                    zG = g(hsfVar);
                                                                    ffyVar2 = ffyVar;
                                                                    zE = hmlVar5.E(z17) | hmlVar5.F(ffyVar2);
                                                                    objS12 = hmwVar.S();
                                                                    if (!zE) {
                                                                        objS12 = new fdae() { // from class: eyb
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.fdae
                                                                            public final Object invoke() {
                                                                                if (z17) {
                                                                                    ffyVar2.e();
                                                                                }
                                                                                return fctx.a;
                                                                            }
                                                                        };
                                                                        hmwVar.af(objS12);
                                                                        fdae fdaeVar2 = (fdae) objS12;
                                                                        if (zG) {
                                                                            icsVarA = icoVar;
                                                                            j = ((ije) hmlVar5.e(ewb.a)).i;
                                                                            zF8 = hmlVar5.F(fajVar4) | hmlVar5.C(j);
                                                                            objS13 = hmwVar.S();
                                                                            if (!zF8) {
                                                                                objS13 = new fdap() { // from class: eyg
                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    @Override // defpackage.fdap
                                                                                    public final Object invoke(Object obj5) {
                                                                                        faj fajVar6 = fajVar4;
                                                                                        imz imzVar = (imz) obj5;
                                                                                        if (((Boolean) fajVar6.n.a()).booleanValue() || fajVar6.q()) {
                                                                                            imzVar.r(j, 0L, (126 & 4) != 0 ? imy.c(imzVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
                                                                                        }
                                                                                        return fctx.a;
                                                                                    }
                                                                                };
                                                                                hmwVar.af(objS13);
                                                                                fcu fcuVar32 = fcuVar2;
                                                                                ics icsVarA62 = ixy.a(icj.g(iqk.b(iqk.b(icsVar.a(ifb.a(icoVar, (fdap) objS13)).a(new LegacyAdaptingPlatformTextInputModifier(ffyVar2, fajVar4, fmxVar)).a(icsVarA).a(icsVar2), new fbq(igaVar, fajVar4)), new ezg(fajVar4, fmxVar)).a(icsVarG22), new fcq(fcuVar32, z2, ebkVar)).a(icsVarA32).a(coreTextFieldSemanticsModifier2), new eyw(fajVar4));
                                                                                if (z2) {
                                                                                }
                                                                                if (z18) {
                                                                                    hmlVar2 = hmlVar5;
                                                                                    a(icsVarA62, fmxVar, hxe.d(-814563849, new eyv(fdauVar, fajVar4, jyqVar, i2, i282, fcuVar32, kewVar, kfpVar, icsVarG, icsVarA42, icsVarA52, (z18 || !dnr.a()) ? icoVar : icj.g(icoVar, new fnm(fmxVar)), eugVar, fmxVar, z18, fdapVar2, kelVar82, kioVar32), hmlVar2), hmlVar2, 384);
                                                                                    i10 = i13;
                                                                                    z7 = z8;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            objS11 = hmwVar.S();
                                                            if (zF7 | z19 | z16) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            kdyVar2 = kdyVar;
                        }
                        z12 = zF11;
                        keyVar2 = keyVar7;
                        boolean z24 = (i27 & 48) != 32 ? true : z8;
                        zF = z24 | z12 | z19 | hmlVar4.F(kelVar7) | hmlVar4.F(fdjxVar) | hmlVar4.F(eugVar2) | hmlVar4.F(fmxVar2);
                        Object objS192 = hmwVar.S();
                        if (zF) {
                            fdapVar3 = fdapVar4;
                            kdyVar3 = kdyVar2;
                            icoVar = icoVar2;
                            fajVar = fajVar5;
                            igrVar2 = igrVar5;
                            igaVar = igaVar2;
                            fdyVar2 = fdyVar;
                            i18 = i17;
                            hmlVar5 = hmlVar4;
                            keyVar3 = keyVar2;
                            obj3 = new fdap() { // from class: eyj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj5) {
                                    fda fdaVarD;
                                    faj fajVar6 = fajVar;
                                    igx igxVar = (igx) obj5;
                                    if (fajVar6.p() != igxVar.b()) {
                                        kel kelVar83 = kelVar7;
                                        kew kewVar43 = kewVar;
                                        fajVar6.d.b(Boolean.valueOf(igxVar.b()));
                                        if (fajVar6.p() && z2) {
                                            ezh.f(keyVar3, fajVar6, kewVar43, kdyVar3, kelVar83);
                                        } else {
                                            ezh.d(fajVar6);
                                        }
                                        if (igxVar.b() && (fdaVarD = fajVar6.d()) != null) {
                                            fdil.d(fdjxVar, null, null, new eyx(eugVar2, kewVar43, fajVar6, fdaVarD, kelVar83, null), 3);
                                        }
                                        if (!igxVar.b()) {
                                            fmxVar2.i(null);
                                        }
                                    }
                                    return fctx.a;
                                }
                            };
                            kewVar2 = kewVar;
                            fmxVar2 = fmxVar2;
                            z13 = z2;
                            eugVar = eugVar2;
                            kelVar2 = kelVar7;
                            hmwVar.af(obj3);
                            ics icsVarA22 = dme.a(ifo.a(igt.a(icoVar, igrVar2), (fdap) obj3), z13, ebkVar);
                            hsf hsfVarA2 = hsc.a(Boolean.valueOf(z13), hmlVar5);
                            fctx fctxVar2 = fctx.a;
                            boolean zD22 = hmlVar5.D(hsfVarA2) | hmlVar5.F(fajVar) | hmlVar5.F(keyVar3) | hmlVar5.F(fmxVar2);
                            if (i18 > 32) {
                                fajVar2 = fajVar;
                                if ((i27 & 48) != 32) {
                                    z14 = true;
                                }
                                z15 = zD22 | z14;
                                Object objS2022 = hmwVar.S();
                                if (z15) {
                                }
                            }
                        }
                    } else {
                        Long l = fdyVar.d;
                        if (jCurrentTimeMillis2 > (l != null ? l.longValue() : 0L) + 5000) {
                        }
                        objS3 = hmwVar.S();
                        if (objS3 != obj2) {
                        }
                        final fdjx fdjxVar2 = (fdjx) objS3;
                        objS4 = hmwVar.S();
                        if (objS4 == obj2) {
                        }
                        final eug eugVar22 = (eug) objS4;
                        objS5 = hmwVar.S();
                        if (objS5 == obj2) {
                        }
                        final fmx fmxVar22 = (fmx) objS5;
                        final kel kelVar72 = kelVar;
                        fmxVar22.b = kelVar72;
                        fmxVar22.f = kfpVar;
                        fdap fdapVar42 = fajVar5.p;
                        fmxVar22.c = fdapVar42;
                        fmxVar22.d = fajVar5;
                        fmxVar22.e.b(kewVar);
                        fmxVar22.s = (jgu) hmlVar4.e(jmh.c);
                        fmxVar22.h = fdjxVar2;
                        fmxVar22.t = (jkd) hmlVar4.e(jmh.l);
                        fmxVar22.i = (iqa) hmlVar4.e(jmh.h);
                        igr igrVar52 = igrVar;
                        fmxVar22.j = igrVar52;
                        fmxVar22.k.b(true);
                        fmxVar22.l.b(Boolean.valueOf(z2));
                        ico icoVar22 = ics.e;
                        boolean zF102 = hmlVar4.F(fajVar5);
                        int i272 = i16;
                        if ((i272 & 7168) != 2048) {
                        }
                        boolean z222 = zF102 | z21;
                        if ((i272 & i14) != 16384) {
                        }
                        key keyVar72 = keyVar;
                        boolean zF112 = z222 | z23 | hmlVar4.F(keyVar72);
                        i17 = (i272 & 112) ^ 48;
                        if (i17 <= 32) {
                        }
                        z12 = zF112;
                        keyVar2 = keyVar72;
                        if ((i272 & 48) != 32) {
                        }
                        zF = z24 | z12 | z19 | hmlVar4.F(kelVar72) | hmlVar4.F(fdjxVar2) | hmlVar4.F(eugVar22) | hmlVar4.F(fmxVar22);
                        Object objS1922 = hmwVar.S();
                        if (zF) {
                        }
                    }
                }
            }
            i12 = i19;
            dwmVar = dwm.a;
            i13 = i11;
            hmlVarC.v(-213743954);
            Object[] objArr2 = new Object[1];
            objArr2[r19] = dwmVar;
            hyr hyrVar2 = fcu.a;
            zB = hmlVarC.B(dwmVar.ordinal());
            objS = hmwVar2.S();
            if (!zB) {
                objS = new fdae() { // from class: eyi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return new fcu(dwmVar);
                    }
                };
                hmwVar2.af(objS);
                int i252 = i7;
                ?? r82 = r19;
                fcuVar = (fcu) hxy.b(objArr2, hyrVar2, (fdae) objS, hmlVarC, r82 == true ? 1 : 0);
                hmwVar2.ab();
                if (fcuVar.c() == dwmVar) {
                }
            }
        } else {
            hmlVarC.s();
            i10 = i19;
            hmlVar2 = hmlVarC;
            z7 = z2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eyh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj5, Object obj6) {
                    ((Integer) obj6).intValue();
                    kew kewVar5 = kewVar;
                    fdap fdapVar8 = fdapVar;
                    ics icsVar3 = icsVar;
                    jyq jyqVar3 = jyqVar;
                    kfp kfpVar2 = kfpVar;
                    fdap fdapVar9 = fdapVar2;
                    ebk ebkVar3 = ebkVar;
                    iiy iiyVar2 = iiyVar;
                    boolean z25 = z;
                    int i30 = i10;
                    int i31 = i2;
                    kdy kdyVar4 = kdyVar;
                    fad fadVar2 = fadVar;
                    boolean z26 = z7;
                    int i32 = i3;
                    ezh.h(kewVar5, fdapVar8, icsVar3, jyqVar3, kfpVar2, fdapVar9, ebkVar3, iiyVar2, z25, i30, i31, kdyVar4, fadVar2, z26, fdauVar, (hml) obj5, hpy.a(i32 | 1), hpy.a(i4));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(faj fajVar, igr igrVar) {
        if (!fajVar.p()) {
            igrVar.a(new igq());
            return;
        }
        jmj jmjVar = fajVar.u;
        if (jmjVar != null) {
            jmjVar.b();
        }
    }
}
