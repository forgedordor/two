package defpackage;

import android.view.KeyEvent;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class dkd extends jbi implements jfv, iql, jfy, jgg, jbd, jew {
    public static final djr a = new djr();
    private ebk F;
    public boolean b;
    public fdae c;
    public dnk d;
    public ith e;
    public ebm f;
    public ebh g;
    public final cun h;
    public ebk i;
    private dnk j;
    private boolean k;
    private String l;
    private jrw m;
    private final dmm n;
    private jbf o;
    private long p;
    private boolean q;
    private final Object r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkd(ebk ebkVar, dnk dnkVar, boolean z, boolean z2, String str, jrw jrwVar, fdae fdaeVar) {
        this.i = ebkVar;
        this.j = dnkVar;
        this.k = z;
        this.l = str;
        this.m = jrwVar;
        this.b = z2;
        this.c = fdaeVar;
        this.n = new dmm(this.i, 0, new dju(this));
        int i = ctv.a;
        this.h = new cun((byte[]) null);
        this.p = 0L;
        this.F = this.i;
        this.q = C();
        this.r = a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean C() {
        return this.F == null;
    }

    protected abstract void B(KeyEvent keyEvent);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ long a() {
        return jge.a;
    }

    public abstract Object b(isn isnVar, fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final /* synthetic */ void dM() {
        jfu.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final boolean dN() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final /* synthetic */ boolean dP() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final void dQ(jto jtoVar) {
        jrw jrwVar = this.m;
        if (jrwVar != null) {
            jtk.q(jtoVar, jrwVar.a);
        }
        jtk.h(jtoVar, this.l, new fdae() { // from class: djq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                this.a.c.invoke();
                return true;
            }
        });
        if (this.b) {
            this.n.dQ(jtoVar);
        } else {
            jtk.c(jtoVar);
        }
        g(jtoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        n();
        if (!this.q) {
            j();
        }
        if (this.b) {
            N(this.n);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dV() {
        ebh ebhVar;
        ebk ebkVar = this.i;
        if (ebkVar != null && (ebhVar = this.g) != null) {
            ebkVar.b(new ebi(ebhVar));
        }
        this.g = null;
        ith ithVar = this.e;
        if (ithVar != null) {
            ithVar.dV();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dW(irs irsVar, iru iruVar, long j) {
        long jB = kjh.b(j);
        this.p = (Float.floatToRawIntBits(kjb.b(jB)) & 4294967295L) | (Float.floatToRawIntBits(kjb.a(jB)) << 32);
        j();
        if (this.b && iruVar == iru.b) {
            int i = irsVar.e;
            if (irw.a(i, 4)) {
                fdil.d(E(), null, null, new dka(this, null), 3);
            } else if (irw.a(i, 5)) {
                fdil.d(E(), null, null, new dkb(this, null), 3);
            }
        }
        if (this.e == null) {
            dkc dkcVar = new dkc(this);
            irs irsVar2 = itf.a;
            ito itoVar = new ito(null, null, null, dkcVar);
            N(itoVar);
            this.e = itoVar;
        }
        ith ithVar = this.e;
        if (ithVar != null) {
            ithVar.dW(irsVar, iruVar, j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jgg
    public final Object dZ() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ void eb() {
        jfu.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final Object f(dwn dwnVar, long j, fcxy fcxyVar) {
        Object objA;
        ebk ebkVar = this.i;
        return (ebkVar == null || (objA = fdjy.a(new djw(dwnVar, j, ebkVar, this, null), fcxyVar)) != fcyl.a) ? fctx.a : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        int i;
        ebk ebkVar = this.i;
        if (ebkVar != null) {
            ebm ebmVar = this.f;
            if (ebmVar != null) {
                ebkVar.b(new ebl(ebmVar));
            }
            ebh ebhVar = this.g;
            if (ebhVar != null) {
                ebkVar.b(new ebi(ebhVar));
            }
            cun cunVar = this.h;
            Object[] objArr = cunVar.c;
            long[] jArr = cunVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = i2 - length;
                        int i4 = 0;
                        while (true) {
                            i = 8 - ((~i3) >>> 31);
                            if (i4 >= i) {
                                break;
                            }
                            if ((255 & j) < 128) {
                                ebkVar.b(new ebl((ebm) objArr[(i2 << 3) + i4]));
                            }
                            j >>= 8;
                            i4++;
                        }
                        if (i != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        this.f = null;
        this.g = null;
        this.h.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        if (this.o != null) {
            return;
        }
        dnk dnkVar = this.k ? this.d : this.j;
        if (dnkVar != null) {
            if (this.i == null) {
                this.i = new ebk();
            }
            this.n.j(this.i);
            ebk ebkVar = this.i;
            ebkVar.getClass();
            jbf jbfVarA = dnkVar.a(ebkVar);
            N(jbfVarA);
            this.o = jbfVarA;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jew
    public final void n() {
        if (this.k) {
            jex.a(this, new fdae() { // from class: djp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    dkd dkdVar = this.a;
                    dne dneVar = (dne) jbe.a(dkdVar, dnh.a);
                    if (!(dneVar instanceof dnk)) {
                        Objects.toString(dneVar);
                        ebs.c("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: ".concat(String.valueOf(dneVar)));
                    }
                    dnk dnkVar = dkdVar.d;
                    dkdVar.d = (dnk) dneVar;
                    if (dnkVar != null && !fdbq.f(dkdVar.d, dnkVar)) {
                        dkdVar.q();
                    }
                    return fctx.a;
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        jbf jbfVar = this.o;
        if (jbfVar == null && this.q) {
            return;
        }
        if (jbfVar != null) {
            M(jbfVar);
        }
        this.o = null;
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        i();
        if (this.F == null) {
            this.i = null;
        }
        jbf jbfVar = this.o;
        if (jbfVar != null) {
            M(jbfVar);
        }
        this.o = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final boolean u() {
        return true;
    }

    protected abstract boolean v(KeyEvent keyEvent);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iql
    public final boolean w(KeyEvent keyEvent) {
        boolean z;
        j();
        long jB = iqj.b(keyEvent);
        if (this.b && iqi.a(iqj.a(keyEvent), 2) && dli.a(keyEvent)) {
            cun cunVar = this.h;
            if (cunVar.b(jB)) {
                z = false;
            } else {
                ebm ebmVar = new ebm(this.p);
                cunVar.f(jB, ebmVar);
                if (this.i != null) {
                    fdil.d(E(), null, null, new djy(this, ebmVar, null), 3);
                }
                z = true;
            }
            return v(keyEvent) || z;
        }
        if (!this.b || !iqi.a(iqj.a(keyEvent), 1) || !dli.a(keyEvent)) {
            return false;
        }
        ebm ebmVar2 = (ebm) this.h.d(jB);
        if (ebmVar2 != null) {
            if (this.i != null) {
                fdil.d(E(), null, null, new djz(this, ebmVar2, null), 3);
            }
            B(keyEvent);
        }
        return ebmVar2 != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iql
    public final boolean x(KeyEvent keyEvent) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ boolean y() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(ebk ebkVar, dnk dnkVar, boolean z, boolean z2, String str, jrw jrwVar, fdae fdaeVar) {
        boolean z3;
        boolean z4 = true;
        if (fdbq.f(this.F, ebkVar)) {
            z3 = false;
        } else {
            i();
            this.F = ebkVar;
            this.i = ebkVar;
            z3 = true;
        }
        if (!fdbq.f(this.j, dnkVar)) {
            this.j = dnkVar;
            z3 = true;
        }
        if (this.k != z) {
            this.k = z;
            if (z) {
                n();
            }
        } else {
            z4 = z3;
        }
        if (this.b != z2) {
            if (z2) {
                N(this.n);
            } else {
                M(this.n);
                i();
            }
            jfz.a(this);
            this.b = z2;
        }
        if (!fdbq.f(this.l, str)) {
            this.l = str;
            jfz.a(this);
        }
        if (!fdbq.f(this.m, jrwVar)) {
            this.m = jrwVar;
            jfz.a(this);
        }
        this.c = fdaeVar;
        if (this.q != C()) {
            boolean zC = C();
            this.q = zC;
            if (zC || this.o != null) {
                if (z4) {
                    q();
                }
            }
        }
        this.n.j(this.i);
    }

    @Override // defpackage.jfv
    public final /* synthetic */ void A() {
    }

    protected void k() {
    }

    public void g(jto jtoVar) {
    }
}
