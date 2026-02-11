package defpackage;

import android.graphics.Point;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djre {
    public static final /* synthetic */ int a = 0;
    private static final hpt b = new hnz(hsi.a, new fdae() { // from class: djqy
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            int i = djre.a;
            return false;
        }
    });
    private static final hpt c = new hnz(hsi.a, new fdae() { // from class: djqz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            int i = djre.a;
            return new kir(0.0f);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final djrl djrlVar, final List list, int i, hml hmlVar, final int i2, final int i3) {
        djrl djrlVar2;
        int i4;
        int i5;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        hml hmlVar2;
        final int i6;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(313803880);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
            djrlVar2 = djrlVar;
        } else {
            djrlVar2 = djrlVar;
            if ((i2 & 6) == 0) {
                i4 = (true != hmlVarC.D(djrlVar2) ? 2 : 4) | i2;
            } else {
                i4 = i2;
            }
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= true != hmlVarC.B(i5) ? 128 : 256;
            }
            if ((i4 & 147) == 146 || !hmlVarC.I()) {
                int i8 = i7 == 0 ? 0 : i5;
                float f = ((kir) hmlVarC.e(c)).a;
                ecj ecjVarG = ecr.g(2.0f);
                ico icoVar = ics.e;
                ixm ixmVarA = edl.a(ecjVarG, ibw.j, hmlVarC, 6);
                iA = djqr.a(hmg.b(hmlVarC));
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
                c(djrlVar2, f, f, 0, hmlVarC, i4 & 14, 8);
                int i9 = i8;
                b((djrl) list.get(0), (djrl) list.get(1), (djrl) list.get(2), (djrl) list.get(3), i9, hmlVarC, (i4 << 6) & 57344, 0);
                hmlVar2 = hmlVarC;
                hmlVar2.n();
                i6 = i9;
            } else {
                hmlVarC.s();
                i6 = i5;
                hmlVar2 = hmlVarC;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djqw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar3 = (hml) obj;
                        ((Integer) obj2).intValue();
                        djrl djrlVar3 = djrlVar;
                        int i10 = i2;
                        djre.a(djrlVar3, list, i6, hmlVar3, hpy.a(i10 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        i5 = i;
        if ((i4 & 147) == 146) {
            if (i7 == 0) {
            }
            float f2 = ((kir) hmlVarC.e(c)).a;
            ecj ecjVarG2 = ecr.g(2.0f);
            ico icoVar2 = ics.e;
            ixm ixmVarA2 = edl.a(ecjVarG2, ibw.j, hmlVarC, 6);
            iA = djqr.a(hmg.b(hmlVarC));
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
                c(djrlVar2, f2, f2, 0, hmlVarC, i4 & 14, 8);
                int i92 = i8;
                b((djrl) list.get(0), (djrl) list.get(1), (djrl) list.get(2), (djrl) list.get(3), i92, hmlVarC, (i4 << 6) & 57344, 0);
                hmlVar2 = hmlVarC;
                hmlVar2.n();
                i6 = i92;
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final djrl djrlVar, final djrl djrlVar2, final djrl djrlVar3, final djrl djrlVar4, int i, hml hmlVar, final int i2, final int i3) {
        djrl djrlVar5;
        int i4;
        int i5;
        int i6;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        int iA2;
        final int i7;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(577700959);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
            djrlVar5 = djrlVar;
        } else {
            djrlVar5 = djrlVar;
            if ((i2 & 6) == 0) {
                i4 = (true != hmlVarC.D(djrlVar5) ? 2 : 4) | i2;
            } else {
                i4 = i2;
            }
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                i4 |= true != hmlVarC.D(djrlVar2) ? 16 : 32;
            }
            if ((i3 & 4) == 0) {
                i4 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    i4 |= true != hmlVarC.D(djrlVar3) ? 128 : 256;
                }
                if ((i3 & 8) != 0) {
                    i4 |= 3072;
                } else {
                    if ((i2 & 3072) == 0) {
                        i4 |= true != hmlVarC.D(djrlVar4) ? 1024 : 2048;
                    }
                    i5 = i3 & 16;
                    if (i5 != 0) {
                        if ((i2 & 24576) == 0) {
                            i6 = i;
                            i4 |= true != hmlVarC.B(i6) ? 8192 : 16384;
                        }
                        if ((i4 & 9363) == 9362 && hmlVarC.I()) {
                            hmlVarC.s();
                            i7 = i6;
                        } else {
                            int i8 = i5 == 0 ? 0 : i6;
                            djrm djrmVarA = djrn.a(((kir) hmlVarC.e(c)).a, 4);
                            float f = djrmVarA.a;
                            float f2 = djrmVarA.b;
                            float f3 = djrmVarA.c;
                            ecj ecjVarG = ecr.g(2.0f);
                            ico icoVar = ics.e;
                            ixm ixmVarA = egk.a(ecjVarG, ibw.m, hmlVarC, 6);
                            iA = djqr.a(hmg.b(hmlVarC));
                            hmwVar = (hmw) hmlVarC;
                            hxi hxiVarAk = hmwVar.ak();
                            int i9 = i4;
                            ics icsVarB = icj.b(hmlVarC, icoVar);
                            int i10 = i8;
                            fdae fdaeVar = jbb.a;
                            hmlVarC.x();
                            if (hmwVar.z) {
                                hmlVarC.z();
                            } else {
                                hmlVarC.j(fdaeVar);
                            }
                            fdat fdatVar2 = jbb.e;
                            hsk.b(hmlVarC, ixmVarA, fdatVar2);
                            fdat fdatVar3 = jbb.d;
                            hsk.b(hmlVarC, hxiVarAk, fdatVar3);
                            fdatVar = jbb.f;
                            if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                                Integer numValueOf = Integer.valueOf(iA);
                                hmwVar.af(numValueOf);
                                hmlVarC.h(numValueOf, fdatVar);
                            }
                            fdat fdatVar4 = jbb.c;
                            hsk.b(hmlVarC, icsVarB, fdatVar4);
                            c(djrlVar5, f2, f3, 0, hmlVarC, i9 & 14, 8);
                            ixm ixmVarA2 = edl.a(ecr.g(2.0f), ibw.j, hmlVarC, 6);
                            iA2 = djqr.a(hmg.b(hmlVarC));
                            hxi hxiVarAk2 = hmwVar.ak();
                            ics icsVarB2 = icj.b(hmlVarC, icoVar);
                            hmlVarC.x();
                            if (hmwVar.z) {
                                hmlVarC.z();
                            } else {
                                hmlVarC.j(fdaeVar);
                            }
                            hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                            hsk.b(hmlVarC, hxiVarAk2, fdatVar3);
                            if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                                Integer numValueOf2 = Integer.valueOf(iA2);
                                hmwVar.af(numValueOf2);
                                hmlVarC.h(numValueOf2, fdatVar);
                            }
                            hsk.b(hmlVarC, icsVarB2, fdatVar4);
                            int i11 = i9 >> 3;
                            c(djrlVar2, f, f, 0, hmlVarC, i11 & 14, 8);
                            c(djrlVar3, f, f, 0, hmlVarC, (i9 >> 6) & 14, 8);
                            c(djrlVar4, f, f, i10, hmlVarC, ((i9 >> 9) & 14) | (i11 & 7168), 0);
                            hmlVarC.n();
                            hmlVarC.n();
                            i7 = i10;
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: djqv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    hml hmlVar2 = (hml) obj;
                                    ((Integer) obj2).intValue();
                                    djrl djrlVar6 = djrlVar;
                                    djrl djrlVar7 = djrlVar2;
                                    djrl djrlVar8 = djrlVar3;
                                    int i12 = i2;
                                    djre.b(djrlVar6, djrlVar7, djrlVar8, djrlVar4, i7, hmlVar2, hpy.a(i12 | 1), i3);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i4 |= 24576;
                    i6 = i;
                    if ((i4 & 9363) == 9362) {
                        if (i5 == 0) {
                        }
                        djrm djrmVarA2 = djrn.a(((kir) hmlVarC.e(c)).a, 4);
                        float f4 = djrmVarA2.a;
                        float f22 = djrmVarA2.b;
                        float f32 = djrmVarA2.c;
                        ecj ecjVarG2 = ecr.g(2.0f);
                        ico icoVar2 = ics.e;
                        ixm ixmVarA3 = egk.a(ecjVarG2, ibw.m, hmlVarC, 6);
                        iA = djqr.a(hmg.b(hmlVarC));
                        hmwVar = (hmw) hmlVarC;
                        hxi hxiVarAk3 = hmwVar.ak();
                        int i92 = i4;
                        ics icsVarB3 = icj.b(hmlVarC, icoVar2);
                        int i102 = i8;
                        fdae fdaeVar2 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        fdat fdatVar22 = jbb.e;
                        hsk.b(hmlVarC, ixmVarA3, fdatVar22);
                        fdat fdatVar32 = jbb.d;
                        hsk.b(hmlVarC, hxiVarAk3, fdatVar32);
                        fdatVar = jbb.f;
                        if (!hmwVar.z) {
                            Integer numValueOf3 = Integer.valueOf(iA);
                            hmwVar.af(numValueOf3);
                            hmlVarC.h(numValueOf3, fdatVar);
                            fdat fdatVar42 = jbb.c;
                            hsk.b(hmlVarC, icsVarB3, fdatVar42);
                            c(djrlVar5, f22, f32, 0, hmlVarC, i92 & 14, 8);
                            ixm ixmVarA22 = edl.a(ecr.g(2.0f), ibw.j, hmlVarC, 6);
                            iA2 = djqr.a(hmg.b(hmlVarC));
                            hxi hxiVarAk22 = hmwVar.ak();
                            ics icsVarB22 = icj.b(hmlVarC, icoVar2);
                            hmlVarC.x();
                            if (hmwVar.z) {
                            }
                            hsk.b(hmlVarC, ixmVarA22, fdatVar22);
                            hsk.b(hmlVarC, hxiVarAk22, fdatVar32);
                            if (!hmwVar.z) {
                                Integer numValueOf22 = Integer.valueOf(iA2);
                                hmwVar.af(numValueOf22);
                                hmlVarC.h(numValueOf22, fdatVar);
                                hsk.b(hmlVarC, icsVarB22, fdatVar42);
                                int i112 = i92 >> 3;
                                c(djrlVar2, f4, f4, 0, hmlVarC, i112 & 14, 8);
                                c(djrlVar3, f4, f4, 0, hmlVarC, (i92 >> 6) & 14, 8);
                                c(djrlVar4, f4, f4, i102, hmlVarC, ((i92 >> 9) & 14) | (i112 & 7168), 0);
                                hmlVarC.n();
                                hmlVarC.n();
                                i7 = i102;
                            }
                        }
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                i5 = i3 & 16;
                if (i5 != 0) {
                }
                i6 = i;
                if ((i4 & 9363) == 9362) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            if ((i3 & 8) != 0) {
            }
            i5 = i3 & 16;
            if (i5 != 0) {
            }
            i6 = i;
            if ((i4 & 9363) == 9362) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        if ((i3 & 4) == 0) {
        }
        if ((i3 & 8) != 0) {
        }
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        i6 = i;
        if ((i4 & 9363) == 9362) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final djrl djrlVar, final float f, final float f2, int i, hml hmlVar, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        hmw hmwVar;
        Object objS;
        int iA;
        fdat fdatVar;
        int i7;
        final int i8;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(984424577);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(djrlVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.A(f2) ? 128 : 256;
        }
        int i9 = i3 & 8;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= true != hmlVarC.B(i5) ? 1024 : 2048;
            }
            if ((i4 & 1171) == 1170 || !hmlVarC.I()) {
                if (i9 != 0) {
                    i5 = 0;
                }
                ico icoVar = ics.e;
                ics icsVarA = dihi.a(egq.e(egq.o(icoVar, f), f2), djrlVar.d(), true);
                Uri uriA = djrlVar.a();
                hmlVarC.v(5004770);
                i6 = i4 & 14;
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (i6 != 4 || objS == hmk.a) {
                    objS = new djrd(djrlVar);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                ics icsVarA2 = itf.a(icsVarA, uriA, (PointerInputEventHandler) objS);
                iby ibyVar = ibw.a;
                ixm ixmVarA = ecz.a(ibyVar, false);
                iA = djqr.a(hmg.b(hmlVarC));
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarA2);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                fdat fdatVar2 = jbb.e;
                hsk.b(hmlVarC, ixmVarA, fdatVar2);
                fdat fdatVar3 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar3);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                edf edfVar = edf.a;
                kio kioVar = (kio) hmlVarC.e(jmh.e);
                i7 = i5;
                Point pointA = djtt.a(djrlVar.c(), djrlVar.b(), new Point(kioVar.ep(f), kioVar.ep(f2)));
                hmw hmwVar2 = hmwVar;
                djrv.a(djrlVar.a(), null, edfVar.b(icoVar), null, null, null, iuz.a, null, 0.0f, pointA == null ? Integer.valueOf(pointA.x) : null, pointA == null ? Integer.valueOf(pointA.y) : null, null, null, null, null, rok.d, hmlVarC, 12582960, 100663296, 255864);
                hmlVarC = hmlVarC;
                hmlVarC.v(-1220720522);
                if (djrlVar instanceof djrp) {
                    dlrc.d(edfVar, new dlre(((djrp) djrlVar).a, null), edfVar.b(icoVar), hmlVarC, 6);
                }
                hmwVar2.ab();
                hmlVarC.v(-1220709228);
                if (i7 <= 0) {
                    ics icsVarB2 = edfVar.b(icoVar);
                    long j = glz.a(hmlVarC).C;
                    ics icsVarA3 = dkl.a(icsVarB2, ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.5f, ije.f(j)), ikj.a);
                    ixm ixmVarA2 = ecz.a(ibyVar, false);
                    int iA2 = djqr.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar2.ak();
                    ics icsVarB3 = icj.b(hmlVarC, icsVarA3);
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar3);
                    if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf2 = Integer.valueOf(iA2);
                        hmwVar2.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB3, fdatVar4);
                    i8 = i7;
                    hmwVar2 = hmwVar2;
                    dthx.b(a.g(i8, "+"), edfVar.a(icoVar, ibw.e), ije.d, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, glz.d(hmlVarC).e, hmlVarC, 384, 0, 65528);
                    hmlVarC = hmlVarC;
                    hmlVarC.n();
                } else {
                    i8 = i7;
                }
                hmwVar2.ab();
                dkew.b(edfVar, ((Boolean) hmlVarC.e(b)).booleanValue(), null, hmlVarC, 6, 2);
                hmlVarC.n();
            } else {
                hmlVarC.s();
                i8 = i5;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djqt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar2 = (hml) obj;
                        ((Integer) obj2).intValue();
                        djrl djrlVar2 = djrlVar;
                        float f3 = f;
                        int i10 = i2;
                        djre.c(djrlVar2, f3, f2, i8, hmlVar2, hpy.a(i10 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 3072;
        i5 = i;
        if ((i4 & 1171) == 1170) {
            if (i9 != 0) {
            }
            ico icoVar2 = ics.e;
            ics icsVarA4 = dihi.a(egq.e(egq.o(icoVar2, f), f2), djrlVar.d(), true);
            Uri uriA2 = djrlVar.a();
            hmlVarC.v(5004770);
            i6 = i4 & 14;
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            if (i6 != 4) {
                objS = new djrd(djrlVar);
                hmwVar.af(objS);
                hmwVar.ab();
                ics icsVarA22 = itf.a(icsVarA4, uriA2, (PointerInputEventHandler) objS);
                iby ibyVar2 = ibw.a;
                ixm ixmVarA3 = ecz.a(ibyVar2, false);
                iA = djqr.a(hmg.b(hmlVarC));
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB4 = icj.b(hmlVarC, icsVarA22);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar22 = jbb.e;
                hsk.b(hmlVarC, ixmVarA3, fdatVar22);
                fdat fdatVar32 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk3, fdatVar32);
                fdatVar = jbb.f;
                if (!hmwVar.z) {
                    Integer numValueOf3 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar);
                    fdat fdatVar42 = jbb.c;
                    hsk.b(hmlVarC, icsVarB4, fdatVar42);
                    edf edfVar2 = edf.a;
                    kio kioVar2 = (kio) hmlVarC.e(jmh.e);
                    i7 = i5;
                    Point pointA2 = djtt.a(djrlVar.c(), djrlVar.b(), new Point(kioVar2.ep(f), kioVar2.ep(f2)));
                    if (pointA2 == null) {
                    }
                    hmw hmwVar22 = hmwVar;
                    djrv.a(djrlVar.a(), null, edfVar2.b(icoVar2), null, null, null, iuz.a, null, 0.0f, pointA2 == null ? Integer.valueOf(pointA2.x) : null, pointA2 == null ? Integer.valueOf(pointA2.y) : null, null, null, null, null, rok.d, hmlVarC, 12582960, 100663296, 255864);
                    hmlVarC = hmlVarC;
                    hmlVarC.v(-1220720522);
                    if (djrlVar instanceof djrp) {
                    }
                    hmwVar22.ab();
                    hmlVarC.v(-1220709228);
                    if (i7 <= 0) {
                    }
                    hmwVar22.ab();
                    dkew.b(edfVar2, ((Boolean) hmlVarC.e(b)).booleanValue(), null, hmlVarC, 6, 2);
                    hmlVarC.n();
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(djrl djrlVar, djrl djrlVar2, djrl djrlVar3, hml hmlVar, final int i) {
        int i2;
        float f;
        int iA;
        final djrl djrlVar4;
        final djrl djrlVar5;
        final djrl djrlVar6;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1528152989);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(djrlVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(djrlVar2) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(djrlVar3) ? 128 : 256;
        }
        int i4 = i2;
        if ((i4 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            djrlVar4 = djrlVar;
            djrlVar6 = djrlVar3;
            djrlVar5 = djrlVar2;
        } else {
            djrm djrmVarA = djrn.a(((kir) hmlVarC.e(c)).a, 3);
            float f2 = djrmVarA.a;
            float f3 = djrmVarA.b;
            float f4 = djrmVarA.c;
            ecj ecjVarG = ecr.g(2.0f);
            ico icoVar = ics.e;
            ixm ixmVarA = egk.a(ecjVarG, ibw.m, hmlVarC, 6);
            int iA2 = djqr.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icoVar);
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
            if (hmwVar.z) {
                f = f4;
            } else {
                f = f4;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                c(djrlVar, f3, f, 0, hmlVarC, i4 & 14, 8);
                ixm ixmVarA2 = edl.a(ecr.g(2.0f), ibw.j, hmlVarC, 6);
                iA = djqr.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icoVar);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar3);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar4);
                djrlVar4 = djrlVar;
                c(djrlVar2, f2, f2, 0, hmlVarC, (i4 >> 3) & 14, 8);
                djrlVar5 = djrlVar2;
                djrlVar6 = djrlVar3;
                c(djrlVar6, f2, f2, 0, hmlVarC, (i4 >> 6) & 14, 8);
                hmlVarC.n();
                hmlVarC.n();
            }
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            c(djrlVar, f3, f, 0, hmlVarC, i4 & 14, 8);
            ixm ixmVarA22 = edl.a(ecr.g(2.0f), ibw.j, hmlVarC, 6);
            iA = djqr.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar.ak();
            ics icsVarB22 = icj.b(hmlVarC, icoVar);
            hmlVarC.x();
            if (hmwVar.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar.z) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar3);
                hsk.b(hmlVarC, icsVarB22, fdatVar42);
                djrlVar4 = djrlVar;
                c(djrlVar2, f2, f2, 0, hmlVarC, (i4 >> 3) & 14, 8);
                djrlVar5 = djrlVar2;
                djrlVar6 = djrlVar3;
                c(djrlVar6, f2, f2, 0, hmlVarC, (i4 >> 6) & 14, 8);
                hmlVarC.n();
                hmlVarC.n();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djqu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djrl djrlVar7 = djrlVar4;
                    int i5 = i;
                    djrl djrlVar8 = djrlVar5;
                    int iA3 = hpy.a(i5 | 1);
                    djre.d(djrlVar7, djrlVar8, djrlVar6, (hml) obj, iA3);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final djrl djrlVar, djrl djrlVar2, hml hmlVar, final int i) {
        int i2;
        final djrl djrlVar3;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1130707910);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(djrlVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(djrlVar2) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            djrlVar3 = djrlVar2;
        } else {
            float f = ((kir) hmlVarC.e(c)).a - 2.0f;
            ecj ecjVarG = ecr.g(2.0f);
            ico icoVar = ics.e;
            ixm ixmVarA = egk.a(ecjVarG, ibw.m, hmlVarC, 6);
            int iA = djqr.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icoVar);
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
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            float f2 = f / 2.0f;
            hsk.b(hmlVarC, icsVarB, jbb.c);
            c(djrlVar, f2, f2, 0, hmlVarC, i2 & 14, 8);
            djrlVar3 = djrlVar2;
            c(djrlVar3, f2, f2, 0, hmlVarC, (i2 >> 3) & 14, 8);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djqs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    djrl djrlVar4 = djrlVar;
                    int iA2 = hpy.a(i4 | 1);
                    djre.e(djrlVar4, djrlVar3, (hml) obj, iA2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final djrj djrjVar, final eve eveVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(956690205);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(djrjVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(eveVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            hmlVarC.v(5004770);
            int i4 = i2 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 4 || objS == hmk.a) {
                objS = new djra(djrjVar, null);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.g(djrjVar, (fdat) objS, hmlVarC);
            hnj.b(new hpu[]{b.c(Boolean.valueOf(djrjVar.c)), c.c(new kir(dkkg.c(0.0f, djrjVar.b.a, false, hmlVarC, 5) * 0.9f))}, hxe.d(-1347808291, new djrb(eveVar, djrjVar), hmlVarC), hmlVarC, 56);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djqx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i5 = i;
                    djrj djrjVar2 = djrjVar;
                    int iA = hpy.a(i5 | 1);
                    djre.f(djrjVar2, eveVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }
}
