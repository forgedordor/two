package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edzd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Intent a(Uri uri) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uri);
        intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
        intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final int i, final fdae fdaeVar, final String str, final int i2, hml hmlVar, final int i3) {
        int i4;
        int i5 = i3 & 6;
        hml hmlVarC = hmlVar.c(-946780165);
        if (i5 == 0) {
            i4 = (true != hmlVarC.B(i) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= true != hmlVarC.D(str) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != hmlVarC.B(i2) ? 1024 : 2048;
        }
        if ((i4 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ecye.a(i2, hxe.d(-2005719963, new edyj(fdaeVar, str, i), hmlVarC), hmlVarC, ((i4 >> 9) & 14) | 48);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: edxt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i6 = i;
                    fdae fdaeVar2 = fdaeVar;
                    String str2 = str;
                    edzd.b(i6, fdaeVar2, str2, i2, (hml) obj, hpy.a(i3 | 1));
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
    /* JADX WARN: Removed duplicated region for block: B:109:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final fdae fdaeVar, final fdae fdaeVar2, final fdap fdapVar, final fdap fdapVar2, final boolean z, final edvs edvsVar, final fdap fdapVar3, final Uri uri, final fdae fdaeVar3, final boolean z2, hml hmlVar, final int i) {
        int i2;
        fdae fdaeVar4;
        fdap fdapVar4;
        boolean z3;
        edvs edvsVar2;
        boolean z4;
        Context context;
        boolean z5;
        Object objS;
        final add addVarA;
        boolean zF;
        Object objS2;
        Object objS3;
        fdaeVar.getClass();
        fdaeVar2.getClass();
        fdapVar.getClass();
        fdapVar2.getClass();
        fdapVar3.getClass();
        fdaeVar3.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1823198858);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            fdaeVar4 = fdaeVar2;
            i2 |= true != hmlVarC.F(fdaeVar4) ? 16 : 32;
        } else {
            fdaeVar4 = fdaeVar2;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            fdapVar4 = fdapVar2;
            i2 |= true != hmlVarC.F(fdapVar4) ? 1024 : 2048;
        } else {
            fdapVar4 = fdapVar2;
        }
        if ((i & 24576) == 0) {
            z3 = z;
            i2 |= true != hmlVarC.E(z3) ? 8192 : 16384;
        } else {
            z3 = z;
        }
        if ((196608 & i) == 0) {
            edvsVar2 = edvsVar;
            i2 |= true != hmlVarC.F(edvsVar2) ? 65536 : 131072;
        } else {
            edvsVar2 = edvsVar;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.F(fdapVar3) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.F(uri) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar3) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            z4 = z2;
            i2 |= true != hmlVarC.E(z4) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            z4 = z2;
        }
        if ((306783379 & i2) == 306783378 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            Context context2 = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
            int i4 = i2 >> 18;
            hmlVarC.v(934789838);
            aeo aeoVar = new aeo();
            hmlVarC.v(5004770);
            int i5 = i2;
            hmw hmwVar = (hmw) hmlVarC;
            boolean z6 = (((i4 & 14) ^ 6) > 4 && hmlVarC.D(fdapVar3)) || (i4 & 6) == 4;
            Object objS4 = hmwVar.S();
            if (z6) {
                context = context2;
            } else {
                context = context2;
                if (objS4 == hmk.a) {
                }
                hmwVar.ab();
                add addVarA2 = acr.a(aeoVar, (fdap) objS4, hmlVarC);
                hmwVar.ab();
                int i6 = i5 >> 24;
                hmlVarC.v(887872400);
                aeo aeoVar2 = new aeo();
                hmlVarC.v(5004770);
                z5 = (((i6 & 14) ^ 6) <= 4 && hmlVarC.D(fdaeVar3)) || (i6 & 6) == 4;
                objS = hmwVar.S();
                if (z5 || objS == hmk.a) {
                    objS = new fdap() { // from class: edxw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            adh adhVar = (adh) obj;
                            adhVar.getClass();
                            if (adhVar.a == -1) {
                                fdaeVar3.invoke();
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                addVarA = acr.a(aeoVar2, (fdap) objS, hmlVarC);
                hmwVar.ab();
                int i7 = i4 & 112;
                hmlVarC.v(1522218366);
                aen aenVar = new aen();
                hmlVarC.v(-1746271574);
                int i8 = i7 | 8 | ((i5 << 6) & 896);
                zF = hmlVarC.F(addVarA) | hmlVarC.F(uri) | ((((i8 & 896) ^ 384) <= 256 && hmlVarC.D(fdaeVar)) || (i8 & 384) == 256);
                objS2 = hmwVar.S();
                if (zF || objS2 == hmk.a) {
                    objS2 = new fdap() { // from class: edxv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            if (((Boolean) obj).booleanValue()) {
                                addVarA.c(edzd.a(uri));
                            } else {
                                fdaeVar.invoke();
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                add addVarA3 = acr.a(aenVar, (fdap) objS2, hmlVarC);
                hmwVar.ab();
                hmlVarC.v(1849434622);
                objS3 = hmwVar.S();
                if (objS3 == hmk.a) {
                    hpl hplVar = new hpl(false, hsi.a);
                    hmwVar.af(hplVar);
                    objS3 = hplVar;
                }
                hmwVar.ab();
                boolean z7 = z4;
                ecye.a(228763, hxe.d(2019020768, new edzc(fdaeVar4, (hox) objS3, z7, fdapVar, edvsVar2, context, addVarA, uri, addVarA3, addVarA2, z3, fdapVar4), hmlVarC), hmlVarC, 54);
            }
            objS4 = new fdap() { // from class: edxy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    Intent intent;
                    Uri data;
                    adh adhVar = (adh) obj;
                    adhVar.getClass();
                    if (adhVar.a == -1 && (intent = adhVar.b) != null && (data = intent.getData()) != null) {
                        fdapVar3.invoke(data);
                    }
                    return fctx.a;
                }
            };
            hmwVar.af(objS4);
            hmwVar.ab();
            add addVarA22 = acr.a(aeoVar, (fdap) objS4, hmlVarC);
            hmwVar.ab();
            int i62 = i5 >> 24;
            hmlVarC.v(887872400);
            aeo aeoVar22 = new aeo();
            hmlVarC.v(5004770);
            if (((i62 & 14) ^ 6) <= 4) {
                objS = hmwVar.S();
                if (z5) {
                    objS = new fdap() { // from class: edxw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            adh adhVar = (adh) obj;
                            adhVar.getClass();
                            if (adhVar.a == -1) {
                                fdaeVar3.invoke();
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                    hmwVar.ab();
                    addVarA = acr.a(aeoVar22, (fdap) objS, hmlVarC);
                    hmwVar.ab();
                    int i72 = i4 & 112;
                    hmlVarC.v(1522218366);
                    aen aenVar2 = new aen();
                    hmlVarC.v(-1746271574);
                    int i82 = i72 | 8 | ((i5 << 6) & 896);
                    if (((i82 & 896) ^ 384) <= 256) {
                        zF = hmlVarC.F(addVarA) | hmlVarC.F(uri) | ((((i82 & 896) ^ 384) <= 256 && hmlVarC.D(fdaeVar)) || (i82 & 384) == 256);
                        objS2 = hmwVar.S();
                        if (zF) {
                            objS2 = new fdap() { // from class: edxv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    if (((Boolean) obj).booleanValue()) {
                                        addVarA.c(edzd.a(uri));
                                    } else {
                                        fdaeVar.invoke();
                                    }
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS2);
                            hmwVar.ab();
                            add addVarA32 = acr.a(aenVar2, (fdap) objS2, hmlVarC);
                            hmwVar.ab();
                            hmlVarC.v(1849434622);
                            objS3 = hmwVar.S();
                            if (objS3 == hmk.a) {
                            }
                            hmwVar.ab();
                            boolean z72 = z4;
                            ecye.a(228763, hxe.d(2019020768, new edzc(fdaeVar4, (hox) objS3, z72, fdapVar, edvsVar2, context, addVarA, uri, addVarA32, addVarA22, z3, fdapVar4), hmlVarC), hmlVarC, 54);
                        }
                    } else {
                        zF = hmlVarC.F(addVarA) | hmlVarC.F(uri) | ((((i82 & 896) ^ 384) <= 256 && hmlVarC.D(fdaeVar)) || (i82 & 384) == 256);
                        objS2 = hmwVar.S();
                        if (zF) {
                        }
                    }
                }
            } else {
                objS = hmwVar.S();
                if (z5) {
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: edxx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdae fdaeVar5 = fdaeVar;
                    fdae fdaeVar6 = fdaeVar2;
                    fdap fdapVar5 = fdapVar;
                    fdap fdapVar6 = fdapVar2;
                    boolean z8 = z;
                    edvs edvsVar3 = edvsVar;
                    fdap fdapVar7 = fdapVar3;
                    Uri uri2 = uri;
                    fdae fdaeVar7 = fdaeVar3;
                    edzd.d(fdaeVar5, fdaeVar6, fdapVar5, fdapVar6, z8, edvsVar3, fdapVar7, uri2, fdaeVar7, z2, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final fdat fdatVar, final int i, final long j, final String str, final fdae fdaeVar, final int i2, hml hmlVar, final int i3) {
        fdat fdatVar2;
        int i4;
        int i5 = i3 & 6;
        hml hmlVarC = hmlVar.c(-1975709296);
        if (i5 == 0) {
            fdatVar2 = fdatVar;
            i4 = (true != hmlVarC.F(fdatVar2) ? 2 : 4) | i3;
        } else {
            fdatVar2 = fdatVar;
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != hmlVarC.B(i) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= true != hmlVarC.C(j) ? 128 : 256;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != hmlVarC.D(str) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i4 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((196608 & i3) == 0) {
            i4 |= true != hmlVarC.B(i2) ? 65536 : 131072;
        }
        if ((74899 & i4) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i3 & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            ecye.a(i2, hxe.d(-485389574, new edyf(fdaeVar, str, fdatVar2, i, j), hmlVarC), hmlVarC, ((i4 >> 15) & 14) | 48);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: edxz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdat fdatVar3 = fdatVar;
                    int i6 = i;
                    long j2 = j;
                    String str2 = str;
                    fdae fdaeVar2 = fdaeVar;
                    edzd.e(fdatVar3, i6, j2, str2, fdaeVar2, i2, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final inz inzVar, final int i, long j, final String str, final fdae fdaeVar, final int i2, hml hmlVar, final int i3) {
        int i4;
        long j2;
        hml hmlVar2;
        final long j3;
        hml hmlVarC = hmlVar.c(42328400);
        if ((i3 & 6) == 0) {
            i4 = (true != hmlVarC.F(inzVar) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != hmlVarC.B(i) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != hmlVarC.D(str) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i4 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((196608 & i3) == 0) {
            i4 |= true != hmlVarC.B(i2) ? 65536 : 131072;
        }
        if ((74899 & i4) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            j3 = j;
            hmlVar2 = hmlVarC;
        } else {
            hmlVarC.t();
            if ((i3 & 1) == 0 || hmlVarC.G()) {
                j2 = glz.a(hmlVarC).q;
            } else {
                hmlVarC.s();
                j2 = j;
            }
            hmlVarC.l();
            hmlVar2 = hmlVarC;
            e(hxe.d(-463891204, new edyc(inzVar, j2), hmlVarC), i, j2, str, fdaeVar, i2, hmlVar2, (i4 & 112) | 6 | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            j3 = j2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: edya
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    inz inzVar2 = inzVar;
                    int i5 = i;
                    long j4 = j3;
                    String str2 = str;
                    fdae fdaeVar2 = fdaeVar;
                    edzd.i(inzVar2, i5, j4, str2, fdaeVar2, i2, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(final ioi ioiVar, final int i, long j, final String str, final fdae fdaeVar, final int i2, hml hmlVar, final int i3) {
        int i4;
        long j2;
        hml hmlVar2;
        final long j3;
        hml hmlVarC = hmlVar.c(1991706941);
        if ((i3 & 6) == 0) {
            i4 = (true != hmlVarC.D(ioiVar) ? 2 : 4) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= true != hmlVarC.B(i) ? 16 : 32;
        }
        if ((i3 & 384) == 0) {
            i4 |= 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= true != hmlVarC.D(str) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i4 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((196608 & i3) == 0) {
            i4 |= true != hmlVarC.B(i2) ? 65536 : 131072;
        }
        if ((74899 & i4) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
            j3 = j;
            hmlVar2 = hmlVarC;
        } else {
            hmlVarC.t();
            if ((i3 & 1) == 0 || hmlVarC.G()) {
                j2 = glz.a(hmlVarC).q;
            } else {
                hmlVarC.s();
                j2 = j;
            }
            hmlVarC.l();
            hmlVar2 = hmlVarC;
            e(hxe.d(452003561, new edyb(ioiVar, j2), hmlVarC), i, j2, str, fdaeVar, i2, hmlVar2, (i4 & 112) | 6 | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            j3 = j2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: edxu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ioi ioiVar2 = ioiVar;
                    int i5 = i;
                    long j4 = j3;
                    String str2 = str;
                    fdae fdaeVar2 = fdaeVar;
                    edzd.j(ioiVar2, i5, j4, str2, fdaeVar2, i2, (hml) obj, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
