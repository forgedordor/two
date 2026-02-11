package defpackage;

import android.database.Cursor;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bsbe extends dqqf implements brzj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bsbe(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bsbm bsbmVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, ParticipantsTable.a, dqwjVar, dqtmVar, bsbmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int A() {
        return getInt(cO(26, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long B() {
        return getLong(cO(34, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long C() {
        return getLong(cO(10, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri D() {
        String string = getString(cO(15, ParticipantsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final alwm E() {
        return alwm.b(getInt(cO(39, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final anuc F() {
        byte[] blob = getBlob(cO(44, ParticipantsTable.a));
        if (blob == null) {
            return null;
        }
        try {
            return (anuc) evsn.parseFrom(anuc.a, blob, evrr.a());
        } catch (Throwable unused) {
            return anuc.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcm G() {
        return axcn.a(getString(cO(1, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcm H() {
        return axcn.a(getString(cO(2, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bbaj I() {
        return bbam.a(getString(cO(40, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final chpm J() {
        return chpm.b(getInt(cO(43, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final chpq K() {
        return chpq.b(getInt(cO(41, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String L() {
        return getString(cO(27, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String M() {
        return getString(cO(30, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String N() {
        return cssq.a(getString(cO(8, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String O() {
        return getString(cO(24, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String P() {
        return cssq.a(getString(cO(9, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String Q() {
        return cssb.a(getString(cO(7, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String R() {
        return getString(cO(37, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String S() {
        return cssq.a(getString(cO(13, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String T() {
        return cssq.a(getString(cO(12, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String U() {
        return getString(cO(17, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String V() {
        return getString(cO(32, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String W() {
        return getString(cO(11, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String X() {
        return getString(cO(22, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Y() {
        return getInt(cO(35, ParticipantsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Z() {
        return getInt(cO(45, ParticipantsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aa() {
        return getInt(cO(36, ParticipantsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] ab() {
        return getBlob(cO(33, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cpyi[] ac() {
        int[] iArrDs = ds(getString(cO(38, ParticipantsTable.a)));
        cpyi[] cpyiVarArrValues = cpyi.values();
        int length = cpyiVarArrValues.length;
        cpyi[] cpyiVarArr = new cpyi[iArrDs.length];
        for (int i = 0; i < iArrDs.length; i++) {
            int i2 = iArrDs[i];
            if (i2 >= length) {
                throw new IllegalStateException();
            }
            cpyiVarArr[i] = cpyiVarArrValues[i2];
        }
        return (cpyi[]) dqru.D(null, cpyiVarArr, new cpyi[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] ad() {
        return (String[]) dqru.D(null, du(getString(cO(27, ParticipantsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] ae() {
        return (String[]) dqru.D(null, du(getString(cO(30, ParticipantsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean[] af() {
        return dqru.E(null, dv(getString(cO(21, ParticipantsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new brvl();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    @Override // defpackage.brzj
    public final int c() {
        return getInt(cO(29, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final long e() {
        return getLong(cO(16, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final Uri f() {
        String string = getString(cO(14, ParticipantsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0c49 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.dqqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb fI(dqth dqthVar) {
        axcm[] axcmVarArr;
        axcm[] axcmVarArr2;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        long[] jArr;
        String[] strArr5;
        String[] strArr6;
        String[] strArr7;
        String[] strArr8;
        String[] strArr9;
        String[] strArr10;
        String[] strArr11;
        String[] strArr12;
        String[] strArr13;
        Uri[] uriArr;
        Uri[] uriArr2;
        Uri[] uriArr3;
        Uri[] uriArr4;
        long[] jArr2;
        String[] strArr14;
        String[] strArr15;
        int[] iArrA;
        int[] iArr;
        int[] iArrA2;
        int[] iArr2;
        boolean[] zArrAf;
        boolean[] zArr;
        int[] iArr3;
        String[] strArr16;
        String[] strArr17;
        int[] iArr4;
        String[] strArr18;
        String[] strArr19;
        int[] iArrA3;
        int[] iArr5;
        String[] strArrAd;
        String[] strArr20;
        boolean[] zArrE;
        boolean[] zArr2;
        int[] iArrA4;
        int[] iArr6;
        String[] strArrAe;
        String[] strArr21;
        int[] iArr7;
        String[] strArr22;
        boolean z;
        String[] strArr23;
        bvdz[] bvdzVarArr;
        bvdz[] bvdzVarArr2;
        boolean[] zArrE2;
        boolean[] zArr3;
        String[] strArr24;
        String[] strArr25;
        String[] strArr26;
        cpyi[] cpyiVarArr;
        byte[][] bArr;
        alwm[] alwmVarArr;
        bbaj[] bbajVarArr;
        bbaj[] bbajVarArr2;
        alwm[] alwmVarArr2;
        chpq[] chpqVarArr;
        chpq[] chpqVarArr2;
        chpq[] chpqVarArr3;
        chpq[] chpqVarArr4;
        chpm[] chpmVarArr;
        chpm[] chpmVarArr2;
        anuc[] anucVarArr;
        boolean[] zArrE3;
        int i;
        int i2;
        anuc[] anucVarArr2;
        int i3;
        int i4;
        Iterator it;
        anuc anucVar;
        dqwl dqwlVar = dqthVar.a;
        long[] jArrDC = dC(getString(dqthVar.h + 1));
        int length = jArrDC.length;
        if (length == 0 || (length == 1 && jArrDC[0] == -1)) {
            int i5 = ekgb.d;
            return ekoe.a;
        }
        HashSet hashSet = new HashSet();
        dqtm dqtmVar = this.d;
        boolean zDj = dj(0);
        boolean z2 = dqtmVar.b;
        String[] strArr27 = zDj ? z2 ? (String[]) dqru.D(null, du(getString(cO(0, ParticipantsTable.a))), new String[0]) : new String[]{o()} : null;
        dqqf.dA(length, strArr27, new ejxr() { // from class: brzk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "_id:".concat(String.valueOf(this.a.getString(0)));
            }
        });
        if (!dj(1)) {
            axcmVarArr = null;
        } else if (z2) {
            String[] strArrDu = du(getString(cO(1, ParticipantsTable.a)));
            int length2 = strArrDu.length;
            axcm[] axcmVarArr3 = new axcm[length2];
            for (int i6 = 0; i6 < length2; i6++) {
                axcmVarArr3[i6] = axcn.a(strArrDu[i6]);
            }
            axcmVarArr = (axcm[]) dqru.D(null, axcmVarArr3, new axcm[0]);
        } else {
            axcmVarArr = new axcm[]{G()};
        }
        dqqf.dA(length, axcmVarArr, new ejxr() { // from class: brzm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "my_identity_token:".concat(String.valueOf(this.a.getString(1)));
            }
        });
        if (!dj(2)) {
            axcmVarArr2 = null;
        } else if (z2) {
            String[] strArrDu2 = du(getString(cO(2, ParticipantsTable.a)));
            int length3 = strArrDu2.length;
            axcm[] axcmVarArr4 = new axcm[length3];
            for (int i7 = 0; i7 < length3; i7++) {
                axcmVarArr4[i7] = axcn.a(strArrDu2[i7]);
            }
            axcmVarArr2 = (axcm[]) dqru.D(null, axcmVarArr4, new axcm[0]);
        } else {
            axcmVarArr2 = new axcm[]{H()};
        }
        dqqf.dA(length, axcmVarArr2, new ejxr() { // from class: brzy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "my_identity_token_foreign_key:".concat(String.valueOf(this.a.getString(2)));
            }
        });
        int[] iArrA5 = dj(3) ? z2 ? dqru.A(null, ds(getString(cO(3, ParticipantsTable.a)))) : new int[]{y()} : null;
        dqqf.dy(length, iArrA5, new ejxr() { // from class: bsak
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "sub_id:".concat(String.valueOf(this.a.getString(3)));
            }
        });
        int[] iArrA6 = dj(4) ? z2 ? dqru.A(null, ds(getString(cO(4, ParticipantsTable.a)))) : new int[]{x()} : null;
        dqqf.dy(length, iArrA6, new ejxr() { // from class: bsas
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "sim_slot_id:".concat(String.valueOf(this.a.getString(4)));
            }
        });
        if (!dj(5)) {
            strArr = null;
        } else if (z2) {
            String[] strArrDu3 = du(getString(cO(5, ParticipantsTable.a)));
            for (int i8 = 0; i8 < strArrDu3.length; i8++) {
                strArrDu3[i8] = cssb.a(strArrDu3[i8]);
            }
            strArr = (String[]) dqru.D(null, strArrDu3, new String[0]);
        } else {
            strArr = new String[]{p()};
        }
        dqqf.dA(length, strArr, new ejxr() { // from class: bsat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "normalized_destination:".concat(String.valueOf(this.a.getString(5)));
            }
        });
        if (!dj(6)) {
            strArr2 = null;
        } else if (z2) {
            String[] strArrDu4 = du(getString(cO(6, ParticipantsTable.a)));
            for (int i9 = 0; i9 < strArrDu4.length; i9++) {
                strArrDu4[i9] = cssb.a(strArrDu4[i9]);
            }
            strArr2 = (String[]) dqru.D(null, strArrDu4, new String[0]);
        } else {
            strArr2 = new String[]{q()};
        }
        dqqf.dA(length, strArr2, new ejxr() { // from class: bsau
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "send_destination:".concat(String.valueOf(this.a.getString(6)));
            }
        });
        if (!dj(7)) {
            strArr3 = null;
        } else if (z2) {
            String[] strArrDu5 = du(getString(cO(7, ParticipantsTable.a)));
            for (int i10 = 0; i10 < strArrDu5.length; i10++) {
                strArrDu5[i10] = cssb.a(strArrDu5[i10]);
            }
            strArr3 = (String[]) dqru.D(null, strArrDu5, new String[0]);
        } else {
            strArr3 = new String[]{Q()};
        }
        dqqf.dA(length, strArr3, new ejxr() { // from class: bsav
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "display_destination:".concat(String.valueOf(this.a.getString(7)));
            }
        });
        if (!dj(8)) {
            strArr4 = null;
        } else if (z2) {
            String[] strArrDu6 = du(getString(cO(8, ParticipantsTable.a)));
            for (int i11 = 0; i11 < strArrDu6.length; i11++) {
                strArrDu6[i11] = cssq.a(strArrDu6[i11]);
            }
            strArr4 = (String[]) dqru.D(null, strArrDu6, new String[0]);
        } else {
            strArr4 = new String[]{N()};
        }
        dqqf.dA(length, strArr4, new ejxr() { // from class: bsaw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "comparable_destination:".concat(String.valueOf(this.a.getString(8)));
            }
        });
        if (!dj(9)) {
            jArr = jArrDC;
            strArr5 = null;
        } else if (z2) {
            String[] strArrDu7 = du(getString(cO(9, ParticipantsTable.a)));
            jArr = jArrDC;
            for (int i12 = 0; i12 < strArrDu7.length; i12++) {
                strArrDu7[i12] = cssq.a(strArrDu7[i12]);
            }
            strArr5 = (String[]) dqru.D(null, strArrDu7, new String[0]);
        } else {
            jArr = jArrDC;
            strArr5 = new String[]{P()};
        }
        dqqf.dA(length, strArr5, new ejxr() { // from class: bsax
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "country_code:".concat(String.valueOf(this.a.getString(9)));
            }
        });
        long[] jArrC = dj(10) ? z2 ? dqru.C(null, dt(getString(cO(10, ParticipantsTable.a)))) : new long[]{C()} : null;
        dqqf.dz(length, jArrC, new ejxr() { // from class: brzv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "recipient_id:".concat(String.valueOf(this.a.getString(10)));
            }
        });
        if (!dj(11)) {
            strArr6 = strArr5;
            strArr7 = strArr2;
            strArr8 = null;
        } else if (z2) {
            strArr6 = strArr5;
            strArr7 = strArr2;
            strArr8 = (String[]) dqru.D(null, du(getString(cO(11, ParticipantsTable.a))), new String[0]);
        } else {
            strArr6 = strArr5;
            strArr7 = strArr2;
            strArr8 = new String[]{W()};
        }
        dqqf.dA(length, strArr8, new ejxr() { // from class: bsag
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "recipient_canonical_address:".concat(String.valueOf(this.a.getString(11)));
            }
        });
        if (!dj(12)) {
            strArr9 = strArr8;
            strArr10 = null;
        } else if (z2) {
            String[] strArrDu8 = du(getString(cO(12, ParticipantsTable.a)));
            strArr9 = strArr8;
            for (int i13 = 0; i13 < strArrDu8.length; i13++) {
                strArrDu8[i13] = cssq.a(strArrDu8[i13]);
            }
            strArr10 = (String[]) dqru.D(null, strArrDu8, new String[0]);
        } else {
            strArr9 = strArr8;
            strArr10 = new String[]{T()};
        }
        dqqf.dA(length, strArr10, new ejxr() { // from class: bsar
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "full_name:".concat(String.valueOf(this.a.getString(12)));
            }
        });
        if (!dj(13)) {
            strArr11 = strArr10;
            strArr12 = null;
        } else if (z2) {
            String[] strArrDu9 = du(getString(cO(13, ParticipantsTable.a)));
            strArr11 = strArr10;
            for (int i14 = 0; i14 < strArrDu9.length; i14++) {
                strArrDu9[i14] = cssq.a(strArrDu9[i14]);
            }
            strArr12 = (String[]) dqru.D(null, strArrDu9, new String[0]);
        } else {
            strArr11 = strArr10;
            strArr12 = new String[]{S()};
        }
        dqqf.dA(length, strArr12, new ejxr() { // from class: bsay
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "first_name:".concat(String.valueOf(this.a.getString(13)));
            }
        });
        if (!dj(14)) {
            strArr13 = strArr12;
            uriArr = null;
        } else if (z2) {
            String[] strArrDu10 = du(getString(cO(14, ParticipantsTable.a)));
            int length4 = strArrDu10.length;
            strArr13 = strArr12;
            Uri[] uriArr5 = new Uri[length4];
            int i15 = 0;
            int i16 = 0;
            while (i15 < length4) {
                String str = strArrDu10[i15];
                int i17 = i16 + 1;
                uriArr5[i16] = (str == null || str.length() == 0) ? null : Uri.parse(str);
                i15++;
                i16 = i17;
            }
            uriArr = (Uri[]) dqru.D(null, uriArr5, new Uri[0]);
        } else {
            strArr13 = strArr12;
            uriArr = new Uri[]{f()};
        }
        dqqf.dA(length, uriArr, new ejxr() { // from class: bsaz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "profile_photo_uri:".concat(String.valueOf(this.a.getString(14)));
            }
        });
        if (!dj(15)) {
            uriArr2 = uriArr;
            uriArr3 = null;
        } else if (z2) {
            String[] strArrDu11 = du(getString(cO(15, ParticipantsTable.a)));
            int length5 = strArrDu11.length;
            uriArr2 = uriArr;
            Uri[] uriArr6 = new Uri[length5];
            int i18 = 0;
            int i19 = 0;
            while (i18 < length5) {
                String str2 = strArrDu11[i18];
                int i20 = i19 + 1;
                uriArr6[i19] = (str2 == null || str2.length() == 0) ? null : Uri.parse(str2);
                i18++;
                i19 = i20;
            }
            uriArr3 = (Uri[]) dqru.D(null, uriArr6, new Uri[0]);
        } else {
            uriArr2 = uriArr;
            uriArr3 = new Uri[]{D()};
        }
        dqqf.dA(length, uriArr3, new ejxr() { // from class: bsba
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "contact_photo_uri:".concat(String.valueOf(this.a.getString(15)));
            }
        });
        long[] jArrC2 = dj(16) ? z2 ? dqru.C(null, dt(getString(cO(16, ParticipantsTable.a)))) : new long[]{e()} : null;
        dqqf.dz(length, jArrC2, new ejxr() { // from class: bsbb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "contact_id:".concat(String.valueOf(this.a.getString(16)));
            }
        });
        if (!dj(17)) {
            uriArr4 = uriArr3;
            jArr2 = jArrC2;
            strArr14 = null;
        } else if (z2) {
            uriArr4 = uriArr3;
            jArr2 = jArrC2;
            strArr14 = (String[]) dqru.D(null, du(getString(cO(17, ParticipantsTable.a))), new String[0]);
        } else {
            uriArr4 = uriArr3;
            jArr2 = jArrC2;
            strArr14 = new String[]{U()};
        }
        dqqf.dA(length, strArr14, new ejxr() { // from class: bsbc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "lookup_key:".concat(String.valueOf(this.a.getString(17)));
            }
        });
        int[] iArrA7 = dj(18) ? z2 ? dqru.A(null, ds(getString(cO(18, ParticipantsTable.a)))) : new int[]{t()} : null;
        dqqf.dy(length, iArrA7, new ejxr() { // from class: bsbd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "color_palette_index:".concat(String.valueOf(this.a.getString(18)));
            }
        });
        if (!dj(19)) {
            strArr15 = strArr14;
            iArrA = null;
        } else if (z2) {
            strArr15 = strArr14;
            iArrA = dqru.A(null, ds(getString(cO(19, ParticipantsTable.a))));
        } else {
            strArr15 = strArr14;
            iArrA = new int[]{u()};
        }
        dqqf.dy(length, iArrA, new ejxr() { // from class: brzl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "color_type:".concat(String.valueOf(this.a.getString(19)));
            }
        });
        if (!dj(20)) {
            iArr = iArrA;
            iArrA2 = null;
        } else if (z2) {
            iArr = iArrA;
            iArrA2 = dqru.A(null, ds(getString(cO(20, ParticipantsTable.a))));
        } else {
            iArr = iArrA;
            iArrA2 = new int[]{v()};
        }
        dqqf.dy(length, iArrA2, new ejxr() { // from class: brzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "extended_color:".concat(String.valueOf(this.a.getString(20)));
            }
        });
        if (!dj(21)) {
            iArr2 = iArrA2;
            zArrAf = null;
        } else if (z2) {
            iArr2 = iArrA2;
            zArrAf = af();
        } else {
            iArr2 = iArrA2;
            zArrAf = new boolean[]{r()};
        }
        dqqf.dB(length, zArrAf, new ejxr() { // from class: brzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "blocked:".concat(String.valueOf(this.a.getString(21)));
            }
        });
        if (!dj(22)) {
            zArr = zArrAf;
            iArr3 = iArrA7;
            strArr16 = null;
        } else if (z2) {
            zArr = zArrAf;
            iArr3 = iArrA7;
            strArr16 = (String[]) dqru.D(null, du(getString(cO(22, ParticipantsTable.a))), new String[0]);
        } else {
            zArr = zArrAf;
            iArr3 = iArrA7;
            strArr16 = new String[]{X()};
        }
        dqqf.dA(length, strArr16, new ejxr() { // from class: brzp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "subscription_name:".concat(String.valueOf(this.a.getString(22)));
            }
        });
        int[] iArrA8 = dj(23) ? z2 ? dqru.A(null, ds(getString(cO(23, ParticipantsTable.a)))) : new int[]{z()} : null;
        dqqf.dy(length, iArrA8, new ejxr() { // from class: brzq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "subscription_color:".concat(String.valueOf(this.a.getString(23)));
            }
        });
        if (!dj(24)) {
            strArr17 = strArr16;
            iArr4 = iArrA8;
            strArr18 = null;
        } else if (z2) {
            strArr17 = strArr16;
            iArr4 = iArrA8;
            strArr18 = (String[]) dqru.D(null, du(getString(cO(24, ParticipantsTable.a))), new String[0]);
        } else {
            strArr17 = strArr16;
            iArr4 = iArrA8;
            strArr18 = new String[]{O()};
        }
        dqqf.dA(length, strArr18, new ejxr() { // from class: brzr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "contact_destination:".concat(String.valueOf(this.a.getString(24)));
            }
        });
        int[] iArrA9 = dj(25) ? z2 ? dqru.A(null, ds(getString(cO(25, ParticipantsTable.a)))) : new int[]{w()} : null;
        dqqf.dy(length, iArrA9, new ejxr() { // from class: brzs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "participant_type:".concat(String.valueOf(this.a.getString(25)));
            }
        });
        if (!dj(26)) {
            strArr19 = strArr18;
            iArrA3 = null;
        } else if (z2) {
            strArr19 = strArr18;
            iArrA3 = dqru.A(null, ds(getString(cO(26, ParticipantsTable.a))));
        } else {
            strArr19 = strArr18;
            iArrA3 = new int[]{A()};
        }
        dqqf.dy(length, iArrA3, new ejxr() { // from class: brzt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "video_reachability:".concat(String.valueOf(this.a.getString(26)));
            }
        });
        if (!dj(27)) {
            iArr5 = iArrA3;
            strArrAd = null;
        } else if (z2) {
            iArr5 = iArrA3;
            strArrAd = ad();
        } else {
            iArr5 = iArrA3;
            strArrAd = new String[]{L()};
        }
        dqqf.dA(length, strArrAd, new ejxr() { // from class: brzu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "alias:".concat(String.valueOf(this.a.getString(27)));
            }
        });
        if (!dj(28)) {
            strArr20 = strArrAd;
            zArrE = null;
        } else if (z2) {
            strArr20 = strArrAd;
            zArrE = dqru.E(null, dv(getString(cO(28, ParticipantsTable.a))));
        } else {
            strArr20 = strArrAd;
            zArrE = new boolean[]{s()};
        }
        dqqf.dB(length, zArrE, new ejxr() { // from class: brzw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_spam:".concat(String.valueOf(this.a.getString(28)));
            }
        });
        if (!dj(29)) {
            zArr2 = zArrE;
            iArrA4 = null;
        } else if (z2) {
            zArr2 = zArrE;
            iArrA4 = dqru.A(null, ds(getString(cO(29, ParticipantsTable.a))));
        } else {
            zArr2 = zArrE;
            iArrA4 = new int[]{c()};
        }
        dqqf.dy(length, iArrA4, new ejxr() { // from class: brzx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_spam_source:".concat(String.valueOf(this.a.getString(29)));
            }
        });
        if (!dj(30)) {
            iArr6 = iArrA4;
            strArrAe = null;
        } else if (z2) {
            iArr6 = iArrA4;
            strArrAe = ae();
        } else {
            iArr6 = iArrA4;
            strArrAe = new String[]{M()};
        }
        dqqf.dA(length, strArrAe, new ejxr() { // from class: brzz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "cms_id:".concat(String.valueOf(this.a.getString(30)));
            }
        });
        if (!dj(31)) {
            strArr21 = strArrAe;
            iArr7 = iArrA9;
            strArr22 = strArr4;
            z = z2;
            strArr23 = strArr27;
            bvdzVarArr = null;
        } else if (z2) {
            strArr21 = strArrAe;
            int[] iArrDs = ds(getString(cO(31, ParticipantsTable.a)));
            bvdz[] bvdzVarArrValues = bvdz.values();
            iArr7 = iArrA9;
            int length6 = bvdzVarArrValues.length;
            strArr22 = strArr4;
            bvdz[] bvdzVarArr3 = new bvdz[iArrDs.length];
            z = z2;
            strArr23 = strArr27;
            for (int i21 = 0; i21 < iArrDs.length; i21++) {
                int i22 = iArrDs[i21];
                if (i22 >= length6) {
                    throw new IllegalStateException();
                }
                bvdzVarArr3[i21] = bvdzVarArrValues[i22];
            }
            bvdzVarArr = (bvdz[]) dqru.D(null, bvdzVarArr3, new bvdz[0]);
        } else {
            strArr21 = strArrAe;
            iArr7 = iArrA9;
            strArr22 = strArr4;
            z = z2;
            strArr23 = strArr27;
            bvdzVarArr = new bvdz[]{g()};
        }
        dqqf.dA(length, bvdzVarArr, new ejxr() { // from class: bsaa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "latest_verification_status:".concat(String.valueOf(this.a.getString(31)));
            }
        });
        String[] strArr28 = dj(32) ? z ? (String[]) dqru.D(null, du(getString(cO(32, ParticipantsTable.a))), new String[0]) : new String[]{V()} : null;
        dqqf.dA(length, strArr28, new ejxr() { // from class: bsab
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "profile_photo_blob_id:".concat(String.valueOf(this.a.getString(32)));
            }
        });
        byte[][] bArrF = dj(33) ? z ? dqru.F(null, dD(getString(cO(33, ParticipantsTable.a)))) : new byte[][]{ab()} : null;
        dqqf.dA(length, bArrF, new ejxr() { // from class: bsac
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "profile_photo_encryption_key:".concat(String.valueOf(this.a.getString(33)));
            }
        });
        long[] jArrC3 = dj(34) ? z ? dqru.C(null, dt(getString(cO(34, ParticipantsTable.a)))) : new long[]{B()} : null;
        dqqf.dz(length, jArrC3, new ejxr() { // from class: bsad
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "directory_id:".concat(String.valueOf(this.a.getString(34)));
            }
        });
        boolean[] zArrE4 = dj(35) ? z ? dqru.E(null, dv(getString(cO(35, ParticipantsTable.a)))) : new boolean[]{Y()} : null;
        dqqf.dB(length, zArrE4, new ejxr() { // from class: bsae
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_check_constraint_enabled_via_phenotype:".concat(String.valueOf(this.a.getString(35)));
            }
        });
        if (!dj(36)) {
            bvdzVarArr2 = bvdzVarArr;
            zArrE2 = null;
        } else if (z) {
            bvdzVarArr2 = bvdzVarArr;
            zArrE2 = dqru.E(null, dv(getString(cO(36, ParticipantsTable.a))));
        } else {
            bvdzVarArr2 = bvdzVarArr;
            zArrE2 = new boolean[]{aa()};
        }
        dqqf.dB(length, zArrE2, new ejxr() { // from class: bsaf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_valid_phone_number_data:".concat(String.valueOf(this.a.getString(36)));
            }
        });
        if (!dj(37)) {
            zArr3 = zArrE2;
            strArr24 = strArr28;
            strArr25 = null;
        } else if (z) {
            zArr3 = zArrE2;
            strArr24 = strArr28;
            strArr25 = (String[]) dqru.D(null, du(getString(cO(37, ParticipantsTable.a))), new String[0]);
        } else {
            zArr3 = zArrE2;
            strArr24 = strArr28;
            strArr25 = new String[]{R()};
        }
        dqqf.dA(length, strArr25, new ejxr() { // from class: bsah
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "duplicate_of:".concat(String.valueOf(this.a.getString(37)));
            }
        });
        cpyi[] cpyiVarArrAc = dj(38) ? z ? ac() : new cpyi[]{i()} : null;
        dqqf.dA(length, cpyiVarArrAc, new ejxr() { // from class: bsai
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "cms_life_cycle:".concat(String.valueOf(this.a.getString(38)));
            }
        });
        if (!dj(39)) {
            strArr26 = strArr25;
            cpyiVarArr = cpyiVarArrAc;
            bArr = bArrF;
            alwmVarArr = null;
        } else if (z) {
            strArr26 = strArr25;
            int[] iArrDs2 = ds(getString(cO(39, ParticipantsTable.a)));
            alwm[] alwmVarArr3 = new alwm[iArrDs2.length];
            cpyiVarArr = cpyiVarArrAc;
            bArr = bArrF;
            for (int i23 = 0; i23 < iArrDs2.length; i23++) {
                alwm alwmVarB = alwm.b(iArrDs2[i23]);
                if (alwmVarB == null) {
                    throw new IllegalStateException();
                }
                alwmVarArr3[i23] = alwmVarB;
            }
            alwmVarArr = (alwm[]) dqru.D(null, alwmVarArr3, new alwm[0]);
        } else {
            strArr26 = strArr25;
            cpyiVarArr = cpyiVarArrAc;
            bArr = bArrF;
            alwmVarArr = new alwm[]{E()};
        }
        dqqf.dA(length, alwmVarArr, new ejxr() { // from class: bsaj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "norm_ui_status:".concat(String.valueOf(this.a.getString(39)));
            }
        });
        if (!dj(40)) {
            bbajVarArr = null;
        } else if (z) {
            String[] strArrDu12 = du(getString(cO(40, ParticipantsTable.a)));
            int length7 = strArrDu12.length;
            bbaj[] bbajVarArr3 = new bbaj[length7];
            for (int i24 = 0; i24 < length7; i24++) {
                bbajVarArr3[i24] = bbam.a(strArrDu12[i24]);
            }
            bbajVarArr = (bbaj[]) dqru.D(null, bbajVarArr3, new bbaj[0]);
        } else {
            bbajVarArr = new bbaj[]{I()};
        }
        dqqf.dA(length, bbajVarArr, new ejxr() { // from class: bsal
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "last_modified_by_key:".concat(String.valueOf(this.a.getString(40)));
            }
        });
        if (!dj(41)) {
            bbajVarArr2 = bbajVarArr;
            alwmVarArr2 = alwmVarArr;
            chpqVarArr = null;
        } else if (z) {
            int[] iArrDs3 = ds(getString(cO(41, ParticipantsTable.a)));
            chpq[] chpqVarArr5 = new chpq[iArrDs3.length];
            bbajVarArr2 = bbajVarArr;
            alwmVarArr2 = alwmVarArr;
            for (int i25 = 0; i25 < iArrDs3.length; i25++) {
                chpq chpqVarB = chpq.b(iArrDs3[i25]);
                if (chpqVarB == null) {
                    throw new IllegalStateException();
                }
                chpqVarArr5[i25] = chpqVarB;
            }
            chpqVarArr = (chpq[]) dqru.D(null, chpqVarArr5, new chpq[0]);
        } else {
            bbajVarArr2 = bbajVarArr;
            alwmVarArr2 = alwmVarArr;
            chpqVarArr = new chpq[]{K()};
        }
        dqqf.dA(length, chpqVarArr, new ejxr() { // from class: bsam
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "name_source:".concat(String.valueOf(this.a.getString(41)));
            }
        });
        if (!dj(42)) {
            chpqVarArr2 = chpqVarArr;
            chpqVarArr3 = null;
        } else if (z) {
            int[] iArrDs4 = ds(getString(cO(42, ParticipantsTable.a)));
            chpq[] chpqVarArr6 = new chpq[iArrDs4.length];
            chpqVarArr2 = chpqVarArr;
            for (int i26 = 0; i26 < iArrDs4.length; i26++) {
                chpq chpqVarB2 = chpq.b(iArrDs4[i26]);
                if (chpqVarB2 == null) {
                    throw new IllegalStateException();
                }
                chpqVarArr6[i26] = chpqVarB2;
            }
            chpqVarArr3 = (chpq[]) dqru.D(null, chpqVarArr6, new chpq[0]);
        } else {
            chpqVarArr2 = chpqVarArr;
            chpqVarArr3 = new chpq[]{h()};
        }
        dqqf.dA(length, chpqVarArr3, new ejxr() { // from class: bsan
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "photo_source:".concat(String.valueOf(this.a.getString(42)));
            }
        });
        if (!dj(43)) {
            chpqVarArr4 = chpqVarArr3;
            chpmVarArr = null;
        } else if (z) {
            int[] iArrDs5 = ds(getString(cO(43, ParticipantsTable.a)));
            chpm[] chpmVarArr3 = new chpm[iArrDs5.length];
            chpqVarArr4 = chpqVarArr3;
            for (int i27 = 0; i27 < iArrDs5.length; i27++) {
                chpm chpmVarB = chpm.b(iArrDs5[i27]);
                if (chpmVarB == null) {
                    throw new IllegalStateException();
                }
                chpmVarArr3[i27] = chpmVarB;
            }
            chpmVarArr = (chpm[]) dqru.D(null, chpmVarArr3, new chpm[0]);
        } else {
            chpqVarArr4 = chpqVarArr3;
            chpmVarArr = new chpm[]{J()};
        }
        dqqf.dA(length, chpmVarArr, new ejxr() { // from class: bsao
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "profile_photo_user_preference:".concat(String.valueOf(this.a.getString(43)));
            }
        });
        if (!dj(44)) {
            chpmVarArr2 = chpmVarArr;
            anucVarArr = null;
        } else if (z) {
            List listDf = df(getString(cO(44, ParticipantsTable.a)));
            anuc[] anucVarArr3 = new anuc[listDf.size()];
            Iterator it2 = listDf.iterator();
            int i28 = 0;
            while (it2.hasNext()) {
                chpm[] chpmVarArr4 = chpmVarArr;
                try {
                    byte[] bArrZ = dqru.z((String) it2.next());
                    int i29 = i28 + 1;
                    if (bArrZ == null) {
                        it = it2;
                        anucVar = null;
                    } else {
                        it = it2;
                        try {
                            anucVar = (anuc) evsn.parseFrom(anuc.a, bArrZ);
                        } catch (Throwable unused) {
                            i28 = i29;
                            anucVarArr3[i28] = null;
                            i28++;
                            chpmVarArr = chpmVarArr4;
                            it2 = it;
                        }
                    }
                    anucVarArr3[i28] = anucVar;
                    i28 = i29;
                } catch (Throwable unused2) {
                    it = it2;
                }
                chpmVarArr = chpmVarArr4;
                it2 = it;
            }
            chpmVarArr2 = chpmVarArr;
            anucVarArr = (anuc[]) dqru.D(null, anucVarArr3, new anuc[0]);
        } else {
            chpmVarArr2 = chpmVarArr;
            anucVarArr = new anuc[]{F()};
        }
        dqqf.dA(length, anucVarArr, new ejxr() { // from class: bsap
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "contact_metadata:".concat(String.valueOf(this.a.getString(44)));
            }
        });
        if (!dj(45)) {
            zArrE3 = null;
        } else {
            if (!z) {
                i = 0;
                zArrE3 = new boolean[]{Z()};
                dqqf.dB(length, zArrE3, new ejxr() { // from class: bsaq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "is_enterprise_contact:".concat(String.valueOf(this.a.getString(45)));
                    }
                });
                ekfw ekfwVar = new ekfw();
                i2 = i;
                while (i2 < length) {
                    try {
                        long j = jArr[i2];
                        if (j <= 0 || hashSet.contains(Long.valueOf(j))) {
                            anucVarArr2 = anucVarArr;
                            i3 = length;
                            i4 = i2;
                        } else {
                            hashSet.add(Long.valueOf(jArr[i2]));
                            brvp brvpVarD = ParticipantsTable.d();
                            brvpVarD.aD();
                            long j2 = jArr[i2];
                            if (strArr23 != null) {
                                anucVarArr2 = anucVarArr;
                                brvpVarD.v(strArr23[i2]);
                            } else {
                                anucVarArr2 = anucVarArr;
                            }
                            if (axcmVarArr != null) {
                                brvpVarD.E(axcmVarArr[i2]);
                            }
                            if (axcmVarArr2 != null) {
                                brvpVarD.F(axcmVarArr2[i2]);
                            }
                            if (iArrA5 != null) {
                                brvpVarD.T(iArrA5[i2]);
                            }
                            if (iArrA6 != null) {
                                brvpVarD.S(iArrA6[i2]);
                            }
                            if (strArr != null) {
                                brvpVarD.I(strArr[i2]);
                            }
                            if (strArr7 != null) {
                                brvpVarD.R(strArr7[i2]);
                            }
                            if (strArr3 != null) {
                                brvpVarD.q(strArr3[i2]);
                            }
                            if (strArr22 != null) {
                                brvpVarD.j(strArr22[i2]);
                            }
                            if (strArr6 != null) {
                                brvpVarD.o(strArr6[i2]);
                            }
                            if (jArrC != null) {
                                i3 = length;
                                i4 = i2;
                                brvpVarD.Q(jArrC[i4]);
                            } else {
                                i3 = length;
                                i4 = i2;
                            }
                            if (strArr9 != null) {
                                brvpVarD.P(strArr9[i4]);
                            }
                            if (strArr11 != null) {
                                brvpVarD.u(strArr11[i4]);
                            }
                            if (strArr13 != null) {
                                brvpVarD.t(strArr13[i4]);
                            }
                            if (uriArr2 != null) {
                                brvpVarD.N(uriArr2[i4]);
                            }
                            if (uriArr4 != null) {
                                brvpVarD.n(uriArr4[i4]);
                            }
                            if (jArr2 != null) {
                                brvpVarD.l(jArr2[i4]);
                            }
                            if (strArr15 != null) {
                                brvpVarD.D(strArr15[i4]);
                            }
                            if (iArr3 != null) {
                                brvpVarD.h(iArr3[i4]);
                            }
                            if (iArr != null) {
                                brvpVarD.i(iArr[i4]);
                            }
                            if (iArr2 != null) {
                                brvpVarD.s(iArr2[i4]);
                            }
                            if (zArr != null) {
                                brvpVarD.e(zArr[i4]);
                            }
                            if (strArr17 != null) {
                                brvpVarD.V(strArr17[i4]);
                            }
                            if (iArr4 != null) {
                                brvpVarD.U(iArr4[i4]);
                            }
                            if (strArr19 != null) {
                                brvpVarD.k(strArr19[i4]);
                            }
                            if (iArr7 != null) {
                                brvpVarD.J(iArr7[i4]);
                            }
                            if (iArr5 != null) {
                                brvpVarD.W(iArr5[i4]);
                            }
                            if (strArr20 != null) {
                                brvpVarD.d(strArr20[i4]);
                            }
                            if (zArr2 != null) {
                                brvpVarD.y(zArr2[i4]);
                            }
                            if (iArr6 != null) {
                                brvpVarD.z(iArr6[i4]);
                            }
                            if (strArr21 != null) {
                                brvpVarD.f(strArr21[i4]);
                            }
                            if (bvdzVarArr2 != null) {
                                brvpVarD.C(bvdzVarArr2[i4]);
                            }
                            if (strArr24 != null) {
                                brvpVarD.L(strArr24[i4]);
                            }
                            if (bArr != null) {
                                brvpVarD.M(bArr[i4]);
                            }
                            if (jArrC3 != null) {
                                brvpVarD.p(jArrC3[i4]);
                            }
                            if (zArrE4 != null) {
                                brvpVarD.w(zArrE4[i4]);
                            }
                            if (zArr3 != null) {
                                brvpVarD.A(zArr3[i4]);
                            }
                            if (strArr26 != null) {
                                brvpVarD.r(strArr26[i4]);
                            }
                            if (cpyiVarArr != null) {
                                brvpVarD.g(cpyiVarArr[i4]);
                            }
                            if (alwmVarArr2 != null) {
                                brvpVarD.H(alwmVarArr2[i4]);
                            }
                            if (bbajVarArr2 != null) {
                                brvpVarD.B(bbajVarArr2[i4]);
                            }
                            if (chpqVarArr2 != null) {
                                brvpVarD.G(chpqVarArr2[i4]);
                            }
                            if (chpqVarArr4 != null) {
                                brvpVarD.K(chpqVarArr4[i4]);
                            }
                            if (chpmVarArr2 != null) {
                                brvpVarD.O(chpmVarArr2[i4]);
                            }
                            if (anucVarArr2 != null) {
                                brvpVarD.m(anucVarArr2[i4]);
                            }
                            if (zArrE3 != null) {
                                brvpVarD.x(zArrE3[i4]);
                            }
                            ekfwVar.h(brvpVarD.a());
                        }
                        i2 = i4 + 1;
                        length = i3;
                        anucVarArr = anucVarArr2;
                    } catch (dqod unused3) {
                    }
                }
                return ekfwVar.g();
            }
            zArrE3 = dqru.E(null, dv(getString(cO(45, ParticipantsTable.a))));
        }
        i = 0;
        dqqf.dB(length, zArrE3, new ejxr() { // from class: bsaq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return "is_enterprise_contact:".concat(String.valueOf(this.a.getString(45)));
            }
        });
        ekfw ekfwVar2 = new ekfw();
        i2 = i;
        while (i2 < length) {
        }
        return ekfwVar2.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final bvdz g() {
        bvdz[] bvdzVarArrValues = bvdz.values();
        int i = getInt(cO(31, ParticipantsTable.a));
        if (i < bvdzVarArrValues.length) {
            return bvdzVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final chpq h() {
        return chpq.b(getInt(cO(42, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final cpyi i() {
        cpyi[] cpyiVarArrValues = cpyi.values();
        int i = getInt(cO(38, ParticipantsTable.a));
        if (i < cpyiVarArrValues.length) {
            return cpyiVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final ekgb j() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (M() != null) {
                ekfwVar.h(M());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final ekgb k() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (o() != null) {
                ekfwVar.h(o());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final ekgb l() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (p() != null) {
                ekfwVar.h(p());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final ekgb m() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (q() != null) {
                ekfwVar.h(q());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final ekgb n() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            y();
            ekfwVar.h(Integer.valueOf(y()));
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final String o() {
        return getString(cO(0, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final String p() {
        return cssb.a(getString(cO(5, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final String q() {
        return cssb.a(getString(cO(6, ParticipantsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final boolean r() {
        return getInt(cO(21, ParticipantsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brzj
    public final boolean s() {
        return getInt(cO(28, ParticipantsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int t() {
        return getInt(cO(18, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int u() {
        return getInt(cO(19, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int v() {
        return getInt(cO(20, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int w() {
        return getInt(cO(25, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int x() {
        return getInt(cO(4, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int y() {
        return getInt(cO(3, ParticipantsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int z() {
        return getInt(cO(23, ParticipantsTable.a));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
