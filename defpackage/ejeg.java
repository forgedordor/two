package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.compose.foundation.layout.OffsetPxElement;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejeg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(int i, float f, float f2, float f3) {
        return (int) Math.max(0.0f, Math.min(f, (i - f2) - f3) - f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long b(hox hoxVar) {
        return ((kjg) hoxVar.a()).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final ejfj ejfjVar, hml hmlVar, final int i) {
        int i2;
        hox hoxVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1971147004);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(ejfjVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            fdvc fdvcVar = ejfjVar.g;
            ekrg ekrgVarC = ekrg.c("com/google/chat/smartmessaging/penpal/ui/EmotifyCropUiKt");
            hsf hsfVarA = hro.a(fdvcVar, hmlVarC);
            ((ekrd) ekrgVarC.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyCropUiKt", "EmotifyCropUi", 44, "EmotifyCropUi.kt")).t("Emotify compose constructor ui called with state: %s", hsfVarA);
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                hpl hplVar = new hpl(new kjg(0L), hsi.a);
                hmwVar.af(hplVar);
                objS = hplVar;
            }
            final hox hoxVar2 = (hox) objS;
            hmwVar.ab();
            ico icoVar = ics.e;
            ics icsVarC = egq.c(icoVar, 1.0f);
            hmlVarC.v(-1633490746);
            boolean zF = hmlVarC.F(ejfjVar);
            Object objS2 = hmwVar.S();
            if (zF || objS2 == obj) {
                objS2 = new fdap() { // from class: ejdw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ivy ivyVar = (ivy) obj2;
                        ivyVar.getClass();
                        if (!kjg.e(ivyVar.g(), 0L)) {
                            hox hoxVar3 = hoxVar2;
                            if (!kjg.e(ejeg.b(hoxVar3), ivyVar.g())) {
                                ejfj ejfjVar2 = ejfjVar;
                                hoxVar3.b(new kjg(ivyVar.g()));
                                ejfjVar2.s.f(new kjg(ivyVar.g()));
                            }
                        }
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            ics icsVarA = ixy.a(icsVarC, (fdap) objS2);
            ixm ixmVarA = ecz.a(ibw.e, false);
            int iA = ejdu.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            int i4 = i2;
            if (hmwVar.z) {
                hoxVar = hoxVar2;
            } else {
                hoxVar = hoxVar2;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                hmlVarC.v(600210390);
                if (hsfVarA.a() != ejfe.a) {
                    d(ejfjVar, fdvcVar, hmlVarC, i4 & 14);
                }
                hmwVar.ab();
                hmlVarC.v(600213919);
                if (hsfVarA.a() == ejfe.b) {
                    ics icsVarL = egq.l(icoVar, ejfz.a(ejfjVar.n, hmlVarC));
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    int iA2 = ejdu.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarL);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar3);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar4);
                    hsf hsfVarA2 = hro.a(ejfjVar.j, hmlVarC);
                    long jB = b(hoxVar);
                    ejgh ejghVar = ejfjVar.n;
                    hox hoxVar3 = ejfjVar.m;
                    Bitmap bitmap = (Bitmap) hoxVar3.a();
                    int width = bitmap != null ? bitmap.getWidth() : 0;
                    Bitmap bitmap2 = (Bitmap) hoxVar3.a();
                    ejgh ejghVar2 = new ejgh(width, bitmap2 != null ? bitmap2.getHeight() : 0);
                    hmlVarC.v(5004770);
                    boolean zF2 = hmlVarC.F(ejfjVar);
                    Object objS3 = hmwVar.S();
                    if (zF2 || objS3 == obj) {
                        objS3 = new ejef(ejfjVar);
                        hmwVar.af(objS3);
                    }
                    hmwVar.ab();
                    e(hsfVarA2, jB, ejghVar, ejghVar2, (fdae) ((fdea) objS3), hmlVarC, 0);
                    hmlVarC.n();
                }
                hmwVar.ab();
                hmlVarC.n();
            }
            Integer numValueOf2 = Integer.valueOf(iA);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            hmlVarC.v(600210390);
            if (hsfVarA.a() != ejfe.a) {
            }
            hmwVar.ab();
            hmlVarC.v(600213919);
            if (hsfVarA.a() == ejfe.b) {
            }
            hmwVar.ab();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ejdx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int i5 = i;
                    ejeg.c(ejfjVar, (hml) obj2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final ejfj ejfjVar, final fdvc fdvcVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1966170835);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(ejfjVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdvcVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final hsf hsfVarA = hro.a(fdvcVar, hmlVarC);
            hmlVarC.v(5004770);
            boolean zF = hmlVarC.F(ejfjVar);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zF || objS == hmk.a) {
                objS = new fdap() { // from class: ejec
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        Context context = (Context) obj;
                        context.getClass();
                        ejfj ejfjVar2 = ejfjVar;
                        ejft ejftVar = new ejft(context, ejfjVar2);
                        ejftVar.h = new ejdv(ejfjVar2);
                        return ejftVar;
                    }
                };
                hmwVar.af(objS);
            }
            fdap fdapVar = (fdap) objS;
            hmwVar.ab();
            ics icsVarL = egq.l(ics.e, ejfz.a(ejfjVar.n, hmlVarC));
            hmlVarC.v(5004770);
            boolean zD = hmlVarC.D(hsfVarA);
            Object objS2 = hmwVar.S();
            if (zD || objS2 == hmk.a) {
                objS2 = new fdap() { // from class: ejed
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        final ejft ejftVar = (ejft) obj;
                        ejftVar.getClass();
                        int iOrdinal = ((ejfe) hsfVarA.a()).ordinal();
                        if (iOrdinal != 0) {
                            ValueAnimator valueAnimator = null;
                            if (iOrdinal == 1) {
                                ((ekrd) ejftVar.b.h().h("com/google/chat/smartmessaging/penpal/ui/SegmentDisplayAndSelectionView", "highlightCroppedParts", 82, "SegmentDisplayAndSelectionView.kt")).q("highlightCroppedParts called");
                                ejftVar.e = ejfe.b;
                                if (!ejftVar.f) {
                                    ejfj ejfjVar2 = ejftVar.a;
                                    ejgh ejghVar = ejfjVar2.n;
                                    ejftVar.c = Bitmap.createBitmap(ejghVar.a, ejghVar.b, Bitmap.Config.ARGB_8888);
                                    Bitmap bitmap = ejftVar.c;
                                    bitmap.getClass();
                                    ejftVar.d = new Canvas(bitmap);
                                    float f = ejfjVar2.n.a;
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f + f);
                                    valueAnimatorOfFloat.setDuration(2500L);
                                    valueAnimatorOfFloat.setRepeatCount(-1);
                                    valueAnimatorOfFloat.setRepeatMode(1);
                                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ejfs
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            valueAnimator2.getClass();
                                            ejftVar.invalidate();
                                        }
                                    });
                                    ejftVar.g = valueAnimatorOfFloat;
                                    ValueAnimator valueAnimator2 = ejftVar.g;
                                    if (valueAnimator2 == null) {
                                        fdbq.c("shimmerAnimator");
                                    } else {
                                        valueAnimator = valueAnimator2;
                                    }
                                    valueAnimator.start();
                                    ejftVar.f = true;
                                }
                            } else {
                                if (iOrdinal != 2) {
                                    throw new fctg();
                                }
                                ejftVar.e = ejfe.c;
                                Bitmap bitmap2 = ejftVar.c;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                                ejftVar.c = null;
                            }
                        }
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            kli.b(fdapVar, icsVarL, (fdap) objS2, hmlVarC, 0, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ejee
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ejfj ejfjVar2 = ejfjVar;
                    int i4 = i;
                    ejeg.d(ejfjVar2, fdvcVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final hsf hsfVar, final long j, final ejgh ejghVar, final ejgh ejghVar2, final fdae fdaeVar, hml hmlVar, final int i) {
        hsf hsfVar2;
        int i2;
        hsfVar.getClass();
        ejghVar.getClass();
        fdaeVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1420767461);
        if (i3 == 0) {
            hsfVar2 = hsfVar;
            i2 = (true != hmlVarC.D(hsfVar2) ? 2 : 4) | i;
        } else {
            hsfVar2 = hsfVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.C(j) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(ejghVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(ejghVar2) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            float fMax = Math.max(ejghVar.a / ejghVar2.a, ejghVar.b / ejghVar2.b);
            final fdcg fdcgVar = new fdcg();
            final fdcg fdcgVar2 = new fdcg();
            kjb kjbVar = (kjb) hsfVar2.a();
            hmlVarC.v(-442049001);
            if (kjbVar != null) {
                hpt hptVar = jmh.e;
                float fEn = ((kio) hmlVarC.e(hptVar)).en(24.0f);
                float fEn2 = ((kio) hmlVarC.e(hptVar)).en(16.0f);
                long j2 = kjbVar.a;
                fdcgVar.a = a((int) (j >> 32), kjb.a(j2) * fMax, fEn, fEn2);
                fdcgVar2.a = a((int) (j & 4294967295L), kjb.b(j2) * fMax, fEn, fEn2);
            }
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            hmlVarC.v(5004770);
            int i4 = 57344 & i2;
            Object objS = hmwVar.S();
            if (i4 == 16384 || objS == hmk.a) {
                objS = new fdae() { // from class: ejdy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            fdae fdaeVar2 = (fdae) objS;
            hmwVar.ab();
            ics icsVarM = egq.m(dkl.a(new OffsetPxElement(new fdap() { // from class: ejdz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((kio) obj).getClass();
                    return new kjb((fdcgVar.a << 32) | (fdcgVar2.a & 4294967295L));
                }
            }, false), glz.a(hmlVarC).p, evn.a), 48.0f, 48.0f);
            hmlVarC.v(1849434622);
            Object objS2 = hmwVar.S();
            if (objS2 == hmk.a) {
                objS2 = new fdap() { // from class: ejea
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        jto jtoVar = (jto) obj;
                        jtoVar.getClass();
                        jtk.k(jtoVar, "send button");
                        return fctx.a;
                    }
                };
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            gjz.b(fdaeVar2, jsh.c(icsVarM, false, (fdap) objS2), false, null, null, ejdg.a, hmlVarC, 1572864, 60);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: ejeb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    hsf hsfVar3 = hsfVar;
                    long j3 = j;
                    ejgh ejghVar3 = ejghVar;
                    ejgh ejghVar4 = ejghVar2;
                    ejeg.e(hsfVar3, j3, ejghVar3, ejghVar4, fdaeVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
