package defpackage;

import androidx.car.app.model.Alert;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class jer extends jde implements ixk, ivy, jfi {
    public float A;
    public ini B;
    public ijb C;
    public boolean D;
    public jfe E;
    private boolean F;
    private boolean G;
    private kio H;
    private kji I;
    private ixn K;
    private cuq L;
    private ihp M;
    private jca N;
    private fdat O;
    private ini Q;
    public final jcr t;
    public boolean u;
    public boolean v;
    public jer w;
    public jer x;
    public fdap y;
    private static final fdap f = jek.a;
    public static final fdap p = jej.a;
    public static final ikl q = new ikl();
    private static final jca g = new jca();
    private static final float[] h = iju.f();
    public static final jel r = new jeh();
    public static final jel s = new jei();
    private float J = 0.8f;
    public long z = 0;
    private final fdae P = new jeo(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jer(jcr jcrVar) {
        this.t = jcrVar;
        this.H = jcrVar.r;
        this.I = jcrVar.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long G(jer jerVar, long j, boolean z) {
        if (jerVar == this) {
            return j;
        }
        jer jerVar2 = this.x;
        return (jerVar2 == null || fdbq.f(jerVar, jerVar2)) ? Z(j, z) : Z(jerVar2.G(jerVar, j, z), z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fdat H() {
        fdat fdatVar = this.O;
        if (fdatVar != null) {
            return fdatVar;
        }
        jem jemVar = new jem(this, new jen(this));
        this.O = jemVar;
        return jemVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ long aD(jer jerVar, long j) {
        return jerVar.Z(j, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ long aE(jer jerVar, long j) {
        return jerVar.ab(j, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ boolean aG(jer jerVar) {
        return jerVar.aM(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aH(jer jerVar, ihp ihpVar, boolean z) {
        if (jerVar == this) {
            return;
        }
        jer jerVar2 = this.x;
        if (jerVar2 != null) {
            jerVar2.aH(jerVar, ihpVar, z);
        }
        long j = this.z;
        float fA = kjb.a(j);
        ihpVar.a -= fA;
        ihpVar.c -= fA;
        float fB = kjb.b(j);
        ihpVar.b -= fB;
        ihpVar.d -= fB;
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.e(ihpVar, true);
            if (this.G && z) {
                long j2 = this.c;
                ihpVar.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aI(icr icrVar, jel jelVar, long j, jbu jbuVar, int i, boolean z) {
        if (icrVar == null) {
            E(jelVar, j, jbuVar, i, z);
            return;
        }
        int i2 = jbuVar.c;
        jbuVar.d(i2 + 1, jbuVar.a());
        jbuVar.c++;
        jbuVar.a.h(icrVar);
        jbuVar.b.b(jbv.a(-1.0f, z, false));
        aI(jes.a(icrVar, jelVar.a()), jelVar, j, jbuVar, i, z);
        jbuVar.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aJ(icr icrVar, jel jelVar, long j, jbu jbuVar, int i, boolean z, float f2) {
        if (icrVar == null) {
            E(jelVar, j, jbuVar, i, z);
            return;
        }
        int i2 = jbuVar.c;
        jbuVar.d(i2 + 1, jbuVar.a());
        jbuVar.c++;
        jbuVar.a.h(icrVar);
        jbuVar.b.b(jbv.a(f2, z, false));
        au(jes.a(icrVar, jelVar.a()), jelVar, j, jbuVar, i, z, f2, true);
        jbuVar.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aK(jer jerVar, float[] fArr) {
        if (fdbq.f(jerVar, this)) {
            return;
        }
        jer jerVar2 = this.x;
        jerVar2.getClass();
        jerVar2.aK(jerVar, fArr);
        if (!kjb.f(this.z, 0L)) {
            float[] fArr2 = h;
            iju.c(fArr2);
            long j = this.z;
            iju.h(fArr2, -kjb.a(j), -kjb.b(j));
            iju.e(fArr, fArr2);
        }
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.d(fArr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aL(jer jerVar, float[] fArr) {
        jer jerVar2 = this;
        while (!fdbq.f(jerVar2, jerVar)) {
            jfe jfeVar = jerVar2.E;
            if (jfeVar != null) {
                jfeVar.i(fArr);
            }
            if (!kjb.f(jerVar2.z, 0L)) {
                float[] fArr2 = h;
                iju.c(fArr2);
                iju.h(fArr2, kjb.a(r1), kjb.b(r1));
                iju.e(fArr, fArr2);
            }
            jerVar2 = jerVar2.x;
            jerVar2.getClass();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aM(boolean z) {
        jfh jfhVar;
        boolean z2 = false;
        if (this.Q != null) {
            return false;
        }
        jfe jfeVar = this.E;
        if (jfeVar == null) {
            if (this.y != null) {
                itw.d("null layer with a non-null layerBlock");
            }
            return false;
        }
        fdap fdapVar = this.y;
        if (fdapVar == null) {
            itw.b("updateLayerParameters requires a non-null layerBlock");
            throw new fcta();
        }
        ikl iklVar = q;
        iklVar.x(1.0f);
        iklVar.y(1.0f);
        iklVar.a(1.0f);
        iklVar.D(0.0f);
        iklVar.E(0.0f);
        iklVar.z(0.0f);
        long j = ijo.a;
        iklVar.b(j);
        iklVar.B(j);
        iklVar.u(0.0f);
        iklVar.v(0.0f);
        iklVar.w(0.0f);
        iklVar.q(8.0f);
        iklVar.C(ikz.a);
        iklVar.A(ikj.a);
        iklVar.r(false);
        iklVar.t(null);
        iklVar.F();
        iklVar.p(3);
        iklVar.s(0);
        iklVar.r = 9205357640488583168L;
        iklVar.x = null;
        iklVar.a = 0;
        jcr jcrVar = this.t;
        iklVar.s = jcrVar.r;
        iklVar.t = jcrVar.s;
        iklVar.r = kjh.d(this.c);
        ah().d(this, f, new jeq(fdapVar));
        jca jcaVar = this.N;
        if (jcaVar == null) {
            jcaVar = new jca();
            this.N = jcaVar;
        }
        jca jcaVar2 = g;
        jcaVar2.a = jcaVar.a;
        jcaVar2.b = jcaVar.b;
        jcaVar2.c = jcaVar.c;
        jcaVar2.d = jcaVar.d;
        jcaVar2.e = jcaVar.e;
        jcaVar2.f = jcaVar.f;
        jcaVar2.g = jcaVar.g;
        jcaVar2.h = jcaVar.h;
        jcaVar2.i = jcaVar.i;
        jcaVar.a = iklVar.b;
        jcaVar.b = iklVar.c;
        jcaVar.c = iklVar.e;
        jcaVar.d = iklVar.f;
        jcaVar.e = iklVar.j;
        jcaVar.f = iklVar.k;
        jcaVar.g = iklVar.l;
        jcaVar.h = iklVar.m;
        jcaVar.i = iklVar.n;
        jfeVar.k(iklVar);
        boolean z3 = this.G;
        boolean z4 = iklVar.p;
        this.G = z4;
        this.J = iklVar.d;
        if (jcaVar2.a == jcaVar.a && jcaVar2.b == jcaVar.b && jcaVar2.c == jcaVar.c && jcaVar2.d == jcaVar.d && jcaVar2.e == jcaVar.e && jcaVar2.f == jcaVar.f && jcaVar2.g == jcaVar.g && jcaVar2.h == jcaVar.h && ikz.d(jcaVar2.i, jcaVar.i)) {
            z2 = true;
        }
        boolean z5 = !z2;
        if (z && ((!z2 || z3 != z4) && (jfhVar = jcrVar.k) != null)) {
            jfhVar.t(jcrVar);
        }
        return z5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final jer aN(ivy ivyVar) {
        jer jerVarA;
        ixa ixaVar = ivyVar instanceof ixa ? (ixa) ivyVar : null;
        if (ixaVar != null && (jerVarA = ixaVar.a()) != null) {
            return jerVarA;
        }
        ivyVar.getClass();
        return (jer) ivyVar;
    }

    public abstract icr A();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfi
    public final boolean B() {
        return (this.E == null || this.F || !this.t.d()) ? false : true;
    }

    public abstract jdf C();

    public abstract void D();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void E(jel jelVar, long j, jbu jbuVar, int i, boolean z) {
        jer jerVar = this.w;
        if (jerVar != null) {
            jerVar.al(jelVar, aD(jerVar, j), jbuVar, i, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void F(ijb ijbVar, ini iniVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final long I() {
        return this.z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final ixn K() {
        ixn ixnVar = this.K;
        if (ixnVar != null) {
            return ixnVar;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde, defpackage.jdw
    public final jcr L() {
        return this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final jde N() {
        return this.w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final jde O() {
        return this.x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final void T() {
        ini iniVar = this.Q;
        if (iniVar != null) {
            x(this.z, this.A, iniVar);
        } else {
            ef(this.z, this.A, this.y);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final boolean V() {
        return this.K != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final float X(long j, long j2) {
        if (w() >= Float.intBitsToFloat((int) (j2 >> 32)) && v() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jY = Y(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - w());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fMax2 = Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - v());
        long jFloatToRawIntBits = Float.floatToRawIntBits(fMax) << 32;
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fMax2) & 4294967295L;
        if (fIntBitsToFloat <= 0.0f && fIntBitsToFloat2 <= 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        long j3 = jFloatToRawIntBits2 | jFloatToRawIntBits;
        int i = (int) (j3 >> 32);
        if (Float.intBitsToFloat(i) > fIntBitsToFloat) {
            return Float.POSITIVE_INFINITY;
        }
        int i2 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i2) > fIntBitsToFloat2) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat5 = Float.intBitsToFloat(i);
        float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
        return (fIntBitsToFloat5 * fIntBitsToFloat5) + (fIntBitsToFloat6 * fIntBitsToFloat6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long Y(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - w();
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) - v()) / 2.0f;
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        float fMax2 = Math.max(0.0f, fIntBitsToFloat2);
        return (Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long Z(long j, boolean z) {
        if (z || !this.j) {
            long j2 = this.z;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - kjb.a(j2);
            j = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - kjb.b(j2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        jfe jfeVar = this.E;
        return jfeVar != null ? jfeVar.a(j, true) : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aA(int i) {
        icr icrVarAd = ad(jet.h(i));
        return (icrVarAd == null || (i & icrVarAd.D().u) == 0) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aB() {
        if (this.E != null && this.J <= 0.0f) {
            return true;
        }
        jer jerVar = this.x;
        if (jerVar != null) {
            return jerVar.aB();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean aC(long j) {
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        jfe jfeVar = this.E;
        return jfeVar == null || !this.G || jfeVar.l(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long aa() {
        return this.H.er(this.t.t.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long ab(long j, boolean z) {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            j = jfeVar.a(j, false);
        }
        return (z || !this.j) ? kjc.b(j, this.z) : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final icr ac(int i) {
        icr icrVarA;
        boolean zH = jet.h(i);
        if (zH) {
            icrVarA = A();
        } else {
            icrVarA = A().v;
            if (icrVarA == null) {
                return null;
            }
        }
        for (icr icrVarAd = ad(zH); icrVarAd != null && (icrVarAd.u & i) != 0; icrVarAd = icrVarAd.w) {
            if ((icrVarAd.t & i) != 0) {
                return icrVarAd;
            }
            if (icrVarAd == icrVarA) {
                return null;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final icr ad(boolean z) {
        icr icrVarA;
        jcr jcrVar = this.t;
        if (jcrVar.x() == this) {
            return jcrVar.v.f;
        }
        if (!z) {
            jer jerVar = this.x;
            if (jerVar == null) {
                return null;
            }
            return jerVar.A();
        }
        jer jerVar2 = this.x;
        if (jerVar2 == null || (icrVarA = jerVar2.A()) == null) {
            return null;
        }
        return icrVarA.w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ihp ae() {
        ihp ihpVar = this.M;
        if (ihpVar != null) {
            return ihpVar;
        }
        ihp ihpVar2 = new ihp();
        this.M = ihpVar2;
        return ihpVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jak af() {
        return this.t.w.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jer ag(jer jerVar) {
        jcr jcrVar = jerVar.t;
        jcr jcrVar2 = this.t;
        if (jcrVar == jcrVar2) {
            icr icrVarA = jerVar.A();
            icr icrVarA2 = A();
            if (!icrVarA2.D().C) {
                itw.d("visitLocalAncestors called on an unattached node");
            }
            icr icrVarD = icrVarA2.D();
            while (true) {
                icrVarD = icrVarD.v;
                if (icrVarD == null) {
                    break;
                }
                if ((icrVarD.t & 2) != 0 && icrVarD == icrVarA) {
                    break;
                }
            }
            return jerVar;
        }
        jcr jcrVarS = jcrVar;
        while (jcrVarS.m > jcrVar2.m) {
            jcrVarS = jcrVarS.s();
            jcrVarS.getClass();
        }
        jcr jcrVarS2 = jcrVar2;
        while (jcrVarS2.m > jcrVarS.m) {
            jcrVarS2 = jcrVarS2.s();
            jcrVarS2.getClass();
        }
        while (jcrVarS != jcrVarS2) {
            jcrVarS = jcrVarS.s();
            jcrVarS2 = jcrVarS2.s();
            if (jcrVarS == null || jcrVarS2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (jcrVarS2 != jcrVar2) {
            if (jcrVarS != jcrVar) {
                return jcrVarS.w();
            }
            return jerVar;
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jfr ah() {
        return ((AndroidComposeView) jcv.a(this.t)).A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ai(ijb ijbVar, ini iniVar) {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.c(ijbVar, iniVar);
            return;
        }
        long j = this.z;
        float fA = kjb.a(j);
        float fB = kjb.b(j);
        ijbVar.o(fA, fB);
        ak(ijbVar, iniVar);
        ijbVar.o(-fA, -fB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void aj(ijb ijbVar, ikb ikbVar) {
        long j = this.c;
        ijbVar.g(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, ikbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ak(ijb ijbVar, ini iniVar) {
        ijb ijbVar2;
        ini iniVar2;
        icr icrVarAc = ac(4);
        if (icrVarAc == null) {
            F(ijbVar, iniVar);
            return;
        }
        jcu jcuVarT = this.t.t();
        long jD = kjh.d(this.c);
        hum humVar = null;
        while (icrVarAc != null) {
            if (icrVarAc instanceof jbp) {
                ijbVar2 = ijbVar;
                iniVar2 = iniVar;
                jcuVarT.u(ijbVar2, jD, this, (jbp) icrVarAc, iniVar2);
            } else {
                ijbVar2 = ijbVar;
                iniVar2 = iniVar;
                if ((icrVarAc.t & 4) != 0 && (icrVarAc instanceof jbi)) {
                    int i = 0;
                    for (icr icrVar = ((jbi) icrVarAc).E; icrVar != null; icrVar = icrVar.w) {
                        if ((icrVar.t & 4) != 0) {
                            i++;
                            if (i == 1) {
                                icrVarAc = icrVar;
                            } else {
                                if (humVar == null) {
                                    humVar = new hum(new icr[16]);
                                }
                                if (icrVarAc != null) {
                                    humVar.n(icrVarAc);
                                }
                                humVar.n(icrVar);
                                icrVarAc = null;
                            }
                        }
                    }
                    if (i != 1) {
                    }
                }
                ijbVar = ijbVar2;
                iniVar = iniVar2;
            }
            icrVarAc = jbg.a(humVar);
            ijbVar = ijbVar2;
            iniVar = iniVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void al(jel jelVar, long j, jbu jbuVar, int i, boolean z) {
        jer jerVar;
        boolean z2;
        float f2;
        boolean z3;
        icr icrVarAc = ac(jelVar.a());
        if (!aC(j)) {
            if (ita.b(i, 1)) {
                float fX = X(j, aa());
                if ((Float.floatToRawIntBits(fX) & Alert.DURATION_SHOW_INDEFINITELY) >= 2139095040 || !jbuVar.e(fX, false)) {
                    return;
                }
                aJ(icrVarAc, jelVar, j, jbuVar, i, false, fX);
                return;
            }
            return;
        }
        if (icrVarAc == null) {
            E(jelVar, j, jbuVar, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < w() && fIntBitsToFloat2 < v()) {
            aI(icrVarAc, jelVar, j, jbuVar, i, z);
            return;
        }
        float fX2 = !ita.b(i, 1) ? Float.POSITIVE_INFINITY : X(j, aa());
        if ((Float.floatToRawIntBits(fX2) & Alert.DURATION_SHOW_INDEFINITELY) < 2139095040) {
            z2 = z;
            if (jbuVar.e(fX2, z2)) {
                jerVar = this;
                f2 = fX2;
                z3 = true;
                jerVar.au(icrVarAc, jelVar, j, jbuVar, i, z2, f2, z3);
            }
            jerVar = this;
        } else {
            jerVar = this;
            z2 = z;
        }
        f2 = fX2;
        z3 = false;
        jerVar.au(icrVarAc, jelVar, j, jbuVar, i, z2, f2, z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void am() {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.invalidate();
            return;
        }
        jer jerVar = this.x;
        if (jerVar != null) {
            jerVar.am();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: jff.a(jfh, fdat, fdae, ini, boolean, int):jfe */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void an() {
        if (this.E != null || this.y == null) {
            return;
        }
        jfe jfeVarA = jff.a(jcv.a(this.t), H(), this.P, this.Q, false, 8);
        jfeVarA.g(this.c);
        jfeVarA.f(this.z);
        jfeVarA.invalidate();
        this.E = jfeVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ao() {
        this.t.w.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ap() {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.b();
            this.P.invoke();
            this.E = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aq() {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            jfeVar.invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0084 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0040 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0040 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x007f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void ar() {
        icr icrVarA;
        if (aA(128)) {
            hzg hzgVarA = hzf.a();
            fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
            hzg hzgVarB = hzf.b(hzgVarA);
            try {
                boolean zH = jet.h(128);
                if (!zH) {
                    icrVarA = A().v;
                    if (icrVarA == null) {
                    }
                }
                icrVarA = A();
                for (icr icrVarAd = ad(zH); icrVarAd != null; icrVarAd = icrVarAd.w) {
                    if ((icrVarAd.u & 128) == 0) {
                        break;
                    }
                    if ((icrVarAd.t & 128) != 0) {
                        ?? humVar = 0;
                        jbi jbiVarA = icrVarAd;
                        while (jbiVarA != 0) {
                            if (jbiVarA instanceof jcb) {
                                ((jcb) jbiVarA).i(this.c);
                            } else if ((jbiVarA.t & 128) != 0 && (jbiVarA instanceof jbi)) {
                                icr icrVar = jbiVarA.E;
                                int i = 0;
                                jbiVarA = jbiVarA;
                                humVar = humVar;
                                while (icrVar != null) {
                                    if ((icrVar.t & 128) != 0) {
                                        i++;
                                        humVar = humVar;
                                        if (i == 1) {
                                            jbiVarA = icrVar;
                                        } else {
                                            if (humVar == 0) {
                                                humVar = new hum(new icr[16]);
                                            }
                                            if (jbiVarA != 0) {
                                                humVar.n(jbiVarA);
                                            }
                                            humVar.n(icrVar);
                                            jbiVarA = 0;
                                        }
                                    }
                                    icrVar = icrVar.w;
                                    jbiVarA = jbiVarA;
                                    humVar = humVar;
                                }
                                if (i != 1) {
                                }
                            }
                            jbiVarA = jbg.a(humVar);
                        }
                    }
                    if (icrVarAd == icrVarA) {
                        break;
                    }
                }
            } finally {
                hzf.e(hzgVarA, hzgVarB, fdapVarK);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x006c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0067 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void as() {
        icr icrVarA;
        boolean zH = jet.h(128);
        if (zH) {
            icrVarA = A();
        } else {
            icrVarA = A().v;
            if (icrVarA == null) {
                return;
            }
        }
        for (icr icrVarAd = ad(zH); icrVarAd != null && (icrVarAd.u & 128) != 0; icrVarAd = icrVarAd.w) {
            if ((icrVarAd.t & 128) != 0) {
                jbi jbiVarA = icrVarAd;
                ?? humVar = 0;
                while (jbiVarA != 0) {
                    if (jbiVarA instanceof jcb) {
                        ((jcb) jbiVarA).ea(this);
                    } else if ((jbiVarA.t & 128) != 0 && (jbiVarA instanceof jbi)) {
                        icr icrVar = jbiVarA.E;
                        int i = 0;
                        jbiVarA = jbiVarA;
                        humVar = humVar;
                        while (icrVar != null) {
                            if ((icrVar.t & 128) != 0) {
                                i++;
                                humVar = humVar;
                                if (i == 1) {
                                    jbiVarA = icrVar;
                                } else {
                                    if (humVar == 0) {
                                        humVar = new hum(new icr[16]);
                                    }
                                    if (jbiVarA != 0) {
                                        humVar.n(jbiVarA);
                                    }
                                    humVar.n(icrVar);
                                    jbiVarA = 0;
                                }
                            }
                            icrVar = icrVar.w;
                            jbiVarA = jbiVarA;
                            humVar = humVar;
                        }
                        if (i != 1) {
                        }
                    }
                    jbiVarA = jbg.a(humVar);
                }
            }
            if (icrVarAd == icrVarA) {
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void at() {
        this.F = true;
        this.P.invoke();
        ax();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0186 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x018c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0183 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0188 A[PHI: r3
      0x0188: PHI (r3v15 hum) = (r3v1 hum), (r3v1 hum), (r3v17 hum) binds: [B:46:0x0158, B:48:0x015c, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [icr] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void au(icr icrVar, jel jelVar, long j, jbu jbuVar, int i, boolean z, float f2, boolean z2) {
        icr icrVarA;
        if (icrVar == null) {
            E(jelVar, j, jbuVar, i, z);
            return;
        }
        int i2 = i;
        if (ita.b(i2, 3) || ita.b(i2, 4)) {
            jbi jbiVar = icrVar;
            hum humVar = null;
            while (true) {
                if (jbiVar == 0) {
                    break;
                }
                if (jbiVar instanceof jfv) {
                    long jA = ((jfv) jbiVar).a();
                    int i3 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i3);
                    kji kjiVarQ = q();
                    kji kjiVar = kji.a;
                    if (fIntBitsToFloat >= (-(kjiVarQ == kjiVar ? jge.b(jA) : jge.a(jA)))) {
                        if (Float.intBitsToFloat(i3) < w() + (q() == kjiVar ? jge.a(jA) : jge.b(jA))) {
                            int i4 = (int) (4294967295L & j);
                            if (Float.intBitsToFloat(i4) >= (-jgd.a(jA, 1)) && Float.intBitsToFloat(i4) < v() + jgd.a(jA, 3)) {
                                jep jepVar = new jep(this, icrVar, jelVar, j, jbuVar, i2, z, f2, z2);
                                if (jbuVar.c == fcva.e(jbuVar)) {
                                    int i5 = jbuVar.c;
                                    jbuVar.d(i5 + 1, jbuVar.a());
                                    jbuVar.c++;
                                    jbuVar.a.h(icrVar);
                                    jbuVar.b.b(jbv.a(0.0f, z, true));
                                    jepVar.invoke();
                                    jbuVar.c = i5;
                                    return;
                                }
                                long jB = jbuVar.b();
                                int i6 = jbuVar.c;
                                if (!jbn.c(jB)) {
                                    if (jbn.a(jB) > 0.0f) {
                                        int i7 = jbuVar.c;
                                        jbuVar.d(i7 + 1, jbuVar.a());
                                        jbuVar.c++;
                                        jbuVar.a.h(icrVar);
                                        jbuVar.b.b(jbv.a(0.0f, z, true));
                                        jepVar.invoke();
                                        jbuVar.c = i7;
                                        return;
                                    }
                                    return;
                                }
                                int iE = fcva.e(jbuVar);
                                jbuVar.c = iE;
                                jbuVar.d(iE + 1, jbuVar.a());
                                jbuVar.c++;
                                jbuVar.a.h(icrVar);
                                jbuVar.b.b(jbv.a(0.0f, z, true));
                                jepVar.invoke();
                                jbuVar.c = iE;
                                if (jbn.a(jbuVar.b()) < 0.0f) {
                                    jbuVar.d(i6 + 1, jbuVar.c + 1);
                                }
                                jbuVar.c = i6;
                                return;
                            }
                        }
                    }
                } else {
                    if ((jbiVar.t & 16) == 0 || !(jbiVar instanceof jbi)) {
                        icrVarA = jbg.a(humVar);
                    } else {
                        icr icrVar2 = jbiVar.E;
                        int i8 = 0;
                        icrVarA = jbiVar;
                        humVar = humVar;
                        while (icrVar2 != null) {
                            if ((icrVar2.t & 16) != 0) {
                                i8++;
                                humVar = humVar;
                                if (i8 == 1) {
                                    icrVarA = icrVar2;
                                } else {
                                    if (humVar == null) {
                                        humVar = new hum(new icr[16]);
                                    }
                                    if (icrVarA != null) {
                                        humVar.n(icrVarA);
                                    }
                                    humVar.n(icrVar2);
                                    icrVarA = null;
                                }
                            }
                            icrVar2 = icrVar2.w;
                            icrVarA = icrVarA;
                            humVar = humVar;
                        }
                        if (i8 != 1) {
                        }
                    }
                    i2 = i;
                    jbiVar = icrVarA;
                    humVar = humVar;
                }
            }
        }
        if (z2) {
            aJ(icrVar, jelVar, j, jbuVar, i, z, f2);
        } else {
            jelVar.d(icrVar);
            au(jes.a(icrVar, jelVar.a()), jelVar, j, jbuVar, i, z, f2, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void av(long j, float f2, fdap fdapVar, ini iniVar) {
        if (iniVar != null) {
            if (fdapVar != null) {
                itw.c("both ways to create layers shouldn't be used together");
            }
            if (this.Q != iniVar) {
                this.Q = null;
                az(null, false);
                this.Q = iniVar;
            }
            if (this.E == null) {
                jcr jcrVar = this.t;
                jfh jfhVarA = jcv.a(jcrVar);
                fdat fdatVarH = H();
                fdae fdaeVar = this.P;
                jfe jfeVarA = jff.a(jfhVarA, fdatVarH, fdaeVar, iniVar, false, 8);
                jfeVarA.g(this.c);
                jfeVarA.f(j);
                this.E = jfeVarA;
                jcrVar.aA();
                fdaeVar.invoke();
            }
        } else {
            if (this.Q != null) {
                this.Q = null;
                az(null, false);
            }
            az(fdapVar, false);
        }
        if (!kjb.f(this.z, j)) {
            jcr jcrVar2 = this.t;
            jcv.a(jcrVar2).z(-4.0f);
            this.z = j;
            jcrVar2.w.o.u();
            jfe jfeVar = this.E;
            if (jfeVar != null) {
                jfeVar.f(j);
            } else {
                jer jerVar = this.x;
                if (jerVar != null) {
                    jerVar.am();
                }
            }
            W(this);
            jfh jfhVar = jcrVar2.k;
            if (jfhVar != null) {
                jfhVar.t(jcrVar2);
            }
        }
        this.A = f2;
        if (this.l) {
            return;
        }
        R(K());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aw(ihp ihpVar, boolean z, boolean z2) {
        jfe jfeVar = this.E;
        if (jfeVar != null) {
            if (this.G) {
                if (z2) {
                    long jAa = aa();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jAa >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jAa & 4294967295L)) / 2.0f;
                    long j = this.c;
                    ihpVar.a(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (j >> 32)) + fIntBitsToFloat, ((int) (4294967295L & j)) + fIntBitsToFloat2);
                } else if (z) {
                    long j2 = this.c;
                    ihpVar.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (ihpVar.c()) {
                    return;
                }
            }
            jfeVar.e(ihpVar, false);
        }
        long j3 = this.z;
        float fA = kjb.a(j3);
        ihpVar.a += fA;
        ihpVar.c += fA;
        float fB = kjb.b(j3);
        ihpVar.b += fB;
        ihpVar.d += fB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ax() {
        if (this.E != null) {
            if (this.Q != null) {
                this.Q = null;
            }
            az(null, false);
            this.t.ac(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:113:0x00c1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x007f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x007f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:121:0x00bc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Type inference failed for: r7v10, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [icr] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [hum] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ay(ixn ixnVar) {
        jer jerVar;
        icr icrVarA;
        jfh jfhVar;
        ixn ixnVar2 = this.K;
        if (ixnVar != ixnVar2) {
            this.K = ixnVar;
            byte[] bArr = null;
            int i = 0;
            if (ixnVar2 == null || ixnVar.k() != ixnVar2.k() || ixnVar.j() != ixnVar2.j()) {
                long jK = ixnVar.k();
                long j = ixnVar.j();
                jfe jfeVar = this.E;
                long j2 = (jK << 32) | (j & 4294967295L);
                if (jfeVar != null) {
                    jfeVar.g(j2);
                } else if (this.t.f() && (jerVar = this.x) != null) {
                    jerVar.am();
                }
                y(j2);
                if (this.y != null) {
                    aM(false);
                }
                boolean zH = jet.h(4);
                if (zH) {
                    icrVarA = A();
                } else {
                    icrVarA = A().v;
                    if (icrVarA != null) {
                    }
                    jcr jcrVar = this.t;
                    jfhVar = jcrVar.k;
                    if (jfhVar != null) {
                        jfhVar.t(jcrVar);
                    }
                }
                for (icr icrVarAd = ad(zH); icrVarAd != null && (icrVarAd.u & 4) != 0; icrVarAd = icrVarAd.w) {
                    if ((icrVarAd.t & 4) != 0) {
                        ?? humVar = 0;
                        jbi jbiVarA = icrVarAd;
                        while (jbiVarA != 0) {
                            if (jbiVarA instanceof jbp) {
                                ((jbp) jbiVarA).t();
                            } else if ((jbiVarA.t & 4) != 0 && (jbiVarA instanceof jbi)) {
                                icr icrVar = jbiVarA.E;
                                int i2 = 0;
                                jbiVarA = jbiVarA;
                                humVar = humVar;
                                while (icrVar != null) {
                                    if ((icrVar.t & 4) != 0) {
                                        i2++;
                                        humVar = humVar;
                                        if (i2 == 1) {
                                            jbiVarA = icrVar;
                                        } else {
                                            if (humVar == 0) {
                                                humVar = new hum(new icr[16]);
                                            }
                                            if (jbiVarA != 0) {
                                                humVar.n(jbiVarA);
                                            }
                                            humVar.n(icrVar);
                                            jbiVarA = 0;
                                        }
                                    }
                                    icrVar = icrVar.w;
                                    jbiVarA = jbiVarA;
                                    humVar = humVar;
                                }
                                if (i2 != 1) {
                                }
                            }
                            jbiVarA = jbg.a(humVar);
                        }
                    }
                    if (icrVarAd == icrVarA) {
                        break;
                    }
                }
                jcr jcrVar2 = this.t;
                jfhVar = jcrVar2.k;
                if (jfhVar != null) {
                }
            }
            cuq cuqVar = this.L;
            if ((cuqVar == null || !cuqVar.i()) && ixnVar.m().isEmpty()) {
                return;
            }
            cuq cuqVar2 = this.L;
            Map mapM = ixnVar.m();
            if (cuqVar2 != null && cuqVar2.e == mapM.size()) {
                Object[] objArr = cuqVar2.b;
                int[] iArr = cuqVar2.c;
                long[] jArr = cuqVar2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = i3 - length;
                        int i5 = i;
                        while (true) {
                            int i6 = 8 - ((~i4) >>> 31);
                            if (i5 < i6) {
                                if ((j3 & 255) < 128) {
                                    int i7 = (i3 << 3) + i5;
                                    Object obj = objArr[i7];
                                    int i8 = iArr[i7];
                                    Integer num = (Integer) mapM.get((itz) obj);
                                    if (num == null || num.intValue() != i8) {
                                        break loop0;
                                    }
                                }
                                j3 >>= 8;
                                i5++;
                            } else if (i6 != 8) {
                                return;
                            }
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            ((jdv) af()).w.e();
            cuq cuqVar3 = this.L;
            if (cuqVar3 == null) {
                int i9 = cvf.a;
                cuqVar3 = new cuq(bArr);
                this.L = cuqVar3;
            }
            cuqVar3.a();
            for (Map.Entry entry : ixnVar.m().entrySet()) {
                cuqVar3.c(entry.getKey(), ((Number) entry.getValue()).intValue());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void az(fdap fdapVar, boolean z) {
        jfh jfhVar;
        if (fdapVar != null && this.Q != null) {
            itw.c("layerBlock can't be provided when explicitLayer is provided");
        }
        jcr jcrVar = this.t;
        boolean z2 = true;
        if (!z && this.y == fdapVar && fdbq.f(this.H, jcrVar.r) && this.I == jcrVar.s) {
            z2 = false;
        }
        this.H = jcrVar.r;
        this.I = jcrVar.s;
        if (!jcrVar.d() || fdapVar == null) {
            this.y = null;
            jfe jfeVar = this.E;
            if (jfeVar != null) {
                jfeVar.b();
                jcrVar.aA();
                this.P.invoke();
                if (u() && jcrVar.f() && (jfhVar = jcrVar.k) != null) {
                    jfhVar.t(jcrVar);
                }
            }
            this.E = null;
            this.D = false;
            return;
        }
        this.y = fdapVar;
        if (this.E != null) {
            if (z2 && aG(this)) {
                ((AndroidComposeView) jcv.a(jcrVar)).p.d(jcrVar);
                return;
            }
            return;
        }
        jfh jfhVarA = jcv.a(jcrVar);
        fdat fdatVarH = H();
        fdae fdaeVar = this.P;
        jfe jfeVarA = jff.a(jfhVarA, fdatVarH, fdaeVar, null, jcrVar.h, 4);
        jfeVarA.g(this.c);
        jfeVarA.f(this.z);
        this.E = jfeVarA;
        aG(this);
        jcrVar.aA();
        fdaeVar.invoke();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final float ed() {
        return this.t.r.ed();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final float ee() {
        return this.t.r.ee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iyl
    protected void ef(long j, float f2, fdap fdapVar) {
        if (!this.u) {
            av(j, f2, fdapVar, null);
            return;
        }
        jdf jdfVarC = C();
        jdfVarC.getClass();
        av(jdfVarC.h, f2, fdapVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final void ek(ivy ivyVar, float[] fArr) {
        jer jerVarAN = aN(ivyVar);
        jerVarAN.ao();
        jer jerVarAg = ag(jerVarAN);
        iju.c(fArr);
        jerVarAN.aL(jerVarAg, fArr);
        aK(jerVarAg, fArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0069 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x0064 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [icr] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [icr] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.iyl, defpackage.ivt
    public final Object f() {
        jcr jcrVar = this.t;
        jee jeeVar = jcrVar.v;
        if (!jeeVar.j(64)) {
            return null;
        }
        A();
        fdci fdciVar = new fdci();
        for (icr icrVar = jeeVar.e; icrVar != null; icrVar = icrVar.v) {
            if ((icrVar.t & 64) != 0) {
                jbi jbiVarA = icrVar;
                ?? humVar = 0;
                while (jbiVarA != 0) {
                    if (jbiVarA instanceof jfs) {
                        kio kioVar = jcrVar.r;
                        fdciVar.a = ((jfs) jbiVarA).ec(fdciVar.a);
                    } else if ((jbiVarA.t & 64) != 0 && (jbiVarA instanceof jbi)) {
                        icr icrVar2 = jbiVarA.E;
                        int i = 0;
                        jbiVarA = jbiVarA;
                        humVar = humVar;
                        while (icrVar2 != null) {
                            if ((icrVar2.t & 64) != 0) {
                                i++;
                                humVar = humVar;
                                if (i == 1) {
                                    jbiVarA = icrVar2;
                                } else {
                                    if (humVar == 0) {
                                        humVar = new hum(new icr[16]);
                                    }
                                    if (jbiVarA != 0) {
                                        humVar.n(jbiVarA);
                                    }
                                    humVar.n(icrVar2);
                                    jbiVarA = 0;
                                }
                            }
                            icrVar2 = icrVar2.w;
                            jbiVarA = jbiVarA;
                            humVar = humVar;
                        }
                        if (i != 1) {
                        }
                    }
                    jbiVarA = jbg.a(humVar);
                }
            }
        }
        return fdciVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long g() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long h(ivy ivyVar, long j) {
        return i(ivyVar, j, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long i(ivy ivyVar, long j, boolean z) {
        if (ivyVar instanceof ixa) {
            ixa ixaVar = (ixa) ivyVar;
            ixaVar.a().ao();
            return ixaVar.i(this, j ^ (-9223372034707292160L), z) ^ (-9223372034707292160L);
        }
        jer jerVarAN = aN(ivyVar);
        jerVarAN.ao();
        jer jerVarAg = ag(jerVarAN);
        while (jerVarAN != jerVarAg) {
            j = jerVarAN.ab(j, z);
            jerVarAN = jerVarAN.x;
            jerVarAN.getClass();
        }
        return G(jerVarAg, j, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long j(long j) {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ao();
        for (jer jerVar = this; jerVar != null; jerVar = jerVar.x) {
            j = aE(jerVar, j);
        }
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long k(long j) {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return jcv.a(this.t).h(j(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long l(long j) {
        jcr jcrVar = this.t;
        long j2 = j(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) jcv.a(jcrVar);
        androidComposeView.K();
        return iju.a(androidComposeView.E, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long m(long j) {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return h(ivz.g(this), jcv.a(this.t).i(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final long n(long j) {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ivy ivyVarG = ivz.g(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) jcv.a(this.t);
        androidComposeView.K();
        return h(ivyVarG, ihs.d(iju.a(androidComposeView.F, j), ivz.a(ivyVarG)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final ihu o(ivy ivyVar, boolean z) {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!ivyVar.u()) {
            itw.d(a.h(ivyVar, "LayoutCoordinates ", " is not attached!"));
        }
        jer jerVarAN = aN(ivyVar);
        jerVarAN.ao();
        jer jerVarAg = ag(jerVarAN);
        ihp ihpVarAe = ae();
        ihpVarAe.a = 0.0f;
        ihpVarAe.b = 0.0f;
        ihpVarAe.c = (int) (ivyVar.g() >> 32);
        ihpVarAe.d = (int) (ivyVar.g() & 4294967295L);
        while (jerVarAN != jerVarAg) {
            jerVarAN.aw(ihpVarAe, z, false);
            if (ihpVarAe.c()) {
                return ihu.a;
            }
            jerVarAN = jerVarAN.x;
            jerVarAN.getClass();
        }
        aH(jerVarAg, ihpVarAe, z);
        return ihq.a(ihpVarAe);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final ivy p() {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ao();
        return this.x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivu
    public final kji q() {
        return this.t.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final ivy r() {
        if (!u()) {
            itw.d("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ao();
        return this.t.x().x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [iro, jfh] */
    @Override // defpackage.ivy
    public final void t(float[] fArr) {
        ?? A = jcv.a(this.t);
        aL(aN(ivz.g(this)), fArr);
        A.g(fArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivy
    public final boolean u() {
        return A().C;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iyl
    public void x(long j, float f2, ini iniVar) {
        if (!this.u) {
            av(j, f2, null, iniVar);
            return;
        }
        jdf jdfVarC = C();
        jdfVarC.getClass();
        av(jdfVarC.h, f2, null, iniVar);
    }

    @Override // defpackage.jde
    public final ivy J() {
        return this;
    }
}
