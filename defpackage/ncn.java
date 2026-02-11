package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class ncn extends mpc {
    private final MediaCodec.BufferInfo A;
    private final ArrayDeque B;
    private final mzc C;
    private mau D;
    private mau E;
    private nad F;
    private nad G;
    private MediaCrypto H;
    private float I;
    private mau J;
    private boolean K;
    private float L;
    private ArrayDeque M;
    private ncl N;
    private boolean O;
    private boolean P;
    private long Q;
    private long R;
    private int S;
    private int T;
    private ByteBuffer U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private int aa;
    private int ab;
    private int ac;
    private boolean ad;
    private boolean ae;
    private boolean af;
    private long ag;
    private long ah;
    private boolean ai;
    private boolean aj;
    private ncm ak;
    private long al;
    private boolean am;
    private final nce j;
    private final ncp k;
    private final float l;
    public float m;
    public ncf n;
    public MediaFormat o;
    public nci p;
    public boolean q;
    public boolean r;
    public mpn s;
    public mpd t;
    public boolean u;
    public mrs v;
    private final mix w;
    private final mix x;
    private final mix y;
    private final nbz z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ncn(int i, nce nceVar, ncp ncpVar, float f) {
        super(i);
        this.j = nceVar;
        mee.f(ncpVar);
        this.k = ncpVar;
        this.l = f;
        this.w = new mix(0);
        this.x = new mix(0);
        this.y = new mix(2);
        nbz nbzVar = new nbz();
        this.z = nbzVar;
        this.A = new MediaCodec.BufferInfo();
        this.m = 1.0f;
        this.I = 1.0f;
        this.B = new ArrayDeque();
        this.ak = ncm.a;
        nbzVar.h(0);
        nbzVar.d.order(ByteOrder.nativeOrder());
        this.C = new mzc();
        this.L = -1.0f;
        this.aa = 0;
        this.S = -1;
        this.T = -1;
        this.R = -9223372036854775807L;
        this.ag = -9223372036854775807L;
        this.ah = -9223372036854775807L;
        this.al = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.ab = 0;
        this.ac = 0;
        this.t = new mpd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aB() {
        this.Y = false;
        this.z.eP();
        this.y.eP();
        this.X = false;
        this.q = false;
        this.C.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aC() throws Throwable {
        if (!this.ad) {
            aF();
        } else {
            this.ab = 1;
            this.ac = 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aD() {
        try {
            ncf ncfVar = this.n;
            mee.g(ncfVar);
            ncfVar.h();
        } finally {
            ar();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aE() throws Throwable {
        int i = this.ac;
        if (i == 1) {
            aD();
            return;
        }
        if (i == 2) {
            aD();
            aL();
        } else if (i == 3) {
            aF();
        } else {
            this.r = true;
            ag();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aF() throws Throwable {
        aq();
        ao();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aG() {
        this.S = -1;
        this.x.d = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aH() {
        this.T = -1;
        this.U = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aI(nad nadVar) {
        nab.a(this.F, nadVar);
        this.F = nadVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aJ(ncm ncmVar) {
        this.ak = ncmVar;
        if (ncmVar.d != -9223372036854775807L) {
            this.am = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aK(nad nadVar) {
        nab.a(this.G, nadVar);
        this.G = nadVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aL() throws MediaCryptoException, mpn {
        nad nadVar = this.G;
        mee.f(nadVar);
        mir mirVarB = nadVar.b();
        if (mirVarB instanceof naw) {
            try {
                MediaCrypto mediaCrypto = this.H;
                mee.f(mediaCrypto);
                mediaCrypto.setMediaDrmSession(((naw) mirVarB).c);
            } catch (MediaCryptoException e) {
                throw h(e, this.D, 6006);
            }
        }
        aI(this.G);
        this.ab = 0;
        this.ac = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aM() {
        return this.T >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aN() throws mpn {
        mee.c(this.H == null);
        nad nadVar = this.F;
        mir mirVarB = nadVar.b();
        if (naw.a && (mirVarB instanceof naw)) {
            int iA = nadVar.a();
            if (iA == 1) {
                nac nacVarC = nadVar.c();
                mee.f(nacVarC);
                throw h(nacVarC, this.D, nacVarC.a);
            }
            if (iA != 4) {
                return false;
            }
        }
        if (mirVarB == null) {
            return nadVar.c() != null;
        }
        try {
            this.H = new MediaCrypto(((naw) mirVarB).b, ((naw) mirVarB).c);
            return true;
        } catch (MediaCryptoException e) {
            throw h(e, this.D, 6006);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aO(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        mau mauVar = this.E;
        return (mauVar != null && Objects.equals(mauVar.o, "audio/opus") && nom.d(j, j2)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aP(int i) throws Throwable {
        msa msaVarJ = j();
        mix mixVar = this.w;
        mixVar.eP();
        int iC = c(msaVarJ, mixVar, i | 4);
        if (iC == -5) {
            Y(msaVarJ);
            return true;
        }
        if (iC != -4 || !mixVar.eS()) {
            return false;
        }
        this.ai = true;
        aE();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aQ(mau mauVar) throws Throwable {
        if (this.n != null && this.ac != 3 && this.c != 0) {
            float f = this.I;
            mee.f(mauVar);
            float fAj = aj(f, O());
            float f2 = this.L;
            if (f2 != fAj) {
                if (fAj == -1.0f) {
                    aC();
                    return false;
                }
                if (f2 != -1.0f || fAj > this.l) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fAj);
                    ncf ncfVar = this.n;
                    mee.f(ncfVar);
                    ncfVar.l(bundle);
                    this.L = fAj;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aR() throws MediaCryptoException, mpn {
        if (!this.ad) {
            aL();
        } else {
            this.ab = 1;
            this.ac = 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static boolean ax(mau mauVar) {
        int i = mauVar.O;
        return i == 0 || i == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // defpackage.mpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void B(mau[] mauVarArr, long j, long j2, nen nenVar) {
        if (this.ak.d == -9223372036854775807L) {
            aJ(new ncm(-9223372036854775807L, j, j2));
            if (this.u) {
                af();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.B;
        if (arrayDeque.isEmpty()) {
            long j3 = this.ag;
            if (j3 != -9223372036854775807L) {
                long j4 = this.al;
                if (j4 != -9223372036854775807L) {
                }
            }
            aJ(new ncm(-9223372036854775807L, j, j2));
            if (this.ak.d != -9223372036854775807L) {
                af();
                return;
            }
            return;
        }
        arrayDeque.add(new ncm(this.ag, j, j2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc, defpackage.mth
    public void I(float f, float f2) throws Throwable {
        this.m = f;
        this.I = f2;
        aQ(this.J);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:361:0x0631 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:366:0x064a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:404:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x00ab */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0314, code lost:
    
        r26.X = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        r26.r = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04b5, code lost:
    
        if (r26.P != false) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x04b7, code lost:
    
        r26.ae = true;
        r2.n(r26.S, 0, 0, 4);
        aG();
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x04c5, code lost:
    
        r26.ab = 2;
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0625, code lost:
    
        r12 = false;
        r15 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:251:0x045f A[Catch: IllegalStateException -> 0x064c, CryptoException -> 0x069c, TryCatch #8 {CryptoException -> 0x069c, blocks: (B:5:0x0008, B:7:0x000c, B:9:0x0010, B:11:0x0015, B:13:0x001b, B:16:0x0023, B:17:0x0028, B:19:0x0036, B:21:0x005f, B:166:0x0332, B:364:0x0644, B:22:0x0067, B:25:0x006c, B:31:0x0076, B:33:0x007a, B:35:0x0084, B:41:0x008e, B:43:0x0092, B:45:0x0098, B:51:0x00ad, B:52:0x00bc, B:57:0x00c9, B:59:0x00cf, B:156:0x031a, B:158:0x0320, B:159:0x0323, B:161:0x0329, B:163:0x032d, B:61:0x00d5, B:63:0x00db, B:65:0x00e3, B:67:0x00f3, B:70:0x00fd, B:73:0x0103, B:75:0x0112, B:77:0x011c, B:78:0x013a, B:81:0x0144, B:83:0x014b, B:85:0x0153, B:87:0x0159, B:88:0x0160, B:90:0x016a, B:93:0x0186, B:96:0x018b, B:98:0x0191, B:100:0x0198, B:103:0x01a0, B:106:0x01bb, B:112:0x01c9, B:114:0x01d1, B:119:0x01e7, B:122:0x01f1, B:124:0x0229, B:126:0x0231, B:128:0x023d, B:130:0x0243, B:134:0x026c, B:136:0x0279, B:135:0x0274, B:139:0x0280, B:140:0x028a, B:142:0x0299, B:144:0x02d1, B:143:0x02b8, B:123:0x0222, B:118:0x01e2, B:145:0x02f1, B:150:0x0308, B:154:0x0314, B:148:0x02f8, B:69:0x00fb, B:155:0x0317, B:168:0x033f, B:170:0x0343, B:171:0x034e, B:173:0x0359, B:179:0x036a, B:180:0x037a, B:182:0x037f, B:184:0x0383, B:188:0x038a, B:190:0x038f, B:264:0x0488, B:266:0x048c, B:268:0x0491, B:271:0x0497, B:273:0x049b, B:275:0x04a3, B:276:0x04ae, B:279:0x04b3, B:281:0x04b7, B:282:0x04c5, B:358:0x0627, B:283:0x04ca, B:286:0x04cf, B:288:0x04dc, B:289:0x04f3, B:290:0x04f5, B:292:0x0505, B:295:0x050c, B:297:0x0512, B:300:0x051b, B:302:0x051f, B:303:0x0526, B:304:0x052b, B:306:0x0533, B:308:0x053b, B:309:0x0540, B:311:0x0546, B:312:0x054b, B:314:0x054f, B:315:0x055f, B:317:0x0563, B:319:0x0569, B:321:0x0570, B:322:0x0574, B:324:0x057a, B:326:0x0580, B:329:0x0585, B:331:0x0589, B:332:0x0593, B:333:0x059a, B:335:0x05a0, B:337:0x05a8, B:339:0x05c5, B:338:0x05b9, B:340:0x05c7, B:342:0x05d5, B:345:0x05dd, B:347:0x05e6, B:348:0x05e9, B:350:0x05ee, B:352:0x0605, B:351:0x05f6, B:344:0x05db, B:354:0x0616, B:193:0x0397, B:195:0x03a5, B:200:0x03b0, B:202:0x03b4, B:204:0x03ba, B:206:0x03bf, B:208:0x03c9, B:209:0x03d8, B:213:0x03e3, B:216:0x03eb, B:221:0x03f4, B:223:0x0404, B:225:0x0408, B:227:0x040c, B:229:0x0418, B:235:0x0423, B:237:0x042e, B:245:0x043d, B:247:0x0449, B:249:0x0459, B:251:0x045f, B:256:0x046f, B:258:0x0473, B:260:0x0477, B:261:0x0480, B:263:0x0485, B:231:0x041b, B:233:0x041f, B:363:0x0634), top: B:402:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0488 A[EDGE_INSN: B:446:0x0488->B:475:? BREAK  A[LOOP:4: B:171:0x034e->B:450:0x034e], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [mpc, ncn] */
    /* JADX WARN: Type inference failed for: r3v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    @Override // defpackage.mth
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S(long j, long j2) throws Throwable {
        boolean z;
        ?? r12;
        boolean z2;
        boolean z3;
        boolean z4;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        boolean z5;
        boolean z6;
        long j3;
        boolean z7;
        boolean z8;
        mau mauVar;
        boolean z9;
        int iC;
        boolean z10;
        boolean z11;
        byte[] bArr;
        int length;
        int i3;
        mpn mpnVar = this.s;
        if (mpnVar != null) {
            this.s = null;
            throw mpnVar;
        }
        boolean z12 = true;
        try {
            try {
            } catch (IllegalStateException e) {
                e = e;
                z = true;
                r12 = 0;
            }
            if (this.r) {
                ag();
                return;
            }
            if (this.D != null || aP(2)) {
                ao();
                char c = 65531;
                try {
                    try {
                        if (this.q) {
                            Trace.beginSection("bypassRender");
                            while (true) {
                                mee.c(this.r ^ z12);
                                nbz nbzVar = this.z;
                                if (nbzVar.m()) {
                                    ByteBuffer byteBuffer2 = nbzVar.d;
                                    int i4 = this.T;
                                    int i5 = nbzVar.i;
                                    long j4 = nbzVar.f;
                                    boolean zAO = aO(this.f, nbzVar.h);
                                    boolean zES = nbzVar.eS();
                                    mau mauVar2 = this.E;
                                    mee.f(mauVar2);
                                    if (!ah(j, j2, null, byteBuffer2, i4, 0, i5, j4, zAO, zES, mauVar2)) {
                                        break;
                                    }
                                    ap(nbzVar.h);
                                    nbzVar.eP();
                                }
                                if (this.ai) {
                                    break;
                                }
                                boolean z13 = true;
                                if (this.X) {
                                    try {
                                        mee.c(nbzVar.l(this.y));
                                        z10 = false;
                                        z11 = false;
                                    } catch (IllegalStateException e2) {
                                        e = e2;
                                        z10 = false;
                                    }
                                    try {
                                        this.X = false;
                                    } catch (IllegalStateException e3) {
                                        e = e3;
                                        z = true;
                                        r12 = z10;
                                        z2 = e instanceof MediaCodec.CodecException;
                                        if (!z2) {
                                        }
                                        ac(e);
                                        if (z2) {
                                        }
                                        if (z3) {
                                        }
                                        nch nchVarAn = an(e, this.p);
                                        throw i(nchVarAn, this.D, z3, nchVarAn.a != 1101 ? 4006 : 4003);
                                    }
                                } else {
                                    z11 = false;
                                }
                                if (this.Y) {
                                    if (!nbzVar.m()) {
                                        aB();
                                        this.Y = z11;
                                        ao();
                                        if (!this.q) {
                                            break;
                                        }
                                    } else {
                                        boolean z14 = z11 ? 1 : 0;
                                        c = 65531;
                                        z12 = true;
                                    }
                                }
                                mee.c(!this.ai);
                                msa msaVarJ = j();
                                mix mixVar = this.y;
                                mixVar.eP();
                                ?? r3 = z11;
                                while (true) {
                                    mixVar.eP();
                                    int iC2 = c(msaVarJ, mixVar, r3);
                                    if (iC2 == -5) {
                                        Y(msaVarJ);
                                        break;
                                    }
                                    if (iC2 == -4) {
                                        if (mixVar.eS()) {
                                            this.ai = z13;
                                            this.ah = this.ag;
                                            break;
                                        }
                                        long jMax = Math.max(this.ag, mixVar.f);
                                        this.ag = jMax;
                                        if (M() || this.x.g()) {
                                            this.ah = jMax;
                                        }
                                        if (this.aj) {
                                            mau mauVar3 = this.D;
                                            mee.f(mauVar3);
                                            this.E = mauVar3;
                                            if (Objects.equals(mauVar3.o, "audio/opus") && !this.E.r.isEmpty()) {
                                                int iA = nom.a((byte[]) this.E.r.get(r3));
                                                mat matVar = new mat(this.E);
                                                matVar.H = iA;
                                                this.E = new mau(matVar);
                                            }
                                            bArr = null;
                                            ae(this.E, null);
                                            this.aj = r3;
                                        } else {
                                            bArr = null;
                                        }
                                        mixVar.i();
                                        mau mauVar4 = this.E;
                                        if (mauVar4 != null && Objects.equals(mauVar4.o, "audio/opus")) {
                                            if (mixVar.d()) {
                                                mixVar.b = this.E;
                                                ab(mixVar);
                                            }
                                            if (nom.d(this.f, mixVar.f)) {
                                                mzc mzcVar = this.C;
                                                ?? r8 = this.E.r;
                                                mee.f(mixVar.d);
                                                if (mixVar.d.limit() - mixVar.d.position() != 0) {
                                                    byte[] bArr2 = (mzcVar.d == 2 && (r8.size() == z13 || r8.size() == 3)) ? (byte[]) r8.get(r3) : bArr;
                                                    ByteBuffer byteBuffer3 = mixVar.d;
                                                    int iPosition = byteBuffer3.position();
                                                    int iLimit = byteBuffer3.limit();
                                                    int i6 = iLimit - iPosition;
                                                    int i7 = (i6 + 255) / 255;
                                                    int i8 = i7 + 27 + i6;
                                                    if (mzcVar.d == 2) {
                                                        length = bArr2 != null ? bArr2.length + 28 : 47;
                                                        i8 += length + 44;
                                                    } else {
                                                        length = r3;
                                                    }
                                                    int i9 = i8;
                                                    if (mzcVar.c.capacity() < i9) {
                                                        try {
                                                            mzcVar.c = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                                                        } catch (IllegalStateException e4) {
                                                            e = e4;
                                                            r12 = r3;
                                                            z = true;
                                                            z2 = e instanceof MediaCodec.CodecException;
                                                            if (!z2) {
                                                            }
                                                            ac(e);
                                                            if (z2) {
                                                            }
                                                            if (z3) {
                                                            }
                                                            nch nchVarAn2 = an(e, this.p);
                                                            throw i(nchVarAn2, this.D, z3, nchVarAn2.a != 1101 ? 4006 : 4003);
                                                        }
                                                    } else {
                                                        mzcVar.c.clear();
                                                    }
                                                    ByteBuffer byteBuffer4 = mzcVar.c;
                                                    if (mzcVar.d == 2) {
                                                        if (bArr2 != null) {
                                                            mzc.b(byteBuffer4, 0L, 0, 1, true);
                                                            int length2 = bArr2.length;
                                                            i3 = iPosition;
                                                            byteBuffer4.put(eonl.a(length2));
                                                            byteBuffer4.put(bArr2);
                                                            int i10 = length2 + 28;
                                                            byteBuffer4.putInt(22, mgb.f(byteBuffer4.array(), byteBuffer4.arrayOffset(), i10, 0));
                                                            byteBuffer4.position(i10);
                                                        } else {
                                                            i3 = iPosition;
                                                            byteBuffer4.put(mzc.a);
                                                        }
                                                        byteBuffer4.put(mzc.b);
                                                    } else {
                                                        i3 = iPosition;
                                                    }
                                                    int iB = mzcVar.e + ((int) ((nom.b(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
                                                    mzcVar.e = iB;
                                                    mzc.b(byteBuffer4, iB, mzcVar.d, i7, false);
                                                    for (int i11 = 0; i11 < i7; i11++) {
                                                        if (i6 >= 255) {
                                                            byteBuffer4.put((byte) -1);
                                                            i6 -= 255;
                                                        } else {
                                                            byteBuffer4.put((byte) i6);
                                                            i6 = 0;
                                                        }
                                                    }
                                                    for (int i12 = i3; i12 < iLimit; i12++) {
                                                        byteBuffer4.put(byteBuffer3.get(i12));
                                                    }
                                                    byteBuffer3.position(byteBuffer3.limit());
                                                    byteBuffer4.flip();
                                                    if (mzcVar.d == 2) {
                                                        byteBuffer4.putInt(length + 66, mgb.f(byteBuffer4.array(), byteBuffer4.arrayOffset() + length + 44, byteBuffer4.limit() - byteBuffer4.position(), 0));
                                                    } else {
                                                        byteBuffer4.putInt(22, mgb.f(byteBuffer4.array(), byteBuffer4.arrayOffset(), byteBuffer4.limit() - byteBuffer4.position(), 0));
                                                    }
                                                    mzcVar.d++;
                                                    mzcVar.c = byteBuffer4;
                                                    mixVar.eP();
                                                    mixVar.h(mzcVar.c.remaining());
                                                    mixVar.d.put(mzcVar.c);
                                                    mixVar.i();
                                                }
                                            }
                                        }
                                        if (nbzVar.m()) {
                                            long j5 = this.f;
                                            if (aO(j5, nbzVar.h) != aO(j5, mixVar.f)) {
                                                break;
                                            }
                                        }
                                        if (!nbzVar.l(mixVar)) {
                                            break;
                                        }
                                        z13 = true;
                                        r3 = 0;
                                    } else if (M()) {
                                        this.ah = this.ag;
                                    }
                                }
                                if (nbzVar.m()) {
                                    nbzVar.i();
                                }
                                if (!nbzVar.m() && !this.ai && !this.Y) {
                                    break;
                                }
                                z12 = true;
                                c = 65531;
                            }
                            Trace.endSection();
                            r12 = 0;
                            z = true;
                            this.t.a();
                            return;
                        }
                        if (this.n != null) {
                            eO();
                            SystemClock.elapsedRealtime();
                            Trace.beginSection("drainAndFeed");
                            while (true) {
                                ncf ncfVar = this.n;
                                mee.f(ncfVar);
                                try {
                                    if (aM()) {
                                        z4 = true;
                                    } else {
                                        try {
                                            MediaCodec.BufferInfo bufferInfo = this.A;
                                            int iB2 = ncfVar.b(bufferInfo);
                                            if (iB2 >= 0) {
                                                z4 = true;
                                                try {
                                                    if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                                                        aE();
                                                        break;
                                                    }
                                                    this.T = iB2;
                                                    ByteBuffer byteBufferF = ncfVar.f(iB2);
                                                    this.U = byteBufferF;
                                                    if (byteBufferF != null) {
                                                        byteBufferF.position(bufferInfo.offset);
                                                        this.U.limit(bufferInfo.offset + bufferInfo.size);
                                                    }
                                                    this.V = bufferInfo.presentationTimeUs < this.f;
                                                    long j6 = this.ah;
                                                    this.W = j6 != -9223372036854775807L && j6 <= bufferInfo.presentationTimeUs;
                                                    mau mauVar5 = (mau) this.ak.e.d(bufferInfo.presentationTimeUs);
                                                    if (mauVar5 == null && this.am && this.o != null) {
                                                        mauVar5 = (mau) this.ak.e.c();
                                                    }
                                                    try {
                                                        if (mauVar5 == null) {
                                                            if (!this.K || this.E == null) {
                                                            }
                                                            byteBuffer = this.U;
                                                            i = this.T;
                                                            MediaCodec.BufferInfo bufferInfo2 = this.A;
                                                            i2 = bufferInfo2.flags;
                                                            z5 = z4;
                                                            z6 = r12 == true ? 1 : 0;
                                                            j3 = bufferInfo2.presentationTimeUs;
                                                            z7 = this.V;
                                                            z8 = this.W;
                                                            mauVar = this.E;
                                                            mee.f(mauVar);
                                                            if (!ah(j, j2, ncfVar, byteBuffer, i, i2, 1, j3, z7, z8, mauVar)) {
                                                                break;
                                                            }
                                                            ap(bufferInfo2.presentationTimeUs);
                                                            boolean z15 = (bufferInfo2.flags & 4) != 0;
                                                            if (!z15 && this.ae && this.W) {
                                                                eO();
                                                                this.Q = System.currentTimeMillis();
                                                            }
                                                            aH();
                                                            if (z15) {
                                                                aE();
                                                                break;
                                                            }
                                                        } else {
                                                            this.E = mauVar5;
                                                        }
                                                        this.K = false;
                                                        this.am = false;
                                                        byteBuffer = this.U;
                                                        i = this.T;
                                                        MediaCodec.BufferInfo bufferInfo22 = this.A;
                                                        i2 = bufferInfo22.flags;
                                                        z5 = z4;
                                                        z6 = r12 == true ? 1 : 0;
                                                        j3 = bufferInfo22.presentationTimeUs;
                                                        z7 = this.V;
                                                        z8 = this.W;
                                                        mauVar = this.E;
                                                        mee.f(mauVar);
                                                        if (!ah(j, j2, ncfVar, byteBuffer, i, i2, 1, j3, z7, z8, mauVar)) {
                                                        }
                                                    } catch (IllegalStateException e5) {
                                                        e = e5;
                                                        z = z4;
                                                        z2 = e instanceof MediaCodec.CodecException;
                                                        if (!z2) {
                                                        }
                                                        ac(e);
                                                        if (z2) {
                                                        }
                                                        if (z3) {
                                                        }
                                                        nch nchVarAn22 = an(e, this.p);
                                                        throw i(nchVarAn22, this.D, z3, nchVarAn22.a != 1101 ? 4006 : 4003);
                                                    }
                                                    mau mauVar6 = this.E;
                                                    mee.f(mauVar6);
                                                    ae(mauVar6, this.o);
                                                    r12 = 0;
                                                    r12 = 0;
                                                } catch (IllegalStateException e6) {
                                                    e = e6;
                                                    r12 = 0;
                                                    z = z4;
                                                    z2 = e instanceof MediaCodec.CodecException;
                                                    if (!z2) {
                                                    }
                                                    ac(e);
                                                    if (z2) {
                                                    }
                                                    if (z3) {
                                                    }
                                                    nch nchVarAn222 = an(e, this.p);
                                                    throw i(nchVarAn222, this.D, z3, nchVarAn222.a != 1101 ? 4006 : 4003);
                                                }
                                            } else if (iB2 == -2) {
                                                try {
                                                    this.af = true;
                                                    ncf ncfVar2 = this.n;
                                                    mee.f(ncfVar2);
                                                    this.o = ncfVar2.c();
                                                    this.K = true;
                                                } catch (IllegalStateException e7) {
                                                    e = e7;
                                                    z = true;
                                                    r12 = 0;
                                                    z2 = e instanceof MediaCodec.CodecException;
                                                    if (!z2) {
                                                    }
                                                    ac(e);
                                                    if (z2) {
                                                    }
                                                    if (z3) {
                                                    }
                                                    nch nchVarAn2222 = an(e, this.p);
                                                    throw i(nchVarAn2222, this.D, z3, nchVarAn2222.a != 1101 ? 4006 : 4003);
                                                }
                                            } else {
                                                if (this.P && (this.ai || this.ab == 2)) {
                                                    aE();
                                                }
                                                long j7 = this.Q;
                                                if (j7 != -9223372036854775807L) {
                                                    long j8 = j7 + 100;
                                                    eO();
                                                    if (j8 < System.currentTimeMillis()) {
                                                        aE();
                                                    }
                                                }
                                            }
                                        } catch (IllegalStateException e8) {
                                            e = e8;
                                            z4 = true;
                                        }
                                    }
                                    j3 = bufferInfo22.presentationTimeUs;
                                    z7 = this.V;
                                    z8 = this.W;
                                    mauVar = this.E;
                                    mee.f(mauVar);
                                    if (!ah(j, j2, ncfVar, byteBuffer, i, i2, 1, j3, z7, z8, mauVar)) {
                                    }
                                } catch (IllegalStateException e9) {
                                    e = e9;
                                    z = z5;
                                    r12 = z6 ? 1 : 0;
                                }
                                r12 = 0;
                                byteBuffer = this.U;
                                i = this.T;
                                MediaCodec.BufferInfo bufferInfo222 = this.A;
                                i2 = bufferInfo222.flags;
                                z5 = z4;
                                z6 = r12 == true ? 1 : 0;
                            }
                            while (true) {
                                ncf ncfVar3 = this.n;
                                if (ncfVar3 == null || this.ab == 2 || this.ai) {
                                    break;
                                }
                                if (this.S < 0) {
                                    int iA2 = ncfVar3.a();
                                    this.S = iA2;
                                    if (iA2 < 0) {
                                        break;
                                    }
                                    mix mixVar2 = this.x;
                                    mixVar2.d = ncfVar3.e(iA2);
                                    mixVar2.eP();
                                }
                                z = true;
                                if (this.ab == 1) {
                                    break;
                                }
                                try {
                                    if (this.aa == 1) {
                                        int i13 = 0;
                                        while (true) {
                                            mau mauVar7 = this.J;
                                            mee.f(mauVar7);
                                            if (i13 >= mauVar7.r.size()) {
                                                break;
                                            }
                                            byte[] bArr3 = (byte[]) this.J.r.get(i13);
                                            ByteBuffer byteBuffer5 = this.x.d;
                                            mee.f(byteBuffer5);
                                            byteBuffer5.put(bArr3);
                                            i13++;
                                        }
                                        this.aa = 2;
                                    }
                                    mix mixVar3 = this.x;
                                    ByteBuffer byteBuffer6 = mixVar3.d;
                                    mee.f(byteBuffer6);
                                    int iPosition2 = byteBuffer6.position();
                                    msa msaVarJ2 = j();
                                    z9 = false;
                                    z9 = false;
                                    z9 = false;
                                    z9 = false;
                                    z9 = false;
                                    try {
                                        iC = c(msaVarJ2, mixVar3, 0);
                                    } catch (miw e10) {
                                        ac(e10);
                                        aP(0);
                                        aD();
                                    }
                                    if (iC == -3) {
                                        if (M()) {
                                            this.ah = this.ag;
                                        }
                                    } else if (iC == -5) {
                                        if (this.aa == 2) {
                                            this.x.eP();
                                            this.aa = 1;
                                        }
                                        Y(msaVarJ2);
                                    } else {
                                        mix mixVar4 = this.x;
                                        if (mixVar4.eS()) {
                                            this.ah = this.ag;
                                            if (this.aa == 2) {
                                                mixVar4.eP();
                                                this.aa = 1;
                                            }
                                            this.ai = true;
                                            if (!this.ad) {
                                                aE();
                                            } else if (!this.P) {
                                                this.ae = true;
                                                ncfVar3.n(this.S, 0, 0L, 4);
                                                aG();
                                            }
                                        } else if (!this.ad && !mixVar4.f()) {
                                            mixVar4.eP();
                                            if (this.aa == 2) {
                                                this.aa = 1;
                                            }
                                        } else if (!av(mixVar4)) {
                                            boolean zJ = mixVar4.j();
                                            if (zJ) {
                                                mit mitVar = mixVar4.c;
                                                if (iPosition2 != 0) {
                                                    if (mitVar.d == null) {
                                                        mitVar.d = new int[1];
                                                        mitVar.i.numBytesOfClearData = mitVar.d;
                                                    }
                                                    int[] iArr = mitVar.d;
                                                    iArr[0] = iArr[0] + iPosition2;
                                                }
                                            }
                                            long j9 = mixVar4.f;
                                            if (this.aj) {
                                                ArrayDeque arrayDeque = this.B;
                                                if (arrayDeque.isEmpty()) {
                                                    mfx mfxVar = this.ak.e;
                                                    mau mauVar8 = this.D;
                                                    mee.f(mauVar8);
                                                    mfxVar.e(j9, mauVar8);
                                                } else {
                                                    mfx mfxVar2 = ((ncm) arrayDeque.peekLast()).e;
                                                    mau mauVar9 = this.D;
                                                    mee.f(mauVar9);
                                                    mfxVar2.e(j9, mauVar9);
                                                }
                                                this.aj = false;
                                            }
                                            long jMax2 = Math.max(this.ag, j9);
                                            this.ag = jMax2;
                                            if (M() || mixVar4.g()) {
                                                this.ah = jMax2;
                                            }
                                            mixVar4.i();
                                            if (mixVar4.d()) {
                                                ab(mixVar4);
                                            }
                                            aA();
                                            if (zJ) {
                                                ncfVar3.p(this.S, mixVar4.c, j9);
                                            } else {
                                                int i14 = this.S;
                                                ByteBuffer byteBuffer7 = mixVar4.d;
                                                mee.f(byteBuffer7);
                                                ncfVar3.n(i14, byteBuffer7.limit(), j9, 0);
                                            }
                                            aG();
                                            this.ad = true;
                                            this.aa = 0;
                                            this.t.c++;
                                        }
                                    }
                                } catch (IllegalStateException e11) {
                                    e = e11;
                                    r12 = 0;
                                    z2 = e instanceof MediaCodec.CodecException;
                                    if (!z2) {
                                    }
                                    ac(e);
                                    if (z2) {
                                    }
                                    if (z3) {
                                    }
                                    nch nchVarAn22222 = an(e, this.p);
                                    throw i(nchVarAn22222, this.D, z3, nchVarAn22222.a != 1101 ? 4006 : 4003);
                                }
                            }
                            Trace.endSection();
                            r12 = z9;
                        } else {
                            r12 = 0;
                            z = true;
                            this.t.d += eN(j);
                            aP(1);
                        }
                        this.t.a();
                        return;
                    } catch (IllegalStateException e12) {
                        e = e12;
                    }
                } catch (IllegalStateException e13) {
                    e = e13;
                    r12 = 0;
                }
                z2 = e instanceof MediaCodec.CodecException;
                if (!z2) {
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    if (stackTrace.length <= 0 || !stackTrace[r12].getClassName().equals("android.media.MediaCodec")) {
                        throw e;
                    }
                }
                ac(e);
                z3 = (z2 || !((MediaCodec.CodecException) e).isRecoverable()) ? r12 : z;
                if (z3) {
                    aq();
                }
                nch nchVarAn222222 = an(e, this.p);
                throw i(nchVarAn222222, this.D, z3, nchVarAn222222.a != 1101 ? 4006 : 4003);
            }
        } catch (MediaCodec.CryptoException e14) {
            throw h(e14, this.D, mgb.k(e14.getErrorCode()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public boolean T() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public boolean U() {
        boolean zD;
        if (this.D == null) {
            return false;
        }
        if (M()) {
            zD = this.g;
        } else {
            ngc ngcVar = this.d;
            mee.f(ngcVar);
            zD = ngcVar.d();
        }
        if (zD || aM()) {
            return true;
        }
        if (this.R == -9223372036854775807L) {
            return false;
        }
        eO();
        return SystemClock.elapsedRealtime() < this.R;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtk
    public final int V(mau mauVar) throws mpn {
        try {
            return W(this.k, mauVar);
        } catch (ncv e) {
            throw h(e, mauVar, 4002);
        }
    }

    protected abstract int W(ncp ncpVar, mau mauVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected mpe X(nci nciVar, mau mauVar, mau mauVar2) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b9, code lost:
    
        if (r3.o(r2) != false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected mpe Y(msa msaVar) {
        mir mirVarB;
        mir mirVarB2;
        this.aj = true;
        mau mauVar = msaVar.b;
        mee.f(mauVar);
        String str = mauVar.o;
        if (str == null) {
            throw h(new IllegalArgumentException("Sample MIME type is null."), mauVar, 4005);
        }
        if (Objects.equals(str, "video/av01") && !mauVar.r.isEmpty()) {
            mat matVar = new mat(mauVar);
            matVar.p = null;
            mauVar = new mau(matVar);
        }
        mau mauVar2 = mauVar;
        aK(msaVar.a);
        this.D = mauVar2;
        if (this.q) {
            this.Y = true;
            return null;
        }
        ncf ncfVar = this.n;
        if (ncfVar == null) {
            this.M = null;
            ao();
            return null;
        }
        nci nciVar = this.p;
        mee.f(nciVar);
        mau mauVar3 = this.J;
        mee.f(mauVar3);
        nad nadVar = this.F;
        nad nadVar2 = this.G;
        if (nadVar != nadVar2) {
            if (nadVar2 != null && nadVar != null && (mirVarB = nadVar2.b()) != null && (mirVarB2 = nadVar.b()) != null && mirVarB.getClass().equals(mirVarB2.getClass()) && nadVar2.d().equals(nadVar.d())) {
                UUID uuid = maf.e;
                if (!uuid.equals(nadVar.d()) && !uuid.equals(nadVar2.d())) {
                    if (!nciVar.f) {
                        if (nadVar2.a() != 2) {
                            if (nadVar2.a() == 3 || nadVar2.a() == 4) {
                                String str2 = mauVar2.o;
                                mee.f(str2);
                            }
                        }
                    }
                }
            }
            aC();
            return new mpe(nciVar.a, mauVar3, mauVar2, 0, 128);
        }
        int i = 0;
        boolean z = this.G != this.F;
        mee.c(true);
        mpe mpeVarX = X(nciVar, mauVar3, mauVar2);
        int i2 = mpeVarX.d;
        if (i2 == 0) {
            aC();
        } else if (i2 != 1) {
            if (i2 != 2) {
                if (aQ(mauVar2)) {
                    this.J = mauVar2;
                    if (z) {
                        aR();
                    }
                } else {
                    i = 16;
                }
            } else if (aQ(mauVar2)) {
                this.Z = true;
                this.aa = 1;
                this.J = mauVar2;
                if (z) {
                    aR();
                }
            }
        } else if (aQ(mauVar2)) {
            this.J = mauVar2;
            if (z) {
                aR();
            } else if (this.ad) {
                this.ab = 1;
                this.ac = 1;
            }
        }
        return (i2 == 0 || (this.n == ncfVar && this.ac != 3)) ? mpeVarX : new mpe(nciVar.a, mauVar3, mauVar2, 0, i);
    }

    protected abstract ncd Z(nci nciVar, mau mauVar, MediaCrypto mediaCrypto, float f);

    protected abstract List aa(ncp ncpVar, mau mauVar, boolean z);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ab(mix mixVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ac(Exception exc) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ad(String str) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ae(mau mauVar, MediaFormat mediaFormat) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ag() {
        throw null;
    }

    protected abstract boolean ah(long j, long j2, ncf ncfVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mau mauVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean ai(mau mauVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected float aj(float f, mau[] mauVarArr) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ak(String str, long j, long j2) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final long al() {
        return this.ak.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final long am() {
        return this.ak.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected nch an(Throwable th, nci nciVar) {
        return new nch(th, nciVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x028b */
    /* JADX DEBUG: Multi-variable search result rejected for r0v56, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v57, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v61, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v65, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v70, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v74, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: nbs */
    /* JADX DEBUG: Multi-variable search result rejected for r12v11, resolved type: nbs */
    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: nbs */
    /* JADX DEBUG: Multi-variable search result rejected for r12v16, resolved type: nbs */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: java.util.ArrayDeque */
    /* JADX DEBUG: Multi-variable search result rejected for r2v30, resolved type: android.media.MediaCrypto */
    /* JADX DEBUG: Multi-variable search result rejected for r2v31, resolved type: android.media.MediaCrypto */
    /* JADX DEBUG: Multi-variable search result rejected for r2v38, resolved type: android.media.MediaCrypto */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v12, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r8v16, resolved type: boolean */
    /* JADX WARN: Can't wrap try/catch for region: R(13:306|72|(1:74)|298|79|80|(9:(18:295|83|(24:331|85|(0)|174|310|175|176|(2:302|178)|182|183|(1:188)(1:187)|189|(1:212)(1:204)|213|(1:215)|216|217|316|218|219|328|220|221|351)|163|333|164|339|165|(1:172)(1:171)|173|174|310|175|176|(0)|182|183|(4:185|188|189|(19:191|193|195|197|199|201|205|212|213|(0)|216|217|316|218|219|328|220|221|351)(13:205|212|213|(0)|216|217|316|218|219|328|220|221|351))(0))|337|94|95|308|96|320|97|(27:318|99|(1:107)(1:104)|108|109|322|110|111|342|112|(1:114)(1:115)|116|117|314|118|(1:120)|121|(1:125)|126|174|310|175|176|(0)|182|183|(0)(0))(0))|90|326|91|300|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02b2, code lost:
    
        r27 = r8;
        r25 = r10;
        r24 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02bf, code lost:
    
        r27 = r8;
        r24 = r12;
        r26 = r13;
        r28 = r14;
        r12 = 0;
        r25 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d2 A[Catch: all -> 0x0417, TryCatch #28 {all -> 0x0417, blocks: (B:164:0x02ec, B:165:0x02fe, B:167:0x0305, B:169:0x0309, B:173:0x0314, B:174:0x032e, B:118:0x0234, B:120:0x0252, B:121:0x0270, B:123:0x027f, B:125:0x0283, B:126:0x0286, B:155:0x02ce, B:157:0x02d5, B:156:0x02d2), top: B:333:0x02ec }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x036d A[Catch: Exception -> 0x035a, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x035a, blocks: (B:178:0x0344, B:185:0x036d, B:191:0x0381, B:193:0x0389, B:195:0x0391, B:197:0x0399, B:199:0x03a1, B:201:0x03a9, B:215:0x03da, B:207:0x03be, B:209:0x03c8), top: B:302:0x0344 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03da A[Catch: Exception -> 0x035a, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x035a, blocks: (B:178:0x0344, B:185:0x036d, B:191:0x0381, B:193:0x0389, B:195:0x0391, B:197:0x0399, B:199:0x03a1, B:201:0x03a9, B:215:0x03da, B:207:0x03be, B:209:0x03c8), top: B:302:0x0344 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x047e A[Catch: ncl -> 0x04f4, TryCatch #5 {ncl -> 0x04f4, blocks: (B:262:0x045d, B:264:0x047e, B:266:0x048a, B:268:0x049a, B:270:0x04ba, B:274:0x04d0, B:275:0x04d2, B:269:0x049d, B:276:0x04d3, B:284:0x04ea, B:285:0x04f3), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x049a A[Catch: ncl -> 0x04f4, TryCatch #5 {ncl -> 0x04f4, blocks: (B:262:0x045d, B:264:0x047e, B:266:0x048a, B:268:0x049a, B:270:0x04ba, B:274:0x04d0, B:275:0x04d2, B:269:0x049d, B:276:0x04d3, B:284:0x04ea, B:285:0x04f3), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x049d A[Catch: ncl -> 0x04f4, TryCatch #5 {ncl -> 0x04f4, blocks: (B:262:0x045d, B:264:0x047e, B:266:0x048a, B:268:0x049a, B:270:0x04ba, B:274:0x04d0, B:275:0x04d2, B:269:0x049d, B:276:0x04d3, B:284:0x04ea, B:285:0x04f3), top: B:297:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa A[Catch: ncl -> 0x04f6, TryCatch #26 {ncl -> 0x04f6, blocks: (B:27:0x005c, B:29:0x0061, B:31:0x0068, B:33:0x0071, B:37:0x0081, B:40:0x008e, B:43:0x00a1, B:45:0x00ab, B:46:0x00cd, B:48:0x00da, B:49:0x00e5, B:54:0x00f2, B:56:0x00fa, B:57:0x00ff, B:59:0x0103, B:52:0x00e9, B:53:0x00f1), top: B:330:0x005c, inners: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void ao() throws Throwable {
        mau mauVar;
        boolean z;
        ArrayDeque arrayDeque;
        mau mauVar2;
        boolean z2;
        int i;
        boolean z3;
        MediaCrypto mediaCrypto;
        mau mauVar3;
        nci nciVar;
        Exception exc;
        ncl nclVar;
        mau mauVar4;
        ArrayDeque arrayDeque2;
        nce nceVar;
        MediaCodec mediaCodecCreateByCodecName;
        nci nciVar2;
        ncz nczVar;
        long jElapsedRealtime;
        nci nciVar3;
        nbs nbsVar;
        MediaCodec mediaCodec;
        MediaCodec mediaCodecCreateByCodecName2;
        Surface surface;
        int i2;
        MediaFormat mediaFormat;
        MediaCrypto mediaCrypto2;
        nby nbyVar;
        MediaCodec mediaCodec2;
        ncc nccVar;
        MediaCrypto mediaCrypto3;
        if (this.n != null || this.q || (mauVar = this.D) == null) {
            return;
        }
        boolean z4 = true;
        if (au(mauVar)) {
            aB();
            String str = mauVar.o;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.z.k(32);
            } else {
                this.z.k(1);
            }
            this.q = true;
            return;
        }
        aI(this.G);
        Object obj = null;
        if (this.F != null && !aN()) {
            mediaCrypto3 = obj;
            break;
        }
        try {
            nad nadVar = this.F;
            int i3 = 0;
            if (nadVar == null || !(nadVar.a() == 3 || this.F.a() == 4)) {
                z = false;
                MediaCrypto mediaCrypto4 = this.H;
                mau mauVar5 = this.D;
                mee.f(mauVar5);
                String str2 = "MediaCodecRenderer";
                if (this.M == null) {
                    try {
                        mau mauVar6 = this.D;
                        mee.f(mauVar6);
                        ncp ncpVar = this.k;
                        List listAa = aa(ncpVar, mauVar6, z);
                        if (listAa.isEmpty() && z) {
                            listAa = aa(ncpVar, mauVar6, false);
                            if (!listAa.isEmpty()) {
                                mff.f("MediaCodecRenderer", "Drm session requires secure decoder for " + mauVar6.o + ", but no secure decoder available. Trying to proceed with " + listAa.toString() + ".");
                            }
                        }
                        this.M = new ArrayDeque();
                        if (!listAa.isEmpty()) {
                            this.M.add((nci) listAa.get(0));
                        }
                        this.N = null;
                    } catch (ncv e) {
                        throw new ncl(mauVar5, e, z, -49998);
                    }
                }
                try {
                    if (!this.M.isEmpty()) {
                        throw new ncl(mauVar5, null, z, -49999);
                    }
                    ArrayDeque arrayDeque3 = this.M;
                    mee.f(arrayDeque3);
                    while (this.n == null) {
                        nci nciVar4 = (nci) arrayDeque3.peekFirst();
                        mee.f(nciVar4);
                        az(mauVar5);
                        if (!aw(nciVar4)) {
                            mediaCrypto3 = obj;
                            break;
                        }
                        try {
                            mauVar4 = this.D;
                            mee.f(mauVar4);
                            arrayDeque2 = arrayDeque3;
                        } catch (Exception e2) {
                            e = e2;
                            arrayDeque = arrayDeque3;
                        }
                        try {
                            String str3 = nciVar4.a;
                            float fAj = aj(this.I, O());
                            if (fAj <= this.l) {
                                fAj = -1.0f;
                            }
                            eO();
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            ncd ncdVarZ = Z(nciVar4, mauVar4, mediaCrypto4, fAj);
                            i = i3;
                            try {
                                if (Build.VERSION.SDK_INT >= 31) {
                                    try {
                                        LogSessionId logSessionIdA = m().a();
                                        if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                            ncdVarZ.b.setString("log-session-id", logSessionIdA.getStringId());
                                        }
                                        try {
                                            Trace.beginSection(a.v(str3, "createCodec:"));
                                            nceVar = this.j;
                                            arrayDeque = arrayDeque2;
                                        } catch (Throwable th) {
                                            th = th;
                                            nciVar = nciVar4;
                                            arrayDeque = arrayDeque2;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (Build.VERSION.SDK_INT < 31) {
                                                            try {
                                                                Context context = ((nca) nceVar).a;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (context != null) {
                                                                                    try {
                                                                                        if (Build.VERSION.SDK_INT < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")) {
                                                                                        }
                                                                                        this.n = nczVar;
                                                                                        nczVar.q();
                                                                                        Trace.endSection();
                                                                                        eO();
                                                                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                                        if (!nciVar4.e(mauVar4)) {
                                                                                            try {
                                                                                                Object[] objArr = new Object[2];
                                                                                                objArr[i] = mau.c(mauVar4);
                                                                                                objArr[1] = str3;
                                                                                                mff.f(str2, mgb.I("Format exceeds selected codec's capabilities [%s, %s]", objArr));
                                                                                            } catch (Exception e3) {
                                                                                                exc = e3;
                                                                                                nciVar = nciVar4;
                                                                                                z2 = true;
                                                                                                String str4 = nciVar.a;
                                                                                                mff.g(str2, "Failed to initialize decoder: ".concat(str4), exc);
                                                                                                arrayDeque.removeFirst();
                                                                                                mau mauVar7 = mauVar3;
                                                                                                String str5 = str2;
                                                                                                boolean z5 = z3;
                                                                                                ncl nclVar2 = new ncl(a.G(str4, mauVar7, "Decoder init failed: ", ", "), exc, mauVar7.o, z5, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                                                                                ac(nclVar2);
                                                                                                nclVar = this.N;
                                                                                                if (nclVar == null) {
                                                                                                    this.N = nclVar2;
                                                                                                } else {
                                                                                                    this.N = new ncl(nclVar.getMessage(), nclVar.getCause(), nclVar.a, nclVar.b, nclVar.c, nclVar.d);
                                                                                                }
                                                                                                if (arrayDeque.isEmpty()) {
                                                                                                    throw this.N;
                                                                                                }
                                                                                                str2 = str5;
                                                                                                mauVar5 = mauVar7;
                                                                                                z = z5;
                                                                                                i3 = i;
                                                                                                z4 = z2;
                                                                                                arrayDeque3 = arrayDeque;
                                                                                                mediaCrypto4 = mediaCrypto;
                                                                                                mauVar = mauVar2;
                                                                                                obj = null;
                                                                                            }
                                                                                        }
                                                                                        this.p = nciVar4;
                                                                                        this.L = fAj;
                                                                                        this.J = mauVar4;
                                                                                        this.O = (Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str3)) ? 1 : i;
                                                                                        String str6 = nciVar4.a;
                                                                                        this.P = ((Build.VERSION.SDK_INT <= 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str6) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str6) || "OMX.bcm.vdec.avc.tunnel".equals(str6) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str6) || "OMX.bcm.vdec.hevc.tunnel".equals(str6) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str6))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nciVar4.f)) ? i : 1;
                                                                                        mee.f(this.n);
                                                                                        if (this.c == 2) {
                                                                                            eO();
                                                                                            this.R = SystemClock.elapsedRealtime() + 1000;
                                                                                        }
                                                                                        z2 = true;
                                                                                        try {
                                                                                            this.t.a++;
                                                                                            nciVar = nciVar4;
                                                                                        } catch (Exception e4) {
                                                                                            e = e4;
                                                                                            nciVar = nciVar4;
                                                                                            exc = e;
                                                                                            String str42 = nciVar.a;
                                                                                            mff.g(str2, "Failed to initialize decoder: ".concat(str42), exc);
                                                                                            arrayDeque.removeFirst();
                                                                                            mau mauVar72 = mauVar3;
                                                                                            String str52 = str2;
                                                                                            boolean z52 = z3;
                                                                                            ncl nclVar22 = new ncl(a.G(str42, mauVar72, "Decoder init failed: ", ", "), exc, mauVar72.o, z52, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                                                                            ac(nclVar22);
                                                                                            nclVar = this.N;
                                                                                            if (nclVar == null) {
                                                                                            }
                                                                                            if (arrayDeque.isEmpty()) {
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            ak(str3, jElapsedRealtime, jElapsedRealtime - jElapsedRealtime2);
                                                                                            i3 = i;
                                                                                            z4 = true;
                                                                                            arrayDeque3 = arrayDeque;
                                                                                            z = z3;
                                                                                            mediaCrypto4 = mediaCrypto;
                                                                                            mauVar = mauVar2;
                                                                                            mauVar5 = mauVar3;
                                                                                        } catch (Exception e5) {
                                                                                            e = e5;
                                                                                            exc = e;
                                                                                            String str422 = nciVar.a;
                                                                                            mff.g(str2, "Failed to initialize decoder: ".concat(str422), exc);
                                                                                            arrayDeque.removeFirst();
                                                                                            mau mauVar722 = mauVar3;
                                                                                            String str522 = str2;
                                                                                            boolean z522 = z3;
                                                                                            ncl nclVar222 = new ncl(a.G(str422, mauVar722, "Decoder init failed: ", ", "), exc, mauVar722.o, z522, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                                                                            ac(nclVar222);
                                                                                            nclVar = this.N;
                                                                                            if (nclVar == null) {
                                                                                            }
                                                                                            if (arrayDeque.isEmpty()) {
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th2) {
                                                                                        th = th2;
                                                                                        mauVar2 = mauVar;
                                                                                        z3 = z;
                                                                                        mediaCrypto = mediaCrypto4;
                                                                                        mauVar3 = mauVar5;
                                                                                        nciVar = nciVar4;
                                                                                        z2 = true;
                                                                                        Trace.endSection();
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                Trace.endSection();
                                                                                eO();
                                                                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                                if (!nciVar4.e(mauVar4)) {
                                                                                }
                                                                                this.p = nciVar4;
                                                                                this.L = fAj;
                                                                                this.J = mauVar4;
                                                                                if (Build.VERSION.SDK_INT == 29) {
                                                                                    this.O = (Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str3)) ? 1 : i;
                                                                                    String str62 = nciVar4.a;
                                                                                    if (Build.VERSION.SDK_INT <= 29) {
                                                                                        this.P = ((Build.VERSION.SDK_INT <= 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str62) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str62) || "OMX.bcm.vdec.avc.tunnel".equals(str62) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str62) || "OMX.bcm.vdec.hevc.tunnel".equals(str62) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str62))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nciVar4.f)) ? i : 1;
                                                                                        mee.f(this.n);
                                                                                        if (this.c == 2) {
                                                                                        }
                                                                                        z2 = true;
                                                                                        this.t.a++;
                                                                                        nciVar = nciVar4;
                                                                                        ak(str3, jElapsedRealtime, jElapsedRealtime - jElapsedRealtime2);
                                                                                        i3 = i;
                                                                                        z4 = true;
                                                                                        arrayDeque3 = arrayDeque;
                                                                                        z = z3;
                                                                                        mediaCrypto4 = mediaCrypto;
                                                                                        mauVar = mauVar2;
                                                                                        mauVar5 = mauVar3;
                                                                                    } else {
                                                                                        this.P = ((Build.VERSION.SDK_INT <= 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str62) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str62) || "OMX.bcm.vdec.avc.tunnel".equals(str62) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str62) || "OMX.bcm.vdec.hevc.tunnel".equals(str62) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str62))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nciVar4.f)) ? i : 1;
                                                                                        mee.f(this.n);
                                                                                        if (this.c == 2) {
                                                                                        }
                                                                                        z2 = true;
                                                                                        this.t.a++;
                                                                                        nciVar = nciVar4;
                                                                                        ak(str3, jElapsedRealtime, jElapsedRealtime - jElapsedRealtime2);
                                                                                        i3 = i;
                                                                                        z4 = true;
                                                                                        arrayDeque3 = arrayDeque;
                                                                                        z = z3;
                                                                                        mediaCrypto4 = mediaCrypto;
                                                                                        mauVar = mauVar2;
                                                                                        mauVar5 = mauVar3;
                                                                                    }
                                                                                }
                                                                            } catch (Exception e6) {
                                                                                e = e6;
                                                                                nciVar = nciVar4;
                                                                                z2 = true;
                                                                                exc = e;
                                                                                String str4222 = nciVar.a;
                                                                                mff.g(str2, "Failed to initialize decoder: ".concat(str4222), exc);
                                                                                arrayDeque.removeFirst();
                                                                                mau mauVar7222 = mauVar3;
                                                                                String str5222 = str2;
                                                                                boolean z5222 = z3;
                                                                                ncl nclVar2222 = new ncl(a.G(str4222, mauVar7222, "Decoder init failed: ", ", "), exc, mauVar7222.o, z5222, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                                                                ac(nclVar2222);
                                                                                nclVar = this.N;
                                                                                if (nclVar == null) {
                                                                                }
                                                                                if (arrayDeque.isEmpty()) {
                                                                                }
                                                                            }
                                                                            Trace.beginSection("configureCodec");
                                                                            Surface surface2 = ncdVarZ.d;
                                                                            mediaCodecCreateByCodecName.configure(ncdVarZ.b, surface2, ncdVarZ.e, (surface2 == null && nciVar2.h && Build.VERSION.SDK_INT >= 35) ? 8 : i);
                                                                            Trace.endSection();
                                                                            Trace.beginSection("startCodec");
                                                                            mediaCodecCreateByCodecName.start();
                                                                            Trace.endSection();
                                                                            nczVar = new ncz(mediaCodecCreateByCodecName, ncdVarZ.f);
                                                                            this.n = nczVar;
                                                                            nczVar.q();
                                                                        } catch (IOException | RuntimeException e7) {
                                                                            e = e7;
                                                                            nciVar = nciVar4;
                                                                            z2 = true;
                                                                            if (mediaCodecCreateByCodecName != null) {
                                                                                try {
                                                                                    mediaCodecCreateByCodecName.release();
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    Trace.endSection();
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            throw e;
                                                                        }
                                                                        nciVar2 = ncdVarZ.a;
                                                                        String str7 = nciVar2.a;
                                                                        Trace.beginSection("createCodec:".concat(str7));
                                                                        mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str7);
                                                                        Trace.endSection();
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        nciVar = nciVar4;
                                                                        z2 = true;
                                                                        Trace.endSection();
                                                                        throw th;
                                                                    }
                                                                } catch (IOException | RuntimeException e8) {
                                                                    e = e8;
                                                                    nciVar = nciVar4;
                                                                    z2 = true;
                                                                    mediaCodecCreateByCodecName = null;
                                                                }
                                                                mauVar2 = mauVar;
                                                                z3 = z;
                                                                mediaCrypto = mediaCrypto4;
                                                                mauVar3 = mauVar5;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                nciVar = nciVar4;
                                                                mauVar2 = mauVar;
                                                                z3 = z;
                                                                mediaCrypto = mediaCrypto4;
                                                                mauVar3 = mauVar5;
                                                                z2 = true;
                                                                Trace.endSection();
                                                                throw th;
                                                            }
                                                        }
                                                        Trace.endSection();
                                                        surface = ncdVarZ.d;
                                                        if (surface != null) {
                                                            try {
                                                                i2 = (!nciVar3.h || Build.VERSION.SDK_INT < 35) ? i : 8;
                                                                mediaFormat = ncdVarZ.b;
                                                                mediaCrypto2 = ncdVarZ.e;
                                                                nbyVar = nbsVar.b;
                                                                mediaCodec = mediaCodecCreateByCodecName2;
                                                                try {
                                                                    mediaCodec2 = nbsVar.a;
                                                                    mauVar2 = mauVar;
                                                                } catch (Exception e9) {
                                                                    e = e9;
                                                                    mauVar2 = mauVar;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                nciVar = nciVar4;
                                                                mauVar2 = mauVar;
                                                                mauVar3 = mauVar5;
                                                                z2 = true;
                                                                Trace.endSection();
                                                                throw th;
                                                            }
                                                            try {
                                                                mee.c(nbyVar.c == null ? 1 : i);
                                                                HandlerThread handlerThread = nbyVar.b;
                                                                handlerThread.start();
                                                                mauVar3 = mauVar5;
                                                                try {
                                                                    Handler handler = new Handler(handlerThread.getLooper());
                                                                    mediaCodec2.setCallback(nbyVar, handler);
                                                                    nbyVar.c = handler;
                                                                    Trace.beginSection("configureCodec");
                                                                    mediaCodec2.configure(mediaFormat, surface, mediaCrypto2, i2);
                                                                    Trace.endSection();
                                                                    ncg ncgVar = nbsVar.c;
                                                                    if (!((nbw) ncgVar).h) {
                                                                        HandlerThread handlerThread2 = ((nbw) ncgVar).d;
                                                                        handlerThread2.start();
                                                                        ((nbw) ncgVar).e = new nbu((nbw) ncgVar, handlerThread2.getLooper());
                                                                        ((nbw) ncgVar).h = true;
                                                                    }
                                                                    Trace.beginSection("startCodec");
                                                                    mediaCodec2.start();
                                                                    Trace.endSection();
                                                                    if (Build.VERSION.SDK_INT >= 35 && (nccVar = nbsVar.d) != null) {
                                                                        nccVar.a(mediaCodec2);
                                                                    }
                                                                    nbsVar.e = 1;
                                                                    nczVar = nbsVar;
                                                                    this.n = nczVar;
                                                                    nczVar.q();
                                                                    Trace.endSection();
                                                                    eO();
                                                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                    if (!nciVar4.e(mauVar4)) {
                                                                    }
                                                                    this.p = nciVar4;
                                                                    this.L = fAj;
                                                                    this.J = mauVar4;
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    if (nbsVar == 0) {
                                                                    }
                                                                    throw e;
                                                                }
                                                            } catch (Exception e11) {
                                                                e = e11;
                                                                mauVar3 = mauVar5;
                                                                if (nbsVar == 0) {
                                                                }
                                                                throw e;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                mauVar3 = mauVar5;
                                                                nciVar = nciVar4;
                                                                z2 = true;
                                                                Trace.endSection();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        mauVar2 = mauVar;
                                                        mediaCodec = mediaCodecCreateByCodecName2;
                                                    }
                                                    nbsVar = new nbs(mediaCodecCreateByCodecName2, (HandlerThread) nbrVar.a.get(), new nbw(mediaCodecCreateByCodecName2, (HandlerThread) nbrVar.b.get()), ncdVarZ.f);
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    mauVar2 = mauVar;
                                                    mediaCodec = mediaCodecCreateByCodecName2;
                                                    mauVar3 = mauVar5;
                                                    nbsVar = 0;
                                                    if (nbsVar == 0) {
                                                        nbsVar.i();
                                                    } else if (mediaCodec != null) {
                                                        mediaCodec.release();
                                                    }
                                                    throw e;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                mauVar2 = mauVar;
                                            }
                                            mediaCrypto = mediaCrypto4;
                                        } catch (Exception e14) {
                                            e = e14;
                                            mauVar2 = mauVar;
                                            mediaCodec = mediaCodecCreateByCodecName2;
                                            mediaCrypto = mediaCrypto4;
                                            mauVar3 = mauVar5;
                                            nbsVar = 0;
                                            if (nbsVar == 0) {
                                            }
                                            throw e;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            mauVar2 = mauVar;
                                            mediaCrypto = mediaCrypto4;
                                            mauVar3 = mauVar5;
                                            nciVar = nciVar4;
                                            z2 = true;
                                            Trace.endSection();
                                            throw th;
                                        }
                                        int iB = mbw.b(ncdVarZ.c.o);
                                        mff.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(mgb.N(iB)));
                                        nbr nbrVar = new nbr(iB);
                                        nciVar3 = ncdVarZ.a;
                                        String str8 = nciVar3.a;
                                        Trace.beginSection(a.v(str8, "createCodec:"));
                                        mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(str8);
                                        z3 = z;
                                    } catch (Exception e15) {
                                        e = e15;
                                        nciVar = nciVar4;
                                        arrayDeque = arrayDeque2;
                                        mauVar2 = mauVar;
                                        z3 = z;
                                        mediaCrypto = mediaCrypto4;
                                        mauVar3 = mauVar5;
                                        z2 = true;
                                        exc = e;
                                        String str42222 = nciVar.a;
                                        mff.g(str2, "Failed to initialize decoder: ".concat(str42222), exc);
                                        arrayDeque.removeFirst();
                                        mau mauVar72222 = mauVar3;
                                        String str52222 = str2;
                                        boolean z52222 = z3;
                                        ncl nclVar22222 = new ncl(a.G(str42222, mauVar72222, "Decoder init failed: ", ", "), exc, mauVar72222.o, z52222, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                        ac(nclVar22222);
                                        nclVar = this.N;
                                        if (nclVar == null) {
                                        }
                                        if (arrayDeque.isEmpty()) {
                                        }
                                    }
                                } else {
                                    Trace.beginSection(a.v(str3, "createCodec:"));
                                    nceVar = this.j;
                                    arrayDeque = arrayDeque2;
                                    if (Build.VERSION.SDK_INT < 31) {
                                    }
                                    int iB2 = mbw.b(ncdVarZ.c.o);
                                    mff.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(mgb.N(iB2)));
                                    nbr nbrVar2 = new nbr(iB2);
                                    nciVar3 = ncdVarZ.a;
                                    String str82 = nciVar3.a;
                                    Trace.beginSection(a.v(str82, "createCodec:"));
                                    mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(str82);
                                    z3 = z;
                                    mediaCrypto = mediaCrypto4;
                                    nbsVar = new nbs(mediaCodecCreateByCodecName2, (HandlerThread) nbrVar2.a.get(), new nbw(mediaCodecCreateByCodecName2, (HandlerThread) nbrVar2.b.get()), ncdVarZ.f);
                                    Trace.endSection();
                                    surface = ncdVarZ.d;
                                    if (surface != null) {
                                    }
                                }
                            } catch (Exception e16) {
                                e = e16;
                                arrayDeque = arrayDeque2;
                                mauVar2 = mauVar;
                                z2 = z4;
                                z3 = z;
                                mediaCrypto = mediaCrypto4;
                                mauVar3 = mauVar5;
                                nciVar = nciVar4;
                                exc = e;
                                String str422222 = nciVar.a;
                                mff.g(str2, "Failed to initialize decoder: ".concat(str422222), exc);
                                arrayDeque.removeFirst();
                                mau mauVar722222 = mauVar3;
                                String str522222 = str2;
                                boolean z522222 = z3;
                                ncl nclVar222222 = new ncl(a.G(str422222, mauVar722222, "Decoder init failed: ", ", "), exc, mauVar722222.o, z522222, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                                ac(nclVar222222);
                                nclVar = this.N;
                                if (nclVar == null) {
                                }
                                if (arrayDeque.isEmpty()) {
                                }
                            }
                        } catch (Exception e17) {
                            e = e17;
                            arrayDeque = arrayDeque2;
                            mauVar2 = mauVar;
                            z2 = z4;
                            i = i3;
                            z3 = z;
                            mediaCrypto = mediaCrypto4;
                            mauVar3 = mauVar5;
                            nciVar = nciVar4;
                            exc = e;
                            String str4222222 = nciVar.a;
                            mff.g(str2, "Failed to initialize decoder: ".concat(str4222222), exc);
                            arrayDeque.removeFirst();
                            mau mauVar7222222 = mauVar3;
                            String str5222222 = str2;
                            boolean z5222222 = z3;
                            ncl nclVar2222222 = new ncl(a.G(str4222222, mauVar7222222, "Decoder init failed: ", ", "), exc, mauVar7222222.o, z5222222, nciVar, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
                            ac(nclVar2222222);
                            nclVar = this.N;
                            if (nclVar == null) {
                            }
                            if (arrayDeque.isEmpty()) {
                            }
                        }
                        obj = null;
                    }
                    ArrayDeque arrayDeque4 = obj;
                    this.M = arrayDeque4;
                    mediaCrypto3 = arrayDeque4;
                } catch (ncl e18) {
                    e = e18;
                    throw h(e, mauVar, 4001);
                }
            } else {
                nad nadVar2 = this.F;
                String str9 = mauVar.o;
                mee.g(str9);
                if (nadVar2.o(str9)) {
                    z = true;
                }
                MediaCrypto mediaCrypto42 = this.H;
                mau mauVar52 = this.D;
                mee.f(mauVar52);
                String str22 = "MediaCodecRenderer";
                if (this.M == null) {
                }
                if (!this.M.isEmpty()) {
                }
            }
        } catch (ncl e19) {
            e = e19;
            throw h(e, mauVar, 4001);
        }
        MediaCrypto mediaCrypto5 = this.H;
        if (mediaCrypto5 == null || this.n != null) {
            return;
        }
        mediaCrypto5.release();
        this.H = mediaCrypto3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ap(long j) {
        this.al = j;
        while (true) {
            ArrayDeque arrayDeque = this.B;
            if (arrayDeque.isEmpty() || j < ((ncm) arrayDeque.peek()).b) {
                return;
            }
            ncm ncmVar = (ncm) arrayDeque.poll();
            mee.f(ncmVar);
            aJ(ncmVar);
            af();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    protected final void aq() {
        try {
            ncf ncfVar = this.n;
            if (ncfVar != null) {
                ncfVar.i();
                this.t.b++;
                nci nciVar = this.p;
                mee.f(nciVar);
                ad(nciVar.a);
            }
            this.n = null;
            MediaCrypto mediaCrypto = this.H;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        } catch (Throwable th) {
            this.n = null;
            MediaCrypto mediaCrypto2 = this.H;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        } finally {
            this.H = null;
            aI(null);
            as();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void ar() {
        aG();
        aH();
        this.R = -9223372036854775807L;
        this.ae = false;
        this.Q = -9223372036854775807L;
        this.ad = false;
        this.V = false;
        this.W = false;
        this.ag = -9223372036854775807L;
        this.ah = -9223372036854775807L;
        this.al = -9223372036854775807L;
        this.ab = 0;
        this.ac = 0;
        this.aa = this.Z ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void as() {
        ar();
        this.s = null;
        this.M = null;
        this.p = null;
        this.J = null;
        this.o = null;
        this.K = false;
        this.af = false;
        this.L = -1.0f;
        this.O = false;
        this.P = false;
        this.Z = false;
        this.aa = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean at() throws MediaCryptoException {
        if (this.n == null) {
            return false;
        }
        int i = this.ac;
        if (i == 3 || (this.O && !this.af)) {
            aq();
            return true;
        }
        if (i == 2) {
            mee.c(true);
            try {
                aL();
            } catch (mpn e) {
                mff.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                aq();
                return true;
            }
        }
        aD();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean au(mau mauVar) {
        return this.G == null && ai(mauVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean av(mix mixVar) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean aw(nci nciVar) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void ay() throws Throwable {
        if (at()) {
            ao();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc, defpackage.mtk
    public final int e() {
        return 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc, defpackage.mtd
    public void r(int i, Object obj) {
        if (i == 11) {
            mrs mrsVar = (mrs) obj;
            mee.f(mrsVar);
            this.v = mrsVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected void u() throws MediaCryptoException {
        this.D = null;
        aJ(ncm.a);
        this.B.clear();
        at();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected void v(boolean z, boolean z2) {
        this.t = new mpd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected void w(long j, boolean z) {
        this.ai = false;
        this.r = false;
        if (this.q) {
            this.z.eP();
            this.y.eP();
            this.X = false;
            this.C.a();
        } else {
            ay();
        }
        mfx mfxVar = this.ak.e;
        if (mfxVar.a() > 0) {
            this.aj = true;
        }
        mfxVar.f();
        this.B.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected void y() {
        try {
            aB();
            aq();
        } finally {
            aK(null);
        }
    }

    protected void aA() {
    }

    protected void af() {
    }

    protected void az(mau mauVar) {
    }
}
