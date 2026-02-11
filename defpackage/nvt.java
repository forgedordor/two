package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nvt extends nwc {
    private boolean A;
    private long B;
    private final int l;
    private final int m;
    private final int n;
    private final long o;
    private List r;
    private List s;
    private int t;
    private int u;
    private boolean v;
    private boolean w;
    private byte x;
    private byte y;
    private static final int[] d = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] e = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] a = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] f = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, EnergyProfile.EVCONNECTOR_TYPE_OTHER, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] g = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] h = {193, BasePaymentResult.ERROR_REQUEST_TIMEOUT, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, BasePaymentResult.ERROR_REQUEST_FAILED, BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] i = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] j = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final mfr k = new mfr();
    private final ArrayList p = new ArrayList();
    private nvs q = new nvs(0, 4);
    private int z = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nvt(String str, int i2) {
        mee.a(true);
        this.o = 16000000L;
        this.l = true != "application/x-mp4-cea-608".equals(str) ? 3 : 2;
        if (i2 == 1) {
            this.n = 0;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    this.n = 0;
                } else {
                    if (i2 != 4) {
                        mff.f("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                        this.n = 0;
                        this.m = 0;
                        n(0);
                        m();
                        this.A = true;
                        this.B = -9223372036854775807L;
                    }
                    this.n = 1;
                }
                this.m = 1;
                n(0);
                m();
                this.A = true;
                this.B = -9223372036854775807L;
            }
            this.n = 1;
        }
        this.m = 0;
        n(0);
        m();
        this.A = true;
        this.B = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static char k(byte b) {
        return (char) f[b - 32];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List l() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i2 = 0; i2 < size; i2++) {
            mdu mduVarB = ((nvs) arrayList.get(i2)).b(Integer.MIN_VALUE);
            arrayList2.add(mduVarB);
            if (mduVarB != null) {
                iMin = Math.min(iMin, mduVarB.C);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            mdu mduVarB2 = (mdu) arrayList2.get(i3);
            if (mduVarB2 != null) {
                if (mduVarB2.C != iMin) {
                    mduVarB2 = ((nvs) arrayList.get(i3)).b(iMin);
                    mee.f(mduVarB2);
                }
                arrayList3.add(mduVarB2);
            }
        }
        return arrayList3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        this.q.e(this.t);
        ArrayList arrayList = this.p;
        arrayList.clear();
        arrayList.add(this.q);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(int i2) {
        int i3 = this.t;
        if (i3 == i2) {
            return;
        }
        this.t = i2;
        if (i2 != 3) {
            m();
            if (i3 == 3 || i2 == 1 || i2 == 0) {
                this.r = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i4 >= arrayList.size()) {
                return;
            }
            ((nvs) arrayList.get(i4)).g = 3;
            i4++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(int i2) {
        this.u = i2;
        this.q.h = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean p(byte b) {
        return (b & 224) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nwc, defpackage.miu
    public final /* bridge */ /* synthetic */ Object b() {
        return b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nwc, defpackage.miu
    public final void c() {
        super.c();
        this.r = null;
        this.s = null;
        n(0);
        o(4);
        m();
        this.v = false;
        this.w = false;
        this.x = (byte) 0;
        this.y = (byte) 0;
        this.z = 0;
        this.A = true;
        this.B = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nwc
    protected final nva g() {
        List list = this.r;
        this.s = list;
        mee.f(list);
        return new nwd(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nwc
    /* renamed from: h */
    public final nvh b() {
        nvh nvhVar;
        nvh nvhVarB = super.b();
        if (nvhVarB != null) {
            return nvhVarB;
        }
        long j2 = this.o;
        long j3 = this.B;
        if (j3 == -9223372036854775807L || this.c - j3 < j2 || (nvhVar = (nvh) this.b.pollFirst()) == null) {
            return null;
        }
        this.r = Collections.EMPTY_LIST;
        this.B = -9223372036854775807L;
        nvhVar.i(this.c, g(), Long.MAX_VALUE);
        return nvhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104 A[PHI: r13
      0x0104: PHI (r13v7 int) = (r13v6 int), (r13v9 int) binds: [B:72:0x00e2, B:80:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0121  */
    @Override // defpackage.nwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void i(nvg nvgVar) {
        int i2;
        ByteBuffer byteBuffer = nvgVar.d;
        mee.f(byteBuffer);
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        mfr mfrVar = this.k;
        mfrVar.I(bArrArray, iLimit);
        boolean z = false;
        while (true) {
            int iA = mfrVar.a();
            int i3 = this.l;
            if (iA < i3) {
                if (z) {
                    int i4 = this.t;
                    if (i4 == 1 || i4 == 3) {
                        this.r = l();
                        this.B = this.c;
                        return;
                    }
                    return;
                }
                return;
            }
            int iJ = i3 == 2 ? -4 : mfrVar.j();
            int iJ2 = mfrVar.j();
            int iJ3 = mfrVar.j();
            if ((iJ & 2) == 0 && (iJ & 1) == this.m) {
                int i5 = iJ2 & 127;
                int i6 = iJ3 & 127;
                if (i5 != 0 || i6 != 0) {
                    boolean z2 = this.v;
                    if ((iJ & 4) == 4) {
                        boolean[] zArr = j;
                        boolean z3 = zArr[iJ2] && zArr[iJ3];
                        byte b = (byte) i5;
                        byte b2 = (byte) i6;
                        this.v = z3;
                        if (!z3 || (iJ2 & 112) != 16) {
                            this.w = false;
                            if (!z3) {
                                if (i5 > 0 && i5 <= 15) {
                                    this.A = false;
                                } else if ((iJ2 & 118) == 20) {
                                    if (i6 != 32 && i6 != 47) {
                                        switch (i6) {
                                            default:
                                                switch (i6) {
                                                    case 42:
                                                    case 43:
                                                        this.A = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case Maneuver.TYPE_DESTINATION /* 39 */:
                                                break;
                                        }
                                    } else {
                                        this.A = true;
                                    }
                                }
                                if (this.A) {
                                    if (p(b)) {
                                        this.z = (i5 >> 3) & 1;
                                    }
                                    if (this.z == this.n) {
                                        if (p(b)) {
                                            int i7 = iJ2 & 119;
                                            if (i7 != 17) {
                                                i2 = iJ2 & 118;
                                                if (i2 != 18) {
                                                    if (i7 != 17 && (iJ3 & 112) == 32) {
                                                        int i8 = i6 >> 1;
                                                        boolean z4 = 1 == (iJ3 & 1);
                                                        this.q.c(' ');
                                                        this.q.f(i8 & 7, z4);
                                                    } else if ((iJ2 & 112) != 16 && (iJ3 & 64) == 64) {
                                                        int i9 = i6 >> 1;
                                                        int i10 = iJ3 & 1;
                                                        int i11 = d[iJ2 & 7];
                                                        if ((iJ3 & 32) != 0) {
                                                            i11++;
                                                        }
                                                        nvs nvsVar = this.q;
                                                        if (i11 != nvsVar.d) {
                                                            if (this.t != 1 && !nvsVar.g()) {
                                                                nvs nvsVar2 = new nvs(this.t, this.u);
                                                                this.q = nvsVar2;
                                                                this.p.add(nvsVar2);
                                                            }
                                                            nvsVar = this.q;
                                                            nvsVar.d = i11;
                                                        }
                                                        int i12 = i9 & 7;
                                                        int i13 = iJ3 & 16;
                                                        nvsVar.f(i13 == 16 ? 8 : i12, 1 == i10);
                                                        if (i13 == 16) {
                                                            this.q.e = e[i12];
                                                        }
                                                    } else if (i7 != 23 && i6 >= 33 && i6 <= 35) {
                                                        this.q.f = i6 - 32;
                                                    } else if (i2 == 20 && (iJ3 & 112) == 32) {
                                                        if (i6 != 32) {
                                                            n(2);
                                                        } else if (i6 != 41) {
                                                            switch (i6) {
                                                                case 37:
                                                                    n(1);
                                                                    o(2);
                                                                    break;
                                                                case 38:
                                                                    n(1);
                                                                    o(3);
                                                                    break;
                                                                case Maneuver.TYPE_DESTINATION /* 39 */:
                                                                    n(1);
                                                                    o(4);
                                                                    break;
                                                                default:
                                                                    int i14 = this.t;
                                                                    if (i14 != 0) {
                                                                        if (i6 == 33) {
                                                                            this.q.d();
                                                                            break;
                                                                        } else {
                                                                            switch (i6) {
                                                                                case 44:
                                                                                    this.r = Collections.EMPTY_LIST;
                                                                                    int i15 = this.t;
                                                                                    if (i15 == 1 || i15 == 3) {
                                                                                        m();
                                                                                        break;
                                                                                    }
                                                                                case 45:
                                                                                    if (i14 == 1 && !this.q.g()) {
                                                                                        nvs nvsVar3 = this.q;
                                                                                        List list = nvsVar3.b;
                                                                                        list.add(nvsVar3.a());
                                                                                        nvsVar3.c.setLength(0);
                                                                                        nvsVar3.a.clear();
                                                                                        int iMin = Math.min(nvsVar3.h, nvsVar3.d);
                                                                                        while (list.size() >= iMin) {
                                                                                            list.remove(0);
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    m();
                                                                                    break;
                                                                                case 47:
                                                                                    this.r = l();
                                                                                    m();
                                                                                    break;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            n(3);
                                                        }
                                                    }
                                                } else if ((iJ3 & 96) == 32) {
                                                    int i16 = iJ3 & 31;
                                                    this.q.d();
                                                    this.q.c((char) ((iJ2 & 1) == 0 ? h[i16] : i[i16]));
                                                } else {
                                                    i2 = 18;
                                                    if (i7 != 17) {
                                                        if ((iJ2 & 112) != 16) {
                                                            if (i7 != 23) {
                                                                if (i2 == 20) {
                                                                    if (i6 != 32) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if ((iJ3 & 112) == 48) {
                                                this.q.c((char) g[iJ3 & 15]);
                                            } else {
                                                i7 = 17;
                                                i2 = iJ2 & 118;
                                                if (i2 != 18) {
                                                }
                                            }
                                        } else {
                                            int i17 = iJ3 & 96;
                                            this.q.c(k(b));
                                            if (i17 != 0) {
                                                this.q.c(k(b2));
                                            }
                                        }
                                        z = true;
                                    }
                                }
                            } else if (z2) {
                                m();
                                z = true;
                            }
                        } else if (this.w && this.x == i5 && this.y == i6) {
                            this.w = false;
                        } else {
                            this.w = true;
                            this.x = b;
                            this.y = b2;
                            if (!z3) {
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nwc
    protected final boolean j() {
        return this.r != this.s;
    }

    @Override // defpackage.nwc, defpackage.miu
    public final void e() {
    }
}
