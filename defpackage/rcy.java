package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rcy {
    static final /* synthetic */ fdeh[] a;
    public static final jtn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(rcy.class, "displayedDrawable", "getDisplayedDrawable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/runtime/MutableState;", 1);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar};
        b = new jtn("DisplayedDrawable");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final Object obj, final String str, ics icsVar, iby ibyVar, iva ivaVar, float f, rdf rdfVar, rdf rdfVar2, fdap fdapVar, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        ics icsVar2;
        int i4;
        iby ibyVar2;
        int i5;
        iva ivaVar2;
        int i6;
        float f2;
        int i7;
        rdf rdfVar3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        rdf rdfVar4;
        fdap fdapVar2;
        Context context;
        boolean zD;
        hmw hmwVar;
        Object objS;
        rbv rbvVar;
        boolean zD2;
        Object objS2;
        rbr rbrVar;
        rbr rbrVarA;
        rbr rbrVarA2;
        hml hmlVar2;
        final rdf rdfVar5;
        final fdap fdapVar3;
        final ics icsVar3;
        final iby ibyVar3;
        final iva ivaVar3;
        final rdf rdfVar6;
        final float f3;
        hpx hpxVarL;
        int i14 = i2 & 1;
        hml hmlVarC = hmlVar.c(-496196496);
        if (i14 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(obj) ? 2 : 4) | i;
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
        int i15 = i2 & 4;
        if (i15 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    ibyVar2 = ibyVar;
                    i3 |= true != hmlVarC.D(ibyVar2) ? 1024 : 2048;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        ivaVar2 = ivaVar;
                        i3 |= true != hmlVarC.D(ivaVar2) ? 8192 : 16384;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                        f2 = f;
                    } else {
                        f2 = f;
                        if ((i & 196608) == 0) {
                            i3 |= true != hmlVarC.A(f2) ? 65536 : 131072;
                        }
                    }
                    if ((i2 & 64) == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= true != hmlVarC.D(null) ? 524288 : 1048576;
                    }
                    i7 = i2 & 128;
                    if (i7 == 0) {
                        i3 |= 12582912;
                        rdfVar3 = rdfVar;
                    } else if ((12582912 & i) == 0) {
                        rdfVar3 = rdfVar;
                        i8 = i7;
                        i3 |= true != hmlVarC.D(rdfVar3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                        i9 = i2 & 256;
                        if (i9 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            i10 = i9;
                            i3 |= true != hmlVarC.D(rdfVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            i11 = i2 & 512;
                            if (i11 != 0) {
                                if ((i & 805306368) == 0) {
                                    i12 = i11;
                                    i13 = i3 | (true != hmlVarC.F(fdapVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912);
                                }
                                if ((i13 & 306783379) == 306783378 && hmlVarC.I()) {
                                    hmlVarC.s();
                                    rdfVar5 = rdfVar2;
                                    hmlVar2 = hmlVarC;
                                    icsVar3 = icsVar2;
                                    ibyVar3 = ibyVar2;
                                    ivaVar3 = ivaVar2;
                                    rdfVar6 = rdfVar3;
                                    f3 = f2;
                                    fdapVar3 = fdapVar;
                                } else {
                                    if (i15 != 0) {
                                        icsVar2 = ics.e;
                                    }
                                    if (i4 != 0) {
                                        ibyVar2 = ibw.e;
                                    }
                                    if (i5 != 0) {
                                        ivaVar2 = iuz.b;
                                    }
                                    if (i6 != 0) {
                                        f2 = 1.0f;
                                    }
                                    if (i8 != 0) {
                                        rdfVar3 = null;
                                    }
                                    rdfVar4 = i10 == 0 ? null : rdfVar2;
                                    if (i12 == 0) {
                                        hmlVarC.v(1849434622);
                                        hmw hmwVar2 = (hmw) hmlVarC;
                                        Object objS3 = hmwVar2.S();
                                        if (objS3 == hmk.a) {
                                            objS3 = new fdap() { // from class: rcn
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj2) {
                                                    rbr rbrVar2 = (rbr) obj2;
                                                    jtn jtnVar = rcy.b;
                                                    rbrVar2.getClass();
                                                    return rbrVar2;
                                                }
                                            };
                                            hmwVar2.af(objS3);
                                        }
                                        fdapVar2 = (fdap) objS3;
                                        hmwVar2.ab();
                                    } else {
                                        fdapVar2 = fdapVar;
                                    }
                                    hmlVarC.v(-103437801);
                                    context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                                    hmlVarC.v(5004770);
                                    zD = hmlVarC.D(context);
                                    hmwVar = (hmw) hmlVarC;
                                    objS = hmwVar.S();
                                    if (!zD || objS == hmk.a) {
                                        objS = raw.c(context);
                                        objS.getClass();
                                        hmwVar.af(objS);
                                    }
                                    rbvVar = (rbv) objS;
                                    hmwVar.ab();
                                    hmwVar.ab();
                                    rbvVar.getClass();
                                    hmlVarC.v(-103430078);
                                    hmlVarC.v(-103432306);
                                    int i16 = i13 >> 3;
                                    float f4 = f2;
                                    hmlVarC.v(1761561633);
                                    hmlVarC.v(-1224400529);
                                    int i17 = (i13 & 14) | ((i13 >> 21) & 896) | (i16 & 7168);
                                    zD2 = hmlVarC.D(obj) | hmlVarC.D(rbvVar) | ((((i17 & 896) ^ 384) <= 256 && hmlVarC.D(fdapVar2)) || (i17 & 384) == 256) | ((((i17 & 7168) ^ 3072) > 2048 && hmlVarC.D(ivaVar2)) || (i17 & 3072) == 2048);
                                    objS2 = hmwVar.S();
                                    if (zD2 || objS2 == hmk.a) {
                                        rbr rbrVarH = rbvVar.h(obj);
                                        if (!fdbq.f(ivaVar2, iuz.a)) {
                                            rbrVarH = (rbr) rbrVarH.L();
                                        } else if (fdbq.f(ivaVar2, iuz.e) || fdbq.f(ivaVar2, iuz.b)) {
                                            rbrVarH = (rbr) rbrVarH.M();
                                        }
                                        objS2 = (rbr) fdapVar2.invoke(rbrVarH);
                                        hmwVar.af(objS2);
                                    }
                                    rbrVar = (rbr) objS2;
                                    hmwVar.ab();
                                    hmwVar.ab();
                                    hmlVarC.v(-103431849);
                                    if (rdfVar3 != null) {
                                        rbrVarA = null;
                                    } else {
                                        hmlVarC.v(5004770);
                                        boolean zF = hmlVarC.F(rbrVar);
                                        Object objS4 = hmwVar.S();
                                        if (zF || objS4 == hmk.a) {
                                            objS4 = new rct(rbrVar);
                                            hmwVar.af(objS4);
                                        }
                                        hmwVar.ab();
                                        fdap fdapVar4 = (fdap) ((fdea) objS4);
                                        hmlVarC.v(5004770);
                                        boolean zF2 = hmlVarC.F(rbrVar);
                                        Object objS5 = hmwVar.S();
                                        if (zF2 || objS5 == hmk.a) {
                                            objS5 = new rcu(rbrVar);
                                            hmwVar.af(objS5);
                                        }
                                        hmwVar.ab();
                                        rbrVarA = rdfVar3.a(fdapVar4, (fdap) ((fdea) objS5));
                                    }
                                    hmwVar.ab();
                                    if (rbrVarA != null) {
                                        rbrVar = rbrVarA;
                                    }
                                    hmwVar.ab();
                                    hmlVarC.v(-103429621);
                                    if (rdfVar4 != null) {
                                        rbrVarA2 = null;
                                    } else {
                                        hmlVarC.v(5004770);
                                        boolean zF3 = hmlVarC.F(rbrVar);
                                        Object objS6 = hmwVar.S();
                                        if (zF3 || objS6 == hmk.a) {
                                            objS6 = new rcv(rbrVar);
                                            hmwVar.af(objS6);
                                        }
                                        hmwVar.ab();
                                        fdap fdapVar5 = (fdap) ((fdea) objS6);
                                        hmlVarC.v(5004770);
                                        boolean zF4 = hmlVarC.F(rbrVar);
                                        Object objS7 = hmwVar.S();
                                        if (zF4 || objS7 == hmk.a) {
                                            objS7 = new rcw(rbrVar);
                                            hmwVar.af(objS7);
                                        }
                                        hmwVar.ab();
                                        rbrVarA2 = rdfVar4.a(fdapVar5, (fdap) ((fdea) objS7));
                                    }
                                    hmwVar.ab();
                                    if (rbrVarA2 != null) {
                                        rbrVar = rbrVarA2;
                                    }
                                    hmwVar.ab();
                                    rbrVar.getClass();
                                    if (!rvk.o(rbrVar.k)) {
                                        int i18 = rbrVar.j;
                                        rdz rdzVar = rvk.o(i18) ? new rdz(rbrVar.k, i18) : null;
                                        hmlVarC.v(-1879820411);
                                        hmlVarC.v(-1633490746);
                                        rdf rdfVar7 = rdfVar4;
                                        boolean zD3 = hmlVarC.D(rdzVar) | ((((i16 & 112) ^ 48) > 32 && hmlVarC.D(icsVar2)) || (i16 & 48) == 32);
                                        Object objS8 = hmwVar.S();
                                        if (zD3 || objS8 == hmk.a) {
                                            if (rdzVar != null) {
                                                objS8 = new rdg(new rdv(rdzVar), icsVar2);
                                            } else {
                                                final rdh rdhVar = new rdh();
                                                objS8 = new rdg(new rdp(new rcx(rdhVar)), iwl.a(icsVar2, new fdau() { // from class: rcq
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdau
                                                    public final Object a(Object obj2, Object obj3, Object obj4) throws Throwable {
                                                        ixp ixpVar = (ixp) obj2;
                                                        ixk ixkVar = (ixk) obj3;
                                                        jtn jtnVar = rcy.b;
                                                        ixpVar.getClass();
                                                        ixkVar.getClass();
                                                        long j = ((kil) obj4).a;
                                                        int iB = kil.i(j) ? kil.b(j) : Integer.MIN_VALUE;
                                                        int iA = kil.h(j) ? kil.a(j) : Integer.MIN_VALUE;
                                                        rdz rdzVar2 = null;
                                                        if (rvk.o(iB) && rvk.o(iA)) {
                                                            rdzVar2 = new rdz(iB, iA);
                                                        }
                                                        if (rdzVar2 != null) {
                                                            ((fdme) rdhVar.a).R(rdzVar2);
                                                        }
                                                        final iyl iylVarE = ixkVar.e(j);
                                                        return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: rcp
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdap
                                                            public final Object invoke(Object obj5) {
                                                                iyk iykVar = (iyk) obj5;
                                                                jtn jtnVar2 = rcy.b;
                                                                iykVar.getClass();
                                                                iykVar.s(iylVarE, 0, 0, 0.0f);
                                                                return fctx.a;
                                                            }
                                                        });
                                                    }
                                                }));
                                            }
                                            hmwVar.af(objS8);
                                        }
                                        rdg rdgVar = (rdg) objS8;
                                        hmwVar.ab();
                                        hmwVar.ab();
                                        rdx rdxVar = rdgVar.a;
                                        ics icsVar4 = rdgVar.b;
                                        hmlVarC.v(-103417327);
                                        ((Boolean) hmlVarC.e(jnj.a)).booleanValue();
                                        hmwVar.ab();
                                        int i19 = i13 << 3;
                                        hmlVar2 = hmlVarC;
                                        iby ibyVar4 = ibyVar2;
                                        iva ivaVar4 = ivaVar2;
                                        b(rbrVar, rdxVar, icsVar4, str2, ibyVar4, ivaVar4, f4, rdfVar3 != null ? rdfVar3.b() : null, rdfVar7 != null ? rdfVar7.b() : null, hmlVar2, ((i13 << 6) & 7168) | (i19 & 57344) | (i19 & 458752) | (i19 & 3670016) | (i19 & 29360128));
                                        rdfVar5 = rdfVar7;
                                        fdapVar3 = fdapVar2;
                                        icsVar3 = icsVar2;
                                        ibyVar3 = ibyVar4;
                                        ivaVar3 = ivaVar4;
                                        rdfVar6 = rdfVar3;
                                        f3 = f4;
                                    }
                                }
                                hpxVarL = hmlVar2.L();
                                if (hpxVarL != null) {
                                    hpxVarL.d = new fdat() { // from class: rco
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj2, Object obj3) {
                                            hml hmlVar3 = (hml) obj2;
                                            ((Integer) obj3).intValue();
                                            Object obj4 = obj;
                                            String str3 = str;
                                            ics icsVar5 = icsVar3;
                                            iby ibyVar5 = ibyVar3;
                                            iva ivaVar5 = ivaVar3;
                                            float f5 = f3;
                                            rdf rdfVar8 = rdfVar6;
                                            int i20 = i;
                                            rcy.a(obj4, str3, icsVar5, ibyVar5, ivaVar5, f5, rdfVar8, rdfVar5, fdapVar3, hmlVar3, hpy.a(i20 | 1), i2);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            i3 |= 805306368;
                            i13 = i3;
                            i12 = i11;
                            if ((i13 & 306783379) == 306783378) {
                                if (i15 != 0) {
                                }
                                if (i4 != 0) {
                                }
                                if (i5 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i12 == 0) {
                                }
                                hmlVarC.v(-103437801);
                                context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                                hmlVarC.v(5004770);
                                zD = hmlVarC.D(context);
                                hmwVar = (hmw) hmlVarC;
                                objS = hmwVar.S();
                                if (!zD) {
                                    objS = raw.c(context);
                                    objS.getClass();
                                    hmwVar.af(objS);
                                    rbvVar = (rbv) objS;
                                    hmwVar.ab();
                                    hmwVar.ab();
                                    rbvVar.getClass();
                                    hmlVarC.v(-103430078);
                                    hmlVarC.v(-103432306);
                                    int i162 = i13 >> 3;
                                    float f42 = f2;
                                    hmlVarC.v(1761561633);
                                    hmlVarC.v(-1224400529);
                                    int i172 = (i13 & 14) | ((i13 >> 21) & 896) | (i162 & 7168);
                                    if (((i172 & 896) ^ 384) <= 256) {
                                        if (((i172 & 7168) ^ 3072) > 2048) {
                                            zD2 = hmlVarC.D(obj) | hmlVarC.D(rbvVar) | ((((i172 & 896) ^ 384) <= 256 && hmlVarC.D(fdapVar2)) || (i172 & 384) == 256) | ((((i172 & 7168) ^ 3072) > 2048 && hmlVarC.D(ivaVar2)) || (i172 & 3072) == 2048);
                                            objS2 = hmwVar.S();
                                            if (zD2) {
                                                rbr rbrVarH2 = rbvVar.h(obj);
                                                if (!fdbq.f(ivaVar2, iuz.a)) {
                                                }
                                                objS2 = (rbr) fdapVar2.invoke(rbrVarH2);
                                                hmwVar.af(objS2);
                                                rbrVar = (rbr) objS2;
                                                hmwVar.ab();
                                                hmwVar.ab();
                                                hmlVarC.v(-103431849);
                                                if (rdfVar3 != null) {
                                                }
                                                hmwVar.ab();
                                                if (rbrVarA != null) {
                                                }
                                                hmwVar.ab();
                                                hmlVarC.v(-103429621);
                                                if (rdfVar4 != null) {
                                                }
                                                hmwVar.ab();
                                                if (rbrVarA2 != null) {
                                                }
                                                hmwVar.ab();
                                                rbrVar.getClass();
                                                if (!rvk.o(rbrVar.k)) {
                                                }
                                            }
                                        } else {
                                            zD2 = hmlVarC.D(obj) | hmlVarC.D(rbvVar) | ((((i172 & 896) ^ 384) <= 256 && hmlVarC.D(fdapVar2)) || (i172 & 384) == 256) | ((((i172 & 7168) ^ 3072) > 2048 && hmlVarC.D(ivaVar2)) || (i172 & 3072) == 2048);
                                            objS2 = hmwVar.S();
                                            if (zD2) {
                                            }
                                        }
                                    }
                                }
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL != null) {
                            }
                        }
                        i10 = i9;
                        i11 = i2 & 512;
                        if (i11 != 0) {
                        }
                        i13 = i3;
                        i12 = i11;
                        if ((i13 & 306783379) == 306783378) {
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                        }
                    } else {
                        rdfVar3 = rdfVar;
                    }
                    i8 = i7;
                    i9 = i2 & 256;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    i11 = i2 & 512;
                    if (i11 != 0) {
                    }
                    i13 = i3;
                    i12 = i11;
                    if ((i13 & 306783379) == 306783378) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                ivaVar2 = ivaVar;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                if ((i2 & 64) == 0) {
                }
                i7 = i2 & 128;
                if (i7 == 0) {
                }
                i8 = i7;
                i9 = i2 & 256;
                if (i9 != 0) {
                }
                i10 = i9;
                i11 = i2 & 512;
                if (i11 != 0) {
                }
                i13 = i3;
                i12 = i11;
                if ((i13 & 306783379) == 306783378) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            ibyVar2 = ibyVar;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            ivaVar2 = ivaVar;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            if ((i2 & 64) == 0) {
            }
            i7 = i2 & 128;
            if (i7 == 0) {
            }
            i8 = i7;
            i9 = i2 & 256;
            if (i9 != 0) {
            }
            i10 = i9;
            i11 = i2 & 512;
            if (i11 != 0) {
            }
            i13 = i3;
            i12 = i11;
            if ((i13 & 306783379) == 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        ibyVar2 = ibyVar;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        ivaVar2 = ivaVar;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        if ((i2 & 64) == 0) {
        }
        i7 = i2 & 128;
        if (i7 == 0) {
        }
        i8 = i7;
        i9 = i2 & 256;
        if (i9 != 0) {
        }
        i10 = i9;
        i11 = i2 & 512;
        if (i11 != 0) {
        }
        i13 = i3;
        i12 = i11;
        if ((i13 & 306783379) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final rbr rbrVar, final rdx rdxVar, final ics icsVar, final String str, final iby ibyVar, final iva ivaVar, final float f, final fdat fdatVar, final fdat fdatVar2, hml hmlVar, final int i) {
        int i2;
        iva ivaVar2;
        float f2;
        hml hmlVar2;
        int iOrdinal;
        hpx hpxVarL;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-2117822551);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(rbrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(rdxVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(str) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(ibyVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            ivaVar2 = ivaVar;
            i2 |= true != hmlVarC.D(ivaVar2) ? 65536 : 131072;
        } else {
            ivaVar2 = ivaVar;
        }
        if ((1572864 & i) == 0) {
            f2 = f;
            i2 |= true != hmlVarC.A(f2) ? 524288 : 1048576;
        } else {
            f2 = f;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.D(null) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((306783379 & i2) == 306783378 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(-38500790);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = hob.a(fcyi.a, hmlVarC);
                hmwVar.af(objS);
            }
            fdjx fdjxVar = (fdjx) objS;
            hmlVarC.v(-1633490746);
            boolean zD = hmlVarC.D(rbrVar) | hmlVarC.D(rdxVar);
            int i4 = i2;
            Object objS2 = hmwVar.S();
            if (zD || objS2 == obj) {
                objS2 = new rdb(rbrVar, rdxVar, fdjxVar);
                hmwVar.af(objS2);
            }
            final rdb rdbVar = (rdb) objS2;
            hmwVar.ab();
            hmwVar.ab();
            if (fdatVar != null && ((iOrdinal = rdbVar.k().ordinal()) == 0 || iOrdinal == 1)) {
                hmlVarC.v(1018716220);
                c(fdatVar, icsVar, hmlVarC, (i4 >> 24) & 14);
                hmwVar.ab();
            } else {
                if (fdatVar2 == null || rdbVar.k() != rea.d) {
                    hmlVarC.v(1018845986);
                    ico icoVar = ics.e;
                    hmlVarC.v(5004770);
                    boolean zD2 = hmlVarC.D(rdbVar);
                    Object objS3 = hmwVar.S();
                    if (zD2 || objS3 == obj) {
                        objS3 = new fdap() { // from class: rcr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                jto jtoVar = (jto) obj2;
                                jtn jtnVar = rcy.b;
                                jtoVar.getClass();
                                jtn jtnVar2 = rcy.b;
                                fdeh fdehVar = rcy.a[0];
                                jtnVar2.a(jtoVar, rdbVar.d);
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS3);
                    }
                    hmwVar.ab();
                    ics icsVarA = icsVar.a(jsh.c(icoVar, false, (fdap) objS3));
                    int i5 = i4 >> 3;
                    hmlVar2 = hmlVarC;
                    dnc.a(rdbVar, str, icsVarA, ibyVar, ivaVar2, f2, null, hmlVar2, ((i4 >> 6) & 112) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 0);
                    hmwVar.ab();
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: rcs
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj2, Object obj3) {
                                hml hmlVar3 = (hml) obj2;
                                ((Integer) obj3).intValue();
                                rbr rbrVar2 = rbrVar;
                                rdx rdxVar2 = rdxVar;
                                ics icsVar2 = icsVar;
                                String str2 = str;
                                iby ibyVar2 = ibyVar;
                                iva ivaVar3 = ivaVar;
                                float f3 = f;
                                int i6 = i;
                                rcy.b(rbrVar2, rdxVar2, icsVar2, str2, ibyVar2, ivaVar3, f3, fdatVar, fdatVar2, hmlVar3, hpy.a(i6 | 1));
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                hmlVarC.v(1018806368);
                c(fdatVar2, icsVar, hmlVarC, (i4 >> 27) & 14);
                hmwVar.ab();
            }
        }
        hmlVar2 = hmlVarC;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void c(fdat fdatVar, ics icsVar, hml hmlVar, int i) {
        hmlVar.v(1532364570);
        ixm ixmVarA = ecz.a(ibw.a, false);
        long jB = hmg.b(hmlVar);
        long j = jB ^ (jB >>> 32);
        hmw hmwVar = (hmw) hmlVar;
        hxi hxiVarAk = hmwVar.ak();
        ics icsVarB = icj.b(hmlVar, icsVar);
        fdae fdaeVar = jbb.a;
        hmlVar.x();
        if (hmwVar.z) {
            hmlVar.j(fdaeVar);
        } else {
            hmlVar.z();
        }
        int i2 = (int) j;
        hsk.b(hmlVar, ixmVarA, jbb.e);
        hsk.b(hmlVar, hxiVarAk, jbb.d);
        fdat fdatVar2 = jbb.f;
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i2))) {
            Integer numValueOf = Integer.valueOf(i2);
            hmwVar.af(numValueOf);
            hmlVar.h(numValueOf, fdatVar2);
        }
        hsk.b(hmlVar, icsVarB, jbb.c);
        fdatVar.a(hmlVar, Integer.valueOf(i & 14));
        hmlVar.n();
        hmwVar.ab();
    }
}
