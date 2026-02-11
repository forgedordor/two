package defpackage;

import android.text.BidiFormatter;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djco {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final inz inzVar, final String str, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        final ics icsVar2;
        long j2;
        int i4;
        long j3;
        ics icsVar3;
        final long j4;
        hpx hpxVarL;
        inzVar.getClass();
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(2085100639);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(inzVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.D(str2) ? 16 : 32;
            }
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i7 = 1024;
                if ((i2 & 8) == 0) {
                    j2 = j;
                    if (hmlVarC.C(j2)) {
                        i7 = 2048;
                    }
                } else {
                    j2 = j;
                }
                i3 |= i7;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                i4 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    ics icsVar4 = i6 == 0 ? ics.e : icsVar2;
                    if (i4 == 0) {
                        i3 &= -7169;
                        icsVar3 = icsVar4;
                        j3 = glz.a(hmlVarC).s;
                    } else {
                        j3 = j2;
                        icsVar3 = icsVar4;
                    }
                } else {
                    hmlVarC.s();
                    if (i4 != 0) {
                        i3 &= -7169;
                    }
                    j3 = j2;
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                dtfn.a(inzVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            } else {
                hmlVarC.s();
                j4 = j2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djbs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        inz inzVar2 = inzVar;
                        String str3 = str;
                        ics icsVar5 = icsVar2;
                        djco.a(inzVar2, str3, icsVar5, j4, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        icsVar2 = icsVar;
        if ((i & 3072) != 0) {
        }
        if ((i3 & 1171) == 1170) {
            i4 = i2 & 8;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                hmlVarC.l();
                dtfn.a(inzVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final djgx djgxVar, int i, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        final int i6;
        long j;
        hml hmlVar2;
        hpx hpxVarL;
        int i7 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1132647132);
        if (i7 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(djgxVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 == 0) {
            if ((i2 & 48) == 0) {
                i5 = i;
                i4 |= true != hmlVarC.B(i5) ? 16 : 32;
            }
            if ((i4 & 19) == 18 || !hmlVarC.I()) {
                i6 = i8 == 0 ? 10 : i5;
                if (djgxVar != null) {
                    hpx hpxVarL2 = hmlVarC.L();
                    if (hpxVarL2 != null) {
                        hpxVarL2.d = new fdat() { // from class: djbo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                int i9 = i2;
                                djco.b(null, i6, (hml) obj, hpy.a(i9 | 1), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                if (djgxVar.b) {
                    hmlVarC.v(-1427433107);
                    j = glz.a(hmlVarC).w;
                    ((hmw) hmlVarC).ab();
                } else {
                    hmlVarC.v(-1427378423);
                    j = glz.a(hmlVarC).q;
                    ((hmw) hmlVarC).ab();
                }
                hmlVar2 = hmlVarC;
                dthx.b(djgxVar.a, ics.e, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, jyq.y(glz.d(hmlVarC).o, 0L, kjm.c(i6), null, null, null, null, 0L, null, 0, 0, kjm.c(i6), null, null, 0, 16646141), hmlVar2, 0, 0, 65528);
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                i6 = i5;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djbt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        djgx djgxVar2 = djgxVar;
                        int i9 = i2;
                        djco.b(djgxVar2, i6, (hml) obj, hpy.a(i9 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 48;
        i5 = i;
        if ((i4 & 19) == 18) {
            if (i8 == 0) {
            }
            if (djgxVar != null) {
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(hox hoxVar, boolean z) {
        hoxVar.b(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(djdi djdiVar, djdm djdmVar) {
        djdiVar.getClass();
        int iOrdinal = djdiVar.ordinal();
        if (iOrdinal == 2) {
            djaj djajVar = djdmVar.c;
            if (djajVar == null) {
                return false;
            }
            return djajVar.a;
        }
        if (iOrdinal == 3) {
            return djdmVar.e != null;
        }
        if (iOrdinal == 4) {
            djic djicVar = djdmVar.d;
            if (djicVar == null) {
                return false;
            }
            return djicVar.a;
        }
        if (iOrdinal != 5) {
            return true;
        }
        djjn djjnVar = djdmVar.b;
        if (djjnVar == null) {
            return false;
        }
        return djjnVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ics icsVar, final boolean z, final gjk gjkVar, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1342249231);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(gjkVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            ics icsVarA = gks.a(icsVar);
            hmlVarC.v(1611271659);
            float f = true != ((Boolean) dljt.b(hmlVarC).j.invoke()).booleanValue() ? 40.0f : 56.0f;
            hmw hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            ics icsVarA2 = dkl.a(iex.a(egq.o(egq.e(icsVarA, f), 40.0f), evn.a), z ? gjkVar.a : gjkVar.c, ikj.a);
            ixm ixmVarA = ecz.a(ibw.e, false);
            int iA = djbd.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA2);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar2 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar2);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            hnj.a(gea.a.c(new ije(z ? gjkVar.b : gjkVar.d)), fdatVar, hmlVarC, ((i2 >> 6) & 112) | 8);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djbr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    boolean z2 = z;
                    gjk gjkVar2 = gjkVar;
                    djco.e(icsVar2, z2, gjkVar2, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String f(djdi djdiVar, boolean z, hml hmlVar) {
        int i;
        int i2;
        djdiVar.getClass();
        hmlVar.v(1251414004);
        int iOrdinal = djdiVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            i = R.string.compose_icon_ai_unselected_content_description;
            i2 = R.string.compose_icon_ai_selected_content_description;
        } else if (iOrdinal == 2) {
            i = R.string.compose_icon_gallery_unselected_content_description;
            i2 = R.string.compose_icon_gallery_selected_content_description;
        } else if (iOrdinal == 3) {
            i = R.string.compose_icon_emotive_unselected_content_description;
            i2 = R.string.compose_icon_emotive_selected_content_description;
        } else if (iOrdinal == 4) {
            i = R.string.compose_icon_shortcuts_unselected_content_description;
            i2 = R.string.compose_icon_shortcuts_selected_content_description;
        } else {
            if (iOrdinal != 5) {
                throw new fctg();
            }
            i = R.string.compose_icon_voice_unselected_content_description;
            i2 = R.string.compose_icon_voice_selected_content_description;
        }
        if (true == z) {
            i = i2;
        }
        String strB = jqu.b(i, hmlVar);
        hmlVar.o();
        return strB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final djcq djcqVar, final boolean z, final int i, final float f, String str, hml hmlVar, final int i2, final int i3) {
        int i4;
        String str2;
        String str3;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        List list;
        egc egcVarH;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objS;
        hmw hmwVar2;
        String str4;
        final String str5;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(107188374);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(djcqVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.B(i + (-1)) ? 128 : 256;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                str2 = str;
                i4 |= true != hmlVarC.D(str2) ? 8192 : 16384;
            }
            if ((i4 & 9363) == 9362 || !hmlVarC.I()) {
                str3 = i5 == 0 ? null : str2;
                ico icoVar = ics.e;
                ixm ixmVarA = ecz.a(ibw.a, false);
                iA = djbd.a(hmg.b(hmlVarC));
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icoVar);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                list = djcqVar.a;
                edf edfVar = edf.a;
                if (list.isEmpty()) {
                    egcVarH = efy.h(16.0f, 12.0f, str3 != null ? 60.0f : 12.0f, 0.0f, 8);
                } else {
                    egcVarH = new egd(0.0f, 0.0f, 0.0f, 0.0f);
                }
                ics icsVarD = egq.d(icoVar, 1.0f);
                hmlVarC.v(-1224400529);
                z2 = (i4 & 14) != 4;
                z3 = (i4 & 112) != 32;
                z4 = (i4 & 896) != 256;
                int i6 = i4;
                z5 = (i4 & 7168) != 2048;
                objS = hmwVar.S();
                if (!(z5 | z4 | z2 | z3) || objS == hmk.a) {
                    objS = new fdap() { // from class: djby
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            eio eioVar = (eio) obj;
                            eioVar.getClass();
                            djcq djcqVar2 = djcqVar;
                            int i7 = 0;
                            for (Object obj2 : djcqVar2.a) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    fcva.m();
                                }
                                dilm dilmVar = (dilm) obj2;
                                ejk.a(eioVar, null, new hxd(1875271299, true, new djcf(dilmVar, djcqVar2, i7, z, i, f)), 3);
                                i7 = i8;
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                eig.b(icsVarD, null, egcVarH, null, null, null, false, null, (fdap) objS, hmlVarC, 6, 506);
                hmlVarC.v(-1067858276);
                if (str3 == null) {
                    hmwVar2 = hmwVar;
                    str4 = str3;
                    i(str4, i, edfVar.a(icoVar, ibw.c), false, hmlVarC, (i6 >> 3) & 112, 8);
                } else {
                    hmwVar2 = hmwVar;
                    str4 = str3;
                }
                hmwVar2.ab();
                hmlVarC.n();
                str5 = str4;
            } else {
                hmlVarC.s();
                str5 = str2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djbz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        djcq djcqVar2 = djcqVar;
                        boolean z6 = z;
                        int i7 = i;
                        float f2 = f;
                        djco.g(djcqVar2, z6, i7, f2, str5, (hml) obj, hpy.a(i2 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 24576;
        str2 = str;
        if ((i4 & 9363) == 9362) {
            if (i5 == 0) {
            }
            ico icoVar2 = ics.e;
            ixm ixmVarA2 = ecz.a(ibw.a, false);
            iA = djbd.a(hmg.b(hmlVarC));
            hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icoVar2);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA2, jbb.e);
            hsk.b(hmlVarC, hxiVarAk2, jbb.d);
            fdatVar = jbb.f;
            if (!hmwVar.z) {
                Integer numValueOf2 = Integer.valueOf(iA);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar);
                hsk.b(hmlVarC, icsVarB2, jbb.c);
                list = djcqVar.a;
                edf edfVar2 = edf.a;
                if (list.isEmpty()) {
                }
                ics icsVarD2 = egq.d(icoVar2, 1.0f);
                hmlVarC.v(-1224400529);
                if ((i4 & 14) != 4) {
                }
                if ((i4 & 112) != 32) {
                }
                if ((i4 & 896) != 256) {
                }
                int i62 = i4;
                if ((i4 & 7168) != 2048) {
                }
                objS = hmwVar.S();
                if (!(z5 | z4 | z2 | z3)) {
                    objS = new fdap() { // from class: djby
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            eio eioVar = (eio) obj;
                            eioVar.getClass();
                            djcq djcqVar2 = djcqVar;
                            int i7 = 0;
                            for (Object obj2 : djcqVar2.a) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    fcva.m();
                                }
                                dilm dilmVar = (dilm) obj2;
                                ejk.a(eioVar, null, new hxd(1875271299, true, new djcf(dilmVar, djcqVar2, i7, z, i, f)), 3);
                                i7 = i8;
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                    hmwVar.ab();
                    eig.b(icsVarD2, null, egcVarH, null, null, null, false, null, (fdap) objS, hmlVarC, 6, 506);
                    hmlVarC.v(-1067858276);
                    if (str3 == null) {
                    }
                    hmwVar2.ab();
                    hmlVarC.n();
                    str5 = str4;
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: dpc.b(ics, dpn):ics */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(final djcq djcqVar, final boolean z, final int i, final float f, hml hmlVar, final int i2) {
        int i3 = i2 & 6;
        hml hmlVarC = hmlVar.c(-1315329833);
        int i4 = i3 == 0 ? (true != hmlVarC.D(djcqVar) ? 2 : 4) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.B(i + (-1)) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        if ((i4 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new hph(0);
                hmwVar.af(objS);
            }
            hri hriVar = (hri) objS;
            hmwVar.ab();
            dpn dpnVarA = dpc.a(0, hmlVarC, 0, 1);
            List list = djcqVar.a;
            Integer numValueOf = Integer.valueOf(list.size());
            hmlVarC.v(-1746271574);
            boolean z2 = (i4 & 14) == 4;
            boolean zD = hmlVarC.D(dpnVarA) | z2;
            Object objS2 = hmwVar.S();
            if (zD || objS2 == obj) {
                objS2 = new djcg(djcqVar, dpnVarA, hriVar, null);
                hmwVar.af(objS2);
            }
            hmwVar.ab();
            hob.g(numValueOf, (fdat) objS2, hmlVarC);
            ics icsVarC = efy.c(dpc.c(egq.d(ics.e, 1.0f), dpnVarA, false, true, false), list.isEmpty() ? new egd(0.0f, 0.0f, 0.0f, 0.0f) : efy.h(16.0f, 12.0f, 12.0f, 0.0f, 8));
            ixm ixmVarA = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            int iA = djbd.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarC);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf2 = Integer.valueOf(iA);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            hmlVarC.v(-698536537);
            final int i5 = 0;
            for (Object obj2 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    fcva.m();
                }
                dilm dilmVar = (dilm) obj2;
                boolean z3 = z2;
                String str = String.format(jqu.b(R.string.compose_remove_button_content_description, hmlVarC), Arrays.copyOf(new Object[]{dilmVar.e()}, 1));
                str.getClass();
                hmlVarC.v(-1633490746);
                boolean zB = z3 | hmlVarC.B(i5);
                Object objS3 = hmwVar.S();
                if (zB || objS3 == obj) {
                    objS3 = new fdae() { // from class: djbm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            djcqVar.c.invoke(Integer.valueOf(i5));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS3);
                }
                hmwVar.ab();
                dihd dihdVar = new dihd(str, (fdae) objS3);
                hmlVarC.v(-1633490746);
                boolean zB2 = z3 | hmlVarC.B(i5);
                Object objS4 = hmwVar.S();
                if (zB2 || objS4 == obj) {
                    objS4 = new fdae() { // from class: djbn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            djcqVar.b.invoke(Integer.valueOf(i5));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS4);
                }
                fdae fdaeVar2 = (fdae) objS4;
                hmwVar.ab();
                hmlVarC.v(-1633490746);
                boolean zB3 = z3 | hmlVarC.B(i5);
                Object objS5 = hmwVar.S();
                if (zB3 || objS5 == obj) {
                    objS5 = new fdae() { // from class: djbp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            djcqVar.d.invoke(Integer.valueOf(i5));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS5);
                }
                hmwVar.ab();
                dioz.b(new dipa(dihdVar, fdaeVar2, (fdae) objS5, (dilmVar instanceof dilh) & z), null, new ije(l(i, f, hmlVarC)), hxe.d(-986761395, new djch(dilmVar), hmlVarC), hmlVarC, 3072);
                z2 = z3;
                i5 = i6;
            }
            hmwVar.ab();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djbq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    djcq djcqVar2 = djcqVar;
                    boolean z4 = z;
                    int i7 = i;
                    djco.h(djcqVar2, z4, i7, f, (hml) obj3, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final String str, final int i, ics icsVar, boolean z, hml hmlVar, final int i2, final int i3) {
        String str2;
        int i4;
        ics icsVar2;
        int i5;
        boolean z2;
        boolean z3;
        long j;
        Object objS;
        Object obj;
        final hox hoxVar;
        gjk gjkVarB;
        Object objS2;
        final boolean z4;
        final ics icsVar3;
        hpx hpxVarL;
        int i6 = i3 & 1;
        hml hmlVarC = hmlVar.c(-37734423);
        if (i6 != 0) {
            i4 = i2 | 6;
            str2 = str;
        } else if ((i2 & 6) == 0) {
            str2 = str;
            i4 = (true != hmlVarC.D(str2) ? 2 : 4) | i2;
        } else {
            str2 = str;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.B(i + (-1)) ? 16 : 32;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i5 = i3 & 8;
            z2 = i5 != 0;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
            }
            if ((i4 & 1171) == 1170 || !hmlVarC.I()) {
                ics icsVar4 = i7 == 0 ? ics.e : icsVar2;
                z3 = z & z2;
                if (i != 2) {
                    hmlVarC.v(1135463129);
                    j = glz.a(hmlVarC).G;
                    ((hmw) hmlVarC).ab();
                } else {
                    hmlVarC.v(1135532445);
                    j = glz.a(hmlVarC).v;
                    ((hmw) hmlVarC).ab();
                }
                long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.92f, ije.f(j));
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                    hpl hplVar = new hpl(false, hsi.a);
                    hmwVar.af(hplVar);
                    objS = hplVar;
                }
                hoxVar = (hox) objS;
                hmwVar.ab();
                ics icsVarJ = efy.j(icsVar4, 0.0f, 0.0f, 0.0f, 16.0f, 7);
                ics icsVar5 = icsVar4;
                if (z3) {
                    hmlVarC.v(1135818358);
                    gjkVarB = dtfh.b(jF, 0L, 0L, hmlVarC, 14);
                    hmwVar.ab();
                } else {
                    hmlVarC.v(1135775733);
                    gjkVarB = dtfh.b(0L, 0L, 0L, hmlVarC, 15);
                    hmwVar.ab();
                }
                gjk gjkVar = gjkVarB;
                hmlVarC.v(5004770);
                objS2 = hmwVar.S();
                if (objS2 == obj) {
                    objS2 = new fdae() { // from class: djbu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            djco.c(hoxVar, true);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                dtfk.b((fdae) objS2, icsVarJ, false, gjkVar, null, djal.a, hmlVarC, 1572870, 52);
                if (((Boolean) hoxVar.a()).booleanValue()) {
                    String strB = jqu.b(android.R.string.ok, hmlVarC);
                    hmlVarC.v(5004770);
                    Object objS3 = hmwVar.S();
                    if (objS3 == obj) {
                        objS3 = new fdae() { // from class: djbv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                djco.c(hoxVar, false);
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS3);
                    }
                    hmwVar.ab();
                    dktq dktqVar = new dktq(strB, (fdae) objS3);
                    hmlVarC.v(5004770);
                    Object objS4 = hmwVar.S();
                    if (objS4 == obj) {
                        objS4 = new fdae() { // from class: djbw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                djco.c(hoxVar, false);
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS4);
                    }
                    hmwVar.ab();
                    String str3 = str2;
                    djmf.a(new djmj(str3, null, null, null, false, false, dktqVar, null, (fdae) objS4, 190), null, hmlVarC, 0);
                }
                z4 = z3;
                icsVar3 = icsVar5;
            } else {
                hmlVarC.s();
                z4 = z;
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djbx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        String str4 = str;
                        int i8 = i;
                        ics icsVar6 = icsVar3;
                        djco.i(str4, i8, icsVar6, z4, (hml) obj2, hpy.a(i2 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        icsVar2 = icsVar;
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        if (i5 == 0) {
        }
        if ((i4 & 1171) == 1170) {
            if (i7 == 0) {
            }
            z3 = z & z2;
            if (i != 2) {
            }
            long jF2 = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.92f, ije.f(j));
            hmlVarC.v(1849434622);
            hmw hmwVar2 = (hmw) hmlVarC;
            objS = hmwVar2.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            hoxVar = (hox) objS;
            hmwVar2.ab();
            ics icsVarJ2 = efy.j(icsVar4, 0.0f, 0.0f, 0.0f, 16.0f, 7);
            ics icsVar52 = icsVar4;
            if (z3) {
            }
            gjk gjkVar2 = gjkVarB;
            hmlVarC.v(5004770);
            objS2 = hmwVar2.S();
            if (objS2 == obj) {
            }
            hmwVar2.ab();
            dtfk.b((fdae) objS2, icsVarJ2, false, gjkVar2, null, djal.a, hmlVarC, 1572870, 52);
            if (((Boolean) hoxVar.a()).booleanValue()) {
            }
            z4 = z3;
            icsVar3 = icsVar52;
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: dli.f(ics, ebk, dne, boolean, jrw, fdae, fdae, int):ics */
    /* JADX DEBUG: Class process forced to load method for inline: grb.a(boolean, float, long, int):dnk */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final djdi djdiVar, final djdm djdmVar, final djga djgaVar, boolean z, hox hoxVar, boolean z2, int i, float f, ics icsVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        hox hplVar;
        int i5;
        int i6;
        int i7;
        final float f2;
        boolean z3;
        int i8;
        ics icsVar2;
        int i9;
        final hox hoxVar2;
        ics icsVar3;
        final int i10;
        final boolean z4;
        int i11;
        final boolean z5;
        hmw hmwVar;
        int iOrdinal;
        int i12;
        ics icsVar4;
        ics icsVarQ;
        int iOrdinal2;
        String str;
        final int i13;
        final boolean z6;
        final ics icsVar5;
        ics icsVarP;
        gjk gjkVarD;
        int iOrdinal3;
        hpx hpxVarL;
        djdiVar.getClass();
        int i14 = i3 & 1;
        hml hmlVarC = hmlVar.c(-981811735);
        if (i14 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.B(djdiVar.ordinal()) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(djdmVar) ? 16 : 32;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(djgaVar) ? 128 : 256;
        }
        int i15 = i3 & 8;
        boolean z7 = i15 == 0;
        if (i15 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            int i16 = 8192;
            if ((i3 & 16) == 0) {
                hplVar = hoxVar;
                if (hmlVarC.D(hplVar)) {
                    i16 = 16384;
                }
            } else {
                hplVar = hoxVar;
            }
            i4 |= i16;
        } else {
            hplVar = hoxVar;
        }
        int i17 = i3 & 32;
        boolean z8 = i17 == 0;
        if (i17 != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            i4 |= true != hmlVarC.E(z2) ? 65536 : 131072;
        }
        int i18 = i3 & 64;
        if (i18 != 0) {
            i4 |= 1572864;
        } else {
            if ((i2 & 1572864) == 0) {
                if (i == 0) {
                    i5 = -1;
                    i6 = 0;
                } else {
                    i5 = i - 1;
                    i6 = i;
                }
                i4 |= true != hmlVarC.B(i5) ? 524288 : 1048576;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                f2 = f;
                if ((i2 & 12582912) == 0) {
                    z3 = false;
                    i4 |= true != hmlVarC.A(f2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i8 = i3 & 256;
                if (i8 != 0) {
                    i4 |= 100663296;
                    icsVar2 = icsVar;
                } else {
                    icsVar2 = icsVar;
                    if ((i2 & 100663296) == 0) {
                        i4 |= true != hmlVarC.D(icsVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                }
                if ((38347923 & i4) == 38347922 && hmlVarC.I()) {
                    hmlVarC.s();
                    z5 = z;
                    hoxVar2 = hplVar;
                    icsVar5 = icsVar2;
                    i13 = i6;
                    z6 = z2;
                } else {
                    i9 = i3 & 16;
                    hmlVarC.t();
                    if ((i2 & 1) != 0 || hmlVarC.G()) {
                        boolean z9 = z7 & z;
                        if (i9 != 0) {
                            i4 &= -57345;
                            hplVar = new hpl(Boolean.valueOf(z3), hsi.a);
                        }
                        boolean z10 = z8 & z2;
                        if (i18 != 0) {
                            i6 = 1;
                        }
                        if (i7 != 0) {
                            f2 = 1.0f;
                        }
                        if (i8 == 0) {
                            icsVar3 = ics.e;
                            hoxVar2 = hplVar;
                        } else {
                            hoxVar2 = hplVar;
                            icsVar3 = icsVar2;
                        }
                        i10 = i6;
                        z4 = z10;
                        i11 = i4;
                        z5 = z9;
                    } else {
                        hmlVarC.s();
                        if (i9 != 0) {
                            i4 &= -57345;
                        }
                        i11 = i4;
                        hoxVar2 = hplVar;
                        icsVar3 = icsVar2;
                        i10 = i6;
                        z5 = z;
                        z4 = z2;
                    }
                    hmlVarC.l();
                    if (!djgaVar.d && ((iOrdinal3 = djdiVar.ordinal()) == 2 ? djdmVar.c == null : !(iOrdinal3 == 3 ? djdmVar.e != null : iOrdinal3 == 4 ? djdmVar.d != null : !(iOrdinal3 == 5 && djdmVar.b == null)))) {
                        hpx hpxVarL2 = hmlVarC.L();
                        if (hpxVarL2 != null) {
                            final ics icsVar6 = icsVar3;
                            hpxVarL2.d = new fdat() { // from class: djbi
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    djdi djdiVar2 = djdiVar;
                                    djdm djdmVar2 = djdmVar;
                                    djga djgaVar2 = djgaVar;
                                    boolean z11 = z5;
                                    hox hoxVar3 = hoxVar2;
                                    boolean z12 = z4;
                                    int i19 = i10;
                                    float f3 = f2;
                                    djco.j(djdiVar2, djdmVar2, djgaVar2, z11, hoxVar3, z12, i19, f3, icsVar6, (hml) obj, hpy.a(i2 | 1), i3);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    boolean z11 = z4;
                    int i19 = i10;
                    float f3 = f2;
                    djdk djdkVar = djdmVar.a;
                    djdl djdlVar = djdmVar.h;
                    hmlVarC.v(1878527051);
                    int i20 = i11;
                    ics icsVar7 = icsVar3;
                    gjk gjkVarB = dtfh.b(0L, glz.a(hmlVarC).s, dtfh.b(0L, 0L, 0L, hmlVarC, 15).d, hmlVarC, 5);
                    if (djdiVar == djdi.f) {
                        hmwVar = (hmw) hmlVarC;
                    } else if (djdiVar == djdkVar) {
                        hmlVarC.v(-223836530);
                        int iOrdinal4 = djdlVar.a.ordinal();
                        if (iOrdinal4 == 0) {
                            hmlVarC.v(-223273818);
                            gjkVarB = gjk.d(gjkVarB, glz.a(hmlVarC).h, 0L, 0L, 14);
                            hmw hmwVar2 = (hmw) hmlVarC;
                            hmwVar2.ab();
                            hmwVar2.ab();
                            hmwVar2.ab();
                            boolean zD = d(djdiVar, djdmVar);
                            int i21 = i20 << 3;
                            hmlVarC.v(-816466558);
                            final djaj djajVar = djdmVar.c;
                            djic djicVar = djdmVar.d;
                            djjn djjnVar = djdmVar.b;
                            djgy djgyVar = djdmVar.e;
                            iOrdinal = djdiVar.ordinal();
                            i12 = ((i20 >> 24) & 14) | (i21 & 112) | (i21 & 896) | ((i20 >> 3) & 7168);
                            if (iOrdinal == 0 || iOrdinal == 1) {
                                icsVar4 = icsVar7;
                                hmlVarC.v(1354741419);
                                icsVarQ = q(ics.e, djdmVar, djdiVar, hmlVarC, ((i12 << 3) & 896) | ((i12 >> 3) & 112) | 6);
                                ((hmw) hmlVarC).ab();
                            } else if (iOrdinal != 2) {
                                if (iOrdinal == 3) {
                                    hmlVarC.v(1354725101);
                                    if (djdlVar.b) {
                                        hmlVarC.v(-953152915);
                                        if (djgyVar != null) {
                                            hmlVarC.v(-953091752);
                                            icsVarQ = q(ics.e, djdmVar, djdiVar, hmlVarC, ((i12 << 3) & 896) | ((i12 >> 3) & 112) | 6);
                                            ((hmw) hmlVarC).ab();
                                        } else {
                                            hmlVarC.v(-952863902);
                                            ((hmw) hmlVarC).ab();
                                            icsVarQ = ics.e;
                                        }
                                        ((hmw) hmlVarC).ab();
                                    } else {
                                        hmlVarC.v(-952819076);
                                        icsVarQ = q(ics.e, djdmVar, djdiVar, hmlVarC, ((i12 << 3) & 896) | ((i12 >> 3) & 112) | 6);
                                        ((hmw) hmlVarC).ab();
                                    }
                                    ((hmw) hmlVarC).ab();
                                } else if (iOrdinal == 4) {
                                    hmlVarC.v(-953686704);
                                    if (djicVar != null && (!djdlVar.b || djicVar.a)) {
                                        hmlVarC.v(-953565060);
                                        icsVarQ = q(ics.e, djdmVar, djdiVar, hmlVarC, ((i12 << 3) & 896) | ((i12 >> 3) & 112) | 6);
                                        ((hmw) hmlVarC).ab();
                                    } else if (!djdlVar.b || djicVar == null || djicVar.a) {
                                        hmlVarC.v(-953271738);
                                        ((hmw) hmlVarC).ab();
                                        icsVarQ = ics.e;
                                    } else {
                                        hmlVarC.v(-953357298);
                                        icsVarQ = p(ics.e, djdmVar.g, djdiVar, hmlVarC, ((i12 << 3) & 896) | 6);
                                        ((hmw) hmlVarC).ab();
                                    }
                                    ((hmw) hmlVarC).ab();
                                } else {
                                    if (iOrdinal != 5) {
                                        hmlVarC.v(1354667426);
                                        ((hmw) hmlVarC).ab();
                                        throw new fctg();
                                    }
                                    hmlVarC.v(-955007304);
                                    icsVarQ = (djjnVar == null || !djjnVar.b) ? (!djdlVar.b || djjnVar == null || djjnVar.b) ? ics.e : p(ics.e, djdmVar.g, djdiVar, hmlVarC, ((i12 << 3) & 896) | 6) : djjl.a(icsVar7, hoxVar2, djjnVar, djdmVar.i);
                                    ((hmw) hmlVarC).ab();
                                }
                                icsVar4 = icsVar7;
                            } else {
                                hmlVarC.v(-954547636);
                                if (djajVar == null || (djdlVar.b && !djajVar.a)) {
                                    icsVar4 = icsVar7;
                                    if (!djdlVar.b || djajVar == null || djajVar.a) {
                                        hmlVarC.v(-953759802);
                                        ((hmw) hmlVarC).ab();
                                        icsVarP = ics.e;
                                    } else {
                                        hmlVarC.v(-953845362);
                                        icsVarP = p(ics.e, djdmVar.g, djdiVar, hmlVarC, ((i12 << 3) & 896) | 6);
                                        ((hmw) hmlVarC).ab();
                                    }
                                } else {
                                    hmlVarC.v(-954418552);
                                    fdae fdaeVar = djajVar.c;
                                    if (fdaeVar != null) {
                                        fdaeVar.invoke();
                                    }
                                    dnk dnkVarA = grb.a(false, 20.0f, 0L, 4);
                                    hmlVarC.v(1849434622);
                                    hmw hmwVar3 = (hmw) hmlVarC;
                                    Object objS = hmwVar3.S();
                                    Object obj = hmk.a;
                                    if (objS == obj) {
                                        objS = new ebk();
                                        hmwVar3.af(objS);
                                    }
                                    ebk ebkVar = (ebk) objS;
                                    hmwVar3.ab();
                                    boolean z12 = djajVar.a;
                                    jrw jrwVar = new jrw(0);
                                    hmlVarC.v(5004770);
                                    boolean zD2 = hmlVarC.D(djajVar);
                                    Object objS2 = hmwVar3.S();
                                    if (zD2 || objS2 == obj) {
                                        objS2 = new fdae() { // from class: djbe
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                djajVar.b.invoke();
                                                return fctx.a;
                                            }
                                        };
                                        hmwVar3.af(objS2);
                                    }
                                    fdae fdaeVar2 = (fdae) objS2;
                                    hmwVar3.ab();
                                    hmlVarC.v(5004770);
                                    boolean z13 = (((i12 & 896) ^ 384) > 256 && hmlVarC.D(djdmVar)) || (i12 & 384) == 256;
                                    Object objS3 = hmwVar3.S();
                                    if (z13 || objS3 == obj) {
                                        objS3 = new fdae() { // from class: djbf
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                djdmVar.i.invoke(djdi.c);
                                                return fctx.a;
                                            }
                                        };
                                        hmwVar3.af(objS3);
                                    }
                                    hmwVar3.ab();
                                    icsVar4 = icsVar7;
                                    icsVarP = dli.f(icsVar4, ebkVar, dnkVarA, z12, jrwVar, fdaeVar2, (fdae) objS3, 424);
                                    hmwVar3.ab();
                                }
                                icsVarQ = icsVarP;
                                ((hmw) hmlVarC).ab();
                            }
                            ((hmw) hmlVarC).ab();
                            ico icoVar = ics.e;
                            iOrdinal2 = djdiVar.ordinal();
                            if (iOrdinal2 != 0) {
                                str = "ComposeRowIcon:AIRewrite";
                            } else if (iOrdinal2 == 1) {
                                str = "ComposeRowIcon:AISuggest";
                            } else if (iOrdinal2 == 2) {
                                str = "ComposeRowIcon:Gallery";
                            } else if (iOrdinal2 == 3) {
                                str = "ComposeRowIcon:Emotive";
                            } else if (iOrdinal2 == 4) {
                                str = "ComposeRowIcon:Shortcuts";
                            } else {
                                if (iOrdinal2 != 5) {
                                    throw new fctg();
                                }
                                str = "ComposeRowIcon:Voice";
                            }
                            ics icsVarA = icsVarQ.a(dihi.b(joj.a(icoVar, str)));
                            i13 = i19;
                            f2 = f3;
                            e(icsVarA, zD, gjkVarB, hxe.d(1586563780, new djcn(djdiVar, djdmVar, z11, i19, f3, z5), hmlVarC), hmlVarC, 3072);
                            z6 = z11;
                            icsVar5 = icsVar4;
                        } else {
                            if (iOrdinal4 == 1) {
                                hmlVarC.v(1378255841);
                                gjkVarD = gjk.d(gjkVarB, glz.a(hmlVarC).a, glz.a(hmlVarC).e, 0L, 12);
                                ((hmw) hmlVarC).ab();
                            } else if (iOrdinal4 != 2) {
                                if (iOrdinal4 != 3) {
                                    hmlVarC.v(1378253247);
                                    ((hmw) hmlVarC).ab();
                                    throw new fctg();
                                }
                                hmlVarC.v(-223273818);
                                gjkVarB = gjk.d(gjkVarB, glz.a(hmlVarC).h, 0L, 0L, 14);
                                hmw hmwVar22 = (hmw) hmlVarC;
                                hmwVar22.ab();
                                hmwVar22.ab();
                                hmwVar22.ab();
                                boolean zD3 = d(djdiVar, djdmVar);
                                int i212 = i20 << 3;
                                hmlVarC.v(-816466558);
                                final djaj djajVar2 = djdmVar.c;
                                djic djicVar2 = djdmVar.d;
                                djjn djjnVar2 = djdmVar.b;
                                djgy djgyVar2 = djdmVar.e;
                                iOrdinal = djdiVar.ordinal();
                                i12 = ((i20 >> 24) & 14) | (i212 & 112) | (i212 & 896) | ((i20 >> 3) & 7168);
                                if (iOrdinal == 0) {
                                    icsVar4 = icsVar7;
                                    hmlVarC.v(1354741419);
                                    icsVarQ = q(ics.e, djdmVar, djdiVar, hmlVarC, ((i12 << 3) & 896) | ((i12 >> 3) & 112) | 6);
                                    ((hmw) hmlVarC).ab();
                                    ((hmw) hmlVarC).ab();
                                    ico icoVar2 = ics.e;
                                    iOrdinal2 = djdiVar.ordinal();
                                    if (iOrdinal2 != 0) {
                                    }
                                    ics icsVarA2 = icsVarQ.a(dihi.b(joj.a(icoVar2, str)));
                                    i13 = i19;
                                    f2 = f3;
                                    e(icsVarA2, zD3, gjkVarB, hxe.d(1586563780, new djcn(djdiVar, djdmVar, z11, i19, f3, z5), hmlVarC), hmlVarC, 3072);
                                    z6 = z11;
                                    icsVar5 = icsVar4;
                                }
                            } else {
                                hmlVarC.v(1378262949);
                                gjkVarD = gjk.d(gjkVarB, glz.a(hmlVarC).l, glz.a(hmlVarC).j, 0L, 12);
                                ((hmw) hmlVarC).ab();
                            }
                            gjkVarB = gjkVarD;
                            hmw hmwVar4 = (hmw) hmlVarC;
                            hmwVar4.ab();
                            hmwVar4.ab();
                            boolean zD32 = d(djdiVar, djdmVar);
                            int i2122 = i20 << 3;
                            hmlVarC.v(-816466558);
                            final djaj djajVar22 = djdmVar.c;
                            djic djicVar22 = djdmVar.d;
                            djjn djjnVar22 = djdmVar.b;
                            djgy djgyVar22 = djdmVar.e;
                            iOrdinal = djdiVar.ordinal();
                            i12 = ((i20 >> 24) & 14) | (i2122 & 112) | (i2122 & 896) | ((i20 >> 3) & 7168);
                            if (iOrdinal == 0) {
                            }
                        }
                    } else {
                        hmlVarC.v(-223157475);
                        int iOrdinal5 = djdlVar.a.ordinal();
                        if (iOrdinal5 == 0) {
                            hmlVarC.v(1378292721);
                            ((hmw) hmlVarC).ab();
                            hmwVar = (hmw) hmlVarC;
                            hmwVar.ab();
                        } else {
                            if (iOrdinal5 == 1) {
                                hmlVarC.v(1378277820);
                                gjkVarB = gjk.d(gjkVarB, glz.a(hmlVarC).a, glz.a(hmlVarC).b, 0L, 12);
                                ((hmw) hmlVarC).ab();
                            } else if (iOrdinal5 != 2) {
                                if (iOrdinal5 != 3) {
                                    hmlVarC.v(1378275152);
                                    ((hmw) hmlVarC).ab();
                                    throw new fctg();
                                }
                                hmlVarC.v(1378292721);
                                ((hmw) hmlVarC).ab();
                            } else {
                                hmlVarC.v(1378284784);
                                gjkVarB = gjk.d(gjkVarB, glz.a(hmlVarC).l, glz.a(hmlVarC).m, 0L, 12);
                                ((hmw) hmlVarC).ab();
                            }
                            hmwVar = (hmw) hmlVarC;
                            hmwVar.ab();
                        }
                    }
                    hmwVar.ab();
                    boolean zD322 = d(djdiVar, djdmVar);
                    int i21222 = i20 << 3;
                    hmlVarC.v(-816466558);
                    final djaj djajVar222 = djdmVar.c;
                    djic djicVar222 = djdmVar.d;
                    djjn djjnVar222 = djdmVar.b;
                    djgy djgyVar222 = djdmVar.e;
                    iOrdinal = djdiVar.ordinal();
                    i12 = ((i20 >> 24) & 14) | (i21222 & 112) | (i21222 & 896) | ((i20 >> 3) & 7168);
                    if (iOrdinal == 0) {
                    }
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: djbj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            djdi djdiVar2 = djdiVar;
                            djdm djdmVar2 = djdmVar;
                            djga djgaVar2 = djgaVar;
                            boolean z14 = z5;
                            hox hoxVar3 = hoxVar2;
                            boolean z15 = z6;
                            int i22 = i13;
                            float f4 = f2;
                            djco.j(djdiVar2, djdmVar2, djgaVar2, z14, hoxVar3, z15, i22, f4, icsVar5, (hml) obj2, hpy.a(i2 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 12582912;
            f2 = f;
            z3 = false;
            i8 = i3 & 256;
            if (i8 != 0) {
            }
            if ((38347923 & i4) == 38347922) {
                i9 = i3 & 16;
                hmlVarC.t();
                if ((i2 & 1) != 0) {
                    boolean z92 = z7 & z;
                    if (i9 != 0) {
                    }
                    boolean z102 = z8 & z2;
                    if (i18 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i8 == 0) {
                    }
                    i10 = i6;
                    z4 = z102;
                    i11 = i4;
                    z5 = z92;
                    hmlVarC.l();
                    if (!djgaVar.d) {
                    }
                    boolean z112 = z4;
                    int i192 = i10;
                    float f32 = f2;
                    djdk djdkVar2 = djdmVar.a;
                    djdl djdlVar2 = djdmVar.h;
                    hmlVarC.v(1878527051);
                    int i202 = i11;
                    ics icsVar72 = icsVar3;
                    gjk gjkVarB2 = dtfh.b(0L, glz.a(hmlVarC).s, dtfh.b(0L, 0L, 0L, hmlVarC, 15).d, hmlVarC, 5);
                    if (djdiVar == djdi.f) {
                    }
                    hmwVar.ab();
                    boolean zD3222 = d(djdiVar, djdmVar);
                    int i212222 = i202 << 3;
                    hmlVarC.v(-816466558);
                    final djaj djajVar2222 = djdmVar.c;
                    djic djicVar2222 = djdmVar.d;
                    djjn djjnVar2222 = djdmVar.b;
                    djgy djgyVar2222 = djdmVar.e;
                    iOrdinal = djdiVar.ordinal();
                    i12 = ((i202 >> 24) & 14) | (i212222 & 112) | (i212222 & 896) | ((i202 >> 3) & 7168);
                    if (iOrdinal == 0) {
                    }
                }
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        i6 = i;
        i7 = i3 & 128;
        if (i7 != 0) {
        }
        z3 = false;
        i8 = i3 & 256;
        if (i8 != 0) {
        }
        if ((38347923 & i4) == 38347922) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void k(final djcw djcwVar, int i, final float f, boolean z, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        final boolean z2;
        int i7 = i3 & 1;
        hml hmlVarC = hmlVar.c(666911971);
        if (i7 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(djcwVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            if (i == 0) {
                i6 = -1;
                i5 = 0;
            } else {
                i5 = i;
                i6 = i - 1;
            }
            i4 |= true != hmlVarC.B(i6) ? 16 : 32;
            i = i5;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.A(f) ? 128 : 256;
        }
        int i8 = i3 & 8;
        boolean z3 = i8 == 0;
        if (i8 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i4 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            z2 = z;
        } else {
            boolean z4 = z3 & z;
            if (djcwVar instanceof djcs) {
                hmlVarC.v(952284577);
                djed.b((djcs) djcwVar, i, f, hmlVarC, i4 & 1008);
                ((hmw) hmlVarC).ab();
            } else if (djcwVar instanceof djdh) {
                hmlVarC.v(952287847);
                djdg.a((djdh) djcwVar, null, null, z4, hmlVarC, i4 & 7168, 6);
                ((hmw) hmlVarC).ab();
            } else if (djcwVar instanceof djfy) {
                int i9 = i4 >> 3;
                hmlVarC.v(952291670);
                djfy djfyVar = (djfy) djcwVar;
                hmlVarC.v(952294685);
                ije ijeVar = i == 0 ? null : new ije(l(i, f, hmlVarC));
                hmw hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                djfx.a(djfyVar, ijeVar, z4, hmlVarC, i9 & 896);
                hmwVar.ab();
            } else {
                hmlVarC.v(-543513571);
                ((hmw) hmlVarC).ab();
            }
            z2 = z4;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final int i10 = i;
            hpxVarL.d = new fdat() { // from class: djbg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djcw djcwVar2 = djcwVar;
                    int i11 = i10;
                    float f2 = f;
                    djco.k(djcwVar2, i11, f2, z2, (hml) obj, hpy.a(i2 | 1), i3);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long l(int i, float f, hml hmlVar) {
        long jF;
        if (i == 0) {
            throw null;
        }
        hmlVar.v(-1126102497);
        hmlVar.v(270180684);
        boolean z = false;
        if (!((Boolean) dljt.b(hmlVar).c.invoke()).booleanValue() && dljt.h(hmlVar)) {
            z = true;
        }
        hmlVar.o();
        if (z) {
            hmlVar.v(147266709);
            jF = glz.a(hmlVar).J;
            hmlVar.o();
        } else if (i == 2) {
            hmlVar.v(147269299);
            jF = glz.a(hmlVar).G;
            hmlVar.o();
        } else if (i == 3) {
            jF = ije.d;
        } else if (i == 4) {
            hmlVar.v(147273198);
            jF = dljt.a(hmlVar).F;
            hmlVar.o();
        } else {
            hmlVar.v(147274338);
            boolean zBooleanValue = ((Boolean) dljt.b(hmlVar).c.invoke()).booleanValue();
            hmlVar.o();
            if (zBooleanValue) {
                hmlVar.v(147276399);
                jF = glz.a(hmlVar).F;
                hmlVar.o();
            } else {
                hmlVar.v(147278159);
                jF = glz.a(hmlVar).v;
                hmlVar.o();
            }
        }
        if (ije.a(jF) != f) {
            jF = ijg.f(ije.d(jF), ije.c(jF), ije.b(jF), f, ije.f(jF));
        }
        hmlVar.o();
        return jF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final ego egoVar, final djcy djcyVar, final igr igrVar, final int i, final float f, fdap fdapVar, final djga djgaVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        float f2;
        int i5;
        fdap fdapVar2;
        int i6;
        djga djgaVar2;
        fdap fdapVar3;
        final fdap fdapVar4;
        hpx hpxVarL;
        igrVar.getClass();
        int i7 = i2 & 6;
        hml hmlVarC = hmlVar.c(1998416971);
        if (i7 == 0) {
            i4 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(djcyVar) ? 16 : 32;
        }
        if ((i3 & 2) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(igrVar) ? 128 : 256;
        }
        if ((i3 & 4) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= true != hmlVarC.B(i + (-1)) ? 1024 : 2048;
        }
        if ((i3 & 8) != 0) {
            i4 |= 24576;
        } else {
            if ((i2 & 24576) == 0) {
                f2 = f;
                i4 |= true != hmlVarC.A(f2) ? 8192 : 16384;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    fdapVar2 = fdapVar;
                    i4 |= true != hmlVarC.F(fdapVar2) ? 65536 : 131072;
                }
                i6 = i4 | 14155776;
                if ((100663296 & i2) == 0) {
                    djgaVar2 = djgaVar;
                    i6 |= true != hmlVarC.D(djgaVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                } else {
                    djgaVar2 = djgaVar;
                }
                if ((i6 & 38347923) == 38347922 && hmlVarC.I()) {
                    hmlVarC.s();
                    fdapVar4 = fdapVar2;
                } else {
                    if (i5 == 0) {
                        hmlVarC.v(1849434622);
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS = hmwVar.S();
                        if (objS == hmk.a) {
                            objS = new fdap() { // from class: djbk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    ((igx) obj).getClass();
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS);
                        }
                        hmwVar.ab();
                        fdapVar3 = (fdap) objS;
                    } else {
                        fdapVar3 = fdapVar2;
                    }
                    hmlVarC.v(628341189);
                    fcti fctiVar = !BidiFormatter.getInstance().isRtl(djcyVar.a.b) ? new fcti(kji.b, new khm(2)) : new fcti(hmlVarC.e(jmh.j), new khm(Integer.MIN_VALUE));
                    ((hmw) hmlVarC).ab();
                    hnj.a(jmh.j.c((kji) fctiVar.a), hxe.d(1500540811, new djcj(djcyVar, i, f2, ((khm) fctiVar.b).a, egoVar, igrVar, fdapVar3, djgaVar2), hmlVarC), hmlVarC, 56);
                    fdapVar4 = fdapVar3;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: djbl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ego egoVar2 = egoVar;
                            djcy djcyVar2 = djcyVar;
                            igr igrVar2 = igrVar;
                            int i8 = i;
                            float f3 = f;
                            fdap fdapVar5 = fdapVar4;
                            djco.m(egoVar2, djcyVar2, igrVar2, i8, f3, fdapVar5, djgaVar, (hml) obj, hpy.a(i2 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 196608;
            fdapVar2 = fdapVar;
            i6 = i4 | 14155776;
            if ((100663296 & i2) == 0) {
            }
            if ((i6 & 38347923) == 38347922) {
                if (i5 == 0) {
                }
                hmlVarC.v(628341189);
                if (!BidiFormatter.getInstance().isRtl(djcyVar.a.b)) {
                }
                ((hmw) hmlVarC).ab();
                hnj.a(jmh.j.c((kji) fctiVar.a), hxe.d(1500540811, new djcj(djcyVar, i, f2, ((khm) fctiVar.b).a, egoVar, igrVar, fdapVar3, djgaVar2), hmlVarC), hmlVarC, 56);
                fdapVar4 = fdapVar3;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        f2 = f;
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        fdapVar2 = fdapVar;
        i6 = i4 | 14155776;
        if ((100663296 & i2) == 0) {
        }
        if ((i6 & 38347923) == 38347922) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long n(int i, float f, djit djitVar, boolean z, hml hmlVar) {
        long jL;
        hmlVar.v(-508894614);
        if (z) {
            hmlVar.v(755351535);
            int iOrdinal = djitVar.ordinal();
            if (iOrdinal == 1) {
                hmlVar.v(578558513);
                jL = glz.a(hmlVar).a;
                ((hmw) hmlVar).ab();
            } else if (iOrdinal != 2) {
                hmlVar.v(578562627);
                jL = l(i, f, hmlVar);
                ((hmw) hmlVar).ab();
            } else {
                hmlVar.v(578561275);
                jL = glz.a(hmlVar).l;
                ((hmw) hmlVar).ab();
            }
            ((hmw) hmlVar).ab();
        } else {
            hmlVar.v(755676725);
            jL = l(i, f, hmlVar);
            ((hmw) hmlVar).ab();
        }
        ((hmw) hmlVar).ab();
        return jL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long o(boolean z, boolean z2, boolean z3, boolean z4, int i, float f, djit djitVar, boolean z5, hml hmlVar) {
        long jL;
        djitVar.getClass();
        hmlVar.v(-806002448);
        if (z4) {
            hmlVar.v(1543605955);
            if (z) {
                hmlVar.v(1543621827);
                jL = glz.a(hmlVar).a;
                ((hmw) hmlVar).ab();
            } else if (!z2 || z3) {
                hmlVar.v(1543971011);
                jL = glz.a(hmlVar).a;
                ((hmw) hmlVar).ab();
            } else {
                hmlVar.v(1543724313);
                jL = n(i, f, djitVar, z5, hmlVar);
                ((hmw) hmlVar).ab();
            }
            ((hmw) hmlVar).ab();
        } else if (djitVar == djit.VOICE_BUTTON_BACKGROUND_DEFAULT || !z2 || z3 || z) {
            hmlVar.v(1544418031);
            jL = l(i, f, hmlVar);
            ((hmw) hmlVar).ab();
        } else {
            hmlVar.v(1544183175);
            jL = n(i, f, djitVar, z5, hmlVar);
            ((hmw) hmlVar).ab();
        }
        ((hmw) hmlVar).ab();
        return jL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ics p(ics icsVar, final fdap fdapVar, final djdi djdiVar, hml hmlVar, int i) {
        hmlVar.v(1118454715);
        hmlVar.v(1849434622);
        hmw hmwVar = (hmw) hmlVar;
        Object objS = hmwVar.S();
        Object obj = hmk.a;
        if (objS == obj) {
            objS = new ebk();
            hmwVar.af(objS);
        }
        ebk ebkVar = (ebk) objS;
        hmwVar.ab();
        jrw jrwVar = new jrw(0);
        hmlVar.v(-1633490746);
        boolean z = ((((i & 896) ^ 384) > 256 && hmlVar.B(djdiVar.ordinal())) || (i & 384) == 256) | ((((i & 112) ^ 48) > 32 && hmlVar.D(fdapVar)) || (i & 48) == 32);
        Object objS2 = hmwVar.S();
        if (z || objS2 == obj) {
            objS2 = new fdae() { // from class: djca
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    fdap fdapVar2 = fdapVar;
                    if (fdapVar2 != null) {
                        fdapVar2.invoke(djdiVar);
                    }
                    return fctx.a;
                }
            };
            hmwVar.af(objS2);
        }
        boolean z2 = fdapVar != null;
        hmwVar.ab();
        ics icsVarC = dli.c(icsVar, ebkVar, null, z2, null, jrwVar, (fdae) objS2, 8);
        hmwVar.ab();
        return icsVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ics q(ics icsVar, final djdm djdmVar, final djdi djdiVar, hml hmlVar, int i) {
        hmlVar.v(1781157691);
        dnk dnkVarA = grb.a(false, 20.0f, 0L, 4);
        boolean zD = d(djdiVar, djdmVar);
        hmlVar.v(1849434622);
        hmw hmwVar = (hmw) hmlVar;
        Object objS = hmwVar.S();
        Object obj = hmk.a;
        if (objS == obj) {
            objS = new ebk();
            hmwVar.af(objS);
        }
        ebk ebkVar = (ebk) objS;
        hmwVar.ab();
        jrw jrwVar = new jrw(0);
        hmlVar.v(-1633490746);
        boolean z = ((((i & 112) ^ 48) > 32 && hmlVar.D(djdmVar)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && hmlVar.B(djdiVar.ordinal())) || (i & 384) == 256);
        Object objS2 = hmwVar.S();
        if (z || objS2 == obj) {
            objS2 = new fdae() { // from class: djbh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    djdmVar.i.invoke(djdiVar);
                    return fctx.a;
                }
            };
            hmwVar.af(objS2);
        }
        hmwVar.ab();
        ics icsVarC = dli.c(icsVar, ebkVar, dnkVarA, zD, null, jrwVar, (fdae) objS2, 8);
        hmwVar.ab();
        return icsVarC;
    }
}
