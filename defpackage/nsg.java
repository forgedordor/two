package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.android.vcard.VCardConfig;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nsg implements nnr {
    public static final Map c;
    private final nsi C;
    private final SparseArray D;
    private final boolean E;
    private final nvl F;
    private final mfr G;
    private final mfr H;
    private final mfr I;
    private final mfr J;
    private final mfr K;
    private final mfr L;
    private final mfr M;
    private final mfr N;
    private final mfr O;
    private final mfr P;
    private ByteBuffer Q;
    private long R;
    private boolean S;
    private int T;
    private long U;
    private int V;
    private int W;
    private int[] X;
    private int Y;
    private int Z;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private boolean ae;
    private boolean af;
    private boolean ag;
    private int ah;
    private byte ai;
    private boolean aj;
    private final nsd ak;
    public final boolean d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public boolean j;
    public nsf k;
    public boolean l;
    public int m;
    public long n;
    public boolean o;
    public long p;
    public long q;
    public mfg r;
    public mfg s;
    public boolean t;
    public long u;
    public int v;
    public boolean w;
    public long x;
    public nnu y;
    private static final byte[] z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] a = mgb.af("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] A = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] B = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    public static final UUID b = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        c = DesugarCollections.unmodifiableMap(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public nsg() {
        this(new nsd(), 2, nvl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int n() {
        int i = this.ac;
        s();
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int o(nns nnsVar, nsf nsfVar, int i, boolean z2) throws mby {
        int i2;
        if ("S_TEXT/UTF8".equals(nsfVar.c)) {
            t(nnsVar, z, i);
            return n();
        }
        if ("S_TEXT/ASS".equals(nsfVar.c) || "S_TEXT/SSA".equals(nsfVar.c)) {
            t(nnsVar, A, i);
            return n();
        }
        if ("S_TEXT/WEBVTT".equals(nsfVar.c)) {
            t(nnsVar, B, i);
            return n();
        }
        nox noxVar = nsfVar.Z;
        if (!this.ae) {
            if (nsfVar.i) {
                this.aa &= -1073741825;
                if (!this.af) {
                    mfr mfrVar = this.I;
                    nnsVar.j(mfrVar.a, 0, 1);
                    this.ab++;
                    byte b2 = mfrVar.a[0];
                    if ((b2 & 128) == 128) {
                        throw new mby("Extension bit is set in signal byte", null, true, 1);
                    }
                    this.ai = b2;
                    this.af = true;
                }
                byte b3 = this.ai;
                if ((b3 & 1) == 1) {
                    int i3 = b3 & 2;
                    this.aa |= 1073741824;
                    if (!this.aj) {
                        mfr mfrVar2 = this.N;
                        nnsVar.j(mfrVar2.a, 0, 8);
                        this.ab += 8;
                        this.aj = true;
                        mfr mfrVar3 = this.I;
                        mfrVar3.a[0] = (byte) ((i3 != 2 ? 0 : 128) | 8);
                        mfrVar3.K(0);
                        noxVar.n(mfrVar3, 1, 1);
                        this.ac++;
                        mfrVar2.K(0);
                        noxVar.n(mfrVar2, 8, 1);
                        this.ac += 8;
                    }
                    if (i3 == 2) {
                        if (!this.ag) {
                            mfr mfrVar4 = this.I;
                            nnsVar.j(mfrVar4.a, 0, 1);
                            this.ab++;
                            mfrVar4.K(0);
                            this.ah = mfrVar4.j();
                            this.ag = true;
                        }
                        int i4 = this.ah * 4;
                        mfr mfrVar5 = this.I;
                        mfrVar5.G(i4);
                        nnsVar.j(mfrVar5.a, 0, i4);
                        this.ab += i4;
                        int i5 = (this.ah >> 1) + 1;
                        int i6 = (i5 * 6) + 2;
                        ByteBuffer byteBuffer = this.Q;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.Q = ByteBuffer.allocate(i6);
                        }
                        this.Q.position(0);
                        this.Q.putShort((short) i5);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i2 = this.ah;
                            if (i7 >= i2) {
                                break;
                            }
                            int iM = mfrVar5.m();
                            int i9 = iM - i8;
                            if (i7 % 2 == 0) {
                                this.Q.putShort((short) i9);
                            } else {
                                this.Q.putInt(i9);
                            }
                            i7++;
                            i8 = iM;
                        }
                        int i10 = (i - this.ab) - i8;
                        if ((i2 & 1) == 1) {
                            this.Q.putInt(i10);
                        } else {
                            this.Q.putShort((short) i10);
                            this.Q.putInt(0);
                        }
                        mfr mfrVar6 = this.O;
                        mfrVar6.I(this.Q.array(), i6);
                        noxVar.n(mfrVar6, i6, 1);
                        this.ac += i6;
                    }
                }
            } else {
                byte[] bArr = nsfVar.j;
                if (bArr != null) {
                    this.L.I(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(nsfVar.c) ? nsfVar.g > 0 : z2) {
                this.aa |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                this.P.G(0);
                int i11 = (this.L.c + i) - this.ab;
                mfr mfrVar7 = this.I;
                mfrVar7.G(4);
                byte[] bArr2 = mfrVar7.a;
                bArr2[0] = (byte) ((i11 >> 24) & 255);
                bArr2[1] = (byte) ((i11 >> 16) & 255);
                bArr2[2] = (byte) ((i11 >> 8) & 255);
                bArr2[3] = (byte) (i11 & 255);
                noxVar.n(mfrVar7, 4, 2);
                this.ac += 4;
            }
            this.ae = true;
        }
        mfr mfrVar8 = this.L;
        int i12 = i + mfrVar8.c;
        if (!"V_MPEG4/ISO/AVC".equals(nsfVar.c) && !"V_MPEGH/ISO/HEVC".equals(nsfVar.c)) {
            if (nsfVar.V != null) {
                mee.c(mfrVar8.c == 0);
                nsfVar.V.d(nnsVar);
            }
            while (true) {
                int i13 = this.ab;
                if (i13 >= i12) {
                    break;
                }
                int iP = p(nnsVar, noxVar, i12 - i13);
                this.ab += iP;
                this.ac += iP;
            }
        } else {
            mfr mfrVar9 = this.H;
            byte[] bArr3 = mfrVar9.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i14 = nsfVar.aa;
            int i15 = 4 - i14;
            while (this.ab < i12) {
                int i16 = this.ad;
                if (i16 == 0) {
                    int iMin = Math.min(i14, mfrVar8.a());
                    nnsVar.j(bArr3, i15 + iMin, i14 - iMin);
                    if (iMin > 0) {
                        mfrVar8.F(bArr3, i15, iMin);
                    }
                    this.ab += i14;
                    mfrVar9.K(0);
                    this.ad = mfrVar9.m();
                    mfr mfrVar10 = this.G;
                    mfrVar10.K(0);
                    noxVar.m(mfrVar10, 4);
                    this.ac += 4;
                } else {
                    int iP2 = p(nnsVar, noxVar, i16);
                    this.ab += iP2;
                    this.ac += iP2;
                    this.ad -= iP2;
                }
            }
        }
        if ("A_VORBIS".equals(nsfVar.c)) {
            mfr mfrVar11 = this.J;
            mfrVar11.K(0);
            noxVar.m(mfrVar11, 4);
            this.ac += 4;
        }
        return n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p(nns nnsVar, nox noxVar, int i) {
        mfr mfrVar = this.L;
        int iA = mfrVar.a();
        if (iA <= 0) {
            return noxVar.e(nnsVar, i, false);
        }
        int iMin = Math.min(i, iA);
        noxVar.m(mfrVar, iMin);
        return iMin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q(nsf nsfVar, long j, int i, int i2, int i3) {
        char c2;
        byte[] bArrU;
        int i4;
        int i5;
        noy noyVar = nsfVar.V;
        if (noyVar != null) {
            noyVar.c(nsfVar.Z, j, i, i2, i3, nsfVar.k);
        } else if ("S_TEXT/UTF8".equals(nsfVar.c) || "S_TEXT/ASS".equals(nsfVar.c) || "S_TEXT/SSA".equals(nsfVar.c) || "S_TEXT/WEBVTT".equals(nsfVar.c)) {
            if (this.W > 1) {
                mff.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else {
                long j2 = this.u;
                if (j2 == -9223372036854775807L) {
                    mff.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    String str = nsfVar.c;
                    mfr mfrVar = this.M;
                    byte[] bArr = mfrVar.a;
                    switch (str.hashCode()) {
                        case 738597099:
                            if (!str.equals("S_TEXT/ASS")) {
                                c2 = 65535;
                                break;
                            } else {
                                c2 = 1;
                                break;
                            }
                        case 738614379:
                            if (str.equals("S_TEXT/SSA")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 1045209816:
                            if (str.equals("S_TEXT/WEBVTT")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 1422270023:
                            if (str.equals("S_TEXT/UTF8")) {
                                c2 = 0;
                                break;
                            }
                            break;
                    }
                    if (c2 == 0) {
                        bArrU = u(j2, "%02d:%02d:%02d,%03d", 1000L);
                        i4 = 19;
                    } else if (c2 == 1 || c2 == 2) {
                        bArrU = u(j2, "%01d:%02d:%02d:%02d", 10000L);
                        i4 = 21;
                    } else {
                        if (c2 != 3) {
                            throw new IllegalArgumentException();
                        }
                        bArrU = u(j2, "%02d:%02d:%02d.%03d", 1000L);
                        i4 = 25;
                    }
                    System.arraycopy(bArrU, 0, bArr, i4, bArrU.length);
                    int i6 = mfrVar.b;
                    while (true) {
                        if (i6 < mfrVar.c) {
                            if (mfrVar.a[i6] == 0) {
                                mfrVar.J(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                    nsfVar.Z.m(mfrVar, mfrVar.c);
                    i5 = i2 + mfrVar.c;
                    if ((i & VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES) != 0) {
                        if (this.W > 1) {
                            this.P.G(0);
                        } else {
                            mfr mfrVar2 = this.P;
                            int i7 = mfrVar2.c;
                            nsfVar.Z.n(mfrVar2, i7, 2);
                            i5 += i7;
                        }
                    }
                    nsfVar.Z.o(j, i, i5, i3, nsfVar.k);
                }
            }
            i5 = i2;
            if ((i & VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES) != 0) {
            }
            nsfVar.Z.o(j, i, i5, i3, nsfVar.k);
        } else {
            i5 = i2;
            if ((i & VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES) != 0) {
            }
            nsfVar.Z.o(j, i, i5, i3, nsfVar.k);
        }
        this.S = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(nns nnsVar, int i) {
        mfr mfrVar = this.I;
        if (mfrVar.c >= i) {
            return;
        }
        if (mfrVar.b() < i) {
            int iB = mfrVar.b();
            mfrVar.D(Math.max(iB + iB, i));
        }
        byte[] bArr = mfrVar.a;
        int i2 = mfrVar.c;
        nnsVar.j(bArr, i2, i - i2);
        mfrVar.J(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s() {
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = false;
        this.af = false;
        this.ag = false;
        this.ah = 0;
        this.ai = (byte) 0;
        this.aj = false;
        this.L.G(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(nns nnsVar, byte[] bArr, int i) {
        int length = bArr.length;
        int i2 = length + i;
        mfr mfrVar = this.M;
        if (mfrVar.b() < i2) {
            mfrVar.H(Arrays.copyOf(bArr, i2 + i));
        } else {
            System.arraycopy(bArr, 0, mfrVar.a, 0, length);
        }
        nnsVar.j(mfrVar.a, length, i);
        mfrVar.K(0);
        mfrVar.J(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] u(long j, String str, long j2) {
        mee.a(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        return mgb.af(String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int[] v(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        int length = iArr.length;
        return length >= i ? iArr : new int[Math.max(length + length, i)];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v31, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v32, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v37, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v72, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v82, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v85, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v92, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: nns */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0a53, code lost:
    
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0c37, code lost:
    
        r3 = ((defpackage.nni) r6).b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x0c3e, code lost:
    
        if (r1.o == false) goto L633;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x0c40, code lost:
    
        r1.R = r3;
        r36.a = r1.p;
        r1.o = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:632:0x0c48, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x0c4c, code lost:
    
        if (r1.l == false) goto L660;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0c4e, code lost:
    
        r3 = r1.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x0c52, code lost:
    
        if (r3 == (-1)) goto L661;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x0c54, code lost:
    
        r36.a = r3;
        r1.R = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0c5c, code lost:
    
        r0 = r1;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:688:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0aae A[LOOP:1: B:6:0x0012->B:555:0x0aae, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x0abb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0b73 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0b7e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0b9c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0c24 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v122 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        nsg nsgVar;
        nns nnsVar2;
        int i;
        boolean z2;
        String str;
        nns nnsVar3;
        int iA;
        nns nnsVar4;
        int i2;
        byte b2;
        byte b3;
        List listR;
        List list;
        String str2;
        String str3;
        int i3;
        List listB;
        int i4;
        mat matVar;
        float f;
        float f2;
        mag magVar;
        int i5;
        byte[] bArr;
        int i6;
        String str4;
        mgd mgdVarA;
        nns nnsVar5;
        noq nopVar;
        int i7;
        nsg nsgVar2 = this;
        byte b4 = 0;
        nsgVar2.S = false;
        while (!nsgVar2.S) {
            nsd nsdVar = nsgVar2.ak;
            mee.g(nsdVar.g);
            while (true) {
                ArrayDeque arrayDeque = nsdVar.b;
                nsc nscVar = (nsc) arrayDeque.peek();
                int i8 = 374648427;
                int iN = 4;
                if (nscVar == null || ((nni) nnsVar).b < nscVar.b) {
                    boolean z3 = b4;
                    boolean z4 = true;
                    int i9 = nsdVar.d;
                    if (i9 == 0) {
                        nns nnsVar6 = nnsVar;
                        long jC = nsdVar.c.c(nnsVar6, true, z3, 4);
                        if (jC == -2) {
                            nnsVar6.k();
                            ?? r1 = z3;
                            while (true) {
                                byte[] bArr2 = nsdVar.a;
                                nnsVar6.i(bArr2, r1, 4);
                                iA = nsi.a(bArr2[r1]);
                                if (iA != -1 && iA <= 4) {
                                    int iB = (int) nsi.b(bArr2, iA, r1);
                                    nsg nsgVar3 = nsdVar.g.a;
                                    if (iB != 357149030 && iB != 524531317 && iB != 475249515) {
                                        if (iB == 374648427) {
                                        }
                                    }
                                }
                                nnsVar6.l(1);
                                r1 = 0;
                            }
                            nnsVar6.l(iA);
                            jC = i8;
                        }
                        if (jC == -1) {
                            int i10 = 0;
                            while (true) {
                                SparseArray sparseArray = this.D;
                                if (i10 >= sparseArray.size()) {
                                    return -1;
                                }
                                nsf nsfVar = (nsf) sparseArray.valueAt(i10);
                                nsfVar.c();
                                noy noyVar = nsfVar.V;
                                if (noyVar != null) {
                                    noyVar.a(nsfVar.Z, nsfVar.k);
                                }
                                i10++;
                            }
                        } else {
                            nsgVar = this;
                            nsdVar.e = (int) jC;
                            z4 = true;
                            nsdVar.d = 1;
                            nnsVar3 = nnsVar6;
                        }
                    } else {
                        nsgVar = this;
                        nns nnsVar7 = nnsVar;
                        nnsVar3 = nnsVar7;
                        nnsVar2 = nnsVar7;
                        if (i9 == 1) {
                        }
                        nse nseVar = nsdVar.g;
                        i = nsdVar.e;
                        nsg nsgVar4 = nseVar.a;
                        switch (i) {
                            case 131:
                            case 136:
                            case 155:
                            case 159:
                            case 176:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21938:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                long j = nsdVar.f;
                                if (j > 8) {
                                    throw new mby(a.u(j, "Invalid integer size: "), null, true, 1);
                                }
                                nseVar.a(i, nsdVar.a(nnsVar2, (int) j));
                                z2 = 0;
                                nsdVar.d = 0;
                                nnsVar4 = nnsVar2;
                                break;
                            case 134:
                            case 17026:
                            case 21358:
                            case 2274716:
                                long j2 = nsdVar.f;
                                if (j2 > 2147483647L) {
                                    throw new mby(a.u(j2, "String element size: "), null, true, 1);
                                }
                                int i11 = (int) j2;
                                if (i11 == 0) {
                                    str = "";
                                } else {
                                    byte[] bArr3 = new byte[i11];
                                    nnsVar2.j(bArr3, 0, i11);
                                    while (i11 > 0) {
                                        int i12 = i11 - 1;
                                        if (bArr3[i12] == 0) {
                                            i11 = i12;
                                        } else {
                                            str = new String(bArr3, 0, i11);
                                        }
                                    }
                                    str = new String(bArr3, 0, i11);
                                }
                                if (i == 134) {
                                    nsgVar4.i(i).c = str;
                                } else if (i == 17026) {
                                    if (!"webm".equals(str) && !"matroska".equals(str)) {
                                        throw new mby(a.a(str, "DocType ", " not supported"), null, true, 1);
                                    }
                                    nsgVar4.j = Objects.equals(str, "webm");
                                } else if (i == 21358) {
                                    nsgVar4.i(i).b = str;
                                } else if (i == 2274716) {
                                    nsgVar4.i(i).Y = str;
                                }
                                z2 = 0;
                                nsdVar.d = 0;
                                nnsVar4 = nnsVar2;
                                break;
                                break;
                            case 160:
                            case 166:
                            case 174:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                long j3 = ((nni) nnsVar2).b;
                                arrayDeque.push(new nsc(i, nsdVar.f + j3));
                                nsdVar.g.b(nsdVar.e, j3, nsdVar.f);
                                z2 = 0;
                                nsdVar.d = 0;
                                nnsVar4 = nnsVar2;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                z2 = 0;
                                nsgVar4.m(i, (int) nsdVar.f, nnsVar2);
                                nsdVar.d = 0;
                                nnsVar4 = nnsVar2;
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                long j4 = nsdVar.f;
                                if (j4 != 4 && j4 != 8) {
                                    throw new mby(a.u(j4, "Invalid float size: "), null, true, 1);
                                }
                                int i13 = (int) j4;
                                double dIntBitsToFloat = i13 == 4 ? Float.intBitsToFloat((int) r8) : Double.longBitsToDouble(nsdVar.a(nnsVar2, i13));
                                if (i == 181) {
                                    nsgVar4.i(i).S = (int) dIntBitsToFloat;
                                } else if (i != 17545) {
                                    switch (i) {
                                        case 21969:
                                            nsgVar4.i(i).F = (float) dIntBitsToFloat;
                                            break;
                                        case 21970:
                                            nsgVar4.i(i).G = (float) dIntBitsToFloat;
                                            break;
                                        case 21971:
                                            nsgVar4.i(i).H = (float) dIntBitsToFloat;
                                            break;
                                        case 21972:
                                            nsgVar4.i(i).I = (float) dIntBitsToFloat;
                                            break;
                                        case 21973:
                                            nsgVar4.i(i).J = (float) dIntBitsToFloat;
                                            break;
                                        case 21974:
                                            nsgVar4.i(i).K = (float) dIntBitsToFloat;
                                            break;
                                        case 21975:
                                            nsgVar4.i(i).L = (float) dIntBitsToFloat;
                                            break;
                                        case 21976:
                                            nsgVar4.i(i).M = (float) dIntBitsToFloat;
                                            break;
                                        case 21977:
                                            nsgVar4.i(i).N = (float) dIntBitsToFloat;
                                            break;
                                        case 21978:
                                            nsgVar4.i(i).O = (float) dIntBitsToFloat;
                                            break;
                                        default:
                                            switch (i) {
                                                case 30323:
                                                    nsgVar4.i(i).u = (float) dIntBitsToFloat;
                                                    break;
                                                case 30324:
                                                    nsgVar4.i(i).v = (float) dIntBitsToFloat;
                                                    break;
                                                case 30325:
                                                    nsgVar4.i(i).w = (float) dIntBitsToFloat;
                                                    break;
                                            }
                                    }
                                } else {
                                    nsgVar4.h = (long) dIntBitsToFloat;
                                }
                                z2 = 0;
                                nsdVar.d = 0;
                                nnsVar4 = nnsVar2;
                                break;
                            default:
                                nnsVar2.l((int) nsdVar.f);
                                nsdVar.d = 0;
                                b4 = 0;
                                nsgVar2 = nsgVar;
                        }
                    }
                    nsdVar.f = nsdVar.c.c(nnsVar3, false, z4, 8);
                    nsdVar.d = 2;
                    nnsVar2 = nnsVar3;
                    nse nseVar2 = nsdVar.g;
                    i = nsdVar.e;
                    nsg nsgVar42 = nseVar2.a;
                    switch (i) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            break;
                    }
                } else {
                    nse nseVar3 = nsdVar.g;
                    int i14 = ((nsc) arrayDeque.pop()).a;
                    nsg nsgVar5 = nseVar3.a;
                    nsgVar5.l();
                    if (i14 != 160) {
                        if (i14 == 174) {
                            nsf nsfVar2 = nsgVar5.k;
                            mee.g(nsfVar2);
                            String str5 = nsfVar2.c;
                            if (str5 == null) {
                                throw new mby("CodecId is missing in TrackEntry element", null, true, 1);
                            }
                            int i15 = 3;
                            switch (str5.hashCode()) {
                                case -2095576542:
                                    if (str5.equals("V_MPEG4/ISO/AP")) {
                                        b2 = 6;
                                        break;
                                    } else {
                                        b2 = -1;
                                        break;
                                    }
                                case -2095575984:
                                    if (str5.equals("V_MPEG4/ISO/SP")) {
                                        b2 = 4;
                                        break;
                                    }
                                    break;
                                case -1985379776:
                                    if (str5.equals("A_MS/ACM")) {
                                        b2 = 23;
                                        break;
                                    }
                                    break;
                                case -1784763192:
                                    if (str5.equals("A_TRUEHD")) {
                                        b2 = 18;
                                        break;
                                    }
                                    break;
                                case -1730367663:
                                    if (str5.equals("A_VORBIS")) {
                                        b2 = 12;
                                        break;
                                    }
                                    break;
                                case -1482641358:
                                    if (str5.equals("A_MPEG/L2")) {
                                        b2 = 14;
                                        break;
                                    }
                                    break;
                                case -1482641357:
                                    if (str5.equals("A_MPEG/L3")) {
                                        b2 = 15;
                                        break;
                                    }
                                    break;
                                case -1373388978:
                                    if (str5.equals("V_MS/VFW/FOURCC")) {
                                        b2 = 9;
                                        break;
                                    }
                                    break;
                                case -933872740:
                                    if (str5.equals("S_DVBSUB")) {
                                        b2 = 33;
                                        break;
                                    }
                                    break;
                                case -538363189:
                                    if (str5.equals("V_MPEG4/ISO/ASP")) {
                                        b2 = 5;
                                        break;
                                    }
                                    break;
                                case -538363109:
                                    if (str5.equals("V_MPEG4/ISO/AVC")) {
                                        b2 = 7;
                                        break;
                                    }
                                    break;
                                case -425012669:
                                    if (str5.equals("S_VOBSUB")) {
                                        b2 = 31;
                                        break;
                                    }
                                    break;
                                case -356037306:
                                    if (str5.equals("A_DTS/LOSSLESS")) {
                                        b2 = 21;
                                        break;
                                    }
                                    break;
                                case 62923557:
                                    if (str5.equals("A_AAC")) {
                                        b2 = 13;
                                        break;
                                    }
                                    break;
                                case 62923603:
                                    if (str5.equals("A_AC3")) {
                                        b2 = 16;
                                        break;
                                    }
                                    break;
                                case 62927045:
                                    if (str5.equals("A_DTS")) {
                                        b2 = 19;
                                        break;
                                    }
                                    break;
                                case 82318131:
                                    if (str5.equals("V_AV1")) {
                                        b2 = 2;
                                        break;
                                    }
                                    break;
                                case 82338133:
                                    if (str5.equals("V_VP8")) {
                                        b2 = b4;
                                        break;
                                    }
                                    break;
                                case 82338134:
                                    if (str5.equals("V_VP9")) {
                                        b2 = 1;
                                        break;
                                    }
                                    break;
                                case 99146302:
                                    if (str5.equals("S_HDMV/PGS")) {
                                        b2 = 32;
                                        break;
                                    }
                                    break;
                                case 444813526:
                                    if (str5.equals("V_THEORA")) {
                                        b2 = 10;
                                        break;
                                    }
                                    break;
                                case 542569478:
                                    if (str5.equals("A_DTS/EXPRESS")) {
                                        b2 = 20;
                                        break;
                                    }
                                    break;
                                case 635596514:
                                    if (str5.equals("A_PCM/FLOAT/IEEE")) {
                                        b2 = 26;
                                        break;
                                    }
                                    break;
                                case 725948237:
                                    if (str5.equals("A_PCM/INT/BIG")) {
                                        b2 = 25;
                                        break;
                                    }
                                    break;
                                case 725957860:
                                    if (str5.equals("A_PCM/INT/LIT")) {
                                        b2 = 24;
                                        break;
                                    }
                                    break;
                                case 738597099:
                                    if (str5.equals("S_TEXT/ASS")) {
                                        b2 = 28;
                                        break;
                                    }
                                    break;
                                case 738614379:
                                    if (str5.equals("S_TEXT/SSA")) {
                                        b2 = 29;
                                        break;
                                    }
                                    break;
                                case 855502857:
                                    if (str5.equals("V_MPEGH/ISO/HEVC")) {
                                        b2 = 8;
                                        break;
                                    }
                                    break;
                                case 1045209816:
                                    if (str5.equals("S_TEXT/WEBVTT")) {
                                        b2 = 30;
                                        break;
                                    }
                                    break;
                                case 1422270023:
                                    if (str5.equals("S_TEXT/UTF8")) {
                                        b2 = 27;
                                        break;
                                    }
                                    break;
                                case 1809237540:
                                    if (str5.equals("V_MPEG2")) {
                                        b2 = 3;
                                        break;
                                    }
                                    break;
                                case 1950749482:
                                    if (str5.equals("A_EAC3")) {
                                        b2 = 17;
                                        break;
                                    }
                                    break;
                                case 1950789798:
                                    if (str5.equals("A_FLAC")) {
                                        b2 = 22;
                                        break;
                                    }
                                    break;
                                case 1951062397:
                                    if (str5.equals("A_OPUS")) {
                                        b2 = 11;
                                        break;
                                    }
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                    nnu nnuVar = nsgVar5.y;
                                    int i16 = nsfVar2.d;
                                    switch (str5.hashCode()) {
                                        case -2095576542:
                                            if (str5.equals("V_MPEG4/ISO/AP")) {
                                                b3 = 6;
                                                break;
                                            } else {
                                                b3 = -1;
                                                break;
                                            }
                                        case -2095575984:
                                            if (str5.equals("V_MPEG4/ISO/SP")) {
                                                b3 = 4;
                                                break;
                                            }
                                            break;
                                        case -1985379776:
                                            if (str5.equals("A_MS/ACM")) {
                                                b3 = 23;
                                                break;
                                            }
                                            break;
                                        case -1784763192:
                                            if (str5.equals("A_TRUEHD")) {
                                                b3 = 18;
                                                break;
                                            }
                                            break;
                                        case -1730367663:
                                            if (str5.equals("A_VORBIS")) {
                                                b3 = 11;
                                                break;
                                            }
                                            break;
                                        case -1482641358:
                                            if (str5.equals("A_MPEG/L2")) {
                                                b3 = 14;
                                                break;
                                            }
                                            break;
                                        case -1482641357:
                                            if (str5.equals("A_MPEG/L3")) {
                                                b3 = 15;
                                                break;
                                            }
                                            break;
                                        case -1373388978:
                                            if (str5.equals("V_MS/VFW/FOURCC")) {
                                                b3 = 9;
                                                break;
                                            }
                                            break;
                                        case -933872740:
                                            if (str5.equals("S_DVBSUB")) {
                                                b3 = 33;
                                                break;
                                            }
                                            break;
                                        case -538363189:
                                            if (str5.equals("V_MPEG4/ISO/ASP")) {
                                                b3 = 5;
                                                break;
                                            }
                                            break;
                                        case -538363109:
                                            if (str5.equals("V_MPEG4/ISO/AVC")) {
                                                b3 = 7;
                                                break;
                                            }
                                            break;
                                        case -425012669:
                                            if (str5.equals("S_VOBSUB")) {
                                                b3 = 31;
                                                break;
                                            }
                                            break;
                                        case -356037306:
                                            if (str5.equals("A_DTS/LOSSLESS")) {
                                                b3 = 21;
                                                break;
                                            }
                                            break;
                                        case 62923557:
                                            if (str5.equals("A_AAC")) {
                                                b3 = 13;
                                                break;
                                            }
                                            break;
                                        case 62923603:
                                            if (str5.equals("A_AC3")) {
                                                b3 = 16;
                                                break;
                                            }
                                            break;
                                        case 62927045:
                                            if (str5.equals("A_DTS")) {
                                                b3 = 19;
                                                break;
                                            }
                                            break;
                                        case 82318131:
                                            if (str5.equals("V_AV1")) {
                                                b3 = 2;
                                                break;
                                            }
                                            break;
                                        case 82338133:
                                            if (str5.equals("V_VP8")) {
                                                b3 = b4;
                                                break;
                                            }
                                            break;
                                        case 82338134:
                                            if (str5.equals("V_VP9")) {
                                                b3 = 1;
                                                break;
                                            }
                                            break;
                                        case 99146302:
                                            if (str5.equals("S_HDMV/PGS")) {
                                                b3 = 32;
                                                break;
                                            }
                                            break;
                                        case 444813526:
                                            if (str5.equals("V_THEORA")) {
                                                b3 = 10;
                                                break;
                                            }
                                            break;
                                        case 542569478:
                                            if (str5.equals("A_DTS/EXPRESS")) {
                                                b3 = 20;
                                                break;
                                            }
                                            break;
                                        case 635596514:
                                            if (str5.equals("A_PCM/FLOAT/IEEE")) {
                                                b3 = 26;
                                                break;
                                            }
                                            break;
                                        case 725948237:
                                            if (str5.equals("A_PCM/INT/BIG")) {
                                                b3 = 25;
                                                break;
                                            }
                                            break;
                                        case 725957860:
                                            if (str5.equals("A_PCM/INT/LIT")) {
                                                b3 = 24;
                                                break;
                                            }
                                            break;
                                        case 738597099:
                                            if (str5.equals("S_TEXT/ASS")) {
                                                b3 = 28;
                                                break;
                                            }
                                            break;
                                        case 738614379:
                                            if (str5.equals("S_TEXT/SSA")) {
                                                b3 = 29;
                                                break;
                                            }
                                            break;
                                        case 855502857:
                                            if (str5.equals("V_MPEGH/ISO/HEVC")) {
                                                b3 = 8;
                                                break;
                                            }
                                            break;
                                        case 1045209816:
                                            if (str5.equals("S_TEXT/WEBVTT")) {
                                                b3 = 30;
                                                break;
                                            }
                                            break;
                                        case 1422270023:
                                            if (str5.equals("S_TEXT/UTF8")) {
                                                b3 = 27;
                                                break;
                                            }
                                            break;
                                        case 1809237540:
                                            if (str5.equals("V_MPEG2")) {
                                                b3 = 3;
                                                break;
                                            }
                                            break;
                                        case 1950749482:
                                            if (str5.equals("A_EAC3")) {
                                                b3 = 17;
                                                break;
                                            }
                                            break;
                                        case 1950789798:
                                            if (str5.equals("A_FLAC")) {
                                                b3 = 22;
                                                break;
                                            }
                                            break;
                                        case 1951062397:
                                            if (str5.equals("A_OPUS")) {
                                                b3 = 12;
                                                break;
                                            }
                                            break;
                                    }
                                    String str6 = "audio/raw";
                                    switch (b3) {
                                        case 0:
                                            str6 = "video/x-vnd.on2.vp8";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null && (mgdVarA = mgd.a(new mfr(nsfVar2.P))) != null) {
                                                str3 = mgdVarA.a;
                                                str6 = "video/dolby-vision";
                                            }
                                            int i17 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                                matVar.E = nsfVar2.Q;
                                                matVar.F = nsfVar2.S;
                                                matVar.G = iN;
                                                i15 = 1;
                                            } else if (mbw.l(str6)) {
                                                if (nsfVar2.s == 0) {
                                                    int i18 = nsfVar2.q;
                                                    if (i18 == -1) {
                                                        i18 = nsfVar2.n;
                                                    }
                                                    nsfVar2.q = i18;
                                                    int i19 = nsfVar2.r;
                                                    if (i19 == -1) {
                                                        i19 = nsfVar2.o;
                                                    }
                                                    nsfVar2.r = i19;
                                                }
                                                if (nsfVar2.q == -1 || (i6 = nsfVar2.r) == -1) {
                                                    f = -1.0f;
                                                    f2 = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                    f2 = (nsfVar2.o * r10) / (nsfVar2.n * i6);
                                                }
                                                if (nsfVar2.z) {
                                                    if (nsfVar2.F == f || nsfVar2.G == f || nsfVar2.H == f || nsfVar2.I == f || nsfVar2.J == f || nsfVar2.K == f || nsfVar2.L == f || nsfVar2.M == f || nsfVar2.N == f || nsfVar2.O == f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr4 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put(b4);
                                                        byteBufferOrder.putShort((short) ((nsfVar2.F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((nsfVar2.M * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (nsfVar2.N + 0.5f));
                                                        byteBufferOrder.putShort((short) (nsfVar2.O + 0.5f));
                                                        byteBufferOrder.putShort((short) nsfVar2.D);
                                                        byteBufferOrder.putShort((short) nsfVar2.E);
                                                        bArr = bArr4;
                                                    }
                                                    int i20 = nsfVar2.A;
                                                    int i21 = nsfVar2.C;
                                                    int i22 = nsfVar2.B;
                                                    int i23 = nsfVar2.p;
                                                    magVar = new mag(i20, i21, i22, bArr, i23, i23);
                                                } else {
                                                    magVar = null;
                                                }
                                                String str7 = nsfVar2.b;
                                                if (str7 != null) {
                                                    Map map = c;
                                                    int iIntValue = map.containsKey(str7) ? ((Integer) map.get(nsfVar2.b)).intValue() : -1;
                                                    if (nsfVar2.t == 0 && Float.compare(nsfVar2.u, 0.0f) == 0 && Float.compare(nsfVar2.v, 0.0f) == 0) {
                                                        if (Float.compare(nsfVar2.w, 0.0f) == 0) {
                                                            i5 = 0;
                                                        } else if (Float.compare(nsfVar2.w, 90.0f) == 0) {
                                                            i5 = 90;
                                                        } else if (Float.compare(nsfVar2.w, -180.0f) == 0 || Float.compare(nsfVar2.w, 180.0f) == 0) {
                                                            i5 = 180;
                                                        } else if (Float.compare(nsfVar2.w, -90.0f) == 0) {
                                                            i5 = 270;
                                                        }
                                                        matVar.t = nsfVar2.n;
                                                        matVar.u = nsfVar2.o;
                                                        matVar.z = f2;
                                                        matVar.y = i5;
                                                        matVar.A = nsfVar2.x;
                                                        matVar.B = nsfVar2.y;
                                                        matVar.C = magVar;
                                                        i15 = 2;
                                                    } else {
                                                        i5 = iIntValue;
                                                        matVar.t = nsfVar2.n;
                                                        matVar.u = nsfVar2.o;
                                                        matVar.z = f2;
                                                        matVar.y = i5;
                                                        matVar.A = nsfVar2.x;
                                                        matVar.B = nsfVar2.y;
                                                        matVar.C = magVar;
                                                        i15 = 2;
                                                    }
                                                }
                                            } else if (!"application/x-subrip".equals(str6) && !"text/x-ssa".equals(str6) && !"text/vtt".equals(str6) && !"application/vobsub".equals(str6) && !"application/pgs".equals(str6) && !"application/dvbsubs".equals(str6)) {
                                                throw new mby("Unexpected MIME type.", null, true, 1);
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null && !c.containsKey(str4)) {
                                                matVar.b = nsfVar2.b;
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 1:
                                            byte[] bArr5 = nsfVar2.l;
                                            listR = bArr5 == null ? null : ekgb.r(bArr5);
                                            str6 = "video/x-vnd.on2.vp9";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                                str3 = mgdVarA.a;
                                                str6 = "video/dolby-vision";
                                                break;
                                            }
                                            int i172 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                                matVar.b = nsfVar2.b;
                                                break;
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 2:
                                            byte[] bArr6 = nsfVar2.l;
                                            listR = bArr6 == null ? null : ekgb.r(bArr6);
                                            str6 = "video/av01";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 3:
                                            str6 = "video/mpeg2";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            byte[] bArr7 = nsfVar2.l;
                                            listR = bArr7 == null ? null : Collections.singletonList(bArr7);
                                            str6 = "video/mp4v-es";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 7:
                                            nmx nmxVarA = nmx.a(new mfr(nsfVar2.e(nsfVar2.c)));
                                            list = nmxVarA.a;
                                            nsfVar2.aa = nmxVarA.b;
                                            str2 = nmxVarA.l;
                                            str6 = "video/avc";
                                            str3 = str2;
                                            i3 = -1;
                                            iN = -1;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 8:
                                            nog nogVarA = nog.a(new mfr(nsfVar2.e(nsfVar2.c)));
                                            list = nogVarA.a;
                                            nsfVar2.aa = nogVarA.b;
                                            str2 = nogVarA.n;
                                            str6 = "video/hevc";
                                            str3 = str2;
                                            i3 = -1;
                                            iN = -1;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 9:
                                            Pair pairA = nsf.a(new mfr(nsfVar2.e(nsfVar2.c)));
                                            str6 = (String) pairA.first;
                                            listR = (List) pairA.second;
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 10:
                                            str6 = "video/x-unknown";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 11:
                                            listB = nsf.b(nsfVar2.e(str5));
                                            i4 = 8192;
                                            str6 = "audio/vorbis";
                                            int i24 = i4;
                                            list = listB;
                                            i3 = i24;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 12:
                                            listB = new ArrayList(3);
                                            listB.add(nsfVar2.e(nsfVar2.c));
                                            listB.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(nsfVar2.T).array());
                                            listB.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(nsfVar2.U).array());
                                            i4 = 5760;
                                            str6 = "audio/opus";
                                            int i242 = i4;
                                            list = listB;
                                            i3 = i242;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 13:
                                            List listSingletonList = Collections.singletonList(nsfVar2.e(str5));
                                            nmr nmrVarA = nms.a(nsfVar2.l);
                                            nsfVar2.S = nmrVarA.a;
                                            nsfVar2.Q = nmrVarA.b;
                                            str6 = "audio/mp4a-latm";
                                            str3 = nmrVarA.c;
                                            iN = -1;
                                            list = listSingletonList;
                                            i3 = -1;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 14:
                                            i3 = 4096;
                                            str6 = "audio/mpeg-L2";
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 15:
                                            i3 = 4096;
                                            str6 = "audio/mpeg";
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 16:
                                            str6 = "audio/ac3";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 17:
                                            str6 = "audio/eac3";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 18:
                                            nsfVar2.V = new noy();
                                            str6 = "audio/true-hd";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 19:
                                        case 20:
                                            str6 = "audio/vnd.dts";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 21:
                                            str6 = "audio/vnd.dts.hd";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 22:
                                            listR = Collections.singletonList(nsfVar2.e(str5));
                                            str6 = "audio/flac";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 23:
                                            if (nsf.d(new mfr(nsfVar2.e(nsfVar2.c)))) {
                                                iN = mgb.n(nsfVar2.R);
                                                if (iN == 0) {
                                                    mff.f("MatroskaExtractor", "Unsupported PCM bit depth: " + nsfVar2.R + ". Setting mimeType to audio/x-unknown");
                                                }
                                                i3 = -1;
                                                list = null;
                                                str3 = null;
                                                if (nsfVar2.P != null) {
                                                }
                                                int i1722222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                                matVar = new mat();
                                                if (!mbw.i(str6)) {
                                                }
                                                str4 = nsfVar2.b;
                                                if (str4 != null) {
                                                }
                                                matVar.b(i16);
                                                matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                                matVar.c(str6);
                                                matVar.n = i3;
                                                matVar.d = nsfVar2.Y;
                                                matVar.e = i1722222222222222222222;
                                                matVar.p = list;
                                                matVar.j = str3;
                                                matVar.q = nsfVar2.m;
                                                mau mauVar22222222222222222222 = new mau(matVar);
                                                nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                                nsfVar2.Z.i(mauVar22222222222222222222);
                                                nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            } else {
                                                mff.f("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                            }
                                            i3 = -1;
                                            iN = -1;
                                            str6 = "audio/x-unknown";
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 24:
                                            iN = mgb.n(nsfVar2.R);
                                            if (iN == 0) {
                                                mff.f("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + nsfVar2.R + ". Setting mimeType to audio/x-unknown");
                                                i3 = -1;
                                                iN = -1;
                                                str6 = "audio/x-unknown";
                                                list = null;
                                                str3 = null;
                                                if (nsfVar2.P != null) {
                                                }
                                                int i172222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                                matVar = new mat();
                                                if (!mbw.i(str6)) {
                                                }
                                                str4 = nsfVar2.b;
                                                if (str4 != null) {
                                                }
                                                matVar.b(i16);
                                                matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                                matVar.c(str6);
                                                matVar.n = i3;
                                                matVar.d = nsfVar2.Y;
                                                matVar.e = i172222222222222222222222;
                                                matVar.p = list;
                                                matVar.j = str3;
                                                matVar.q = nsfVar2.m;
                                                mau mauVar2222222222222222222222 = new mau(matVar);
                                                nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                                nsfVar2.Z.i(mauVar2222222222222222222222);
                                                nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            }
                                            i3 = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 25:
                                            int i25 = nsfVar2.R;
                                            if (i25 == 8) {
                                                iN = 3;
                                            } else if (i25 == 16) {
                                                iN = VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                                            } else if (i25 == 24) {
                                                iN = 1342177280;
                                            } else if (i25 == 32) {
                                                iN = 1610612736;
                                            } else {
                                                mff.f("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + i25 + ". Setting mimeType to audio/x-unknown");
                                                i3 = -1;
                                                iN = -1;
                                                str6 = "audio/x-unknown";
                                                list = null;
                                                str3 = null;
                                                if (nsfVar2.P != null) {
                                                }
                                                int i17222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                                matVar = new mat();
                                                if (!mbw.i(str6)) {
                                                }
                                                str4 = nsfVar2.b;
                                                if (str4 != null) {
                                                }
                                                matVar.b(i16);
                                                matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                                matVar.c(str6);
                                                matVar.n = i3;
                                                matVar.d = nsfVar2.Y;
                                                matVar.e = i17222222222222222222222222;
                                                matVar.p = list;
                                                matVar.j = str3;
                                                matVar.q = nsfVar2.m;
                                                mau mauVar222222222222222222222222 = new mau(matVar);
                                                nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                                nsfVar2.Z.i(mauVar222222222222222222222222);
                                                nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            }
                                            i3 = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 26:
                                            int i26 = nsfVar2.R;
                                            if (i26 != 32) {
                                                mff.f("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + i26 + ". Setting mimeType to audio/x-unknown");
                                                i3 = -1;
                                                iN = -1;
                                                str6 = "audio/x-unknown";
                                                list = null;
                                                str3 = null;
                                                if (nsfVar2.P != null) {
                                                }
                                                int i1722222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                                matVar = new mat();
                                                if (!mbw.i(str6)) {
                                                }
                                                str4 = nsfVar2.b;
                                                if (str4 != null) {
                                                }
                                                matVar.b(i16);
                                                matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                                matVar.c(str6);
                                                matVar.n = i3;
                                                matVar.d = nsfVar2.Y;
                                                matVar.e = i1722222222222222222222222222;
                                                matVar.p = list;
                                                matVar.j = str3;
                                                matVar.q = nsfVar2.m;
                                                mau mauVar22222222222222222222222222 = new mau(matVar);
                                                nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                                nsfVar2.Z.i(mauVar22222222222222222222222222);
                                                nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            }
                                            i3 = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 27:
                                            str6 = "application/x-subrip";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 28:
                                        case 29:
                                            listR = ekgb.s(a, nsfVar2.e(str5));
                                            str6 = "text/x-ssa";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 30:
                                            str6 = "text/vtt";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 31:
                                            listR = ekgb.r(nsfVar2.e(str5));
                                            str6 = "application/vobsub";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i172222222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i172222222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar2222222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar2222222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 32:
                                            str6 = "application/pgs";
                                            i3 = -1;
                                            iN = -1;
                                            list = null;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i1722222222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i1722222222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar22222222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar22222222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        case 33:
                                            byte[] bArr8 = new byte[4];
                                            System.arraycopy(nsfVar2.e(str5), b4, bArr8, b4, 4);
                                            listR = ekgb.r(bArr8);
                                            str6 = "application/dvbsubs";
                                            list = listR;
                                            i3 = -1;
                                            iN = -1;
                                            str3 = null;
                                            if (nsfVar2.P != null) {
                                            }
                                            int i17222222222222222222222222222222222 = (nsfVar2.X ? 1 : 0) | (true == nsfVar2.W ? b4 : (byte) 2);
                                            matVar = new mat();
                                            if (!mbw.i(str6)) {
                                            }
                                            str4 = nsfVar2.b;
                                            if (str4 != null) {
                                            }
                                            matVar.b(i16);
                                            matVar.a(true == nsfVar2.a ? "video/x-matroska" : "video/webm");
                                            matVar.c(str6);
                                            matVar.n = i3;
                                            matVar.d = nsfVar2.Y;
                                            matVar.e = i17222222222222222222222222222222222;
                                            matVar.p = list;
                                            matVar.j = str3;
                                            matVar.q = nsfVar2.m;
                                            mau mauVar222222222222222222222222222222222 = new mau(matVar);
                                            nsfVar2.Z = nnuVar.p(nsfVar2.d, i15);
                                            nsfVar2.Z.i(mauVar222222222222222222222222222222222);
                                            nsgVar5.D.put(nsfVar2.d, nsfVar2);
                                            break;
                                        default:
                                            throw new mby("Unrecognized codec identifier.", null, true, 1);
                                    }
                                default:
                                    nsgVar5.k = null;
                                    nsgVar = this;
                                    nnsVar4 = nnsVar;
                                    z2 = 0;
                                    break;
                            }
                        } else {
                            if (i14 == 19899) {
                                int i27 = nsgVar5.m;
                                if (i27 != -1) {
                                    long j5 = nsgVar5.n;
                                    if (j5 != -1) {
                                        if (i27 == 475249515) {
                                            nsgVar5.p = j5;
                                        }
                                    }
                                }
                                throw new mby("Mandatory element SeekID or SeekPosition not found", null, true, 1);
                            }
                            if (i14 == 25152) {
                                nsgVar5.k(i14);
                                nsf nsfVar3 = nsgVar5.k;
                                if (nsfVar3.i) {
                                    if (nsfVar3.k == null) {
                                        throw new mby("Encrypted Track found but ContentEncKeyID was not found", null, true, 1);
                                    }
                                    man[] manVarArr = new man[1];
                                    manVarArr[b4] = new man(maf.a, "video/webm", nsgVar5.k.k.b);
                                    nsfVar3.m = new mao(null, true, manVarArr);
                                }
                            } else if (i14 == 28032) {
                                nsgVar5.k(i14);
                                nsf nsfVar4 = nsgVar5.k;
                                if (nsfVar4.i && nsfVar4.j != null) {
                                    throw new mby("Combining encryption and compression is not supported", null, true, 1);
                                }
                            } else if (i14 == 357149030) {
                                if (nsgVar5.g == -9223372036854775807L) {
                                    nsgVar5.g = 1000000L;
                                }
                                long j6 = nsgVar5.h;
                                if (j6 != -9223372036854775807L) {
                                    nsgVar5.i = nsgVar5.h(j6);
                                }
                            } else if (i14 == 374648427) {
                                if (nsgVar5.D.size() == 0) {
                                    throw new mby("No valid tracks were found", null, true, 1);
                                }
                                nsgVar5.y.r();
                            } else if (i14 != 475249515) {
                                nnsVar5 = nnsVar;
                                nsgVar = nsgVar2;
                                z2 = b4;
                                nnsVar4 = nnsVar5;
                            } else {
                                if (!nsgVar5.l) {
                                    nnu nnuVar2 = nsgVar5.y;
                                    mfg mfgVar = nsgVar5.r;
                                    mfg mfgVar2 = nsgVar5.s;
                                    if (nsgVar5.f == -1 || nsgVar5.i == -9223372036854775807L || mfgVar == null || (i7 = mfgVar.a) == 0 || mfgVar2 == null || mfgVar2.a != i7) {
                                        nopVar = new nop(nsgVar5.i);
                                    } else {
                                        int[] iArrCopyOf = new int[i7];
                                        long[] jArrCopyOf = new long[i7];
                                        long[] jArrCopyOf2 = new long[i7];
                                        long[] jArrCopyOf3 = new long[i7];
                                        for (int i28 = b4; i28 < i7; i28++) {
                                            jArrCopyOf3[i28] = mfgVar.a(i28);
                                            jArrCopyOf[i28] = nsgVar5.f + mfgVar2.a(i28);
                                        }
                                        int i29 = b4;
                                        while (true) {
                                            int i30 = i7 - 1;
                                            if (i29 < i30) {
                                                int i31 = i29 + 1;
                                                iArrCopyOf[i29] = (int) (jArrCopyOf[i31] - jArrCopyOf[i29]);
                                                jArrCopyOf2[i29] = jArrCopyOf3[i31] - jArrCopyOf3[i29];
                                                i29 = i31;
                                            } else {
                                                int i32 = i30;
                                                while (i32 > 0 && jArrCopyOf3[i32] > nsgVar5.i) {
                                                    i32--;
                                                }
                                                iArrCopyOf[i32] = (int) ((nsgVar5.f + nsgVar5.e) - jArrCopyOf[i32]);
                                                jArrCopyOf2[i32] = nsgVar5.i - jArrCopyOf3[i32];
                                                if (i32 < i30) {
                                                    mff.f("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                    int i33 = i32 + 1;
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i33);
                                                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i33);
                                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i33);
                                                    jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i33);
                                                }
                                                nopVar = new nng(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                                            }
                                        }
                                    }
                                    nnuVar2.w(nopVar);
                                    nsgVar5.l = true;
                                }
                                nsgVar5.r = null;
                                nsgVar5.s = null;
                            }
                            nsgVar = this;
                            nnsVar5 = nnsVar;
                            z2 = b4;
                            nnsVar4 = nnsVar5;
                        }
                    } else if (nsgVar5.T == 2) {
                        nsf nsfVar5 = (nsf) nsgVar5.D.get(nsgVar5.Y);
                        nsfVar5.c();
                        if (nsgVar5.x > 0 && "A_OPUS".equals(nsfVar5.c)) {
                            nsgVar5.P.H(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(nsgVar5.x).array());
                        }
                        int i34 = 0;
                        for (int i35 = 0; i35 < nsgVar5.W; i35++) {
                            i34 += nsgVar5.X[i35];
                        }
                        int i36 = 0;
                        while (i36 < nsgVar5.W) {
                            long j7 = nsgVar5.U + ((nsfVar5.f * i36) / 1000);
                            int i37 = nsgVar5.aa;
                            if (i36 == 0) {
                                if (!nsgVar5.w) {
                                    i37 |= 1;
                                }
                                i2 = i37;
                                i36 = 0;
                            } else {
                                i2 = i37;
                            }
                            int i38 = nsgVar5.X[i36];
                            int i39 = i34 - i38;
                            nsf nsfVar6 = nsfVar5;
                            nsg nsgVar6 = nsgVar5;
                            nsgVar6.q(nsfVar6, j7, i2, i38, i39);
                            i36++;
                            nsgVar5 = nsgVar6;
                            nsfVar5 = nsfVar6;
                            i34 = i39;
                        }
                        nsgVar5.T = 0;
                        nnsVar4 = nnsVar;
                        z2 = 0;
                        nsgVar = this;
                    } else {
                        nsgVar = this;
                        nnsVar4 = nnsVar;
                        z2 = 0;
                    }
                }
            }
        }
        return b4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        if (this.E) {
            nnuVar = new nvo(nnuVar, this.F);
        }
        this.y = nnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.q = -9223372036854775807L;
        int i = 0;
        this.T = 0;
        nsd nsdVar = this.ak;
        nsdVar.d = 0;
        nsdVar.b.clear();
        nsdVar.c.d();
        this.C.d();
        s();
        while (true) {
            SparseArray sparseArray = this.D;
            if (i >= sparseArray.size()) {
                return;
            }
            noy noyVar = ((nsf) sparseArray.valueAt(i)).V;
            if (noyVar != null) {
                noyVar.b();
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        nsh nshVar = new nsh();
        long j = ((nni) nnsVar).a;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        mfr mfrVar = nshVar.a;
        nnsVar.i(mfrVar.a, 0, 4);
        long jR = mfrVar.r();
        nshVar.b = 4;
        while (true) {
            if (jR != 440786851) {
                int i = (int) j2;
                int i2 = nshVar.b + 1;
                nshVar.b = i2;
                if (i2 == i) {
                    break;
                }
                nnsVar.i(mfrVar.a, 0, 1);
                jR = ((jR << 8) & (-256)) | (mfrVar.a[0] & 255);
            } else {
                long jA = nshVar.a(nnsVar);
                long j3 = nshVar.b;
                if (jA != Long.MIN_VALUE) {
                    long j4 = j3 + jA;
                    if (j == -1 || j4 < j) {
                        while (true) {
                            long j5 = nshVar.b;
                            if (j5 < j4) {
                                if (nshVar.a(nnsVar) == Long.MIN_VALUE) {
                                    break;
                                }
                                long jA2 = nshVar.a(nnsVar);
                                if (jA2 < 0) {
                                    break;
                                }
                                if (jA2 != 0) {
                                    int i3 = (int) jA2;
                                    nnsVar.g(i3);
                                    nshVar.b += i3;
                                }
                            } else if (j5 == j4) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h(long j) throws mby {
        long j2 = this.g;
        if (j2 != -9223372036854775807L) {
            return mgb.y(j, j2, 1000L);
        }
        throw new mby("Can't scale timecode prior to timecodeScale being set.", null, true, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final nsf i(int i) throws mby {
        k(i);
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) throws mby {
        if (this.r == null || this.s == null) {
            throw new mby(a.e(i, "Element ", " must be in a Cues"), null, true, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) throws mby {
        if (this.k == null) {
            throw new mby(a.e(i, "Element ", " must be in a TrackEntry"), null, true, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        mee.g(this.y);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    protected final void m(int i, int i2, nns nnsVar) throws mby {
        int i3;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = i;
        Throwable th = null;
        int i11 = 0;
        int i12 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.T != 2) {
                    return;
                }
                nsf nsfVar = (nsf) this.D.get(this.Y);
                if (this.v != 4 || !"V_VP9".equals(nsfVar.c)) {
                    nnsVar.l(i2);
                    return;
                }
                mfr mfrVar = this.P;
                mfrVar.G(i2);
                nnsVar.j(mfrVar.a, 0, i2);
                return;
            }
            if (i10 == 16877) {
                nsf nsfVarI = i(i);
                int i13 = nsfVarI.h;
                if (i13 != 1685485123 && i13 != 1685480259) {
                    nnsVar.l(i2);
                    return;
                } else {
                    nsfVarI.P = new byte[i2];
                    nnsVar.j(nsfVarI.P, 0, i2);
                    return;
                }
            }
            if (i10 == 16981) {
                k(i);
                nsf nsfVar2 = this.k;
                nsfVar2.j = new byte[i2];
                nnsVar.j(nsfVar2.j, 0, i2);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr = new byte[i2];
                nnsVar.j(bArr, 0, i2);
                i(i).k = new now(1, bArr, 0, 0);
                return;
            }
            if (i10 == 21419) {
                mfr mfrVar2 = this.K;
                Arrays.fill(mfrVar2.a, (byte) 0);
                nnsVar.j(mfrVar2.a, 4 - i2, i2);
                mfrVar2.K(0);
                this.m = (int) mfrVar2.r();
                return;
            }
            if (i10 == 25506) {
                k(i);
                nsf nsfVar3 = this.k;
                nsfVar3.l = new byte[i2];
                nnsVar.j(nsfVar3.l, 0, i2);
                return;
            }
            if (i10 != 30322) {
                throw new mby(a.g(i10, "Unexpected id: "), null, true, 1);
            }
            k(i);
            nsf nsfVar4 = this.k;
            nsfVar4.x = new byte[i2];
            nnsVar.j(nsfVar4.x, 0, i2);
            return;
        }
        int i14 = 8;
        if (this.T == 0) {
            nsi nsiVar = this.C;
            this.Y = (int) nsiVar.c(nnsVar, false, true, 8);
            this.Z = nsiVar.a;
            this.u = -9223372036854775807L;
            this.T = 1;
            this.I.G(0);
        }
        nsf nsfVar5 = (nsf) this.D.get(this.Y);
        if (nsfVar5 == null) {
            nnsVar.l(i2 - this.Z);
            this.T = 0;
            return;
        }
        nsfVar5.c();
        if (this.T == 1) {
            r(nnsVar, 3);
            mfr mfrVar3 = this.I;
            int i15 = (mfrVar3.a[2] & 6) >> 1;
            if (i15 == 0) {
                this.W = 1;
                int[] iArrV = v(this.X, 1);
                this.X = iArrV;
                iArrV[0] = (i2 - this.Z) - 3;
            } else {
                r(nnsVar, 4);
                int i16 = (mfrVar3.a[3] & 255) + 1;
                this.W = i16;
                int[] iArrV2 = v(this.X, i16);
                this.X = iArrV2;
                if (i15 == 2) {
                    int i17 = (i2 - this.Z) - 4;
                    int i18 = this.W;
                    Arrays.fill(iArrV2, 0, i18, i17 / i18);
                } else {
                    if (i15 != 1) {
                        if (i15 != 3) {
                            throw new mby("Unexpected lacing value: 2", null, true, 1);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        int i21 = 4;
                        while (true) {
                            int i22 = this.W - 1;
                            if (i19 >= i22) {
                                i4 = i11;
                                this.X[i22] = ((i2 - this.Z) - i21) - i20;
                                break;
                            }
                            this.X[i19] = i11;
                            int i23 = i21 + 1;
                            r(nnsVar, i23);
                            int i24 = i11;
                            if (mfrVar3.a[i21] == 0) {
                                boolean z2 = i12;
                                throw new mby("No valid varint length mask found", th, z2, z2 ? 1 : 0);
                            }
                            int i25 = i24;
                            while (true) {
                                if (i25 >= i14) {
                                    i5 = i14;
                                    j = 0;
                                    break;
                                }
                                i5 = i14;
                                int i26 = i12 << (7 - i25);
                                if ((mfrVar3.a[i21] & i26) != 0) {
                                    i23 += i25;
                                    r(nnsVar, i23);
                                    j = mfrVar3.a[i21] & 255 & (~i26);
                                    for (int i27 = i21 + 1; i27 < i23; i27++) {
                                        j = (j << i5) | (mfrVar3.a[i27] & 255);
                                    }
                                    if (i19 > 0) {
                                        j -= (1 << ((i25 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i25++;
                                    i14 = i5;
                                    i12 = 1;
                                }
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                break;
                            }
                            int[] iArr = this.X;
                            int i28 = (int) j;
                            if (i19 != 0) {
                                i28 += iArr[i19 - 1];
                            }
                            iArr[i19] = i28;
                            i20 += i28;
                            i19++;
                            i21 = i23;
                            i11 = i24;
                            i14 = i5;
                            th = null;
                            i12 = 1;
                        }
                        throw new mby("EBML lacing sample size out of range.", null, true, 1);
                    }
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 4;
                    while (true) {
                        i6 = this.W - 1;
                        if (i29 >= i6) {
                            break;
                        }
                        this.X[i29] = 0;
                        while (true) {
                            i7 = i31 + 1;
                            r(nnsVar, i7);
                            int i32 = mfrVar3.a[i31] & 255;
                            int[] iArr2 = this.X;
                            i8 = iArr2[i29] + i32;
                            iArr2[i29] = i8;
                            if (i32 != 255) {
                                break;
                            } else {
                                i31 = i7;
                            }
                        }
                        i30 += i8;
                        i29++;
                        i31 = i7;
                    }
                    this.X[i6] = ((i2 - this.Z) - i31) - i30;
                }
            }
            i4 = 0;
            int i33 = mfrVar3.a[i4] << 8;
            this.U = this.q + h((r2[1] & 255) | i33);
            if (nsfVar5.e == 2) {
                i9 = 1;
                this.aa = i9;
                this.T = 2;
                this.V = i4;
                i3 = 163;
            } else {
                if (i10 != 163) {
                    i9 = i4;
                } else if ((mfrVar3.a[2] & 128) == 128) {
                    i10 = 163;
                    i9 = 1;
                } else {
                    i9 = i4;
                    i10 = 163;
                }
                this.aa = i9;
                this.T = 2;
                this.V = i4;
                i3 = 163;
            }
        } else {
            i3 = 163;
        }
        if (i10 == i3) {
            while (true) {
                int i34 = this.V;
                if (i34 >= this.W) {
                    this.T = 0;
                    return;
                }
                int iO = o(nnsVar, nsfVar5, this.X[i34], false);
                nsf nsfVar6 = nsfVar5;
                q(nsfVar6, this.U + ((this.V * nsfVar5.f) / 1000), this.aa, iO, 0);
                this.V++;
                nsfVar5 = nsfVar6;
            }
        } else {
            while (true) {
                int i35 = this.V;
                if (i35 >= this.W) {
                    return;
                }
                int[] iArr3 = this.X;
                iArr3[i35] = o(nnsVar, nsfVar5, iArr3[i35], true);
                this.V++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nsg(nsd nsdVar, int i, nvl nvlVar) {
        this.f = -1L;
        this.g = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.p = -1L;
        this.R = -1L;
        this.q = -9223372036854775807L;
        this.ak = nsdVar;
        nsdVar.g = new nse(this);
        this.F = nvlVar;
        this.d = 1 == ((i & 1) ^ 1);
        this.E = (i & 2) == 0;
        this.C = new nsi();
        this.D = new SparseArray();
        this.I = new mfr(4);
        this.J = new mfr(ByteBuffer.allocate(4).putInt(-1).array());
        this.K = new mfr(4);
        this.G = new mfr(mgy.a);
        this.H = new mfr(4);
        this.L = new mfr();
        this.M = new mfr();
        this.N = new mfr(8);
        this.O = new mfr();
        this.P = new mfr();
        this.X = new int[1];
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
