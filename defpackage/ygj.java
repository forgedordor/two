package defpackage;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ygj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final yen yenVar, final ejy ejyVar, final yis yisVar, hml hmlVar, final int i) {
        int i2;
        lvb lvbVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1231026869);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(yenVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(ejyVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(yisVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            lvb lvbVar2 = (lvb) hro.a(((lvj) hmlVarC.e(lyj.a)).P().b(), hmlVarC).a();
            boolean z = !ejyVar.g();
            Boolean boolValueOf = Boolean.valueOf(z);
            String strB = yisVar.b();
            hmlVarC.v(-1224400529);
            boolean zE = hmlVarC.E(z) | hmlVarC.B(lvbVar2.ordinal());
            boolean z2 = (i2 & 896) == 256;
            boolean z3 = (i2 & 14) == 4;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (((zE | z2) || z3) || objS == hmk.a) {
                lvbVar = lvbVar2;
                objS = new yex(z, lvbVar, yisVar, yenVar, null);
                hmwVar.af(objS);
            } else {
                lvbVar = lvbVar2;
            }
            hmwVar.ab();
            hob.e(boolValueOf, lvbVar, strB, (fdat) objS, hmlVarC);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: yew
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    yen yenVar2 = yenVar;
                    ejy ejyVar2 = ejyVar;
                    int i4 = i;
                    ygj.a(yenVar2, ejyVar2, yisVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final yis yisVar, final yen yenVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-569209560);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(yisVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(yenVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dkly dklyVar = yisVar instanceof yki ? ((yki) yisVar).a.f : null;
            String strB = yisVar.b();
            hmlVarC.v(-1633490746);
            boolean z = (i2 & 112) == 32;
            boolean z2 = (i2 & 14) == 4;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if ((z2 | z) || objS == hmk.a) {
                objS = new yga(yenVar, yisVar, null);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.f(strB, dklyVar, (fdat) objS, hmlVarC);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: yer
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    yis yisVar2 = yisVar;
                    int i4 = i;
                    ygj.b(yisVar2, yenVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(yen yenVar, ejy ejyVar) {
        int iB = ejyVar.b();
        yenVar.w.b(iB * (((eji) fcva.P(ejyVar.d().i())) != null ? r2.h : 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0367  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final ejy ejyVar, final yen yenVar, final yce yceVar, final float f, final eais eaisVar, hml hmlVar, final int i) {
        int i2;
        hsf hsfVarA;
        int i3;
        Object obj;
        int i4;
        float f2;
        hsf hsfVar;
        int i5;
        int i6;
        int i7;
        boolean z;
        hsf hsfVar2;
        ddp ddpVar;
        ics icsVarA;
        ecq ygiVar;
        final ycd ycdVar;
        int i8;
        Object obj2;
        hml hmlVar2;
        ycd ycdVar2;
        yen yenVar2;
        boolean zF;
        Object objS;
        Object yfbVar;
        final ejy ejyVar2 = ejyVar;
        hml hmlVarC = hmlVar.c(-2082009602);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(ejyVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(yenVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(yceVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != ((i & 32768) == 0 ? hmlVarC.D(eaisVar) : hmlVarC.F(eaisVar)) ? 8192 : 16384;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
            yenVar2 = yenVar;
            hmlVar2 = hmlVarC;
        } else {
            int i9 = i2 & 112;
            oxm oxmVar = yceVar.a;
            int i10 = i2 & 14;
            ejyVar2.getClass();
            hmlVarC.v(1974972348);
            hmlVarC.v(-1633490746);
            int i11 = i10 | 64;
            boolean zD = ((((i11 & 14) ^ 6) > 4 && hmlVarC.D(ejyVar2)) || (i11 & 6) == 4) | hmlVarC.D(oxmVar);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS2 = hmwVar.S();
            if (zD || objS2 == hmk.a) {
                objS2 = new ycd(ejyVar2, oxmVar);
                hmwVar.af(objS2);
            }
            ycd ycdVar3 = (ycd) objS2;
            hmwVar.ab();
            hmwVar.ab();
            hsf hsfVarA2 = hro.a(yenVar.f, hmlVarC);
            hmlVarC.v(1909409167);
            boolean z2 = yenVar.t.a;
            if (z2) {
                hmlVarC.v(661769157);
                hsfVarA = hro.a(yenVar.e, hmlVarC);
                hmwVar.ab();
            } else {
                hmlVarC.v(661821113);
                hmlVarC.v(1849434622);
                Object objS3 = hmwVar.S();
                if (objS3 == hmk.a) {
                    hpl hplVar = new hpl(null, hsi.a);
                    hmwVar.af(hplVar);
                    objS3 = hplVar;
                }
                hsfVarA = (hox) objS3;
                hmwVar.ab();
                hmwVar.ab();
            }
            final hsf hsfVar3 = hsfVarA;
            hmwVar.ab();
            hsfVar3.getClass();
            hmlVarC.v(-1870953452);
            boolean z3 = z2 && hsfVar3.a() != null;
            hmwVar.ab();
            Object objS4 = hmwVar.S();
            Object obj3 = hmk.a;
            if (objS4 == obj3) {
                objS4 = hob.a(fcyi.a, hmlVarC);
                hmwVar.af(objS4);
            }
            fdjx fdjxVar = (fdjx) objS4;
            hmlVarC.v(1849434622);
            Object objS5 = hmwVar.S();
            if (objS5 == obj3) {
                i3 = i2;
                objS5 = new hpf(0.0f);
                hmwVar.af(objS5);
            } else {
                i3 = i2;
            }
            hrg hrgVar = (hrg) objS5;
            hmwVar.ab();
            hmlVarC.v(1849434622);
            Object objS6 = hmwVar.S();
            if (objS6 == obj3) {
                objS6 = ddq.a(hrgVar.c());
                hmwVar.af(objS6);
            }
            ddp ddpVar2 = (ddp) objS6;
            hmwVar.ab();
            hsf hsfVarB = hsb.b(yenVar.j, true, null, hmlVarC, 2);
            hsf hsfVarB2 = hsb.b(yenVar.i, false, null, hmlVarC, 2);
            hsf hsfVarB3 = hsb.b(yenVar.s, false, null, hmlVarC, 2);
            hmlVarC.v(643588138);
            float fD = z3 ? f - ehh.a(ehv.g(hmlVarC), hmlVarC).d() : f;
            hmwVar.ab();
            hmlVarC.v(643602120);
            if (((Boolean) hsfVarB3.a()).booleanValue()) {
                ics icsVarA2 = joj.a(egq.c(ics.e, 1.0f), "message_list");
                fctx fctxVar = fctx.a;
                hmlVarC.v(-1224400529);
                boolean zF2 = hmlVarC.F(fdjxVar) | hmlVarC.F(ddpVar2) | (i9 == 32) | hmlVarC.D(hsfVarB);
                Object objS7 = hmwVar.S();
                if (zF2 || objS7 == obj3) {
                    obj = obj3;
                    f2 = fD;
                    hsfVar = hsfVarB2;
                    i5 = i3;
                    i6 = i9;
                    z = z3;
                    hsfVar2 = hsfVarA2;
                    ddpVar = ddpVar2;
                    i4 = i10;
                    i7 = -1224400529;
                    yfbVar = new yfb(fdjxVar, hrgVar, ddpVar, yenVar, hsfVarB);
                    hmwVar.af(yfbVar);
                } else {
                    yfbVar = objS7;
                    obj = obj3;
                    i4 = i10;
                    f2 = fD;
                    hsfVar = hsfVarB2;
                    i5 = i3;
                    i7 = -1224400529;
                    i6 = i9;
                    z = z3;
                    hsfVar2 = hsfVarA2;
                    ddpVar = ddpVar2;
                }
                hmwVar.ab();
                icsVarA = itf.a(icsVarA2, fctxVar, (PointerInputEventHandler) yfbVar);
            } else {
                obj = obj3;
                i4 = i10;
                f2 = fD;
                hsfVar = hsfVarB2;
                i5 = i3;
                i6 = i9;
                i7 = -1224400529;
                z = z3;
                hsfVar2 = hsfVarA2;
                ddpVar = ddpVar2;
                icsVarA = joj.a(egq.c(ics.e, 1.0f), "message_list");
            }
            ics icsVar = icsVarA;
            hmwVar.ab();
            hmlVarC.v(643622478);
            if (z) {
                hmlVarC.v(1940031661);
                ygiVar = new ygi();
                hmwVar.ab();
            } else {
                ygiVar = ecr.d;
            }
            ecq ecqVar = ygiVar;
            hmwVar.ab();
            hmlVarC.v(i7);
            boolean z4 = i6 == 32;
            boolean zD2 = ((57344 & i5) == 16384 || ((i5 & 32768) != 0 && hmlVarC.F(eaisVar))) | z4 | hmlVarC.D(hsfVar2) | ((i5 & 896) == 256) | hmlVarC.F(ycdVar3);
            boolean z5 = i4 == 4;
            final hsf hsfVar4 = hsfVar;
            final boolean z6 = z;
            final float f3 = f2;
            boolean zD3 = zD2 | z5 | hmlVarC.D(hsfVar4) | hmlVarC.F(ddpVar) | hmlVarC.E(z6) | hmlVarC.D(hsfVar3) | hmlVarC.A(f3);
            Object objS8 = hmwVar.S();
            if (zD3) {
                final ddp ddpVar3 = ddpVar;
                final hsf hsfVar5 = hsfVar2;
                ycdVar = ycdVar3;
                i8 = i5;
                obj2 = obj;
                fdap fdapVar = new fdap() { // from class: yeu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        eio eioVar = (eio) obj4;
                        eioVar.getClass();
                        final yen yenVar3 = yenVar;
                        ejk.a(eioVar, null, new hxd(-1433525559, true, new yfc(yenVar3)), 3);
                        ejk.a(eioVar, null, new hxd(-1821360014, true, new yfd(yenVar3, eaisVar)), 3);
                        zov zovVar = (zov) hsfVar5.a();
                        List list = zovVar.a;
                        if (!list.isEmpty()) {
                            ejk.a(eioVar, null, new hxd(-557483322, true, new ygb(zovVar)), 3);
                        }
                        ddp ddpVar4 = ddpVar3;
                        hsf hsfVar6 = hsfVar4;
                        ejy ejyVar3 = ejyVar;
                        ycd ycdVar4 = ycdVar;
                        boolean z7 = z6;
                        final yce yceVar2 = yceVar;
                        ejk.b(eioVar, list.size(), null, new hxd(744985368, true, new ygc(zovVar)), 6);
                        eioVar.a(yceVar2.a.a(), new fdap() { // from class: yes
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                Integer num = (Integer) obj5;
                                return yenVar3.k.a(num, yceVar2.a.g(num.intValue()));
                            }
                        }, new fdap() { // from class: yet
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                ((Integer) obj5).intValue();
                                return "message";
                            }
                        }, new hxd(1965069728, true, new yfg(ycdVar4, yenVar3, ejyVar3, hsfVar6, ddpVar4)));
                        if (z7) {
                            ejk.a(eioVar, null, new hxd(-1674505522, true, new yfh(hsfVar3)), 3);
                        }
                        ejk.a(eioVar, null, new hxd(-1571258735, true, new yfi(f3)), 3);
                        return fctx.a;
                    }
                };
                hmwVar.af(fdapVar);
                objS8 = fdapVar;
                hmwVar.ab();
                hmlVar2 = hmlVarC;
                ycdVar2 = ycdVar;
                ejyVar2 = ejyVar;
                yenVar2 = yenVar;
                eig.a(icsVar, ejyVar2, null, true, ecqVar, null, null, false, null, (fdap) objS8, hmlVar2, ((i8 << 3) & 112) | 3072, 484);
                hmlVar2.v(-1746271574);
                zF = z4 | hmlVar2.F(ycdVar2);
                objS = hmwVar.S();
                if ((zF | z5) || objS == obj2) {
                    objS = new yfk(yenVar2, ycdVar2, ejyVar2, null);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                hob.g(ycdVar2, (fdat) objS, hmlVar2);
            } else {
                Object obj4 = obj;
                if (objS8 == obj4) {
                    obj = obj4;
                    final ddp ddpVar32 = ddpVar;
                    final hsf hsfVar52 = hsfVar2;
                    ycdVar = ycdVar3;
                    i8 = i5;
                    obj2 = obj;
                    fdap fdapVar2 = new fdap() { // from class: yeu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj42) {
                            eio eioVar = (eio) obj42;
                            eioVar.getClass();
                            final yen yenVar3 = yenVar;
                            ejk.a(eioVar, null, new hxd(-1433525559, true, new yfc(yenVar3)), 3);
                            ejk.a(eioVar, null, new hxd(-1821360014, true, new yfd(yenVar3, eaisVar)), 3);
                            zov zovVar = (zov) hsfVar52.a();
                            List list = zovVar.a;
                            if (!list.isEmpty()) {
                                ejk.a(eioVar, null, new hxd(-557483322, true, new ygb(zovVar)), 3);
                            }
                            ddp ddpVar4 = ddpVar32;
                            hsf hsfVar6 = hsfVar4;
                            ejy ejyVar3 = ejyVar;
                            ycd ycdVar4 = ycdVar;
                            boolean z7 = z6;
                            final yce yceVar2 = yceVar;
                            ejk.b(eioVar, list.size(), null, new hxd(744985368, true, new ygc(zovVar)), 6);
                            eioVar.a(yceVar2.a.a(), new fdap() { // from class: yes
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj5) {
                                    Integer num = (Integer) obj5;
                                    return yenVar3.k.a(num, yceVar2.a.g(num.intValue()));
                                }
                            }, new fdap() { // from class: yet
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj5) {
                                    ((Integer) obj5).intValue();
                                    return "message";
                                }
                            }, new hxd(1965069728, true, new yfg(ycdVar4, yenVar3, ejyVar3, hsfVar6, ddpVar4)));
                            if (z7) {
                                ejk.a(eioVar, null, new hxd(-1674505522, true, new yfh(hsfVar3)), 3);
                            }
                            ejk.a(eioVar, null, new hxd(-1571258735, true, new yfi(f3)), 3);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(fdapVar2);
                    objS8 = fdapVar2;
                    hmwVar.ab();
                    hmlVar2 = hmlVarC;
                    ycdVar2 = ycdVar;
                    ejyVar2 = ejyVar;
                    yenVar2 = yenVar;
                    eig.a(icsVar, ejyVar2, null, true, ecqVar, null, null, false, null, (fdap) objS8, hmlVar2, ((i8 << 3) & 112) | 3072, 484);
                    hmlVar2.v(-1746271574);
                    zF = z4 | hmlVar2.F(ycdVar2);
                    objS = hmwVar.S();
                    if (zF | z5) {
                        objS = new yfk(yenVar2, ycdVar2, ejyVar2, null);
                        hmwVar.af(objS);
                        hmwVar.ab();
                        hob.g(ycdVar2, (fdat) objS, hmlVar2);
                    }
                } else {
                    obj2 = obj4;
                    i8 = i5;
                    ycdVar = ycdVar3;
                    hmwVar.ab();
                    hmlVar2 = hmlVarC;
                    ycdVar2 = ycdVar;
                    ejyVar2 = ejyVar;
                    yenVar2 = yenVar;
                    eig.a(icsVar, ejyVar2, null, true, ecqVar, null, null, false, null, (fdap) objS8, hmlVar2, ((i8 << 3) & 112) | 3072, 484);
                    hmlVar2.v(-1746271574);
                    zF = z4 | hmlVar2.F(ycdVar2);
                    objS = hmwVar.S();
                    if (zF | z5) {
                    }
                }
            }
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            final yen yenVar3 = yenVar2;
            hpxVarL.d = new fdat() { // from class: yev
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj5, Object obj6) {
                    ((Integer) obj6).intValue();
                    ejy ejyVar3 = ejyVar2;
                    yen yenVar4 = yenVar3;
                    yce yceVar2 = yceVar;
                    float f4 = f;
                    ygj.d(ejyVar3, yenVar4, yceVar2, f4, eaisVar, (hml) obj5, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x031f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(yen yenVar, final float f, final ics icsVar, final eais eaisVar, hml hmlVar, final int i) {
        int i2;
        hsf hsfVar;
        boolean z;
        final oxm oxmVar;
        hmw hmwVar;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        boolean zF;
        Object objS;
        Object obj;
        float f2;
        final View view;
        final hsf hsfVar2;
        final jmj jmjVar;
        float f3;
        final yen yenVar2 = yenVar;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(1702525748);
        if (i6 == 0) {
            i2 = (true != hmlVarC.D(yenVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != ((i & 4096) == 0 ? hmlVarC.D(eaisVar) : hmlVarC.F(eaisVar)) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            int i7 = i2 & 14;
            final Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
            View view2 = (View) hmlVarC.e(AndroidCompositionLocals_androidKt.f);
            jmj jmjVar2 = (jmj) hmlVarC.e(jmh.k);
            ehc ehcVarD = ehv.d(hmlVarC);
            hpt hptVar = jmh.e;
            hsf hsfVarA = hsc.a(Boolean.valueOf(ehcVarD.a((kio) hmlVarC.e(hptVar)) > 0), hmlVarC);
            fcyh fcyhVar = ((auut) hmlVarC.e(auwg.a)).a;
            hsf hsfVarA2 = hro.a(yenVar2.b, hmlVarC);
            oxm oxmVarA = oxr.a(yenVar2.a, fcyhVar, hmlVarC, 0);
            yil yilVar = yenVar2.v;
            hmlVarC.v(-1163008673);
            int i8 = i2;
            final float fEl = ((kio) hmlVarC.e(hptVar)).el(((Number) hro.a(yilVar.d, hmlVarC).a()).intValue());
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            hmlVarC.v(-255271205);
            hmlVarC.v(-255273275);
            if (oxmVarA.a() > 0) {
                hmlVarC.v(-817045588);
                Object objA = hro.a(yenVar2.m, hmlVarC).a();
                hsfVar = hsfVarA2;
                akbl akblVar = akbl.b;
                hmwVar2.ab();
                z = objA == akblVar;
                hmwVar2.ab();
                if (z) {
                    oxmVar = oxmVarA;
                    hmwVar = hmwVar2;
                    i3 = i7;
                    z2 = true;
                    i4 = 4;
                    i5 = -1633490746;
                    z3 = false;
                } else {
                    float f4 = f(yilVar, hmlVarC);
                    final zmt zmtVar = (zmt) hsfVar.a();
                    oxmVarA.getClass();
                    hmlVarC.v(-272883038);
                    final kio kioVar = (kio) hmlVarC.e(hptVar);
                    Object[] objArr = new Object[0];
                    hyr hyrVar = ejy.a;
                    hmlVarC.v(-1224400529);
                    int i9 = ((i8 << 3) & 896) | 8;
                    boolean zF2 = ((((i9 & 896) ^ 384) > 256 && hmlVarC.A(f)) || (i9 & 384) == 256) | hmlVarC.F(oxmVarA) | hmlVarC.F(zmtVar) | hmlVarC.A(fEl) | hmlVarC.A(f4) | hmlVarC.D(kioVar);
                    Object objS2 = hmwVar2.S();
                    if (zF2 || objS2 == hmk.a) {
                        f2 = f4;
                        view = view2;
                        oxmVar = oxmVarA;
                        hsfVar2 = hsfVarA;
                        jmjVar = jmjVar2;
                        obj = new fdae() { // from class: yci
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
                            @Override // defpackage.fdae
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke() {
                                int i10;
                                zmt zmtVar2 = zmtVar;
                                int i11 = 0;
                                if (zmtVar2 == null) {
                                    i10 = 0;
                                } else {
                                    oxm oxmVar2 = oxmVar;
                                    Iterator it = oxmVar2.c().b.iterator();
                                    int i12 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i12 = -1;
                                            break;
                                        }
                                        if (fdbq.f(((yit) it.next()).a(), zmtVar2.a)) {
                                            break;
                                        }
                                        i12++;
                                    }
                                    if (i12 >= 0) {
                                        i10 = i12 + oxmVar2.c().a;
                                        if (!(zmtVar2 instanceof zms)) {
                                            if (!(zmtVar2 instanceof zmr)) {
                                                throw new fctg();
                                            }
                                            i10 += 3;
                                        }
                                    }
                                }
                                if (zmtVar2 != null && !(zmtVar2 instanceof zms)) {
                                    if (!(zmtVar2 instanceof zmr)) {
                                        throw new fctg();
                                    }
                                    kio kioVar2 = kioVar;
                                    float f5 = fEl;
                                    float f6 = f;
                                    if (Float.compare(f5, 0.0f) <= 0) {
                                        f5 = 64.0f;
                                    }
                                    i11 = -kioVar2.ep((f6 - f5) * 0.9f);
                                }
                                return new ejy(i10, i11);
                            }
                        };
                        f3 = fEl;
                        hmwVar2.af(obj);
                    } else {
                        obj = objS2;
                        f2 = f4;
                        view = view2;
                        jmjVar = jmjVar2;
                        f3 = fEl;
                        hsfVar2 = hsfVarA;
                        oxmVar = oxmVarA;
                    }
                    hmwVar2.ab();
                    ejy ejyVar = (ejy) hxy.b(objArr, hyrVar, (fdae) obj, hmlVarC, 0);
                    hmwVar2.ab();
                    hmlVarC.v(1849434622);
                    Object objS3 = hmwVar2.S();
                    Object obj2 = hmk.a;
                    if (objS3 == obj2) {
                        zqd zqdVar = new zqd(yenVar2.w, new fdae() { // from class: yeo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                jmj jmjVar3;
                                if (((Boolean) hsfVar2.a()).booleanValue() && (jmjVar3 = jmjVar) != null) {
                                    Context context2 = context;
                                    jmjVar3.a();
                                    InputMethodManager inputMethodManager = (InputMethodManager) context2.getSystemService(InputMethodManager.class);
                                    if (inputMethodManager != null) {
                                        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                                    }
                                }
                                return fctx.a;
                            }
                        });
                        hmwVar2.af(zqdVar);
                        objS3 = zqdVar;
                    }
                    hmwVar2.ab();
                    boolean zG = ejyVar.g();
                    ics icsVarA = iqu.a(icsVar, (zqd) objS3, null);
                    fctx fctxVar = fctx.a;
                    hmlVarC.v(5004770);
                    Object objS4 = hmwVar2.S();
                    if (i7 == 4 || objS4 == obj2) {
                        objS4 = new yfm(yenVar2);
                        hmwVar2.af(objS4);
                    }
                    hmwVar2.ab();
                    ics icsVarA2 = itf.a(icsVarA, fctxVar, (PointerInputEventHandler) objS4);
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    long jB = hmg.b(hmlVarC);
                    long j = jB ^ (jB >>> 32);
                    hxi hxiVarAk = hmwVar2.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA2);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    int i10 = (int) j;
                    hsk.b(hmlVarC, ixmVarA, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk, jbb.d);
                    fdat fdatVar = jbb.f;
                    if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(i10))) {
                        Integer numValueOf = Integer.valueOf(i10);
                        hmwVar2.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB, jbb.c);
                    edf edfVar = edf.a;
                    yenVar2 = yenVar;
                    hnj.a(dkfh.a.c(Boolean.valueOf(ejyVar.i())), hxe.d(2141345715, new yfn(ejyVar, yenVar, oxmVar, f3, eaisVar), hmlVarC), hmlVarC, 56);
                    dlbr dlbrVar = (dlbr) hro.a(yenVar2.g, hmlVarC).a();
                    ics icsVarB2 = efs.b(edfVar.a(joj.a(ics.e, "scroll_to_bottom"), ibw.h), 0.0f, -(f2 + 8.0f));
                    hmwVar = hmwVar2;
                    i3 = i7;
                    z2 = true;
                    i4 = 4;
                    z3 = false;
                    dlbp.b(dlbrVar, icsVarB2, zG, hmlVarC, 0, 0);
                    hmlVarC.n();
                    i5 = -1633490746;
                    hmlVarC.v(-1633490746);
                    boolean zD = hmlVarC.D(ejyVar);
                    boolean z4 = i3 == 4;
                    boolean z5 = zD | z4;
                    Object objS5 = hmwVar.S();
                    if (z5 || objS5 == obj2) {
                        objS5 = new yfq(ejyVar, yenVar2, null);
                        hmwVar.af(objS5);
                    }
                    hmwVar.ab();
                    hob.g(ejyVar, (fdat) objS5, hmlVarC);
                    hmlVarC.v(-1746271574);
                    boolean zD2 = hmlVarC.D(ejyVar) | z4 | hmlVarC.F(context);
                    Object objS6 = hmwVar.S();
                    if (zD2 || objS6 == obj2) {
                        objS6 = new yfy(yenVar2, context, ejyVar, null);
                        hmwVar.af(objS6);
                    }
                    hmwVar.ab();
                    hob.g(ejyVar, (fdat) objS6, hmlVarC);
                }
                hmwVar.ab();
                opc opcVarB = oxmVar.b();
                hmlVarC.v(i5);
                zF = hmlVarC.F(oxmVar) | (i3 != i4 ? z2 : z3);
                objS = hmwVar.S();
                if (!zF || objS == hmk.a) {
                    objS = new yfz(oxmVar, yenVar2, null);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                hob.g(opcVarB, (fdat) objS, hmlVarC);
            } else {
                hsfVar = hsfVarA2;
            }
            hmwVar2.ab();
            if (z) {
            }
            hmwVar.ab();
            opc opcVarB2 = oxmVar.b();
            hmlVarC.v(i5);
            zF = hmlVarC.F(oxmVar) | (i3 != i4 ? z2 : z3);
            objS = hmwVar.S();
            if (!zF) {
                objS = new yfz(oxmVar, yenVar2, null);
                hmwVar.af(objS);
                hmwVar.ab();
                hob.g(opcVarB2, (fdat) objS, hmlVarC);
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: yep
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    yen yenVar3 = yenVar2;
                    float f5 = f;
                    ics icsVar2 = icsVar;
                    ygj.e(yenVar3, f5, icsVar2, eaisVar, (hml) obj3, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float f(yil yilVar, hml hmlVar) {
        hmlVar.v(-1520118675);
        hpt hptVar = jmh.e;
        float fEl = ((kio) hmlVar.e(hptVar)).el(((Number) hro.a(yilVar.e, hmlVar).a()).intValue());
        hmlVar.v(-545142432);
        if (kir.b(fEl, 0.0f)) {
            hmlVar.v(1280460081);
            kio kioVar = (kio) hmlVar.e(hptVar);
            fEl = ((kir) fddu.n(new kir(djbc.a(hmlVar) + 16.0f + kioVar.el(new efr(ehv.f(hmlVar), 32).a(kioVar))), new kir(0.0f))).a;
            hmlVar.o();
        }
        hmlVar.o();
        hmlVar.o();
        return fEl;
    }
}
