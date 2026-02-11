package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dipt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dipu dipuVar, ics icsVar, long j, long j2, float f, float f2, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        long j3;
        int i4;
        float f3;
        int i5;
        float f4;
        int i6;
        int i7;
        ics icsVar3;
        long j4;
        long jF;
        boolean zD;
        hmw hmwVar;
        Object objS;
        final hox hoxVar;
        dipk dipkVar;
        int i8;
        dipk dipkVar2;
        fdap fdapVar;
        final String strB;
        long j5;
        final String string;
        boolean zD2;
        Object objS2;
        boolean zD3;
        Object objS3;
        final long j6;
        final long j7;
        hpx hpxVarL;
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(335251333);
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dipuVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i11 = 128;
                if ((i2 & 4) == 0 && hmlVarC.C(j)) {
                    i11 = 256;
                }
                i3 |= i11;
            }
            if ((i & 3072) != 0) {
                j3 = j2;
                i3 |= ((i2 & 8) == 0 && hmlVarC.C(j3)) ? 2048 : 1024;
            } else {
                j3 = j2;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f3 = f;
                    i3 |= true != hmlVarC.A(f3) ? 8192 : 16384;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                    f4 = f2;
                } else {
                    f4 = f2;
                    if ((i & 196608) == 0) {
                        i3 |= true != hmlVarC.A(f4) ? 65536 : 131072;
                    }
                }
                if ((74899 & i3) == 74898 && hmlVarC.I()) {
                    hmlVarC.s();
                    j6 = j;
                    j7 = j3;
                } else {
                    i6 = i2 & 8;
                    i7 = i2 & 4;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        icsVar3 = i10 == 0 ? ics.e : icsVar2;
                        if (i7 == 0) {
                            i3 &= -897;
                            j4 = glz.a(hmlVarC).s;
                        } else {
                            j4 = j;
                        }
                        if (i6 == 0) {
                            long j8 = glz.a(hmlVarC).q;
                            jF = ijg.f(ije.d(j8), ije.c(j8), ije.b(j8), 0.38f, ije.f(j8));
                            i3 &= -7169;
                        } else {
                            jF = j2;
                        }
                        if (i4 != 0) {
                            f3 = 3.0f;
                        }
                        if (i5 != 0) {
                            f4 = 4.0f;
                        }
                    } else {
                        hmlVarC.s();
                        if (i7 != 0) {
                            i3 &= -897;
                        }
                        if (i6 != 0) {
                            i3 &= -7169;
                        }
                        icsVar3 = icsVar2;
                        jF = j3;
                        j4 = j;
                    }
                    hmlVarC.l();
                    List list = dipuVar.a;
                    hmlVarC.v(5004770);
                    zD = hmlVarC.D(list);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (!zD || objS == hmk.a) {
                        objS = new hpl(null, hsi.a);
                        hmwVar.af(objS);
                    }
                    hoxVar = (hox) objS;
                    hmwVar.ab();
                    int i12 = i3 & 14;
                    int i13 = i3 >> 3;
                    hmlVarC.v(-1352298395);
                    dipkVar = dipuVar.b;
                    hmlVarC.v(1816341610);
                    int i14 = (i13 & 112) | i12 | (i13 & 896);
                    int i15 = (i14 & 112) ^ 48;
                    int i16 = i3;
                    if (dipkVar != null) {
                        hmwVar.ab();
                        i8 = 0;
                        hmlVarC.v(5004770);
                        boolean z = (i15 > 32 && hmlVarC.C(j4)) || (i14 & 48) == 32;
                        Object objS4 = hmwVar.S();
                        if (z || objS4 == hmk.a) {
                            objS4 = new dipq(j4);
                            hmwVar.af(objS4);
                        }
                        fdapVar = (fdap) objS4;
                        hmwVar.ab();
                        hmwVar.ab();
                        dipkVar2 = dipkVar;
                    } else {
                        i8 = 0;
                        hmlVarC.v(-1746271574);
                        boolean zD4 = hmlVarC.D(dipkVar) | ((i15 > 32 && hmlVarC.C(j4)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && hmlVarC.C(jF)) || (i14 & 384) == 256);
                        Object objS5 = hmwVar.S();
                        if (zD4 || objS5 == hmk.a) {
                            objS5 = new dipp(dipkVar, j4, jF);
                            dipkVar2 = dipkVar;
                            hmwVar.af(objS5);
                        } else {
                            dipkVar2 = dipkVar;
                        }
                        fdapVar = (fdap) objS5;
                        hmwVar.ab();
                        hmwVar.ab();
                        hmwVar.ab();
                    }
                    strB = jqu.b(dipkVar2 != null ? R.string.waveform_recording_content_description : R.string.waveform_playback_content_description, hmlVarC);
                    hmlVarC.v(54011194);
                    if (dipkVar2 != null) {
                        j5 = jF;
                        string = null;
                    } else {
                        Resources resources = ((Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b)).getResources();
                        j5 = jF;
                        Object[] objArr = new Object[1];
                        objArr[i8] = Integer.valueOf((int) (dipkVar2.a * 100.0f));
                        string = resources.getString(R.string.waveform_state_description, objArr);
                    }
                    hmwVar.ab();
                    ics icsVarI = efy.i(icsVar3, 12.0f, 0.0f, 2);
                    fddm fddmVarB = b(hoxVar);
                    ics icsVar4 = icsVar3;
                    ics icsVarA = icsVarI.a(new icl("com.google.android.libraries.communications.ux.components.waveform.seekListener", dipkVar2, fddmVarB, new dips(dipkVar2, fddmVarB)));
                    hmlVarC.v(-1633490746);
                    zD2 = hmlVarC.D(strB) | hmlVarC.D(string);
                    objS2 = hmwVar.S();
                    if (!zD2 || objS2 == hmk.a) {
                        objS2 = new fdap() { // from class: dipl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                jtoVar.getClass();
                                jtk.k(jtoVar, strB);
                                String str = string;
                                if (str != null) {
                                    jtk.t(jtoVar, str);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS2);
                    }
                    hmwVar.ab();
                    ics icsVarC = jsh.c(icsVarA, true, (fdap) objS2);
                    hmlVarC.v(-1224400529);
                    zD3 = (i12 != 4 ? i8 : true) | ((i16 & 57344) != 16384 ? true : i8) | ((i16 & 458752) != 131072 ? true : i8) | hmlVarC.D(hoxVar) | hmlVarC.D(fdapVar);
                    objS3 = hmwVar.S();
                    if (!zD3 || objS3 == hmk.a) {
                        final fdap fdapVar2 = fdapVar;
                        final float f5 = f4;
                        final float f6 = f3;
                        objS3 = new fdap() { // from class: dipm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                long j9;
                                dipk dipkVar3;
                                long j10;
                                List arrayList;
                                int i17;
                                iew iewVar = (iew) obj;
                                iewVar.getClass();
                                final float fIntBitsToFloat = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L));
                                final float f7 = fIntBitsToFloat / 2.0f;
                                final float fD = kin.d(iewVar, f6);
                                final float fD2 = kin.d(iewVar, f5);
                                final float fD3 = kin.d(iewVar, 4.0f);
                                float fD4 = kin.d(iewVar, 24.0f);
                                float fD5 = kin.d(iewVar, 24.0f);
                                long jFloatToRawIntBits = Float.floatToRawIntBits(fD4);
                                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fD5);
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (iewVar.a() >> 32)) / fD2;
                                dipu dipuVar2 = dipuVar;
                                List list2 = dipuVar2.a;
                                dipk dipkVar4 = dipuVar2.b;
                                int i18 = (int) fIntBitsToFloat2;
                                if (dipv.a(dipkVar4)) {
                                    arrayList = fcva.an(list2, i18);
                                    dipkVar3 = dipkVar4;
                                    j9 = 4294967295L;
                                    j10 = jFloatToRawIntBits;
                                } else {
                                    j9 = 4294967295L;
                                    if (list2.size() < i18) {
                                        float fCeil = (float) Math.ceil(i18 / list2.size());
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it = list2.iterator();
                                        while (it.hasNext()) {
                                            dipk dipkVar5 = dipkVar4;
                                            int i19 = (int) fCeil;
                                            float f8 = fCeil;
                                            int i20 = ((diph) it.next()).a;
                                            long j11 = jFloatToRawIntBits;
                                            ArrayList arrayList3 = new ArrayList(i19);
                                            int i21 = 0;
                                            while (i21 < i19) {
                                                arrayList3.add(new diph(i20));
                                                i21++;
                                                i19 = i19;
                                            }
                                            fcva.y(arrayList2, arrayList3);
                                            dipkVar4 = dipkVar5;
                                            fCeil = f8;
                                            jFloatToRawIntBits = j11;
                                        }
                                        list2 = arrayList2;
                                    }
                                    dipkVar3 = dipkVar4;
                                    j10 = jFloatToRawIntBits;
                                    List listAm = fcva.am(fcva.aa(list2, fddu.f((int) (list2.size() / i18), 1)), i18);
                                    arrayList = new ArrayList(fcva.p(listAm, 10));
                                    Iterator it2 = listAm.iterator();
                                    while (it2.hasNext()) {
                                        Iterator it3 = ((List) it2.next()).iterator();
                                        if (!it3.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        Object next = it3.next();
                                        if (it3.hasNext()) {
                                            int i22 = ((diph) next).a;
                                            while (true) {
                                                Object next2 = it3.next();
                                                i17 = i18;
                                                int i23 = ((diph) next2).a;
                                                int i24 = i22 < i23 ? i23 : i22;
                                                if (i22 < i23) {
                                                    next = next2;
                                                }
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                i18 = i17;
                                                i22 = i24;
                                            }
                                        } else {
                                            i17 = i18;
                                        }
                                        arrayList.add(new diph(((diph) next).a));
                                        i18 = i17;
                                    }
                                }
                                int i25 = i18;
                                final List list3 = arrayList;
                                final float size = list3.size();
                                float size2 = (i25 - list3.size()) * fD2;
                                if (!dipv.a(dipkVar3)) {
                                    size2 /= 2.0f;
                                }
                                final fdap fdapVar3 = fdapVar2;
                                final hox hoxVar2 = hoxVar;
                                hoxVar2.b(new fddm(size2, (list3.size() * fD2) + size2));
                                final long j12 = (j10 << 32) | (jFloatToRawIntBits2 & j9);
                                return iewVar.p(new fdap() { // from class: dipo
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        dipo dipoVar = this;
                                        imw imwVar = (imw) obj2;
                                        imwVar.getClass();
                                        int i26 = 0;
                                        for (Object obj3 : list3) {
                                            int i27 = i26 + 1;
                                            if (i26 < 0) {
                                                fcva.m();
                                            }
                                            hox hoxVar3 = hoxVar2;
                                            long j13 = j12;
                                            float f9 = fD;
                                            float f10 = f7;
                                            float f11 = fD2;
                                            float f12 = size;
                                            fdap fdapVar4 = fdapVar3;
                                            float f13 = fD3;
                                            float f14 = fIntBitsToFloat;
                                            float f15 = ((diph) obj3).a;
                                            float f16 = i26;
                                            long j14 = ((ije) fdapVar4.invoke(Float.valueOf(f16 / f12))).i;
                                            fddm fddmVarB2 = dipt.b(hoxVar3);
                                            fddmVarB2.getClass();
                                            long jFloatToRawIntBits3 = Float.floatToRawIntBits(((Number) fddmVarB2.c()).floatValue() + (f16 * f11));
                                            imwVar = imwVar;
                                            imy.o(imwVar, j14, (Float.floatToRawIntBits(f10 - (fddu.c((f15 * f14) / 100.0f, f13) / 2.0f)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (Float.floatToRawIntBits(r2) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), j13, null, 0.0f, 240);
                                            dipoVar = this;
                                            i26 = i27;
                                        }
                                        return fctx.a;
                                    }
                                });
                            }
                        };
                        hmwVar.af(objS3);
                    }
                    hmwVar.ab();
                    ecz.b(ifb.b(icsVarC, (fdap) objS3), hmlVarC, i8);
                    j6 = j4;
                    icsVar2 = icsVar4;
                    j7 = j5;
                }
                final float f7 = f3;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    final ics icsVar5 = icsVar2;
                    final float f8 = f4;
                    hpxVarL.d = new fdat() { // from class: dipn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dipu dipuVar2 = dipuVar;
                            ics icsVar6 = icsVar5;
                            long j9 = j6;
                            long j10 = j7;
                            float f9 = f7;
                            dipt.a(dipuVar2, icsVar6, j9, j10, f9, f8, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 24576;
            f3 = f;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            if ((74899 & i3) == 74898) {
                i6 = i2 & 8;
                i7 = i2 & 4;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i10 == 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    hmlVarC.l();
                    List list2 = dipuVar.a;
                    hmlVarC.v(5004770);
                    zD = hmlVarC.D(list2);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (!zD) {
                        objS = new hpl(null, hsi.a);
                        hmwVar.af(objS);
                        hoxVar = (hox) objS;
                        hmwVar.ab();
                        int i122 = i3 & 14;
                        int i132 = i3 >> 3;
                        hmlVarC.v(-1352298395);
                        dipkVar = dipuVar.b;
                        hmlVarC.v(1816341610);
                        int i142 = (i132 & 112) | i122 | (i132 & 896);
                        int i152 = (i142 & 112) ^ 48;
                        int i162 = i3;
                        if (dipkVar != null) {
                        }
                        strB = jqu.b(dipkVar2 != null ? R.string.waveform_recording_content_description : R.string.waveform_playback_content_description, hmlVarC);
                        hmlVarC.v(54011194);
                        if (dipkVar2 != null) {
                        }
                        hmwVar.ab();
                        ics icsVarI2 = efy.i(icsVar3, 12.0f, 0.0f, 2);
                        fddm fddmVarB2 = b(hoxVar);
                        ics icsVar42 = icsVar3;
                        ics icsVarA2 = icsVarI2.a(new icl("com.google.android.libraries.communications.ux.components.waveform.seekListener", dipkVar2, fddmVarB2, new dips(dipkVar2, fddmVarB2)));
                        hmlVarC.v(-1633490746);
                        zD2 = hmlVarC.D(strB) | hmlVarC.D(string);
                        objS2 = hmwVar.S();
                        if (!zD2) {
                            objS2 = new fdap() { // from class: dipl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    jto jtoVar = (jto) obj;
                                    jtoVar.getClass();
                                    jtk.k(jtoVar, strB);
                                    String str = string;
                                    if (str != null) {
                                        jtk.t(jtoVar, str);
                                    }
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS2);
                            hmwVar.ab();
                            ics icsVarC2 = jsh.c(icsVarA2, true, (fdap) objS2);
                            hmlVarC.v(-1224400529);
                            if ((i162 & 57344) != 16384) {
                            }
                            if ((i162 & 458752) != 131072) {
                            }
                            zD3 = (i122 != 4 ? i8 : true) | ((i162 & 57344) != 16384 ? true : i8) | ((i162 & 458752) != 131072 ? true : i8) | hmlVarC.D(hoxVar) | hmlVarC.D(fdapVar);
                            objS3 = hmwVar.S();
                            if (!zD3) {
                                final fdap fdapVar22 = fdapVar;
                                final float f52 = f4;
                                final float f62 = f3;
                                objS3 = new fdap() { // from class: dipm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        long j9;
                                        dipk dipkVar3;
                                        long j10;
                                        List arrayList;
                                        int i17;
                                        iew iewVar = (iew) obj;
                                        iewVar.getClass();
                                        final float fIntBitsToFloat = Float.intBitsToFloat((int) (iewVar.a() & 4294967295L));
                                        final float f72 = fIntBitsToFloat / 2.0f;
                                        final float fD = kin.d(iewVar, f62);
                                        final float fD2 = kin.d(iewVar, f52);
                                        final float fD3 = kin.d(iewVar, 4.0f);
                                        float fD4 = kin.d(iewVar, 24.0f);
                                        float fD5 = kin.d(iewVar, 24.0f);
                                        long jFloatToRawIntBits = Float.floatToRawIntBits(fD4);
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fD5);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (iewVar.a() >> 32)) / fD2;
                                        dipu dipuVar2 = dipuVar;
                                        List list22 = dipuVar2.a;
                                        dipk dipkVar4 = dipuVar2.b;
                                        int i18 = (int) fIntBitsToFloat2;
                                        if (dipv.a(dipkVar4)) {
                                            arrayList = fcva.an(list22, i18);
                                            dipkVar3 = dipkVar4;
                                            j9 = 4294967295L;
                                            j10 = jFloatToRawIntBits;
                                        } else {
                                            j9 = 4294967295L;
                                            if (list22.size() < i18) {
                                                float fCeil = (float) Math.ceil(i18 / list22.size());
                                                ArrayList arrayList2 = new ArrayList();
                                                Iterator it = list22.iterator();
                                                while (it.hasNext()) {
                                                    dipk dipkVar5 = dipkVar4;
                                                    int i19 = (int) fCeil;
                                                    float f82 = fCeil;
                                                    int i20 = ((diph) it.next()).a;
                                                    long j11 = jFloatToRawIntBits;
                                                    ArrayList arrayList3 = new ArrayList(i19);
                                                    int i21 = 0;
                                                    while (i21 < i19) {
                                                        arrayList3.add(new diph(i20));
                                                        i21++;
                                                        i19 = i19;
                                                    }
                                                    fcva.y(arrayList2, arrayList3);
                                                    dipkVar4 = dipkVar5;
                                                    fCeil = f82;
                                                    jFloatToRawIntBits = j11;
                                                }
                                                list22 = arrayList2;
                                            }
                                            dipkVar3 = dipkVar4;
                                            j10 = jFloatToRawIntBits;
                                            List listAm = fcva.am(fcva.aa(list22, fddu.f((int) (list22.size() / i18), 1)), i18);
                                            arrayList = new ArrayList(fcva.p(listAm, 10));
                                            Iterator it2 = listAm.iterator();
                                            while (it2.hasNext()) {
                                                Iterator it3 = ((List) it2.next()).iterator();
                                                if (!it3.hasNext()) {
                                                    throw new NoSuchElementException();
                                                }
                                                Object next = it3.next();
                                                if (it3.hasNext()) {
                                                    int i22 = ((diph) next).a;
                                                    while (true) {
                                                        Object next2 = it3.next();
                                                        i17 = i18;
                                                        int i23 = ((diph) next2).a;
                                                        int i24 = i22 < i23 ? i23 : i22;
                                                        if (i22 < i23) {
                                                            next = next2;
                                                        }
                                                        if (!it3.hasNext()) {
                                                            break;
                                                        }
                                                        i18 = i17;
                                                        i22 = i24;
                                                    }
                                                } else {
                                                    i17 = i18;
                                                }
                                                arrayList.add(new diph(((diph) next).a));
                                                i18 = i17;
                                            }
                                        }
                                        int i25 = i18;
                                        final List list3 = arrayList;
                                        final float size = list3.size();
                                        float size2 = (i25 - list3.size()) * fD2;
                                        if (!dipv.a(dipkVar3)) {
                                            size2 /= 2.0f;
                                        }
                                        final fdap fdapVar3 = fdapVar22;
                                        final hox hoxVar2 = hoxVar;
                                        hoxVar2.b(new fddm(size2, (list3.size() * fD2) + size2));
                                        final long j12 = (j10 << 32) | (jFloatToRawIntBits2 & j9);
                                        return iewVar.p(new fdap() { // from class: dipo
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj2) {
                                                dipo dipoVar = this;
                                                imw imwVar = (imw) obj2;
                                                imwVar.getClass();
                                                int i26 = 0;
                                                for (Object obj3 : list3) {
                                                    int i27 = i26 + 1;
                                                    if (i26 < 0) {
                                                        fcva.m();
                                                    }
                                                    hox hoxVar3 = hoxVar2;
                                                    long j13 = j12;
                                                    float f9 = fD;
                                                    float f10 = f72;
                                                    float f11 = fD2;
                                                    float f12 = size;
                                                    fdap fdapVar4 = fdapVar3;
                                                    float f13 = fD3;
                                                    float f14 = fIntBitsToFloat;
                                                    float f15 = ((diph) obj3).a;
                                                    float f16 = i26;
                                                    long j14 = ((ije) fdapVar4.invoke(Float.valueOf(f16 / f12))).i;
                                                    fddm fddmVarB22 = dipt.b(hoxVar3);
                                                    fddmVarB22.getClass();
                                                    long jFloatToRawIntBits3 = Float.floatToRawIntBits(((Number) fddmVarB22.c()).floatValue() + (f16 * f11));
                                                    imwVar = imwVar;
                                                    imy.o(imwVar, j14, (Float.floatToRawIntBits(f10 - (fddu.c((f15 * f14) / 100.0f, f13) / 2.0f)) & 4294967295L) | (jFloatToRawIntBits3 << 32), (Float.floatToRawIntBits(r2) & 4294967295L) | (Float.floatToRawIntBits(f9) << 32), j13, null, 0.0f, 240);
                                                    dipoVar = this;
                                                    i26 = i27;
                                                }
                                                return fctx.a;
                                            }
                                        });
                                    }
                                };
                                hmwVar.af(objS3);
                                hmwVar.ab();
                                ecz.b(ifb.b(icsVarC2, (fdap) objS3), hmlVarC, i8);
                                j6 = j4;
                                icsVar2 = icsVar42;
                                j7 = j5;
                            }
                        }
                    }
                }
            }
            final float f72 = f3;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        i4 = i2 & 16;
        if (i4 != 0) {
        }
        f3 = f;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        final float f722 = f3;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fddm b(hox hoxVar) {
        return (fddm) hoxVar.a();
    }
}
