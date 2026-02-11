package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.car.app.model.Alert;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nho extends nhz implements Comparable {
    private final int e;
    private final boolean f;
    private final String g;
    private final nhs h;
    private final boolean i;
    private final int j;
    private final int k;
    private final int l;
    private final boolean m;
    private final int n;
    private final int o;
    private final boolean p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final boolean u;
    private final boolean v;
    private final boolean w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v44, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nho(int i, mcm mcmVar, int i2, nhs nhsVar, int i3, boolean z, ejwm ejwmVar) {
        int i4;
        int iA;
        char c;
        boolean z2;
        int i5;
        int iA2;
        boolean z3;
        super(i, mcmVar, i2);
        this.h = nhsVar;
        int i6 = 1;
        int i7 = true != nhsVar.P ? 16 : 24;
        boolean z4 = nhsVar.L;
        this.g = nid.f(this.d.d);
        this.i = mti.g(i3, false);
        int i8 = 0;
        while (true) {
            ekgb ekgbVar = nhsVar.p;
            int i9 = ((ekoe) ekgbVar).c;
            i4 = Alert.DURATION_SHOW_INDEFINITELY;
            if (i8 >= i9) {
                iA = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iA = nid.a(this.d, (String) ekgbVar.get(i8), false);
                if (iA > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.k = i8;
        this.j = iA;
        int i10 = this.d.f;
        int i11 = nhsVar.q;
        this.l = nid.b(i10, 0);
        mau mauVar = this.d;
        int i12 = mauVar.f;
        this.m = i12 == 0 || (i12 & 1) != 0;
        this.p = 1 == (mauVar.e & 1);
        String str = mauVar.o;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -2123537834) {
                if (str.equals("audio/eac3-joc")) {
                    c = 0;
                }
                if (c != 0) {
                }
            } else if (iHashCode != 187078297) {
                c = (iHashCode == 1504698186 && str.equals("audio/iamf")) ? (char) 2 : (char) 65535;
                z2 = c != 0 || c == 1 || c == 2;
            } else {
                if (str.equals("audio/ac4")) {
                    c = 1;
                }
                if (c != 0) {
                }
            }
        }
        this.w = z2;
        this.q = mauVar.G;
        this.r = mauVar.H;
        this.s = mauVar.j;
        int i13 = mauVar.j;
        this.f = (i13 == -1 || i13 <= nhsVar.s) && ((i5 = mauVar.G) == -1 || i5 <= nhsVar.r) && ejwmVar.a(mauVar);
        String str2 = mgb.a;
        String[] strArrAh = mgb.ah(Resources.getSystem().getConfiguration().getLocales().toLanguageTags(), ",");
        for (int i14 = 0; i14 < strArrAh.length; i14++) {
            strArrAh[i14] = mgb.Q(strArrAh[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 >= strArrAh.length) {
                iA2 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iA2 = nid.a(this.d, strArrAh[i15], false);
                if (iA2 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.n = i15;
        this.o = iA2;
        int i16 = 0;
        while (true) {
            ekgb ekgbVar2 = nhsVar.t;
            if (i16 >= ((ekoe) ekgbVar2).c) {
                break;
            }
            String str3 = this.d.o;
            if (str3 != null && str3.equals(ekgbVar2.get(i16))) {
                i4 = i16;
                break;
            }
            i16++;
        }
        this.t = i4;
        this.u = mti.d(i3) == 128;
        this.v = mti.f(i3) == 64;
        nhs nhsVar2 = this.h;
        if (mti.g(i3, nhsVar2.R) && ((z3 = this.f) || nhsVar2.K)) {
            int i17 = nhsVar2.u.b;
            if (mti.g(i3, false) && z3 && this.d.j != -1 && !nhsVar2.C) {
                boolean z5 = nhsVar2.B;
                if ((nhsVar2.T || !z) && (i7 & i3) != 0) {
                    i6 = 2;
                }
            }
        } else {
            i6 = 0;
        }
        this.e = i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(nho nhoVar) {
        boolean z = this.f;
        eknw eknwVarC = (z && this.i) ? nid.a : nid.a.c();
        ekdr ekdrVarE = ekdr.b.e(this.i, nhoVar.i);
        Integer numValueOf = Integer.valueOf(this.k);
        Integer numValueOf2 = Integer.valueOf(nhoVar.k);
        ekop ekopVar = ekop.a;
        ekdr ekdrVarD = ekdrVarE.d(numValueOf, numValueOf2, ekopVar).b(this.j, nhoVar.j).b(this.l, nhoVar.l).e(this.p, nhoVar.p).e(this.m, nhoVar.m).d(Integer.valueOf(this.n), Integer.valueOf(nhoVar.n), ekopVar).b(this.o, nhoVar.o).e(z, nhoVar.f).d(Integer.valueOf(this.t), Integer.valueOf(nhoVar.t), ekopVar);
        boolean z2 = this.h.B;
        ekdr ekdrVarD2 = ekdrVarD.e(this.u, nhoVar.u).e(this.v, nhoVar.v).e(this.w, nhoVar.w).d(Integer.valueOf(this.q), Integer.valueOf(nhoVar.q), eknwVarC).d(Integer.valueOf(this.r), Integer.valueOf(nhoVar.r), eknwVarC);
        if (Objects.equals(this.g, nhoVar.g)) {
            ekdrVarD2 = ekdrVarD2.d(Integer.valueOf(this.s), Integer.valueOf(nhoVar.s), eknwVarC);
        }
        return ekdrVarD2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nhz
    public final int b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nhz
    public final /* bridge */ /* synthetic */ boolean c(nhz nhzVar) {
        String str;
        nhs nhsVar = this.h;
        nho nhoVar = (nho) nhzVar;
        boolean z = nhsVar.N;
        mau mauVar = this.d;
        int i = mauVar.G;
        if (i == -1) {
            return false;
        }
        mau mauVar2 = nhoVar.d;
        if (i != mauVar2.G || (str = mauVar.o) == null || !TextUtils.equals(str, mauVar2.o)) {
            return false;
        }
        boolean z2 = nhsVar.M;
        int i2 = mauVar.H;
        if (i2 == -1 || i2 != mauVar2.H) {
            return false;
        }
        boolean z3 = nhsVar.O;
        return this.u == nhoVar.u && this.v == nhoVar.v;
    }
}
