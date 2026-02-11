package defpackage;

import android.database.Cursor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bsmh extends dqqf implements bsln {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bsmh(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bsmo bsmoVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, bsmv.a, dqwjVar, dqtmVar, bsmoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bsjt();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    @Override // defpackage.bsln
    public final basd c() {
        return basd.a(getString(cO(0, bsmv.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsln
    public final ekgb e() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (o() != null) {
                ekfwVar.h(o());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f() {
        return getInt(cO(9, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04b1  */
    @Override // defpackage.dqqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb fI(dqth dqthVar) {
        basd[] basdVarArr;
        int i;
        long[] jArrC;
        long[] jArr;
        String[] strArr;
        String[] strArr2;
        int[] iArr;
        long[] jArr2;
        boolean z;
        basd[] basdVarArr2;
        bvdv[] bvdvVarArr;
        bvdv[] bvdvVarArr2;
        eyga[] eygaVarArr;
        eyga[] eygaVarArr2;
        boolean[] zArrE;
        boolean[] zArr;
        boolean[] zArrE2;
        int i2;
        int i3;
        int i4;
        boolean[] zArr2;
        int i5;
        bvdv[] bvdvVarArr3;
        eyga eygaVar;
        dqwl dqwlVar = dqthVar.a;
        long[] jArrDC = dC(getString(dqthVar.h + 1));
        int length = jArrDC.length;
        if (length == 0 || (length == 1 && jArrDC[0] == -1)) {
            int i6 = ekgb.d;
            return ekoe.a;
        }
        HashSet hashSet = new HashSet();
        dqtm dqtmVar = this.d;
        boolean zDj = dj(0);
        boolean z2 = dqtmVar.b;
        if (!zDj) {
            basdVarArr = null;
        } else if (z2) {
            String[] strArrDu = du(getString(cO(0, bsmv.a)));
            int length2 = strArrDu.length;
            basd[] basdVarArr3 = new basd[length2];
            for (int i7 = 0; i7 < length2; i7++) {
                basdVarArr3[i7] = basd.a(strArrDu[i7]);
            }
            basdVarArr = (basd[]) dqru.D(null, basdVarArr3, new basd[0]);
        } else {
            basdVarArr = new basd[]{c()};
        }
        dqqf.dA(length, basdVarArr, new ejxr() { // from class: bslo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "rcs_message_id:".concat(String.valueOf(this.a.getString(0)));
            }
        });
        String[] strArr3 = dj(1) ? z2 ? (String[]) dqru.D(null, du(getString(cO(1, bsmv.a))), new String[0]) : new String[]{q()} : null;
        dqqf.dA(length, strArr3, new ejxr() { // from class: bslp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "remote_user_id:".concat(String.valueOf(this.a.getString(1)));
            }
        });
        String[] strArr4 = dj(2) ? z2 ? (String[]) dqru.D(null, du(getString(cO(2, bsmv.a))), new String[0]) : new String[]{r()} : null;
        dqqf.dA(length, strArr4, new ejxr() { // from class: bslq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "self_identity:".concat(String.valueOf(this.a.getString(2)));
            }
        });
        String[] strArr5 = dj(3) ? z2 ? (String[]) dqru.D(null, du(getString(cO(3, bsmv.a))), new String[0]) : new String[]{o()} : null;
        dqqf.dA(length, strArr5, new ejxr() { // from class: bslr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "raw_text:".concat(String.valueOf(this.a.getString(3)));
            }
        });
        String[] strArr6 = dj(4) ? z2 ? (String[]) dqru.D(null, du(getString(cO(4, bsmv.a))), new String[0]) : new String[]{m()} : null;
        dqqf.dA(length, strArr6, new ejxr() { // from class: bsls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "content_type:".concat(String.valueOf(this.a.getString(4)));
            }
        });
        String[] strArr7 = dj(5) ? z2 ? (String[]) dqru.D(null, du(getString(cO(5, bsmv.a))), new String[0]) : new String[]{p()} : null;
        dqqf.dA(length, strArr7, new ejxr() { // from class: bslt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "remote_instance:".concat(String.valueOf(this.a.getString(5)));
            }
        });
        long[] jArrC2 = dj(6) ? z2 ? dqru.C(null, dt(getString(cO(6, bsmv.a)))) : new long[]{h()} : null;
        dqqf.dz(length, jArrC2, new ejxr() { // from class: bslu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "sent_timestamp:".concat(String.valueOf(this.a.getString(6)));
            }
        });
        if (!dj(7)) {
            i = 0;
            jArrC = null;
        } else if (z2) {
            i = 0;
            jArrC = dqru.C(null, dt(getString(cO(7, bsmv.a))));
        } else {
            i = 0;
            jArrC = new long[]{g()};
        }
        dqqf.dz(length, jArrC, new ejxr() { // from class: bslv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "received_timestamp:".concat(String.valueOf(this.a.getString(7)));
            }
        });
        if (!dj(8)) {
            jArr = jArrDC;
            strArr = null;
        } else if (z2) {
            jArr = jArrDC;
            strArr = (String[]) dqru.D(null, du(getString(cO(8, bsmv.a))), new String[i]);
        } else {
            jArr = jArrDC;
            String[] strArr8 = new String[1];
            strArr8[i] = s();
            strArr = strArr8;
        }
        dqqf.dA(length, strArr, new ejxr() { // from class: bslw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "sip_alias:".concat(String.valueOf(this.a.getString(8)));
            }
        });
        int[] iArrA = dj(9) ? z2 ? dqru.A(null, ds(getString(cO(9, bsmv.a)))) : new int[]{f()} : null;
        dqqf.dy(length, iArrA, new ejxr() { // from class: bslx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "spam_verdict:".concat(String.valueOf(this.a.getString(9)));
            }
        });
        long[] jArrC3 = dj(10) ? z2 ? dqru.C(null, dt(getString(cO(10, bsmv.a)))) : new long[]{i()} : null;
        dqqf.dz(length, jArrC3, new ejxr() { // from class: bsly
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "session_id:".concat(String.valueOf(this.a.getString(10)));
            }
        });
        if (!dj(11)) {
            strArr2 = strArr;
            iArr = iArrA;
            jArr2 = jArrC;
            z = z2;
            basdVarArr2 = basdVarArr;
            bvdvVarArr = null;
        } else if (z2) {
            strArr2 = strArr;
            int[] iArrDs = ds(getString(cO(11, bsmv.a)));
            bvdv[] bvdvVarArrValues = bvdv.values();
            iArr = iArrA;
            int length3 = bvdvVarArrValues.length;
            jArr2 = jArrC;
            bvdv[] bvdvVarArr4 = new bvdv[iArrDs.length];
            z = z2;
            basdVarArr2 = basdVarArr;
            for (int i8 = 0; i8 < iArrDs.length; i8++) {
                int i9 = iArrDs[i8];
                if (i9 >= length3) {
                    throw new IllegalStateException();
                }
                bvdvVarArr4[i8] = bvdvVarArrValues[i9];
            }
            bvdvVarArr = (bvdv[]) dqru.D(null, bvdvVarArr4, new bvdv[0]);
        } else {
            strArr2 = strArr;
            iArr = iArrA;
            jArr2 = jArrC;
            z = z2;
            basdVarArr2 = basdVarArr;
            bvdvVarArr = new bvdv[]{j()};
        }
        dqqf.dA(length, bvdvVarArr, new ejxr() { // from class: bslz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "message_status:".concat(String.valueOf(this.a.getString(11)));
            }
        });
        if (!dj(12)) {
            bvdvVarArr2 = bvdvVarArr;
            eygaVarArr = null;
        } else if (z) {
            List listDf = df(getString(cO(12, bsmv.a)));
            eyga[] eygaVarArr3 = new eyga[listDf.size()];
            Iterator it = listDf.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                try {
                    byte[] bArrZ = dqru.z((String) it.next());
                    int i11 = i10 + 1;
                    if (bArrZ == null) {
                        bvdvVarArr3 = bvdvVarArr;
                        eygaVar = null;
                    } else {
                        bvdvVarArr3 = bvdvVarArr;
                        try {
                            eygaVar = (eyga) evsn.parseFrom(eyga.a, bArrZ);
                        } catch (Throwable unused) {
                            i10 = i11;
                            eygaVarArr3[i10] = null;
                            i10++;
                            bvdvVarArr = bvdvVarArr3;
                        }
                    }
                    eygaVarArr3[i10] = eygaVar;
                    i10 = i11;
                } catch (Throwable unused2) {
                    bvdvVarArr3 = bvdvVarArr;
                }
                bvdvVarArr = bvdvVarArr3;
            }
            bvdvVarArr2 = bvdvVarArr;
            eygaVarArr = (eyga[]) dqru.D(null, eygaVarArr3, new eyga[0]);
        } else {
            bvdvVarArr2 = bvdvVarArr;
            eygaVarArr = new eyga[]{k()};
        }
        dqqf.dA(length, eygaVarArr, new ejxr() { // from class: bsma
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "custom_headers:".concat(String.valueOf(this.a.getString(12)));
            }
        });
        boolean[] zArrE3 = dj(13) ? z ? dqru.E(null, dv(getString(cO(13, bsmv.a)))) : new boolean[]{v()} : null;
        dqqf.dB(length, zArrE3, new ejxr() { // from class: bsmb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_group:".concat(String.valueOf(this.a.getString(13)));
            }
        });
        String[] strArr9 = dj(14) ? z ? (String[]) dqru.D(null, du(getString(cO(14, bsmv.a))), new String[0]) : new String[]{n()} : null;
        dqqf.dA(length, strArr9, new ejxr() { // from class: bsmc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "conversation_id:".concat(String.valueOf(this.a.getString(14)));
            }
        });
        String[] strArr10 = dj(15) ? z ? (String[]) dqru.D(null, du(getString(cO(15, bsmv.a))), new String[0]) : new String[]{l()} : null;
        dqqf.dA(length, strArr10, new ejxr() { // from class: bsmd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "conference_uri:".concat(String.valueOf(this.a.getString(15)));
            }
        });
        boolean[] zArrE4 = dj(16) ? z ? dqru.E(null, dv(getString(cO(16, bsmv.a)))) : new boolean[]{t()} : null;
        dqqf.dB(length, zArrE4, new ejxr() { // from class: bsme
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_delivery_report_requested:".concat(String.valueOf(this.a.getString(16)));
            }
        });
        if (!dj(17)) {
            eygaVarArr2 = eygaVarArr;
            zArrE = null;
        } else if (z) {
            eygaVarArr2 = eygaVarArr;
            zArrE = dqru.E(null, dv(getString(cO(17, bsmv.a))));
        } else {
            eygaVarArr2 = eygaVarArr;
            zArrE = new boolean[]{u()};
        }
        dqqf.dB(length, zArrE, new ejxr() { // from class: bsmf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_display_report_requested:".concat(String.valueOf(this.a.getString(17)));
            }
        });
        if (!dj(18)) {
            zArr = zArrE;
            zArrE2 = null;
        } else {
            if (!z) {
                zArr = zArrE;
                i2 = 0;
                zArrE2 = new boolean[]{w()};
                dqqf.dB(length, zArrE2, new ejxr() { // from class: bsmg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "is_negative_delivery_report_requested:".concat(String.valueOf(this.a.getString(18)));
                    }
                });
                ekfw ekfwVar = new ekfw();
                i3 = i2;
                while (i3 < length) {
                    long j = jArr[i3];
                    if (j > 0) {
                        i4 = i3;
                        if (!hashSet.contains(Long.valueOf(j))) {
                            hashSet.add(Long.valueOf(jArr[i4]));
                            String[] strArr11 = bsmv.a;
                            bsjy bsjyVar = new bsjy();
                            bsjyVar.aF();
                            bsjyVar.aD();
                            long j2 = jArr[i4];
                            zArr2 = zArrE3;
                            if (basdVarArr2 != null) {
                                bsjyVar.m(basdVarArr2[i4]);
                            }
                            if (strArr3 != null) {
                                bsjyVar.p(strArr3[i4]);
                            }
                            if (strArr4 != null) {
                                bsjyVar.q(strArr4[i4]);
                            }
                            if (strArr5 != null) {
                                bsjyVar.l(strArr5[i4]);
                            }
                            if (strArr6 != null) {
                                bsjyVar.d(strArr6[i4]);
                            }
                            if (strArr7 != null) {
                                bsjyVar.o(strArr7[i4]);
                            }
                            i5 = length;
                            if (jArrC2 != null) {
                                bsjyVar.r(jArrC2[i4]);
                            }
                            if (jArr2 != null) {
                                bsjyVar.n(jArr2[i4]);
                            }
                            if (strArr2 != null) {
                                bsjyVar.t(strArr2[i4]);
                            }
                            if (iArr != null) {
                                bsjyVar.u(iArr[i4]);
                            }
                            if (jArrC3 != null) {
                                bsjyVar.s(jArrC3[i4]);
                            }
                            if (bvdvVarArr2 != null) {
                                bsjyVar.k(bvdvVarArr2[i4]);
                            }
                            if (eygaVarArr2 != null) {
                                bsjyVar.f(eygaVarArr2[i4]);
                            }
                            if (zArr2 != null) {
                                bsjyVar.i(zArr2[i4]);
                            }
                            if (strArr9 != null) {
                                bsjyVar.e(strArr9[i4]);
                            }
                            if (strArr10 != null) {
                                bsjyVar.c(strArr10[i4]);
                            }
                            if (zArrE4 != null) {
                                bsjyVar.g(zArrE4[i4]);
                            }
                            if (zArr != null) {
                                bsjyVar.h(zArr[i4]);
                            }
                            if (zArrE2 != null) {
                                bsjyVar.j(zArrE2[i4]);
                            }
                            ekfwVar.h(bsjyVar.a(new Supplier() { // from class: bsjv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    return new bsjt();
                                }
                            }));
                        }
                        i3 = i4 + 1;
                        zArrE3 = zArr2;
                        length = i5;
                    } else {
                        i4 = i3;
                    }
                    zArr2 = zArrE3;
                    i5 = length;
                    i3 = i4 + 1;
                    zArrE3 = zArr2;
                    length = i5;
                }
                return ekfwVar.g();
            }
            zArr = zArrE;
            zArrE2 = dqru.E(null, dv(getString(cO(18, bsmv.a))));
        }
        i2 = 0;
        dqqf.dB(length, zArrE2, new ejxr() { // from class: bsmg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_negative_delivery_report_requested:".concat(String.valueOf(this.a.getString(18)));
            }
        });
        ekfw ekfwVar2 = new ekfw();
        i3 = i2;
        while (i3 < length) {
        }
        return ekfwVar2.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long g() {
        return getLong(cO(7, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h() {
        return getLong(cO(6, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long i() {
        return getLong(cO(10, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdv j() {
        bvdv[] bvdvVarArrValues = bvdv.values();
        int i = getInt(cO(11, bsmv.a));
        if (i < bvdvVarArrValues.length) {
            return bvdvVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eyga k() {
        byte[] blob = getBlob(cO(12, bsmv.a));
        if (blob == null) {
            return null;
        }
        try {
            return (eyga) evsn.parseFrom(eyga.a, blob, evrr.a());
        } catch (Throwable unused) {
            return eyga.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String l() {
        return getString(cO(15, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m() {
        return getString(cO(4, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String n() {
        return getString(cO(14, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String o() {
        return getString(cO(3, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String p() {
        return getString(cO(5, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String q() {
        return getString(cO(1, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String r() {
        return getString(cO(2, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String s() {
        return getString(cO(8, bsmv.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t() {
        return getInt(cO(16, bsmv.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u() {
        return getInt(cO(17, bsmv.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean v() {
        return getInt(cO(13, bsmv.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean w() {
        return getInt(cO(18, bsmv.a)) == 1;
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
