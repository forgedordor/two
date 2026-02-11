package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmqw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00aa, code lost:
    
        if (defpackage.ddp.k(r1, r2, r3, null, r5, 12) != r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ddp ddpVar, fcxy fcxyVar) throws Throwable {
        dmqv dmqvVar;
        ddp ddpVar2;
        if (fcxyVar instanceof dmqv) {
            dmqvVar = (dmqv) fcxyVar;
            int i = dmqvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmqvVar.b = i - Integer.MIN_VALUE;
            } else {
                dmqvVar = new dmqv(fcxyVar);
            }
        }
        dmqv dmqvVar2 = dmqvVar;
        Object obj = dmqvVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmqvVar2.b;
        if (i2 == 0) {
            fctl.b(obj);
            Float f = new Float(1.0f);
            dgg dggVar = new dgg(0);
            dmqvVar2.c = ddpVar;
            dmqvVar2.b = 1;
            ddpVar2 = ddpVar;
            if (ddp.k(ddpVar2, f, dggVar, null, dmqvVar2, 12) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ddp ddpVar3 = dmqvVar2.c;
            fctl.b(obj);
            ddpVar2 = ddpVar3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            ddp ddpVar4 = dmqvVar2.c;
            fctl.b(obj);
            ddpVar2 = ddpVar4;
            Float f2 = new Float(1.0f);
            dia diaVarC = dea.c(300, 0, new den(0.0f, 0.0f, 0.0f, 1.0f), 2);
            dmqvVar2.c = null;
            dmqvVar2.b = 3;
        }
        Float f3 = new Float(1.2f);
        dia diaVarC2 = dea.c(100, 0, new den(0.3f, 0.0f, 0.8f, 0.15f), 2);
        dmqvVar2.c = ddpVar2;
        dmqvVar2.b = 2;
        if (ddp.k(ddpVar2, f3, diaVarC2, null, dmqvVar2, 12) != fcylVar) {
            Float f22 = new Float(1.0f);
            dia diaVarC3 = dea.c(300, 0, new den(0.0f, 0.0f, 0.0f, 1.0f), 2);
            dmqvVar2.c = null;
            dmqvVar2.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v25, types: [int] */
    /* JADX WARN: Type inference failed for: r5v26 */
    public static final void b(final fdae fdaeVar, final dmqz dmqzVar, boolean z, final Duration duration, int i, final ics icsVar, hml hmlVar, final int i2) {
        int i3;
        hmw hmwVar;
        ddp ddpVar;
        boolean z2;
        long j;
        float f;
        boolean z3;
        float f2;
        boolean z4;
        final ?? r5;
        final boolean z5;
        ?? r3 = i;
        icsVar.getClass();
        int i4 = i2 & 6;
        hml hmlVarC = hmlVar.c(843546418);
        if (i4 == 0) {
            i3 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != ((i2 & 64) == 0 ? hmlVarC.D(dmqzVar) : hmlVarC.F(dmqzVar)) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.F(duration) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.B(r3 == true ? 1 : 0) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 65536 : 131072;
        }
        if ((74899 & i3) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            r5 = r3 == true ? 1 : 0;
            z5 = z;
        } else {
            final String strB = jqu.b(r3 == 1 ? R.string.camera_shutter_button_photo_content_description : z ? R.string.camera_shutter_button_video_stop_recording_content_description : R.string.camera_shutter_button_video_start_recording_content_description, hmlVarC);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = hob.a(fcyi.a, hmlVarC);
                hmwVar2.af(objS);
            }
            final fdjx fdjxVar = (fdjx) objS;
            hmlVarC.v(1849434622);
            Object objS2 = hmwVar2.S();
            if (objS2 == obj) {
                objS2 = ddq.a(1.0f);
                hmwVar2.af(objS2);
            }
            final ddp ddpVar2 = (ddp) objS2;
            hmwVar2.ab();
            hmlVarC.v(-1224400529);
            boolean zF = ((i3 & 57344) == 16384) | hmlVarC.F(fdjxVar) | hmlVarC.F(ddpVar2);
            boolean z6 = (i3 & 14) == 4;
            Object objS3 = hmwVar2.S();
            if ((z6 | zF) || objS3 == obj) {
                final int i5 = r3 == true ? 1 : 0;
                objS3 = new fdae() { // from class: dmqj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        if (i5 == 1) {
                            fdil.d(fdjxVar, null, null, new dmqu(ddpVar2, null), 3);
                        }
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS3);
            }
            final fdae fdaeVar2 = (fdae) objS3;
            hmwVar2.ab();
            hmlVarC.v(1849434622);
            Object objS4 = hmwVar2.S();
            if (objS4 == obj) {
                hpl hplVar = new hpl(false, hsi.a);
                hmwVar2.af(hplVar);
                objS4 = hplVar;
            }
            hox hoxVar = (hox) objS4;
            hmwVar2.ab();
            lvj lvjVar = (lvj) hmlVarC.e(lyj.a);
            iby ibyVar = ibw.e;
            hmlVarC.v(-1633490746);
            boolean zD = hmlVarC.D(fdaeVar2) | hmlVarC.D(strB);
            Object objS5 = hmwVar2.S();
            if (zD || objS5 == obj) {
                objS5 = new fdap() { // from class: dmqk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        jto jtoVar = (jto) obj2;
                        jtoVar.getClass();
                        final fdae fdaeVar3 = fdaeVar2;
                        jtk.h(jtoVar, null, new fdae() { // from class: dmqi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                fdaeVar3.invoke();
                                return true;
                            }
                        });
                        jtk.k(jtoVar, strB);
                        jtk.q(jtoVar, 0);
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS5);
            }
            hmwVar2.ab();
            ics icsVarB = jsh.b(icsVar, (fdap) objS5);
            hmlVarC.v(-1224400529);
            boolean zF2 = ((i3 & 112) == 32 || ((i3 & 64) != 0 && hmlVarC.F(dmqzVar))) | hmlVarC.F(lvjVar) | hmlVarC.D(fdaeVar2);
            Object objS6 = hmwVar2.S();
            if (zF2 || objS6 == obj) {
                objS6 = new dmqq(dmqzVar, lvjVar, hoxVar, fdaeVar2);
                hmwVar2.af(objS6);
            }
            hmwVar2.ab();
            ics icsVarA = itf.a(icsVarB, fdaeVar, (PointerInputEventHandler) objS6);
            ixm ixmVarA = ecz.a(ibyVar, false);
            long jB = hmg.b(hmlVarC);
            long j2 = jB ^ (jB >>> 32);
            hxi hxiVarAk = hmwVar2.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar3 = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
                hmlVarC.j(fdaeVar3);
            } else {
                hmlVarC.z();
            }
            int i6 = (int) j2;
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(i6))) {
                Integer numValueOf = Integer.valueOf(i6);
                hmwVar2.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB2, jbb.c);
            hmlVarC.v(5004770);
            int i7 = i3 & 896;
            Object objS7 = hmwVar2.S();
            if (i7 == 256 || objS7 == obj) {
                objS7 = ddq.a(0.0f);
                hmwVar2.af(objS7);
            }
            final ddp ddpVar3 = (ddp) objS7;
            hmwVar2.ab();
            hmlVarC.v(-1779321099);
            if (z) {
                ics icsVarC = egq.c(ics.e, 1.0f);
                long jD = ijg.d(4281545523L);
                long j3 = ije.d;
                hmlVarC.v(5004770);
                boolean zF3 = hmlVarC.F(ddpVar3);
                Object objS8 = hmwVar2.S();
                if (zF3 || objS8 == obj) {
                    objS8 = new fdae() { // from class: dmql
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return Float.valueOf(((Number) ddpVar3.d()).floatValue());
                        }
                    };
                    hmwVar2.af(objS8);
                }
                fdae fdaeVar4 = (fdae) objS8;
                hmwVar2.ab();
                ddpVar = ddpVar2;
                z2 = true;
                hmwVar = hmwVar2;
                gqs.e(fdaeVar4, icsVarC, j3, 4.0f, jD, 0, 0.0f, hmlVarC, 1600944, 0);
                hmlVarC = hmlVarC;
                fctx fctxVar = fctx.a;
                hmlVarC.v(-1633490746);
                boolean zF4 = hmlVarC.F(ddpVar3) | hmlVarC.F(duration);
                Object objS9 = hmwVar.S();
                if (zF4 || objS9 == obj) {
                    objS9 = new dmqt(ddpVar3, duration, null);
                    hmwVar.af(objS9);
                }
                hmwVar.ab();
                hob.g(fctxVar, (fdat) objS9, hmlVarC);
            } else {
                hmwVar = hmwVar2;
                ddpVar = ddpVar2;
                z2 = true;
            }
            hmwVar.ab();
            if (z) {
                long j4 = dmpj.a;
                j = dmpj.a;
            } else {
                long j5 = dmpj.a;
                j = dmpj.c;
            }
            hsf hsfVarB = dcs.b(j, f(), hmlVarC, 384, 8);
            hsf hsfVarB2 = dcs.b(z ? ije.g : ije.d, f(), hmlVarC, 384, 8);
            if (z) {
                f = 7.0f;
                z3 = z2;
            } else {
                f = 0.0f;
                z3 = false;
            }
            hsf hsfVarB3 = ddu.b(f, f(), hmlVarC, 384, 8);
            dky dkyVarA = dkz.a(3.0f, ((ije) hsfVarB2.a()).i);
            evm evmVar = evn.a;
            ecz.b(dkl.a(egq.c(efy.d(dkr.b(icsVar, dkyVarA, evmVar), ((kir) hsfVarB3.a()).a), 1.0f), ((ije) hsfVarB.a()).i, evmVar), hmlVarC, 0);
            if (r3 == z2) {
                f2 = 56.0f;
                z4 = z2;
            } else {
                f2 = 20.0f;
                z4 = r3;
            }
            ecz.b(dkl.a(iex.a(egq.k(ics.e, ((kir) ddu.b(f2, d(hoxVar) ? e() : dea.c(500, 0, dev.a, 2), hmlVarC, 384, 8).a()).a * ((Number) ddpVar.d()).floatValue()), evn.a(((Number) ddu.d(z2 != z ? 50 : 20, e(), null, hmlVarC, 384, 8).a()).intValue())), ije.d, ikj.a), hmlVarC, 0);
            hmlVarC.n();
            r5 = z4;
            z5 = z3;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dmqm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    fdae fdaeVar5 = fdaeVar;
                    dmqz dmqzVar2 = dmqzVar;
                    boolean z7 = z5;
                    Duration duration2 = duration;
                    int i8 = r5;
                    dmqw.b(fdaeVar5, dmqzVar2, z7, duration2, i8, icsVar, (hml) obj2, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(hox hoxVar, boolean z) {
        hoxVar.b(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(hox hoxVar) {
        return ((Boolean) hoxVar.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dia e() {
        return dea.c(1000, 0, new den(0.13f, 1.62f, 0.0f, 0.92f), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final dia f() {
        return dea.c(BasePaymentResult.ERROR_REQUEST_FAILED, 0, dev.d, 2);
    }
}
