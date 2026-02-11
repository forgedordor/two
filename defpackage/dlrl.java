package defpackage;

import android.content.Context;
import android.provider.Settings;
import androidx.car.app.model.Alert;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlrl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dlro dlroVar, ics icsVar, boolean z, int i, boolean z2, final fdat fdatVar, final fdau fdauVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        int i5;
        int i6;
        int i7;
        char c;
        int i8;
        boolean z3;
        hmw hmwVar;
        int i9;
        fdat fdatVar2;
        final boolean z4;
        final boolean z5;
        final ics icsVar3;
        final int i10;
        boolean z6;
        boolean z7;
        Object next;
        hpx hpxVarL;
        fdatVar.getClass();
        fdauVar.getClass();
        int i11 = i3 & 1;
        hml hmlVarC = hmlVar.c(-206277469);
        if (i11 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(dlroVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i5 = i3 & 4;
            boolean z8 = i5 != 0;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i4 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    i7 = i;
                    c = ' ';
                    i4 |= true != hmlVarC.B(i7) ? 1024 : 2048;
                }
                i8 = i3 & 16;
                z3 = i8 == 0;
                if (i8 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    i4 |= true != hmlVarC.E(z2) ? 8192 : 16384;
                }
                if ((196608 & i2) == 0) {
                    i4 |= true != hmlVarC.F(fdatVar) ? 65536 : 131072;
                }
                if ((1572864 & i2) == 0) {
                    i4 |= true != hmlVarC.F(fdauVar) ? 524288 : 1048576;
                }
                boolean z9 = true;
                if ((599187 & i4) == 599186 && hmlVarC.I()) {
                    hmlVarC.s();
                    z4 = z;
                    z5 = z2;
                    icsVar3 = icsVar2;
                    i10 = i7;
                } else {
                    ics icsVar4 = i12 == 0 ? ics.e : icsVar2;
                    boolean z10 = z | (!z8);
                    int i13 = i6 == 0 ? Alert.DURATION_SHOW_INDEFINITELY : i7;
                    boolean z11 = z3 & z2;
                    Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                    ics icsVarA = joj.a(icsVar4, "VoiceMoodBox");
                    if (dlroVar != null) {
                        icsVarA = icsVarA.a(dihi.a(ics.e, context.getString(dlroVar.g), false));
                    }
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    long jB = hmg.b(hmlVarC);
                    long j = jB ^ (jB >>> c);
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    int i14 = i4;
                    if (hmwVar.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar);
                    }
                    i9 = (int) j;
                    hsk.b(hmlVarC, ixmVarA, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk, jbb.d);
                    fdatVar2 = jbb.f;
                    if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i9))) {
                        Integer numValueOf = Integer.valueOf(i9);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar2);
                    }
                    hsk.b(hmlVarC, icsVarB, jbb.c);
                    edf edfVar = edf.a;
                    fdauVar.a(edfVar, hmlVarC, Integer.valueOf(((i14 >> 15) & 112) | 6));
                    hmlVarC.v(1622175881);
                    if (dlroVar != null) {
                        if (dlroVar.f) {
                            hmlVarC.v(-1252116241);
                            Iterator it = dlroVar.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((dlrf) next).b == dlrg.c) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            dlrf dlrfVar = (dlrf) next;
                            if (dlrfVar != null) {
                                djsd.b(dlrfVar.a, efs.b(edfVar.a(egq.k(ics.e, 20.0f), ibw.c), -20.0f, 8.0f), new qrl(), null, false, 0, hmlVarC, 24576, 104);
                            }
                            hmwVar.ab();
                        } else {
                            hmlVarC.v(-1251729702);
                            hmlVarC.v(1849434622);
                            Object objS = hmwVar.S();
                            if (objS == hmk.a) {
                                objS = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f);
                                hmwVar.af(objS);
                            }
                            boolean zBooleanValue = ((Boolean) objS).booleanValue();
                            hmwVar.ab();
                            for (dlrf dlrfVar2 : dlroVar.a) {
                                djsq djsqVar = dlrfVar2.a;
                                ics icsVar5 = (ics) fdatVar.a(edfVar, dlrfVar2.b);
                                hmlVarC.v(1622201419);
                                boolean z12 = (!zBooleanValue || ((Boolean) hmlVarC.e(dkfh.a)).booleanValue()) ? false : z9;
                                hmwVar.ab();
                                if (z12 && (z10 || z11)) {
                                    z6 = z9;
                                    z7 = z6;
                                } else {
                                    z6 = z9;
                                    z7 = false;
                                }
                                djsd.b(djsqVar, icsVar5, null, null, z7, z6 != z11 ? i13 : Alert.DURATION_SHOW_INDEFINITELY, hmlVarC, 1572864, 12);
                                z9 = z6;
                            }
                            hmwVar.ab();
                        }
                    }
                    hmwVar.ab();
                    hmlVarC.n();
                    z4 = z10;
                    z5 = z11;
                    icsVar3 = icsVar4;
                    i10 = i13;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dlrk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dlro dlroVar2 = dlroVar;
                            ics icsVar6 = icsVar3;
                            boolean z13 = z4;
                            int i15 = i10;
                            boolean z14 = z5;
                            fdat fdatVar3 = fdatVar;
                            dlrl.a(dlroVar2, icsVar6, z13, i15, z14, fdatVar3, fdauVar, (hml) obj, hpy.a(i2 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            i7 = i;
            c = ' ';
            i8 = i3 & 16;
            if (i8 == 0) {
            }
            if (i8 != 0) {
            }
            if ((196608 & i2) == 0) {
            }
            if ((1572864 & i2) == 0) {
            }
            boolean z92 = true;
            if ((599187 & i4) == 599186) {
                if (i12 == 0) {
                }
                boolean z102 = z | (!z8);
                if (i6 == 0) {
                }
                boolean z112 = z3 & z2;
                Context context2 = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                ics icsVarA2 = joj.a(icsVar4, "VoiceMoodBox");
                if (dlroVar != null) {
                }
                ixm ixmVarA2 = ecz.a(ibw.a, false);
                long jB2 = hmg.b(hmlVarC);
                long j2 = jB2 ^ (jB2 >>> c);
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarA2);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                int i142 = i4;
                if (hmwVar.z) {
                }
                i9 = (int) j2;
                hsk.b(hmlVarC, ixmVarA2, jbb.e);
                hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                fdatVar2 = jbb.f;
                if (!hmwVar.z) {
                    Integer numValueOf2 = Integer.valueOf(i9);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar2);
                    hsk.b(hmlVarC, icsVarB2, jbb.c);
                    edf edfVar2 = edf.a;
                    fdauVar.a(edfVar2, hmlVarC, Integer.valueOf(((i142 >> 15) & 112) | 6));
                    hmlVarC.v(1622175881);
                    if (dlroVar != null) {
                    }
                    hmwVar.ab();
                    hmlVarC.n();
                    z4 = z102;
                    z5 = z112;
                    icsVar3 = icsVar4;
                    i10 = i13;
                }
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i5 = i3 & 4;
        if (i5 != 0) {
        }
        if (i5 == 0) {
        }
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        i7 = i;
        c = ' ';
        i8 = i3 & 16;
        if (i8 == 0) {
        }
        if (i8 != 0) {
        }
        if ((196608 & i2) == 0) {
        }
        if ((1572864 & i2) == 0) {
        }
        boolean z922 = true;
        if ((599187 & i4) == 599186) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }
}
