package defpackage;

import android.database.Cursor;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bsiv extends dqqf implements bsgt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public bsiv(dqsy dqsyVar, Cursor cursor, String[] strArr, dqxe[] dqxeVarArr, dqwj dqwjVar, dqtm dqtmVar, bsjc bsjcVar) {
        super(dqsyVar, cursor, strArr, dqxeVarArr, PartsTable.a, dqwjVar, dqtmVar, bsjcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long A() {
        return getLong(cO(12, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long B() {
        return getLong(cO(10, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri C() {
        String string = getString(cO(6, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri D() {
        String string = getString(cO(7, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType E() {
        return new ConversationIdType(getLong(cO(15, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageIdType F() {
        return new MessageIdType(getLong(cO(1, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdg G() {
        return bvdf.a(getString(cO(17, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdg H() {
        return bvdf.a(getString(cO(16, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdl I() {
        bvdl[] bvdlVarArrValues = bvdl.values();
        int i = getInt(cO(14, PartsTable.a));
        if (i < bvdlVarArrValues.length) {
            return bvdlVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdq J() {
        bvdq[] bvdqVarArrValues = bvdq.values();
        int i = getInt(cO(51, PartsTable.a));
        if (i < bvdqVarArrValues.length) {
            return bvdqVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdr K() {
        bvdr[] bvdrVarArrValues = bvdr.values();
        int i = getInt(cO(46, PartsTable.a));
        if (i < bvdrVarArrValues.length) {
            return bvdrVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdt L() {
        bvdt[] bvdtVarArrValues = bvdt.values();
        int i = getInt(cO(13, PartsTable.a));
        if (i < bvdtVarArrValues.length) {
            return bvdtVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdy M() {
        bvdy[] bvdyVarArrValues = bvdy.values();
        int i = getInt(cO(50, PartsTable.a));
        if (i < bvdyVarArrValues.length) {
            return bvdyVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvef N() {
        bvef[] bvefVarArrValues = bvef.values();
        int i = getInt(cO(48, PartsTable.a));
        if (i < bvefVarArrValues.length) {
            return bvefVarArrValues[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dqbw O() {
        byte[] blob = getBlob(cO(47, PartsTable.a));
        if (blob == null) {
            return null;
        }
        try {
            return (dqbw) evsn.parseFrom(dqbw.a, blob, evrr.a());
        } catch (Throwable unused) {
            return dqbw.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String P() {
        return getString(cO(27, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String Q() {
        return getString(cO(5, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String R() {
        return getString(cO(33, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String S() {
        return getString(cO(34, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String T() {
        return getString(cO(22, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String U() {
        return getString(cO(3, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String V() {
        return cssq.a(getString(cO(2, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean W() {
        return getInt(cO(43, PartsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean X() {
        return getInt(cO(31, PartsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Y() {
        return getInt(cO(38, PartsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Z() {
        return getInt(cO(42, PartsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] aA() {
        return (String[]) dqru.D(null, du(getString(cO(45, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean[] aB() {
        return dqru.E(null, dv(getString(cO(43, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean[] aC() {
        return dqru.E(null, dv(getString(cO(31, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean[] aD() {
        return dqru.E(null, dv(getString(cO(38, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[][] aE() {
        return dqru.F(null, dD(getString(cO(30, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[][] aF() {
        return dqru.F(null, dD(getString(cO(29, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[][] aG() {
        return dqru.F(null, dD(getString(cO(41, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aa() {
        return getInt(cO(52, PartsTable.a)) == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] ab() {
        return getBlob(cO(30, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] ac() {
        return getBlob(cO(29, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] ad() {
        return getBlob(cO(41, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] ae() {
        return getBlob(cO(40, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double[] af() {
        return dqru.H(dq(getString(cO(20, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int[] ag() {
        return dqru.A(null, ds(getString(cO(25, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int[] ah() {
        return dqru.A(null, ds(getString(cO(9, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] ai() {
        return dqru.C(null, dt(getString(cO(32, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] aj() {
        return dqru.C(null, dt(getString(cO(39, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] ak() {
        return dqru.C(null, dt(getString(cO(35, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] al() {
        return dqru.C(null, dt(getString(cO(44, PartsTable.a))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri[] am() {
        String[] strArrDu = du(getString(cO(23, PartsTable.a)));
        int length = strArrDu.length;
        Uri[] uriArr = new Uri[length];
        int i = 0;
        int i2 = 0;
        while (true) {
            Uri uri = null;
            if (i >= length) {
                return (Uri[]) dqru.D(null, uriArr, new Uri[0]);
            }
            String str = strArrDu[i];
            int i3 = i2 + 1;
            if (str != null && str.length() != 0) {
                uri = Uri.parse(str);
            }
            uriArr[i2] = uri;
            i++;
            i2 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType[] an() {
        long[] jArrDt = dt(getString(cO(15, PartsTable.a)));
        int length = jArrDt.length;
        ConversationIdType[] conversationIdTypeArr = new ConversationIdType[length];
        for (int i = 0; i < length; i++) {
            conversationIdTypeArr[i] = new ConversationIdType(jArrDt[i]);
        }
        return (ConversationIdType[]) dqru.D(null, conversationIdTypeArr, new ConversationIdType[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdl[] ao() {
        int[] iArrDs = ds(getString(cO(14, PartsTable.a)));
        bvdl[] bvdlVarArrValues = bvdl.values();
        int length = bvdlVarArrValues.length;
        bvdl[] bvdlVarArr = new bvdl[iArrDs.length];
        for (int i = 0; i < iArrDs.length; i++) {
            int i2 = iArrDs[i];
            if (i2 >= length) {
                throw new IllegalStateException();
            }
            bvdlVarArr[i] = bvdlVarArrValues[i2];
        }
        return (bvdl[]) dqru.D(null, bvdlVarArr, new bvdl[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdq[] ap() {
        int[] iArrDs = ds(getString(cO(51, PartsTable.a)));
        bvdq[] bvdqVarArrValues = bvdq.values();
        int length = bvdqVarArrValues.length;
        bvdq[] bvdqVarArr = new bvdq[iArrDs.length];
        for (int i = 0; i < iArrDs.length; i++) {
            int i2 = iArrDs[i];
            if (i2 >= length) {
                throw new IllegalStateException();
            }
            bvdqVarArr[i] = bvdqVarArrValues[i2];
        }
        return (bvdq[]) dqru.D(null, bvdqVarArr, new bvdq[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdr[] aq() {
        int[] iArrDs = ds(getString(cO(46, PartsTable.a)));
        bvdr[] bvdrVarArrValues = bvdr.values();
        int length = bvdrVarArrValues.length;
        bvdr[] bvdrVarArr = new bvdr[iArrDs.length];
        for (int i = 0; i < iArrDs.length; i++) {
            int i2 = iArrDs[i];
            if (i2 >= length) {
                throw new IllegalStateException();
            }
            bvdrVarArr[i] = bvdrVarArrValues[i2];
        }
        return (bvdr[]) dqru.D(null, bvdrVarArr, new bvdr[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] ar() {
        return (String[]) dqru.D(null, du(getString(cO(27, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] as() {
        return (String[]) dqru.D(null, du(getString(cO(26, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] at() {
        return (String[]) dqru.D(null, du(getString(cO(37, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] au() {
        return (String[]) dqru.D(null, du(getString(cO(28, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] av() {
        return (String[]) dqru.D(null, du(getString(cO(36, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] aw() {
        return (String[]) dqru.D(null, du(getString(cO(5, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] ax() {
        return (String[]) dqru.D(null, du(getString(cO(33, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] ay() {
        return (String[]) dqru.D(null, du(getString(cO(34, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] az() {
        return (String[]) dqru.D(null, du(getString(cO(0, PartsTable.a))), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqqf
    protected final /* synthetic */ dqpd b() {
        return new bsch();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method dqqf.c()V */
    @Override // defpackage.bsgt
    public final int c() {
        return getInt(cO(24, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final long e() {
        return getLong(cO(44, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final Uri f() {
        String string = getString(cO(23, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0c20  */
    @Override // defpackage.dqqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb fI(dqth dqthVar) {
        MessageIdType[] messageIdTypeArr;
        String[] strArr;
        Uri[] uriArr;
        Uri[] uriArr2;
        Uri[] uriArr3;
        long[] jArr;
        long[] jArrC;
        long[] jArr2;
        Uri[] uriArr4;
        Uri[] uriArr5;
        Uri[] uriArr6;
        long[] jArr3;
        int[] iArr;
        boolean z;
        String[] strArr2;
        bvdt[] bvdtVarArr;
        bvdt[] bvdtVarArr2;
        bvdg[] bvdgVarArr;
        bvdg[] bvdgVarArr2;
        bvdg[] bvdgVarArr3;
        double[] dArrH;
        double[] dArr;
        double[] dArrAf;
        double[] dArr2;
        bvdl[] bvdlVarArr;
        Uri[] uriArr7;
        Uri[] uriArr8;
        String[] strArr3;
        String[] strArr4;
        int[] iArrA;
        int[] iArr2;
        int[] iArrAg;
        int[] iArr3;
        String[] strArrAs;
        String[] strArr5;
        String[] strArrAr;
        String[] strArr6;
        String[] strArrAu;
        String[] strArr7;
        byte[][] bArrAF;
        byte[][] bArr;
        byte[][] bArrAE;
        byte[][] bArr2;
        boolean[] zArrAC;
        boolean[] zArr;
        long[] jArrAi;
        long[] jArr4;
        String[] strArrAx;
        String[] strArr8;
        String[] strArrAy;
        String[] strArr9;
        long[] jArrAk;
        long[] jArr5;
        String[] strArrAv;
        String[] strArr10;
        String[] strArrAt;
        String[] strArr11;
        boolean[] zArrAD;
        boolean[] zArr2;
        long[] jArrAj;
        long[] jArr6;
        byte[][] bArrF;
        byte[][] bArr3;
        byte[][] bArrAG;
        byte[][] bArr4;
        boolean[] zArrE;
        boolean[] zArr3;
        boolean[] zArrAB;
        boolean[] zArr4;
        long[] jArrAl;
        long[] jArr7;
        String[] strArrAA;
        String[] strArr12;
        bvdr[] bvdrVarArrAq;
        bvdr[] bvdrVarArr;
        Uri[] uriArr9;
        ConversationIdType[] conversationIdTypeArr;
        dqbw[] dqbwVarArr;
        dqbw[] dqbwVarArr2;
        bvdg[] bvdgVarArr4;
        bvef[] bvefVarArr;
        athh[] athhVarArr;
        athh[] athhVarArr2;
        bvef[] bvefVarArr2;
        bvdy[] bvdyVarArr;
        boolean[] zArrE2;
        int i;
        int i2;
        bvdy[] bvdyVarArr2;
        bvdq[] bvdqVarArr;
        Uri[] uriArr10;
        dqbw dqbwVar;
        dqwl dqwlVar = dqthVar.a;
        long[] jArrDC = dC(getString(dqthVar.h + 1));
        int length = jArrDC.length;
        if (length != 0) {
            int i3 = 0;
            if (length != 1 || jArrDC[0] != -1) {
                HashSet hashSet = new HashSet();
                boolean z2 = this.d.b;
                String[] strArrAz = dj(0) ? z2 ? az() : new String[]{p()} : null;
                dqqf.dA(length, strArrAz, new ejxr() { // from class: bsgu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "_id:".concat(String.valueOf(this.a.getString(0)));
                    }
                });
                if (!dj(1)) {
                    messageIdTypeArr = null;
                } else if (z2) {
                    long[] jArrDt = dt(getString(cO(1, PartsTable.a)));
                    int length2 = jArrDt.length;
                    MessageIdType[] messageIdTypeArr2 = new MessageIdType[length2];
                    for (int i4 = 0; i4 < length2; i4++) {
                        messageIdTypeArr2[i4] = new MessageIdType(jArrDt[i4]);
                    }
                    messageIdTypeArr = (MessageIdType[]) dqru.D(null, messageIdTypeArr2, new MessageIdType[0]);
                } else {
                    messageIdTypeArr = new MessageIdType[]{F()};
                }
                dqqf.dA(length, messageIdTypeArr, new ejxr() { // from class: bsgw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "message_id:".concat(String.valueOf(this.a.getString(1)));
                    }
                });
                if (!dj(2)) {
                    strArr = null;
                } else if (z2) {
                    String[] strArrDu = du(getString(cO(2, PartsTable.a)));
                    for (int i5 = 0; i5 < strArrDu.length; i5++) {
                        strArrDu[i5] = cssq.a(strArrDu[i5]);
                    }
                    strArr = (String[]) dqru.D(null, strArrDu, new String[0]);
                } else {
                    strArr = new String[]{V()};
                }
                dqqf.dA(length, strArr, new ejxr() { // from class: bshi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "text:".concat(String.valueOf(this.a.getString(2)));
                    }
                });
                String[] strArr13 = dj(3) ? z2 ? (String[]) dqru.D(null, du(getString(cO(3, PartsTable.a))), new String[0]) : new String[]{U()} : null;
                dqqf.dA(length, strArr13, new ejxr() { // from class: bshu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "raw_text:".concat(String.valueOf(this.a.getString(3)));
                    }
                });
                if (!dj(4)) {
                    uriArr = null;
                } else if (z2) {
                    String[] strArrDu2 = du(getString(cO(4, PartsTable.a)));
                    int length3 = strArrDu2.length;
                    Uri[] uriArr11 = new Uri[length3];
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < length3) {
                        String str = strArrDu2[i6];
                        int i8 = i7 + 1;
                        uriArr11[i7] = (str == null || str.length() == 0) ? null : Uri.parse(str);
                        i6++;
                        i7 = i8;
                    }
                    uriArr = (Uri[]) dqru.D(null, uriArr11, new Uri[0]);
                } else {
                    uriArr = new Uri[]{i()};
                }
                dqqf.dA(length, uriArr, new ejxr() { // from class: bsig
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "uri:".concat(String.valueOf(this.a.getString(4)));
                    }
                });
                String[] strArrAw = dj(5) ? z2 ? aw() : new String[]{Q()} : null;
                dqqf.dA(length, strArrAw, new ejxr() { // from class: bsik
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "content_type:".concat(String.valueOf(this.a.getString(5)));
                    }
                });
                if (!dj(6)) {
                    uriArr2 = null;
                } else if (z2) {
                    String[] strArrDu3 = du(getString(cO(6, PartsTable.a)));
                    int length4 = strArrDu3.length;
                    Uri[] uriArr12 = new Uri[length4];
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length4) {
                        String str2 = strArrDu3[i9];
                        int i11 = i10 + 1;
                        uriArr12[i10] = (str2 == null || str2.length() == 0) ? null : Uri.parse(str2);
                        i9++;
                        i10 = i11;
                    }
                    uriArr2 = (Uri[]) dqru.D(null, uriArr12, new Uri[0]);
                } else {
                    uriArr2 = new Uri[]{C()};
                }
                dqqf.dA(length, uriArr2, new ejxr() { // from class: bsil
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "original_uri:".concat(String.valueOf(this.a.getString(6)));
                    }
                });
                if (!dj(7)) {
                    uriArr3 = null;
                } else if (z2) {
                    String[] strArrDu4 = du(getString(cO(7, PartsTable.a)));
                    int length5 = strArrDu4.length;
                    Uri[] uriArr13 = new Uri[length5];
                    int i12 = 0;
                    while (i3 < length5) {
                        String str3 = strArrDu4[i3];
                        int i13 = i12 + 1;
                        uriArr13[i12] = (str3 == null || str3.length() == 0) ? null : Uri.parse(str3);
                        i3++;
                        i12 = i13;
                    }
                    uriArr3 = (Uri[]) dqru.D(null, uriArr13, new Uri[0]);
                } else {
                    uriArr3 = new Uri[]{D()};
                }
                dqqf.dA(length, uriArr3, new ejxr() { // from class: bsin
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "storage_uri:".concat(String.valueOf(this.a.getString(7)));
                    }
                });
                int[] iArrA2 = dj(8) ? z2 ? dqru.A(null, ds(getString(cO(8, PartsTable.a)))) : new int[]{v()} : null;
                dqqf.dy(length, iArrA2, new ejxr() { // from class: bsio
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "width:".concat(String.valueOf(this.a.getString(8)));
                    }
                });
                int[] iArrAh = dj(9) ? z2 ? ah() : new int[]{u()} : null;
                dqqf.dy(length, iArrAh, new ejxr() { // from class: bsip
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "height:".concat(String.valueOf(this.a.getString(9)));
                    }
                });
                if (!dj(10)) {
                    jArr = jArrDC;
                    jArrC = null;
                } else if (z2) {
                    jArr = jArrDC;
                    jArrC = dqru.C(null, dt(getString(cO(10, PartsTable.a))));
                } else {
                    jArr = jArrDC;
                    jArrC = new long[]{B()};
                }
                dqqf.dz(length, jArrC, new ejxr() { // from class: bshf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "timestamp:".concat(String.valueOf(this.a.getString(10)));
                    }
                });
                if (!dj(11)) {
                    jArr2 = jArrC;
                    uriArr4 = uriArr3;
                    uriArr5 = null;
                } else if (z2) {
                    jArr2 = jArrC;
                    String[] strArrDu5 = du(getString(cO(11, PartsTable.a)));
                    int length6 = strArrDu5.length;
                    Uri[] uriArr14 = new Uri[length6];
                    uriArr4 = uriArr3;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < length6) {
                        String str4 = strArrDu5[i14];
                        int i16 = i15 + 1;
                        uriArr14[i15] = (str4 == null || str4.length() == 0) ? null : Uri.parse(str4);
                        i14++;
                        i15 = i16;
                    }
                    uriArr5 = (Uri[]) dqru.D(null, uriArr14, new Uri[0]);
                } else {
                    jArr2 = jArrC;
                    uriArr4 = uriArr3;
                    uriArr5 = new Uri[]{h()};
                }
                dqqf.dA(length, uriArr5, new ejxr() { // from class: bshq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "output_uri:".concat(String.valueOf(this.a.getString(11)));
                    }
                });
                long[] jArrC2 = dj(12) ? z2 ? dqru.C(null, dt(getString(cO(12, PartsTable.a)))) : new long[]{A()} : null;
                dqqf.dz(length, jArrC2, new ejxr() { // from class: bsib
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "target_size:".concat(String.valueOf(this.a.getString(12)));
                    }
                });
                if (!dj(13)) {
                    uriArr6 = uriArr5;
                    jArr3 = jArrC2;
                    iArr = iArrA2;
                    z = z2;
                    strArr2 = strArrAz;
                    bvdtVarArr = null;
                } else if (z2) {
                    uriArr6 = uriArr5;
                    int[] iArrDs = ds(getString(cO(13, PartsTable.a)));
                    bvdt[] bvdtVarArrValues = bvdt.values();
                    jArr3 = jArrC2;
                    int length7 = bvdtVarArrValues.length;
                    iArr = iArrA2;
                    bvdt[] bvdtVarArr3 = new bvdt[iArrDs.length];
                    z = z2;
                    strArr2 = strArrAz;
                    for (int i17 = 0; i17 < iArrDs.length; i17++) {
                        int i18 = iArrDs[i17];
                        if (i18 >= length7) {
                            throw new IllegalStateException();
                        }
                        bvdtVarArr3[i17] = bvdtVarArrValues[i18];
                    }
                    bvdtVarArr = (bvdt[]) dqru.D(null, bvdtVarArr3, new bvdt[0]);
                } else {
                    uriArr6 = uriArr5;
                    jArr3 = jArrC2;
                    iArr = iArrA2;
                    z = z2;
                    strArr2 = strArrAz;
                    bvdtVarArr = new bvdt[]{L()};
                }
                dqqf.dA(length, bvdtVarArr, new ejxr() { // from class: bsim
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "processing_status:".concat(String.valueOf(this.a.getString(13)));
                    }
                });
                bvdl[] bvdlVarArrAo = dj(14) ? z ? ao() : new bvdl[]{I()} : null;
                dqqf.dA(length, bvdlVarArrAo, new ejxr() { // from class: bsiq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "cms_attachment_processing_status:".concat(String.valueOf(this.a.getString(14)));
                    }
                });
                ConversationIdType[] conversationIdTypeArrAn = dj(15) ? z ? an() : new ConversationIdType[]{E()} : null;
                dqqf.dA(length, conversationIdTypeArrAn, new ejxr() { // from class: bsir
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "conversation_id:".concat(String.valueOf(this.a.getString(15)));
                    }
                });
                if (!dj(16)) {
                    bvdtVarArr2 = bvdtVarArr;
                    bvdgVarArr = null;
                } else if (z) {
                    String[] strArrDu6 = du(getString(cO(16, PartsTable.a)));
                    int length8 = strArrDu6.length;
                    bvdg[] bvdgVarArr5 = new bvdg[length8];
                    bvdtVarArr2 = bvdtVarArr;
                    for (int i19 = 0; i19 < length8; i19++) {
                        bvdgVarArr5[i19] = bvdf.a(strArrDu6[i19]);
                    }
                    bvdgVarArr = (bvdg[]) dqru.D(null, bvdgVarArr5, new bvdg[0]);
                } else {
                    bvdtVarArr2 = bvdtVarArr;
                    bvdgVarArr = new bvdg[]{H()};
                }
                dqqf.dA(length, bvdgVarArr, new ejxr() { // from class: bsis
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "sticker_set_id:".concat(String.valueOf(this.a.getString(16)));
                    }
                });
                if (!dj(17)) {
                    bvdgVarArr2 = null;
                } else if (z) {
                    String[] strArrDu7 = du(getString(cO(17, PartsTable.a)));
                    int length9 = strArrDu7.length;
                    bvdg[] bvdgVarArr6 = new bvdg[length9];
                    for (int i20 = 0; i20 < length9; i20++) {
                        bvdgVarArr6[i20] = bvdf.a(strArrDu7[i20]);
                    }
                    bvdgVarArr2 = (bvdg[]) dqru.D(null, bvdgVarArr6, new bvdg[0]);
                } else {
                    bvdgVarArr2 = new bvdg[]{G()};
                }
                dqqf.dA(length, bvdgVarArr2, new ejxr() { // from class: bsit
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "sticker_id:".concat(String.valueOf(this.a.getString(17)));
                    }
                });
                long[] jArrC3 = dj(18) ? z ? dqru.C(null, dt(getString(cO(18, PartsTable.a)))) : new long[]{z()} : null;
                dqqf.dz(length, jArrC3, new ejxr() { // from class: bsiu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "media_modified_timestamp:".concat(String.valueOf(this.a.getString(18)));
                    }
                });
                if (!dj(19)) {
                    bvdgVarArr3 = bvdgVarArr2;
                    dArrH = null;
                } else if (z) {
                    bvdgVarArr3 = bvdgVarArr2;
                    dArrH = dqru.H(dq(getString(cO(19, PartsTable.a))));
                } else {
                    bvdgVarArr3 = bvdgVarArr2;
                    dArrH = new double[]{s()};
                }
                dqqf.dw(length, dArrH, new ejxr() { // from class: bsgv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "longitude:".concat(String.valueOf(this.a.getString(19)));
                    }
                });
                if (!dj(20)) {
                    dArr = dArrH;
                    dArrAf = null;
                } else if (z) {
                    dArr = dArrH;
                    dArrAf = af();
                } else {
                    dArr = dArrH;
                    dArrAf = new double[]{r()};
                }
                dqqf.dw(length, dArrAf, new ejxr() { // from class: bsgx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "latitude:".concat(String.valueOf(this.a.getString(20)));
                    }
                });
                if (!dj(21)) {
                    dArr2 = dArrAf;
                    bvdlVarArr = bvdlVarArrAo;
                    uriArr7 = null;
                } else if (z) {
                    dArr2 = dArrAf;
                    String[] strArrDu8 = du(getString(cO(21, PartsTable.a)));
                    int length10 = strArrDu8.length;
                    Uri[] uriArr15 = new Uri[length10];
                    bvdlVarArr = bvdlVarArrAo;
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < length10) {
                        String str5 = strArrDu8[i21];
                        int i23 = i22 + 1;
                        uriArr15[i22] = (str5 == null || str5.length() == 0) ? null : Uri.parse(str5);
                        i21++;
                        i22 = i23;
                    }
                    uriArr7 = (Uri[]) dqru.D(null, uriArr15, new Uri[0]);
                } else {
                    dArr2 = dArrAf;
                    bvdlVarArr = bvdlVarArrAo;
                    uriArr7 = new Uri[]{g()};
                }
                dqqf.dA(length, uriArr7, new ejxr() { // from class: bsgy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "preview_content_uri:".concat(String.valueOf(this.a.getString(21)));
                    }
                });
                if (!dj(22)) {
                    uriArr8 = uriArr7;
                    strArr3 = null;
                } else if (z) {
                    uriArr8 = uriArr7;
                    strArr3 = (String[]) dqru.D(null, du(getString(cO(22, PartsTable.a))), new String[0]);
                } else {
                    uriArr8 = uriArr7;
                    strArr3 = new String[]{T()};
                }
                dqqf.dA(length, strArr3, new ejxr() { // from class: bsgz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "preview_content_type:".concat(String.valueOf(this.a.getString(22)));
                    }
                });
                Uri[] uriArrAm = dj(23) ? z ? am() : new Uri[]{f()} : null;
                dqqf.dA(length, uriArrAm, new ejxr() { // from class: bsha
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "fallback_uri:".concat(String.valueOf(this.a.getString(23)));
                    }
                });
                if (!dj(24)) {
                    strArr4 = strArr3;
                    iArrA = null;
                } else if (z) {
                    strArr4 = strArr3;
                    iArrA = dqru.A(null, ds(getString(cO(24, PartsTable.a))));
                } else {
                    strArr4 = strArr3;
                    iArrA = new int[]{c()};
                }
                dqqf.dy(length, iArrA, new ejxr() { // from class: bshb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "source:".concat(String.valueOf(this.a.getString(24)));
                    }
                });
                if (!dj(25)) {
                    iArr2 = iArrA;
                    iArrAg = null;
                } else if (z) {
                    iArr2 = iArrA;
                    iArrAg = ag();
                } else {
                    iArr2 = iArrA;
                    iArrAg = new int[]{t()};
                }
                dqqf.dy(length, iArrAg, new ejxr() { // from class: bshc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "bundle_index:".concat(String.valueOf(this.a.getString(25)));
                    }
                });
                if (!dj(26)) {
                    iArr3 = iArrAg;
                    strArrAs = null;
                } else if (z) {
                    iArr3 = iArrAg;
                    strArrAs = as();
                } else {
                    iArr3 = iArrAg;
                    strArrAs = new String[]{l()};
                }
                dqqf.dA(length, strArrAs, new ejxr() { // from class: bshd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "blob_id:".concat(String.valueOf(this.a.getString(26)));
                    }
                });
                if (!dj(27)) {
                    strArr5 = strArrAs;
                    strArrAr = null;
                } else if (z) {
                    strArr5 = strArrAs;
                    strArrAr = ar();
                } else {
                    strArr5 = strArrAs;
                    strArrAr = new String[]{P()};
                }
                dqqf.dA(length, strArrAr, new ejxr() { // from class: bshe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "blob_gaia_email:".concat(String.valueOf(this.a.getString(27)));
                    }
                });
                if (!dj(28)) {
                    strArr6 = strArrAr;
                    strArrAu = null;
                } else if (z) {
                    strArr6 = strArrAr;
                    strArrAu = au();
                } else {
                    strArr6 = strArrAr;
                    strArrAu = new String[]{n()};
                }
                dqqf.dA(length, strArrAu, new ejxr() { // from class: bshg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "cms_full_size_blob_id:".concat(String.valueOf(this.a.getString(28)));
                    }
                });
                if (!dj(29)) {
                    strArr7 = strArrAu;
                    bArrAF = null;
                } else if (z) {
                    strArr7 = strArrAu;
                    bArrAF = aF();
                } else {
                    strArr7 = strArrAu;
                    bArrAF = new byte[][]{ac()};
                }
                dqqf.dA(length, bArrAF, new ejxr() { // from class: bshh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "cms_media_encryption_key:".concat(String.valueOf(this.a.getString(29)));
                    }
                });
                if (!dj(30)) {
                    bArr = bArrAF;
                    bArrAE = null;
                } else if (z) {
                    bArr = bArrAF;
                    bArrAE = aE();
                } else {
                    bArr = bArrAF;
                    bArrAE = new byte[][]{ab()};
                }
                dqqf.dA(length, bArrAE, new ejxr() { // from class: bshj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "cms_compressed_media_encryption_key:".concat(String.valueOf(this.a.getString(30)));
                    }
                });
                if (!dj(31)) {
                    bArr2 = bArrAE;
                    zArrAC = null;
                } else if (z) {
                    bArr2 = bArrAE;
                    zArrAC = aC();
                } else {
                    bArr2 = bArrAE;
                    zArrAC = new boolean[]{X()};
                }
                dqqf.dB(length, zArrAC, new ejxr() { // from class: bshk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "blob_upload_permanent_failure:".concat(String.valueOf(this.a.getString(31)));
                    }
                });
                if (!dj(32)) {
                    zArr = zArrAC;
                    jArrAi = null;
                } else if (z) {
                    zArr = zArrAC;
                    jArrAi = ai();
                } else {
                    zArr = zArrAC;
                    jArrAi = new long[]{w()};
                }
                dqqf.dz(length, jArrAi, new ejxr() { // from class: bshl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "blob_upload_timestamp:".concat(String.valueOf(this.a.getString(32)));
                    }
                });
                if (!dj(33)) {
                    jArr4 = jArrAi;
                    strArrAx = null;
                } else if (z) {
                    jArr4 = jArrAi;
                    strArrAx = ax();
                } else {
                    jArr4 = jArrAi;
                    strArrAx = new String[]{R()};
                }
                dqqf.dA(length, strArrAx, new ejxr() { // from class: bshm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "expressive_sticker_name:".concat(String.valueOf(this.a.getString(33)));
                    }
                });
                if (!dj(34)) {
                    strArr8 = strArrAx;
                    strArrAy = null;
                } else if (z) {
                    strArr8 = strArrAx;
                    strArrAy = ay();
                } else {
                    strArr8 = strArrAx;
                    strArrAy = new String[]{S()};
                }
                dqqf.dA(length, strArrAy, new ejxr() { // from class: bshn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "file_name:".concat(String.valueOf(this.a.getString(34)));
                    }
                });
                if (!dj(35)) {
                    strArr9 = strArrAy;
                    jArrAk = null;
                } else if (z) {
                    strArr9 = strArrAy;
                    jArrAk = ak();
                } else {
                    strArr9 = strArrAy;
                    jArrAk = new long[]{y()};
                }
                dqqf.dz(length, jArrAk, new ejxr() { // from class: bsho
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "duration:".concat(String.valueOf(this.a.getString(35)));
                    }
                });
                if (!dj(36)) {
                    jArr5 = jArrAk;
                    strArrAv = null;
                } else if (z) {
                    jArr5 = jArrAk;
                    strArrAv = av();
                } else {
                    jArr5 = jArrAk;
                    strArrAv = new String[]{o()};
                }
                dqqf.dA(length, strArrAv, new ejxr() { // from class: bshp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "compressed_blob_id:".concat(String.valueOf(this.a.getString(36)));
                    }
                });
                if (!dj(37)) {
                    strArr10 = strArrAv;
                    strArrAt = null;
                } else if (z) {
                    strArr10 = strArrAv;
                    strArrAt = at();
                } else {
                    strArr10 = strArrAv;
                    strArrAt = new String[]{m()};
                }
                dqqf.dA(length, strArrAt, new ejxr() { // from class: bshr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "cms_compressed_blob_id:".concat(String.valueOf(this.a.getString(37)));
                    }
                });
                if (!dj(38)) {
                    strArr11 = strArrAt;
                    zArrAD = null;
                } else if (z) {
                    strArr11 = strArrAt;
                    zArrAD = aD();
                } else {
                    strArr11 = strArrAt;
                    zArrAD = new boolean[]{Y()};
                }
                dqqf.dB(length, zArrAD, new ejxr() { // from class: bshs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "compressed_blob_upload_permanent_failure:".concat(String.valueOf(this.a.getString(38)));
                    }
                });
                if (!dj(39)) {
                    zArr2 = zArrAD;
                    jArrAj = null;
                } else if (z) {
                    zArr2 = zArrAD;
                    jArrAj = aj();
                } else {
                    zArr2 = zArrAD;
                    jArrAj = new long[]{x()};
                }
                dqqf.dz(length, jArrAj, new ejxr() { // from class: bsht
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "compressed_blob_upload_timestamp:".concat(String.valueOf(this.a.getString(39)));
                    }
                });
                if (!dj(40)) {
                    jArr6 = jArrAj;
                    bArrF = null;
                } else if (z) {
                    jArr6 = jArrAj;
                    bArrF = dqru.F(null, dD(getString(cO(40, PartsTable.a))));
                } else {
                    jArr6 = jArrAj;
                    bArrF = new byte[][]{ae()};
                }
                dqqf.dA(length, bArrF, new ejxr() { // from class: bshv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "media_encryption_key:".concat(String.valueOf(this.a.getString(40)));
                    }
                });
                if (!dj(41)) {
                    bArr3 = bArrF;
                    bArrAG = null;
                } else if (z) {
                    bArr3 = bArrF;
                    bArrAG = aG();
                } else {
                    bArr3 = bArrF;
                    bArrAG = new byte[][]{ad()};
                }
                dqqf.dA(length, bArrAG, new ejxr() { // from class: bshw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "compressed_media_encryption_key:".concat(String.valueOf(this.a.getString(41)));
                    }
                });
                if (!dj(42)) {
                    bArr4 = bArrAG;
                    zArrE = null;
                } else if (z) {
                    bArr4 = bArrAG;
                    zArrE = dqru.E(null, dv(getString(cO(42, PartsTable.a))));
                } else {
                    bArr4 = bArrAG;
                    zArrE = new boolean[]{Z()};
                }
                dqqf.dB(length, zArrE, new ejxr() { // from class: bshx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "missing_entry_in_telephony:".concat(String.valueOf(this.a.getString(42)));
                    }
                });
                if (!dj(43)) {
                    zArr3 = zArrE;
                    zArrAB = null;
                } else if (z) {
                    zArr3 = zArrE;
                    zArrAB = aB();
                } else {
                    zArr3 = zArrE;
                    zArrAB = new boolean[]{W()};
                }
                dqqf.dB(length, zArrAB, new ejxr() { // from class: bshy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "awaiting_reverse_sync:".concat(String.valueOf(this.a.getString(43)));
                    }
                });
                if (!dj(44)) {
                    zArr4 = zArrAB;
                    jArrAl = null;
                } else if (z) {
                    zArr4 = zArrAB;
                    jArrAl = al();
                } else {
                    zArr4 = zArrAB;
                    jArrAl = new long[]{e()};
                }
                dqqf.dz(length, jArrAl, new ejxr() { // from class: bshz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "file_size_bytes:".concat(String.valueOf(this.a.getString(44)));
                    }
                });
                if (!dj(45)) {
                    jArr7 = jArrAl;
                    strArrAA = null;
                } else if (z) {
                    jArr7 = jArrAl;
                    strArrAA = aA();
                } else {
                    jArr7 = jArrAl;
                    strArrAA = new String[]{q()};
                }
                dqqf.dA(length, strArrAA, new ejxr() { // from class: bsia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "local_cache_path:".concat(String.valueOf(this.a.getString(45)));
                    }
                });
                if (!dj(46)) {
                    strArr12 = strArrAA;
                    bvdrVarArrAq = null;
                } else if (z) {
                    strArr12 = strArrAA;
                    bvdrVarArrAq = aq();
                } else {
                    strArr12 = strArrAA;
                    bvdrVarArrAq = new bvdr[]{K()};
                }
                dqqf.dA(length, bvdrVarArrAq, new ejxr() { // from class: bsic
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "media_send_type:".concat(String.valueOf(this.a.getString(46)));
                    }
                });
                if (!dj(47)) {
                    bvdrVarArr = bvdrVarArrAq;
                    uriArr9 = uriArrAm;
                    conversationIdTypeArr = conversationIdTypeArrAn;
                    dqbwVarArr = null;
                } else if (z) {
                    bvdrVarArr = bvdrVarArrAq;
                    List listDf = df(getString(cO(47, PartsTable.a)));
                    dqbw[] dqbwVarArr3 = new dqbw[listDf.size()];
                    Iterator it = listDf.iterator();
                    int i24 = 0;
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        try {
                            byte[] bArrZ = dqru.z((String) it.next());
                            int i25 = i24 + 1;
                            if (bArrZ == null) {
                                uriArr10 = uriArrAm;
                                dqbwVar = null;
                            } else {
                                uriArr10 = uriArrAm;
                                try {
                                    dqbwVar = (dqbw) evsn.parseFrom(dqbw.a, bArrZ);
                                } catch (Throwable unused) {
                                    i24 = i25;
                                    dqbwVarArr3[i24] = null;
                                    i24++;
                                    it = it2;
                                    uriArrAm = uriArr10;
                                }
                            }
                            dqbwVarArr3[i24] = dqbwVar;
                            i24 = i25;
                        } catch (Throwable unused2) {
                            uriArr10 = uriArrAm;
                        }
                        it = it2;
                        uriArrAm = uriArr10;
                    }
                    uriArr9 = uriArrAm;
                    conversationIdTypeArr = conversationIdTypeArrAn;
                    dqbwVarArr = (dqbw[]) dqru.D(null, dqbwVarArr3, new dqbw[0]);
                } else {
                    bvdrVarArr = bvdrVarArrAq;
                    uriArr9 = uriArrAm;
                    conversationIdTypeArr = conversationIdTypeArrAn;
                    dqbwVarArr = new dqbw[]{O()};
                }
                dqqf.dA(length, dqbwVarArr, new ejxr() { // from class: bsid
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "voice_metadata:".concat(String.valueOf(this.a.getString(47)));
                    }
                });
                if (!dj(48)) {
                    dqbwVarArr2 = dqbwVarArr;
                    bvdgVarArr4 = bvdgVarArr;
                    bvefVarArr = null;
                } else if (z) {
                    int[] iArrDs2 = ds(getString(cO(48, PartsTable.a)));
                    bvef[] bvefVarArrValues = bvef.values();
                    int length11 = bvefVarArrValues.length;
                    dqbwVarArr2 = dqbwVarArr;
                    bvef[] bvefVarArr3 = new bvef[iArrDs2.length];
                    bvdgVarArr4 = bvdgVarArr;
                    for (int i26 = 0; i26 < iArrDs2.length; i26++) {
                        int i27 = iArrDs2[i26];
                        if (i27 >= length11) {
                            throw new IllegalStateException();
                        }
                        bvefVarArr3[i26] = bvefVarArrValues[i27];
                    }
                    bvefVarArr = (bvef[]) dqru.D(null, bvefVarArr3, new bvef[0]);
                } else {
                    dqbwVarArr2 = dqbwVarArr;
                    bvdgVarArr4 = bvdgVarArr;
                    bvefVarArr = new bvef[]{N()};
                }
                dqqf.dA(length, bvefVarArr, new ejxr() { // from class: bsie
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "validation_status:".concat(String.valueOf(this.a.getString(48)));
                    }
                });
                if (!dj(49)) {
                    athhVarArr = null;
                } else if (z) {
                    String[] strArrDu9 = du(getString(cO(49, PartsTable.a)));
                    int length12 = strArrDu9.length;
                    athh[] athhVarArr3 = new athh[length12];
                    for (int i28 = 0; i28 < length12; i28++) {
                        athhVarArr3[i28] = athg.a(strArrDu9[i28]);
                    }
                    athhVarArr = (athh[]) dqru.D(null, athhVarArr3, new athh[0]);
                } else {
                    athhVarArr = new athh[]{j()};
                }
                dqqf.dA(length, athhVarArr, new ejxr() { // from class: bsif
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "processing_id:".concat(String.valueOf(this.a.getString(49)));
                    }
                });
                if (!dj(50)) {
                    athhVarArr2 = athhVarArr;
                    bvefVarArr2 = bvefVarArr;
                    bvdyVarArr = null;
                } else if (z) {
                    int[] iArrDs3 = ds(getString(cO(50, PartsTable.a)));
                    bvdy[] bvdyVarArrValues = bvdy.values();
                    int length13 = bvdyVarArrValues.length;
                    athhVarArr2 = athhVarArr;
                    bvdy[] bvdyVarArr3 = new bvdy[iArrDs3.length];
                    bvefVarArr2 = bvefVarArr;
                    for (int i29 = 0; i29 < iArrDs3.length; i29++) {
                        int i30 = iArrDs3[i29];
                        if (i30 >= length13) {
                            throw new IllegalStateException();
                        }
                        bvdyVarArr3[i29] = bvdyVarArrValues[i30];
                    }
                    bvdyVarArr = (bvdy[]) dqru.D(null, bvdyVarArr3, new bvdy[0]);
                } else {
                    athhVarArr2 = athhVarArr;
                    bvefVarArr2 = bvefVarArr;
                    bvdyVarArr = new bvdy[]{M()};
                }
                dqqf.dA(length, bvdyVarArr, new ejxr() { // from class: bsih
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "rich_card_media_download_failure_reason:".concat(String.valueOf(this.a.getString(50)));
                    }
                });
                bvdq[] bvdqVarArrAp = dj(51) ? z ? ap() : new bvdq[]{J()} : null;
                dqqf.dA(length, bvdqVarArrAp, new ejxr() { // from class: bsii
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "image_display_state:".concat(String.valueOf(this.a.getString(51)));
                    }
                });
                if (!dj(52)) {
                    zArrE2 = null;
                } else {
                    if (!z) {
                        i = 0;
                        zArrE2 = new boolean[]{aa()};
                        dqqf.dB(length, zArrE2, new ejxr() { // from class: bsij
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                return "preserve_size:".concat(String.valueOf(this.a.getString(52)));
                            }
                        });
                        ekfw ekfwVar = new ekfw();
                        i2 = i;
                        while (i2 < length) {
                            long j = jArr[i2];
                            if (j <= 0 || hashSet.contains(Long.valueOf(j))) {
                                bvdyVarArr2 = bvdyVarArr;
                                bvdqVarArr = bvdqVarArrAp;
                            } else {
                                hashSet.add(Long.valueOf(jArr[i2]));
                                bscl bsclVarB = PartsTable.b();
                                bsclVarB.aD();
                                long j2 = jArr[i2];
                                bvdyVarArr2 = bvdyVarArr;
                                if (strArr2 != null) {
                                    bsclVarB.B(strArr2[i2]);
                                }
                                if (messageIdTypeArr != null) {
                                    bsclVarB.J(messageIdTypeArr[i2]);
                                }
                                if (strArr != null) {
                                    bsclVarB.Z(strArr[i2]);
                                }
                                if (strArr13 != null) {
                                    bsclVarB.S(strArr13[i2]);
                                }
                                if (uriArr != null) {
                                    bsclVarB.ab(uriArr[i2]);
                                }
                                if (strArrAw != null) {
                                    bsclVarB.t(strArrAw[i2]);
                                }
                                if (uriArr2 != null) {
                                    bsclVarB.L(uriArr2[i2]);
                                }
                                if (uriArr4 != null) {
                                    bsclVarB.X(uriArr4[i2]);
                                }
                                if (iArr != null) {
                                    bsclVarB.ae(iArr[i2]);
                                }
                                if (iArrAh != null) {
                                    bsclVarB.A(iArrAh[i2]);
                                }
                                bvdqVarArr = bvdqVarArrAp;
                                if (jArr2 != null) {
                                    bsclVarB.aa(jArr2[i2]);
                                }
                                if (uriArr6 != null) {
                                    bsclVarB.Q(uriArr6[i2]);
                                }
                                if (jArr3 != null) {
                                    bsclVarB.Y(jArr3[i2]);
                                }
                                if (bvdtVarArr2 != null) {
                                    bsclVarB.R(bvdtVarArr2[i2]);
                                }
                                if (bvdlVarArr != null) {
                                    bsclVarB.k(bvdlVarArr[i2]);
                                }
                                if (conversationIdTypeArr != null) {
                                    bsclVarB.u(conversationIdTypeArr[i2]);
                                }
                                if (bvdgVarArr4 != null) {
                                    bsclVarB.W(bvdgVarArr4[i2]);
                                }
                                if (bvdgVarArr3 != null) {
                                    bsclVarB.V(bvdgVarArr3[i2]);
                                }
                                if (jArrC3 != null) {
                                    bsclVarB.H(jArrC3[i2]);
                                }
                                if (dArr != null) {
                                    bsclVarB.F(dArr[i2]);
                                }
                                if (dArr2 != null) {
                                    bsclVarB.D(dArr2[i2]);
                                }
                                if (uriArr8 != null) {
                                    bsclVarB.O(uriArr8[i2]);
                                }
                                if (strArr4 != null) {
                                    bsclVarB.N(strArr4[i2]);
                                }
                                if (uriArr9 != null) {
                                    bsclVarB.x(uriArr9[i2]);
                                }
                                if (iArr2 != null) {
                                    bsclVarB.U(iArr2[i2]);
                                }
                                if (iArr3 != null) {
                                    bsclVarB.j(iArr3[i2]);
                                }
                                if (strArr5 != null) {
                                    bsclVarB.g(strArr5[i2]);
                                }
                                if (strArr6 != null) {
                                    bsclVarB.f(strArr6[i2]);
                                }
                                if (strArr7 != null) {
                                    bsclVarB.n(strArr7[i2]);
                                }
                                if (bArr != null) {
                                    bsclVarB.o(bArr[i2]);
                                }
                                if (bArr2 != null) {
                                    bsclVarB.m(bArr2[i2]);
                                }
                                if (zArr != null) {
                                    bsclVarB.h(zArr[i2]);
                                }
                                if (jArr4 != null) {
                                    bsclVarB.i(jArr4[i2]);
                                }
                                if (strArr8 != null) {
                                    bsclVarB.w(strArr8[i2]);
                                }
                                if (strArr9 != null) {
                                    bsclVarB.y(strArr9[i2]);
                                }
                                if (jArr5 != null) {
                                    bsclVarB.v(jArr5[i2]);
                                }
                                if (strArr10 != null) {
                                    bsclVarB.p(strArr10[i2]);
                                }
                                if (strArr11 != null) {
                                    bsclVarB.l(strArr11[i2]);
                                }
                                if (zArr2 != null) {
                                    bsclVarB.q(zArr2[i2]);
                                }
                                if (jArr6 != null) {
                                    bsclVarB.r(jArr6[i2]);
                                }
                                if (bArr3 != null) {
                                    bsclVarB.G(bArr3[i2]);
                                }
                                if (bArr4 != null) {
                                    bsclVarB.s(bArr4[i2]);
                                }
                                if (zArr3 != null) {
                                    bsclVarB.K(zArr3[i2]);
                                }
                                if (zArr4 != null) {
                                    bsclVarB.e(zArr4[i2]);
                                }
                                if (jArr7 != null) {
                                    bsclVarB.z(jArr7[i2]);
                                }
                                if (strArr12 != null) {
                                    bsclVarB.E(strArr12[i2]);
                                }
                                if (bvdrVarArr != null) {
                                    bsclVarB.I(bvdrVarArr[i2]);
                                }
                                if (dqbwVarArr2 != null) {
                                    bsclVarB.ad(dqbwVarArr2[i2]);
                                }
                                if (bvefVarArr2 != null) {
                                    bsclVarB.ac(bvefVarArr2[i2]);
                                }
                                if (athhVarArr2 != null) {
                                    bsclVarB.P(athhVarArr2[i2]);
                                }
                                if (bvdyVarArr2 != null) {
                                    bsclVarB.T(bvdyVarArr2[i2]);
                                }
                                if (bvdqVarArr != null) {
                                    bsclVarB.C(bvdqVarArr[i2]);
                                }
                                if (zArrE2 != null) {
                                    bsclVarB.M(zArrE2[i2]);
                                }
                                ekfwVar.h(bsclVarB.a());
                            }
                            i2++;
                            bvdyVarArr = bvdyVarArr2;
                            bvdqVarArrAp = bvdqVarArr;
                        }
                        return ekfwVar.g();
                    }
                    zArrE2 = dqru.E(null, dv(getString(cO(52, PartsTable.a))));
                }
                i = 0;
                dqqf.dB(length, zArrE2, new ejxr() { // from class: bsij
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return "preserve_size:".concat(String.valueOf(this.a.getString(52)));
                    }
                });
                ekfw ekfwVar2 = new ekfw();
                i2 = i;
                while (i2 < length) {
                }
                return ekfwVar2.g();
            }
        }
        int i31 = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final Uri g() {
        String string = getString(cO(21, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final Uri h() {
        String string = getString(cO(11, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final Uri i() {
        String string = getString(cO(4, PartsTable.a));
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final athh j() {
        return athg.a(getString(cO(49, PartsTable.a)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final ekgb k() {
        ekfw ekfwVar = new ekfw();
        while (moveToNext()) {
            if (V() != null) {
                ekfwVar.h(V());
            }
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String l() {
        return getString(cO(26, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String m() {
        return getString(cO(37, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String n() {
        return getString(cO(28, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String o() {
        return getString(cO(36, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String p() {
        return getString(cO(0, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bsgt
    public final String q() {
        return getString(cO(45, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double r() {
        return getDouble(cO(20, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double s() {
        return getDouble(cO(19, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int t() {
        return getInt(cO(25, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int u() {
        return getInt(cO(9, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int v() {
        return getInt(cO(8, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long w() {
        return getLong(cO(32, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long x() {
        return getLong(cO(39, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long y() {
        return getLong(cO(35, PartsTable.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long z() {
        return getLong(cO(18, PartsTable.a));
    }

    /* JADX DEBUG: Possible override for method dqqf.a()V */
    @Override // defpackage.dqqj
    public final Cursor a() {
        return this;
    }
}
