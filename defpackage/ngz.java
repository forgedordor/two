package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.text.Layout;
import android.text.SpannableString;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ngz extends mpc implements Handler.Callback {
    private IOException A;
    private final mrk B;
    public long j;
    private final mix k;
    private ngr l;
    private final ngy m;
    private boolean n;
    private int o;
    private nvb p;
    private nvg q;
    private nvh r;
    private nvh s;
    private int t;
    private final Handler u;
    private final msa v;
    private boolean w;
    private boolean x;
    private mau y;
    private long z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngz(mrk mrkVar, Looper looper) {
        Handler handler;
        super(3);
        ngy ngyVar = ngy.b;
        mee.f(mrkVar);
        this.B = mrkVar;
        if (looper == null) {
            handler = null;
        } else {
            String str = mgb.a;
            handler = new Handler(looper, this);
        }
        this.u = handler;
        this.m = ngyVar;
        this.k = new mix(1);
        this.v = new msa();
        this.j = -9223372036854775807L;
        this.z = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long W() {
        if (this.t == -1) {
            return Long.MAX_VALUE;
        }
        mee.f(this.r);
        if (this.t < this.r.a()) {
            return this.r.c(this.t);
        }
        return Long.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void X() {
        boolean z = true;
        if (!Objects.equals(this.y.o, "application/cea-608") && !Objects.equals(this.y.o, "application/x-mp4-cea-608") && !Objects.equals(this.y.o, "application/cea-708")) {
            z = false;
        }
        mee.d(z, "Legacy decoding is disabled, can't handle " + this.y.o + " samples (expected application/x-media3-cues).");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Y() {
        int i = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        ai(this.z);
        af(new mdw(ekgbVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Z(nvc nvcVar) {
        mff.d("TextRenderer", "Subtitle decoding failed. streamFormat=".concat(String.valueOf(String.valueOf(this.y))), nvcVar);
        Y();
        ae();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void aa() {
        nvb ngsVar;
        char c;
        this.n = true;
        mau mauVar = this.y;
        mee.f(mauVar);
        String str = mauVar.o;
        if (str == null) {
            nuw nuwVar = ((ngx) this.m).a;
            if (!nuwVar.c(mauVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: ".concat(String.valueOf(str)));
            }
            nvn nvnVarB = nuwVar.b(mauVar);
            nvnVarB.getClass().getSimpleName();
            ngsVar = new ngs(nvnVarB);
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode == 930165504) {
                if (str.equals("application/x-mp4-cea-608")) {
                    c = 1;
                }
                if (c == 0) {
                }
            } else if (iHashCode != 1566015601) {
                c = (iHashCode == 1566016562 && str.equals("application/cea-708")) ? (char) 2 : (char) 65535;
                if (c == 0 || c == 1) {
                    ngsVar = new nvt(str, mauVar.L);
                } else if (c == 2) {
                    ngsVar = new nvy(mauVar.L, mauVar.r);
                }
            } else {
                if (str.equals("application/cea-608")) {
                    c = 0;
                }
                if (c == 0) {
                    ngsVar = new nvt(str, mauVar.L);
                }
            }
        }
        this.p = ngsVar;
        ngsVar.f(this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ab(final mdw mdwVar) {
        final ekgb ekgbVar = mdwVar.b;
        mez mezVar = new mez() { // from class: mrh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                int i = mrk.b;
                ((mce) obj).e(ekgbVar);
            }
        };
        mrn mrnVar = this.B.a;
        mfc mfcVar = mrnVar.h;
        mfcVar.f(27, mezVar);
        mrnVar.y = mdwVar;
        mfcVar.f(27, new mez() { // from class: mrd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mez
            public final void a(Object obj) {
                int i = mrk.b;
                ((mce) obj).d(mdwVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ac() {
        this.q = null;
        this.t = -1;
        nvh nvhVar = this.r;
        if (nvhVar != null) {
            nvhVar.h();
            this.r = null;
        }
        nvh nvhVar2 = this.s;
        if (nvhVar2 != null) {
            nvhVar2.h();
            this.s = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ad() {
        ac();
        nvb nvbVar = this.p;
        mee.f(nvbVar);
        nvbVar.e();
        this.p = null;
        this.o = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ae() {
        ad();
        aa();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void af(mdw mdwVar) {
        Handler handler = this.u;
        if (handler != null) {
            handler.obtainMessage(1, mdwVar).sendToTarget();
        } else {
            ab(mdwVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean ag(nva nvaVar, long j) {
        return nvaVar == null || nvaVar.c(nvaVar.a() + (-1)) <= j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean ah(mau mauVar) {
        return Objects.equals(mauVar.o, "application/x-media3-cues");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void ai(long j) {
        mee.c(j != -9223372036854775807L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void B(mau[] mauVarArr, long j, long j2, nen nenVar) {
        mau mauVar = mauVarArr[0];
        this.y = mauVar;
        this.A = null;
        if (ah(mauVar)) {
            this.l = this.y.M == 1 ? new ngv() : new ngw();
            return;
        }
        X();
        if (this.p != null) {
            this.o = 1;
        } else {
            aa();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth, defpackage.mtk
    public final String R() {
        return "TextRenderer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:123:0x0140 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v23, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v24, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v27, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01af  */
    @Override // defpackage.mth
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(long j, long j2) {
        Object[] objArr;
        int iB;
        long jC;
        if (this.g) {
            long j3 = this.j;
            if (j3 != -9223372036854775807L && j >= j3) {
                ac();
                this.x = true;
            }
        }
        if (this.x) {
            return;
        }
        mau mauVar = this.y;
        mee.f(mauVar);
        boolean zF = false;
        zF = false;
        zF = false;
        if (ah(mauVar)) {
            mee.f(this.l);
            if (!this.w) {
                msa msaVar = this.v;
                mix mixVar = this.k;
                if (c(msaVar, mixVar, 0) == -4) {
                    if (mixVar.eS()) {
                        this.w = true;
                    } else {
                        mixVar.i();
                        ByteBuffer byteBuffer = mixVar.d;
                        mee.f(byteBuffer);
                        long j4 = mixVar.f;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        mee.f(parcelableArrayList);
                        ejvr ejvrVar = new ejvr() { // from class: nuq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                Bundle bundle2 = (Bundle) obj;
                                String str = mdu.a;
                                mdt mdtVar = new mdt();
                                CharSequence charSequence = bundle2.getCharSequence(mdu.a);
                                if (charSequence != null) {
                                    mdtVar.a = charSequence;
                                    ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList(mdu.b);
                                    if (parcelableArrayList2 != null) {
                                        SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                                        int size = parcelableArrayList2.size();
                                        for (int i = 0; i < size; i++) {
                                            Bundle bundle3 = (Bundle) parcelableArrayList2.get(i);
                                            int i2 = bundle3.getInt(mdx.a);
                                            int i3 = bundle3.getInt(mdx.b);
                                            int i4 = bundle3.getInt(mdx.c);
                                            int i5 = bundle3.getInt(mdx.d, -1);
                                            Bundle bundle4 = bundle3.getBundle(mdx.e);
                                            if (i5 == 1) {
                                                mee.f(bundle4);
                                                String string = bundle4.getString(mea.a);
                                                mee.f(string);
                                                spannableStringValueOf.setSpan(new mea(string, bundle4.getInt(mea.b)), i2, i3, i4);
                                            } else if (i5 == 2) {
                                                mee.f(bundle4);
                                                spannableStringValueOf.setSpan(new mec(bundle4.getInt(mec.a), bundle4.getInt(mec.b), bundle4.getInt(mec.c)), i2, i3, i4);
                                            } else if (i5 == 3) {
                                                spannableStringValueOf.setSpan(new mdy(), i2, i3, i4);
                                            } else if (i5 == 4) {
                                                mee.f(bundle4);
                                                String string2 = bundle4.getString(med.a);
                                                mee.f(string2);
                                                spannableStringValueOf.setSpan(new med(string2), i2, i3, i4);
                                            }
                                        }
                                        mdtVar.a = spannableStringValueOf;
                                    }
                                }
                                Layout.Alignment alignment = (Layout.Alignment) bundle2.getSerializable(mdu.c);
                                if (alignment != null) {
                                    mdtVar.c = alignment;
                                }
                                Layout.Alignment alignment2 = (Layout.Alignment) bundle2.getSerializable(mdu.d);
                                if (alignment2 != null) {
                                    mdtVar.d = alignment2;
                                }
                                Bitmap bitmap = (Bitmap) bundle2.getParcelable(mdu.e);
                                if (bitmap != null) {
                                    mdtVar.b = bitmap;
                                } else {
                                    byte[] byteArray = bundle2.getByteArray(mdu.f);
                                    if (byteArray != null) {
                                        mdtVar.b = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                                    }
                                }
                                String str2 = mdu.g;
                                if (bundle2.containsKey(str2)) {
                                    String str3 = mdu.h;
                                    if (bundle2.containsKey(str3)) {
                                        mdtVar.c(bundle2.getFloat(str2), bundle2.getInt(str3));
                                    }
                                }
                                String str4 = mdu.i;
                                if (bundle2.containsKey(str4)) {
                                    mdtVar.e = bundle2.getInt(str4);
                                }
                                String str5 = mdu.j;
                                if (bundle2.containsKey(str5)) {
                                    mdtVar.f = bundle2.getFloat(str5);
                                }
                                String str6 = mdu.k;
                                if (bundle2.containsKey(str6)) {
                                    mdtVar.g = bundle2.getInt(str6);
                                }
                                String str7 = mdu.m;
                                if (bundle2.containsKey(str7)) {
                                    String str8 = mdu.l;
                                    if (bundle2.containsKey(str8)) {
                                        mdtVar.d(bundle2.getFloat(str7), bundle2.getInt(str8));
                                    }
                                }
                                String str9 = mdu.n;
                                if (bundle2.containsKey(str9)) {
                                    mdtVar.h = bundle2.getFloat(str9);
                                }
                                String str10 = mdu.o;
                                if (bundle2.containsKey(str10)) {
                                    mdtVar.i = bundle2.getFloat(str10);
                                }
                                String str11 = mdu.p;
                                if (bundle2.containsKey(str11)) {
                                    mdtVar.e(bundle2.getInt(str11));
                                }
                                if (!bundle2.getBoolean(mdu.q, false)) {
                                    mdtVar.b();
                                }
                                String str12 = mdu.r;
                                if (bundle2.containsKey(str12)) {
                                    mdtVar.j = bundle2.getInt(str12);
                                }
                                String str13 = mdu.s;
                                if (bundle2.containsKey(str13)) {
                                    mdtVar.k = bundle2.getFloat(str13);
                                }
                                String str14 = mdu.t;
                                if (bundle2.containsKey(str14)) {
                                    mdtVar.l = bundle2.getInt(str14);
                                }
                                return mdtVar.a();
                            }
                        };
                        int i = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i2);
                            mee.f(bundle2);
                            ekfwVar.h(ejvrVar.apply(bundle2));
                        }
                        nut nutVar = new nut(ekfwVar.g(), j4, bundle.getLong("d"));
                        mixVar.eP();
                        zF = this.l.f(nutVar, j);
                    }
                }
            }
            long jA = this.l.a(this.z);
            if (jA == Long.MIN_VALUE && this.w && !zF) {
                this.x = true;
            }
            if ((jA != Long.MIN_VALUE && jA <= j) || zF) {
                ekgb ekgbVarC = this.l.c(j);
                long jB = this.l.b(j);
                ai(jB);
                af(new mdw(ekgbVarC));
                this.l.e(jB);
            }
            this.z = j;
            return;
        }
        X();
        this.z = j;
        if (this.s == null) {
            nvb nvbVar = this.p;
            mee.f(nvbVar);
            nvbVar.q(j);
            try {
                nvb nvbVar2 = this.p;
                mee.f(nvbVar2);
                this.s = (nvh) nvbVar2.b();
            } catch (nvc e) {
                Z(e);
                return;
            }
        }
        if (this.c == 2) {
            if (this.r != null) {
                long jW = W();
                objArr = false;
                while (jW <= j) {
                    this.t++;
                    jW = W();
                    objArr = true;
                }
            } else {
                objArr = false;
            }
            nvh nvhVar = this.s;
            if (nvhVar != null) {
                if (nvhVar.eS()) {
                    if (objArr == false) {
                        if (W() == Long.MAX_VALUE) {
                            if (this.o == 2) {
                                ae();
                            } else {
                                ac();
                                this.x = true;
                            }
                        }
                    }
                } else if (nvhVar.b <= j) {
                    nvh nvhVar2 = this.r;
                    if (nvhVar2 != null) {
                        nvhVar2.h();
                    }
                    this.t = nvhVar.b(j);
                    this.r = nvhVar;
                    this.s = null;
                }
                mee.f(this.r);
                iB = this.r.b(j);
                if (iB != 0) {
                    jC = this.r.b;
                    ai(jC);
                    af(new mdw(this.r.e(j)));
                }
            } else if (objArr != false) {
                mee.f(this.r);
                iB = this.r.b(j);
                if (iB != 0 || this.r.a() == 0) {
                    jC = this.r.b;
                } else if (iB == -1) {
                    jC = this.r.c(r12.a() - 1);
                } else {
                    jC = this.r.c(iB - 1);
                }
                ai(jC);
                af(new mdw(this.r.e(j)));
            }
            if (this.o != 2) {
                while (!this.w) {
                    try {
                        nvg nvgVar = this.q;
                        if (nvgVar == null) {
                            nvb nvbVar3 = this.p;
                            mee.f(nvbVar3);
                            nvgVar = (nvg) nvbVar3.a();
                            if (nvgVar == null) {
                                return;
                            } else {
                                this.q = nvgVar;
                            }
                        }
                        if (this.o == 1) {
                            nvgVar.a = 4;
                            nvb nvbVar4 = this.p;
                            mee.f(nvbVar4);
                            nvbVar4.d(nvgVar);
                            this.q = null;
                            this.o = 2;
                            return;
                        }
                        msa msaVar2 = this.v;
                        int iC = c(msaVar2, nvgVar, 0);
                        if (iC == -4) {
                            if (nvgVar.eS()) {
                                this.w = true;
                                this.n = false;
                            } else {
                                mau mauVar2 = msaVar2.b;
                                if (mauVar2 == null) {
                                    return;
                                }
                                nvgVar.h = mauVar2.t;
                                nvgVar.i();
                                boolean z = this.n & (!nvgVar.f());
                                this.n = z;
                                if (!z) {
                                }
                            }
                            nvb nvbVar5 = this.p;
                            mee.f(nvbVar5);
                            nvbVar5.d(nvgVar);
                            this.q = null;
                        } else if (iC == -3) {
                            return;
                        }
                    } catch (nvc e2) {
                        Z(e2);
                        return;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean T() {
        return this.x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean U() {
        if (this.y == null) {
            return true;
        }
        if (this.A == null) {
            try {
                t();
            } catch (IOException e) {
                this.A = e;
            }
        }
        if (this.A != null) {
            mau mauVar = this.y;
            mee.f(mauVar);
            if (ah(mauVar)) {
                ngr ngrVar = this.l;
                mee.f(ngrVar);
                return ngrVar.a(this.z) != Long.MIN_VALUE;
            }
            if (this.x || (this.w && ag(this.r, this.z) && ag(this.s, this.z) && this.q != null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtk
    public final int V(mau mauVar) {
        if (!ah(mauVar)) {
            ngy ngyVar = this.m;
            String str = mauVar.o;
            if (!((ngx) ngyVar).a.c(mauVar) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return mti.a(mbw.k(str) ? 1 : 0);
            }
        }
        return mti.a(mauVar.O == 0 ? 4 : 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        ab((mdw) message.obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void u() {
        this.y = null;
        this.A = null;
        this.j = -9223372036854775807L;
        Y();
        this.z = -9223372036854775807L;
        if (this.p != null) {
            ad();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void w(long j, boolean z) {
        this.z = j;
        ngr ngrVar = this.l;
        if (ngrVar != null) {
            ngrVar.d();
        }
        Y();
        this.w = false;
        this.x = false;
        this.j = -9223372036854775807L;
        mau mauVar = this.y;
        if (mauVar == null || ah(mauVar)) {
            return;
        }
        if (this.o != 0) {
            ae();
            return;
        }
        ac();
        nvb nvbVar = this.p;
        mee.f(nvbVar);
        nvbVar.c();
        nvbVar.f(this.f);
    }
}
