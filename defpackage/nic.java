package defpackage;

import androidx.car.app.model.Alert;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nic extends nhz {
    public final boolean e;
    public final nhs f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final boolean p;
    public final int q;
    public final boolean r;
    public final boolean s;
    public final int t;
    private final int u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v24, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nic(int i, mcm mcmVar, int i2, nhs nhsVar, int i3, String str, boolean z) {
        boolean z2;
        boolean z3;
        int i4;
        int iA;
        int i5;
        char c;
        boolean z4;
        mau mauVar;
        int i6;
        int i7;
        int i8;
        super(i, mcmVar, i2);
        this.f = nhsVar;
        int i9 = 1;
        int i10 = true != nhsVar.I ? 16 : 24;
        boolean z5 = nhsVar.H;
        if (!z || (((i6 = (mauVar = this.d).v) != -1 && i6 > nhsVar.a) || ((i7 = mauVar.w) != -1 && i7 > nhsVar.b))) {
            z2 = false;
        } else {
            float f = mauVar.z;
            if ((f == -1.0f || f <= nhsVar.c) && ((i8 = mauVar.j) == -1 || i8 <= nhsVar.d)) {
                z2 = true;
            }
        }
        this.e = z2;
        if (z) {
            mau mauVar2 = this.d;
            int i11 = mauVar2.v;
            if (i11 != -1) {
                int i12 = nhsVar.e;
                if (i11 >= 0) {
                    int i13 = mauVar2.w;
                    if (i13 != -1) {
                        int i14 = nhsVar.f;
                        if (i13 >= 0) {
                            float f2 = mauVar2.z;
                            if (f2 != -1.0f) {
                                int i15 = nhsVar.g;
                                if (f2 >= 0.0f) {
                                    int i16 = mauVar2.j;
                                    if (i16 != -1) {
                                        int i17 = nhsVar.h;
                                        if (i16 >= 0) {
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            z3 = false;
        }
        this.g = z3;
        this.h = mti.g(i3, false);
        mau mauVar3 = this.d;
        float f3 = mauVar3.z;
        this.i = f3 != -1.0f && f3 >= 10.0f;
        this.j = mauVar3.j;
        this.k = mauVar3.a();
        int i18 = 0;
        while (true) {
            ekgb ekgbVar = nhsVar.n;
            int i19 = ((ekoe) ekgbVar).c;
            i4 = Alert.DURATION_SHOW_INDEFINITELY;
            if (i18 >= i19) {
                iA = 0;
                i18 = Integer.MAX_VALUE;
                break;
            } else {
                iA = nid.a(this.d, (String) ekgbVar.get(i18), false);
                if (iA > 0) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        this.m = i18;
        this.n = iA;
        int i20 = this.d.f;
        int i21 = nhsVar.o;
        this.o = nid.b(i20, 0);
        int i22 = this.d.f;
        this.p = i22 == 0 || (i22 & 1) != 0;
        this.q = nid.a(this.d, str, nid.f(str) == null);
        int i23 = 0;
        while (true) {
            ekgb ekgbVar2 = nhsVar.m;
            if (i23 < ((ekoe) ekgbVar2).c) {
                String str2 = this.d.o;
                if (str2 != null && str2.equals(ekgbVar2.get(i23))) {
                    i4 = i23;
                    break;
                }
                i23++;
            } else {
                break;
            }
        }
        this.l = i4;
        this.r = mti.d(i3) == 128;
        this.s = mti.f(i3) == 64;
        mau mauVar4 = this.d;
        String str3 = mauVar4.o;
        if (str3 == null) {
            i5 = 0;
        } else {
            i5 = 4;
            switch (str3.hashCode()) {
                case -1851077871:
                    if (!str3.equals("video/dolby-vision")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1662735862:
                    if (str3.equals("video/av01")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1662541442:
                    if (str3.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1331836730:
                    if (str3.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1599127257:
                    if (str3.equals("video/x-vnd.on2.vp9")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                i5 = 5;
            } else if (c != 1) {
                if (c == 2) {
                    i5 = 3;
                } else if (c == 3) {
                    i5 = 2;
                } else if (c == 4) {
                    i5 = 1;
                }
            }
        }
        this.t = i5;
        if ((mauVar4.f & 16384) != 0) {
            i9 = 0;
        } else {
            nhs nhsVar2 = this.f;
            if (mti.g(i3, nhsVar2.R) && ((z4 = this.e) || nhsVar2.G)) {
                if (mti.g(i3, false) && this.g && z4 && mauVar4.j != -1 && !nhsVar2.C) {
                    boolean z6 = nhsVar2.B;
                    if ((i10 & i3) != 0) {
                        i9 = 2;
                    }
                }
            }
        }
        this.u = i9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nhz
    public final int b() {
        return this.u;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nhz
    public final /* bridge */ /* synthetic */ boolean c(nhz nhzVar) {
        nic nicVar = (nic) nhzVar;
        if (!Objects.equals(this.d.o, nicVar.d.o)) {
            return false;
        }
        boolean z = this.f.J;
        return this.r == nicVar.r && this.s == nicVar.s;
    }
}
