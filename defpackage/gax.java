package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gax {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, gaq gaqVar, dky dkyVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVarE;
        gal galVar2;
        gaq gaqVarD;
        int i5;
        dky dkyVar2;
        int i6;
        hml hmlVar2;
        final boolean z2;
        final ics icsVar3;
        final ikp ikpVar2;
        final gaq gaqVar2;
        final dky dkyVar3;
        final gal galVar3;
        final egc egcVar2;
        hpx hpxVarL;
        boolean z3;
        gal galVarA;
        egc egcVar3;
        ikp ikpVar3;
        dky dkyVar4;
        boolean z4;
        int i7;
        long j;
        long j2;
        long j3;
        gal galVar4;
        long j4;
        ebk ebkVar;
        ikp ikpVar4;
        deb debVar;
        int i8 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1310015664);
        if (i8 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z5 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i10 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVarE = ikpVar;
                    if (hmlVarC.D(ikpVarE)) {
                        i10 = 2048;
                    }
                } else {
                    ikpVarE = ikpVar;
                }
                i3 |= i10;
            } else {
                ikpVarE = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i11 = 8192;
                if ((i2 & 16) == 0) {
                    galVar2 = galVar;
                    if (hmlVarC.D(galVar2)) {
                        i11 = 16384;
                    }
                } else {
                    galVar2 = galVar;
                }
                i3 |= i11;
            } else {
                galVar2 = galVar;
            }
            if ((i & 196608) != 0) {
                int i12 = 65536;
                gaqVarD = gaqVar;
                if ((i2 & 32) == 0 && hmlVarC.D(gaqVarD)) {
                    i12 = 131072;
                }
                i3 |= i12;
            } else {
                gaqVarD = gaqVar;
            }
            i5 = i2 & 64;
            if (i5 == 0) {
                i3 |= 1572864;
                dkyVar2 = dkyVar;
            } else {
                dkyVar2 = dkyVar;
                if ((i & 1572864) == 0) {
                    i3 |= true != hmlVarC.D(dkyVar2) ? 524288 : 1048576;
                }
            }
            i6 = i2 & 128;
            if (i6 == 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i3 |= true != hmlVarC.D(egcVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
            }
            if ((i2 & 256) == 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                i3 |= true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
            }
            if ((805306368 & i) == 0) {
                i3 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
            }
            if (hmlVarC.J((306783379 & i3) == 306783378, i3 & 1)) {
                hmlVar2 = hmlVarC;
                hmlVar2.s();
                z2 = z;
                icsVar3 = icsVar2;
                ikpVar2 = ikpVarE;
                gaqVar2 = gaqVarD;
                dkyVar3 = dkyVar2;
                galVar3 = galVar2;
                egcVar2 = egcVar;
            } else {
                int i13 = i2 & 32;
                int i14 = i2 & 16;
                int i15 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    ics icsVar4 = i9 != 0 ? ics.e : icsVar2;
                    z3 = true;
                    boolean z6 = (!z5) | z;
                    if (i15 != 0) {
                        i3 &= -7169;
                        egc egcVar4 = gam.a;
                        ikpVarE = gsc.e(7, hmlVarC);
                    }
                    if (i14 != 0) {
                        egc egcVar5 = gam.a;
                        galVarA = gam.a(glz.a(hmlVarC));
                        i3 &= -57345;
                    } else {
                        galVarA = galVar2;
                    }
                    if (i13 != 0) {
                        egc egcVar6 = gam.a;
                        gaqVarD = gam.d(0.0f, 0.0f, 0.0f, 0.0f, 31);
                        i3 &= -458753;
                    }
                    if (i5 != 0) {
                        dkyVar2 = null;
                    }
                    if (i6 != 0) {
                        egc egcVar7 = gam.a;
                        egcVar3 = gam.a;
                    } else {
                        egcVar3 = egcVar;
                    }
                    ikpVar3 = ikpVarE;
                    dkyVar4 = dkyVar2;
                    z4 = z6;
                    icsVar2 = icsVar4;
                } else {
                    hmlVarC.s();
                    if (i15 != 0) {
                        i3 &= -7169;
                    }
                    if (i14 != 0) {
                        i3 &= -57345;
                    }
                    if (i13 != 0) {
                        i3 &= -458753;
                    }
                    egcVar3 = egcVar;
                    dkyVar4 = dkyVar2;
                    galVarA = galVar2;
                    z3 = true;
                    z4 = z;
                    ikpVar3 = ikpVarE;
                }
                hmlVarC.l();
                hmlVarC.v(1691737195);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                Object obj = hmk.a;
                if (objS == obj) {
                    objS = new ebk();
                    hmwVar.af(objS);
                }
                ebk ebkVar2 = (ebk) objS;
                hmwVar.ab();
                if (z4) {
                    i7 = i3;
                    j = galVarA.a;
                } else {
                    i7 = i3;
                    j = galVarA.c;
                }
                if (z4) {
                    j2 = j;
                    j3 = galVarA.b;
                } else {
                    j2 = j;
                    j3 = galVarA.d;
                }
                if (gaqVarD == null) {
                    galVar4 = galVarA;
                    hmlVarC.v(1691920838);
                    hmwVar.ab();
                    j4 = j3;
                    ebkVar = ebkVar2;
                    ikpVar4 = ikpVar3;
                    debVar = null;
                } else {
                    galVar4 = galVarA;
                    hmlVarC.v(-499611237);
                    int i16 = i7 >> 6;
                    int i17 = i7 >> 9;
                    Object objS2 = hmwVar.S();
                    if (objS2 == obj) {
                        objS2 = new iac();
                        hmwVar.af(objS2);
                    }
                    int i18 = (i16 & 14) | (i17 & 896);
                    iac iacVar = (iac) objS2;
                    boolean zD = hmlVarC.D(ebkVar2);
                    Object objS3 = hmwVar.S();
                    if (zD || objS3 == obj) {
                        objS3 = new gao(ebkVar2, iacVar, null);
                        hmwVar.af(objS3);
                    }
                    hob.g(ebkVar2, (fdat) objS3, hmlVarC);
                    ebj ebjVar = (ebj) fcva.T(iacVar);
                    float f = !z4 ? 0.0f : ebjVar instanceof ebm ? gaqVarD.b : ebjVar instanceof ebh ? gaqVarD.d : ebjVar instanceof ebc ? gaqVarD.c : gaqVarD.a;
                    Object objS4 = hmwVar.S();
                    if (objS4 == obj) {
                        ebkVar = ebkVar2;
                        ikpVar4 = ikpVar3;
                        j4 = j3;
                        objS4 = new ddp(new kir(f), diu.c, null, 12);
                        hmwVar.af(objS4);
                    } else {
                        j4 = j3;
                        ebkVar = ebkVar2;
                        ikpVar4 = ikpVar3;
                    }
                    ddp ddpVar = (ddp) objS4;
                    kir kirVar = new kir(f);
                    boolean zF = hmlVarC.F(ddpVar) | hmlVarC.A(f) | (((((i18 & 14) ^ 6) <= 4 || !hmlVarC.E(z4)) && (i18 & 6) != 4) ? false : z3) | (((((i18 & 896) ^ 384) <= 256 || !hmlVarC.D(gaqVarD)) && (i18 & 384) != 256) ? false : z3) | hmlVarC.F(ebjVar);
                    Object objS5 = hmwVar.S();
                    if (zF || objS5 == obj) {
                        objS5 = new gap(ddpVar, f, z4, gaqVarD, ebjVar, null);
                        hmwVar.af(objS5);
                    }
                    hob.g(kirVar, (fdat) objS5, hmlVarC);
                    debVar = ddpVar.a;
                    hmwVar.ab();
                }
                float f2 = debVar != null ? ((kir) debVar.a()).a : 0.0f;
                Object objS6 = hmwVar.S();
                if (objS6 == obj) {
                    objS6 = new fdap() { // from class: gas
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            jtk.q((jto) obj2, 0);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS6);
                }
                long j5 = j4;
                ikp ikpVar5 = ikpVar4;
                long j6 = j2;
                ebk ebkVar3 = ebkVar;
                hmlVar2 = hmlVarC;
                gvk.e(fdaeVar, jsh.c(icsVar2, false, (fdap) objS6), z4, ikpVar5, j6, j5, f2, dkyVar4, ebkVar3, hxe.d(-535639973, new gaw(j5, egcVar3, fdauVar), hmlVarC), hmlVar2, 64);
                icsVar3 = icsVar2;
                gaqVar2 = gaqVarD;
                ikpVar2 = ikpVar5;
                dkyVar3 = dkyVar4;
                galVar3 = galVar4;
                egcVar2 = egcVar3;
                z2 = z4;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gat
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        fdae fdaeVar2 = fdaeVar;
                        ics icsVar5 = icsVar3;
                        boolean z7 = z2;
                        ikp ikpVar6 = ikpVar2;
                        gal galVar5 = galVar3;
                        gaq gaqVar3 = gaqVar2;
                        dky dkyVar5 = dkyVar3;
                        egc egcVar8 = egcVar2;
                        gax.a(fdaeVar2, icsVar5, z7, ikpVar6, galVar5, gaqVar3, dkyVar5, egcVar8, fdauVar, (hml) obj2, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((i & 196608) != 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        i6 = i2 & 128;
        if (i6 == 0) {
        }
        if ((i2 & 256) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if (hmlVarC.J((306783379 & i3) == 306783378, i3 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVarE;
        gal galVarB;
        int i5;
        egc egcVar2;
        int i6;
        hml hmlVar2;
        final boolean z2;
        final ics icsVar3;
        final ikp ikpVar2;
        final gal galVar2;
        final egc egcVar3;
        hpx hpxVarL;
        ics icsVar4;
        egc egcVar4;
        ikp ikpVar3;
        boolean z3 = z;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1061374109);
        if (i7 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z3) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i9 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVarE = ikpVar;
                    if (hmlVarC.D(ikpVarE)) {
                        i9 = 2048;
                    }
                } else {
                    ikpVarE = ikpVar;
                }
                i3 |= i9;
            } else {
                ikpVarE = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i10 = 8192;
                if ((i2 & 16) == 0) {
                    galVarB = galVar;
                    if (hmlVarC.D(galVarB)) {
                        i10 = 16384;
                    }
                } else {
                    galVarB = galVar;
                }
                i3 |= i10;
            } else {
                galVarB = galVar;
            }
            if ((i2 & 32) == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= true != hmlVarC.D(null) ? 65536 : 131072;
            }
            if ((i2 & 64) == 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i3 |= true != hmlVarC.D(null) ? 524288 : 1048576;
            }
            i5 = i2 & 128;
            if (i5 != 0) {
                if ((12582912 & i) == 0) {
                    egcVar2 = egcVar;
                    i3 |= true != hmlVarC.D(egcVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i6 = i3 | 100663296;
                if ((805306368 & i) == 0) {
                    i6 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                }
                if (hmlVarC.J((306783379 & i6) != 306783378, i6 & 1)) {
                    int i11 = i2 & 16;
                    int i12 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) == 0 || hmlVarC.G()) {
                        ics icsVar5 = i8 != 0 ? ics.e : icsVar2;
                        z3 |= !z4;
                        if (i12 != 0) {
                            i6 &= -7169;
                            egc egcVar5 = gam.a;
                            ikpVarE = gsc.e(7, hmlVarC);
                        }
                        if (i11 != 0) {
                            egc egcVar6 = gam.a;
                            i6 &= -57345;
                            galVarB = gam.b(glz.a(hmlVarC));
                        }
                        if (i5 != 0) {
                            egc egcVar7 = gam.a;
                            egcVar4 = gam.b;
                            icsVar4 = icsVar5;
                            ikpVar3 = ikpVarE;
                            gal galVar3 = galVarB;
                            boolean z5 = z3;
                            hmlVarC.l();
                            hmlVar2 = hmlVarC;
                            a(fdaeVar2, icsVar4, z5, ikpVar3, galVar3, null, null, egcVar4, fdauVar, hmlVar2, i6 & 2147483646, 0);
                            icsVar3 = icsVar4;
                            z2 = z5;
                            ikpVar2 = ikpVar3;
                            galVar2 = galVar3;
                            egcVar3 = egcVar4;
                        } else {
                            icsVar4 = icsVar5;
                        }
                    } else {
                        hmlVarC.s();
                        if (i12 != 0) {
                            i6 &= -7169;
                        }
                        if (i11 != 0) {
                            i6 &= -57345;
                        }
                        icsVar4 = icsVar2;
                    }
                    ikpVar3 = ikpVarE;
                    egcVar4 = egcVar2;
                    gal galVar32 = galVarB;
                    boolean z52 = z3;
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    a(fdaeVar2, icsVar4, z52, ikpVar3, galVar32, null, null, egcVar4, fdauVar, hmlVar2, i6 & 2147483646, 0);
                    icsVar3 = icsVar4;
                    z2 = z52;
                    ikpVar2 = ikpVar3;
                    galVar2 = galVar32;
                    egcVar3 = egcVar4;
                } else {
                    hmlVar2 = hmlVarC;
                    hmlVar2.s();
                    z2 = z3;
                    icsVar3 = icsVar2;
                    ikpVar2 = ikpVarE;
                    galVar2 = galVarB;
                    egcVar3 = egcVar2;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: gau
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar6 = icsVar3;
                            boolean z6 = z2;
                            ikp ikpVar4 = ikpVar2;
                            gal galVar4 = galVar2;
                            egc egcVar8 = egcVar3;
                            gax.b(fdaeVar3, icsVar6, z6, ikpVar4, galVar4, egcVar8, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 12582912;
            egcVar2 = egcVar;
            i6 = i3 | 100663296;
            if ((805306368 & i) == 0) {
            }
            if (hmlVarC.J((306783379 & i6) != 306783378, i6 & 1)) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if ((i2 & 64) == 0) {
        }
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        egcVar2 = egcVar;
        i6 = i3 | 100663296;
        if ((805306368 & i) == 0) {
        }
        if (hmlVarC.J((306783379 & i6) != 306783378, i6 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final fdae fdaeVar, final ics icsVar, boolean z, final ikp ikpVar, gal galVar, final dky dkyVar, final egc egcVar, final fdau fdauVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        final boolean z2;
        final gal galVar2;
        gal galVar3;
        boolean z3;
        hml hmlVarC = hmlVar.c(399974542);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
            i4 |= true != hmlVarC.D(dkyVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i4 |= true != hmlVarC.D(egcVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i5 = i4 | 100663296;
        if ((805306368 & i) == 0) {
            i5 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if (hmlVarC.J((306783379 & i5) != 306783378, i5 & 1)) {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                egc egcVar2 = gam.a;
                gda gdaVarA = glz.a(hmlVarC);
                gal galVar4 = gdaVarA.L;
                if (galVar4 == null) {
                    long j = ije.g;
                    long jF = gdd.f(gdaVarA, 19);
                    long jF2 = gdd.f(gdaVarA, 19);
                    galVar3 = new gal(j, jF, j, ijg.f(ije.d(jF2), ije.c(jF2), ije.b(jF2), 0.38f, ije.f(jF2)));
                    gdaVarA.L = galVar3;
                } else {
                    galVar3 = galVar4;
                }
                z3 = true;
            } else {
                hmlVarC.s();
                z3 = z;
                galVar3 = galVar;
            }
            hmlVarC.l();
            hmlVar2 = hmlVarC;
            a(fdaeVar, icsVar, z3, ikpVar, galVar3, null, dkyVar, egcVar, fdauVar, hmlVar2, i5 & 2147426302, 0);
            z2 = z3;
            galVar2 = galVar3;
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
            z2 = z;
            galVar2 = galVar;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gar
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdae fdaeVar2 = fdaeVar;
                    ics icsVar2 = icsVar;
                    boolean z4 = z2;
                    ikp ikpVar2 = ikpVar;
                    gal galVar5 = galVar2;
                    dky dkyVar2 = dkyVar;
                    egc egcVar3 = egcVar;
                    gax.c(fdaeVar2, icsVar2, z4, ikpVar2, galVar5, dkyVar2, egcVar3, fdauVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
