package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dkh implements dop {
    public long a = 9205357640488583168L;
    public final hox b;
    public long c;
    private final kio d;
    private final dmc e;
    private boolean f;
    private long g;
    private final ith h;
    private final jbf i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkh(Context context, kio kioVar, long j, egc egcVar) {
        this.d = kioVar;
        dmc dmcVar = new dmc(context, ijg.b(j));
        this.e = dmcVar;
        this.b = new hpl(fctx.a, hpb.a);
        this.g = 0L;
        this.c = -1L;
        dkg dkgVar = new dkg(this);
        irs irsVar = itf.a;
        ito itoVar = new ito(null, null, null, dkgVar);
        this.h = itoVar;
        this.i = Build.VERSION.SDK_INT >= 31 ? new dpt(itoVar, this, dmcVar) : new dmq(itoVar, this, dmcVar, egcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float h(long j) {
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        float f = 1.0f - fIntBitsToFloat;
        EdgeEffect edgeEffectA = this.e.a();
        return dma.a(edgeEffectA) == 0.0f ? (-dma.c(edgeEffectA, -fIntBitsToFloat2, f)) * Float.intBitsToFloat((int) (4294967295L & this.g)) : Float.intBitsToFloat(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float i(long j) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        float f = 1.0f - fIntBitsToFloat;
        EdgeEffect edgeEffectC = this.e.c();
        return dma.a(edgeEffectC) == 0.0f ? dma.c(edgeEffectC, fIntBitsToFloat2, f) * Float.intBitsToFloat((int) (this.g >> 32)) : Float.intBitsToFloat(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float j(long j) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectE = this.e.e();
        return dma.a(edgeEffectE) == 0.0f ? (-dma.c(edgeEffectE, -fIntBitsToFloat2, fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.g >> 32)) : Float.intBitsToFloat(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float k(long j) {
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectG = this.e.g();
        return dma.a(edgeEffectG) == 0.0f ? dma.c(edgeEffectG, fIntBitsToFloat2, fIntBitsToFloat) * Float.intBitsToFloat((int) (4294967295L & this.g)) : Float.intBitsToFloat(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        boolean z;
        dmc dmcVar = this.e;
        EdgeEffect edgeEffect = dmcVar.b;
        boolean z2 = false;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = dmcVar.c;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = dmcVar.d;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = dmcVar.e;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (!edgeEffect4.isFinished() || z) {
                z2 = true;
            }
        } else {
            z2 = z;
        }
        if (z2) {
            e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab A[PHI: r20
      0x00ab: PHI (r20v1 float) = (r20v0 float), (r20v2 float) binds: [B:47:0x00d6, B:36:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119 A[PHI: r5
      0x0119: PHI (r5v6 float) = (r5v4 float), (r5v8 float) binds: [B:71:0x0143, B:60:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.dop
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j, int i, fdap fdapVar) {
        float fH;
        float fIntBitsToFloat;
        float fJ;
        float fIntBitsToFloat2;
        boolean z;
        boolean zL;
        float f;
        boolean z2;
        int i2;
        boolean z3;
        if (ihz.g(this.g)) {
            return ((ihs) fdapVar.invoke(new ihs(j))).a;
        }
        long j2 = j & 4294967295L;
        long j3 = j >> 32;
        boolean z4 = true;
        if (!this.f) {
            dmc dmcVar = this.e;
            if (dmcVar.n()) {
                i(0L);
            }
            if (dmcVar.q()) {
                j(0L);
            }
            if (dmcVar.t()) {
                k(0L);
            }
            if (dmcVar.k()) {
                h(0L);
            }
            this.f = true;
        }
        int i3 = dkk.a;
        float f2 = true != ira.a(i, 2) ? 1.0f : 4.0f;
        long jF = ihs.f(j, f2);
        int i4 = (int) j2;
        if (Float.intBitsToFloat(i4) == 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else {
            dmc dmcVar2 = this.e;
            if (dmcVar2.t() && Float.intBitsToFloat(i4) < 0.0f) {
                long j4 = jF & 4294967295L;
                fH = k(jF);
                if (!dmcVar2.t()) {
                    dmcVar2.g().finish();
                }
                if (fH == Float.intBitsToFloat((int) j4)) {
                    fIntBitsToFloat = Float.intBitsToFloat(i4);
                }
            } else if (dmcVar2.k() && Float.intBitsToFloat(i4) > 0.0f) {
                long j5 = jF & 4294967295L;
                fH = h(jF);
                if (!dmcVar2.k()) {
                    dmcVar2.a().finish();
                }
                fIntBitsToFloat = fH == Float.intBitsToFloat((int) j5) ? Float.intBitsToFloat(i4) : fH / f2;
            }
        }
        int i5 = (int) j3;
        if (Float.intBitsToFloat(i5) == 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            dmc dmcVar3 = this.e;
            if (dmcVar3.n() && Float.intBitsToFloat(i5) < 0.0f) {
                long j6 = jF >> 32;
                fJ = i(jF);
                if (!dmcVar3.n()) {
                    dmcVar3.c().finish();
                }
                if (fJ == Float.intBitsToFloat((int) j6)) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i5);
                }
            } else if (dmcVar3.q() && Float.intBitsToFloat(i5) > 0.0f) {
                long j7 = jF >> 32;
                fJ = j(jF);
                if (!dmcVar3.q()) {
                    dmcVar3.e().finish();
                }
                fIntBitsToFloat2 = fJ == Float.intBitsToFloat((int) j7) ? Float.intBitsToFloat(i5) : fJ / f2;
            }
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
        if (!ihs.h(jFloatToRawIntBits, 0L)) {
            e();
        }
        long jD = ihs.d(j, jFloatToRawIntBits);
        long j8 = ((ihs) fdapVar.invoke(new ihs(jD))).a;
        long jD2 = ihs.d(jD, j8);
        if ((Float.intBitsToFloat((int) (jD >> 32)) != 0.0f || Float.intBitsToFloat((int) (jD & 4294967295L)) != 0.0f) && (Float.intBitsToFloat((int) (j8 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j8 & 4294967295L)) != 0.0f)) {
            dmc dmcVar4 = this.e;
            if (dmcVar4.n() || dmcVar4.t() || dmcVar4.q() || dmcVar4.k()) {
                l();
            }
        }
        if (ira.a(i, 1)) {
            int i6 = (int) (jD2 >> 32);
            if (Float.intBitsToFloat(i6) > 0.5f) {
                i(jD2);
            } else if (Float.intBitsToFloat(i6) < -0.5f) {
                j(jD2);
            } else {
                f = 0.5f;
                z2 = false;
                i2 = (int) (jD2 & 4294967295L);
                if (Float.intBitsToFloat(i2) <= f) {
                    k(jD2);
                } else if (Float.intBitsToFloat(i2) < -0.5f) {
                    h(jD2);
                } else {
                    z3 = false;
                    z = !z2 || z3;
                }
                z3 = true;
                if (z2) {
                }
            }
            f = 0.5f;
            z2 = true;
            i2 = (int) (jD2 & 4294967295L);
            if (Float.intBitsToFloat(i2) <= f) {
            }
            z3 = true;
            if (z2) {
            }
        }
        if (ihs.h(jD, 0L)) {
            z4 = z;
        } else {
            dmc dmcVar5 = this.e;
            if (!dmcVar5.l() || Float.intBitsToFloat(i5) >= 0.0f) {
                zL = false;
            } else {
                dma.d(dmcVar5.c(), Float.intBitsToFloat(i5));
                zL = dmcVar5.l();
            }
            if (dmcVar5.o() && Float.intBitsToFloat(i5) > 0.0f) {
                dma.d(dmcVar5.e(), Float.intBitsToFloat(i5));
                zL = zL || dmcVar5.o();
            }
            if (dmcVar5.r() && Float.intBitsToFloat(i4) < 0.0f) {
                dma.d(dmcVar5.g(), Float.intBitsToFloat(i4));
                zL = zL || dmcVar5.r();
            }
            if (dmcVar5.i() && Float.intBitsToFloat(i4) > 0.0f) {
                dma.d(dmcVar5.a(), Float.intBitsToFloat(i4));
                zL = zL || dmcVar5.i();
            }
            if (!zL && !z) {
                z4 = false;
            }
        }
        if (z4) {
            e();
        }
        return ihs.e(jFloatToRawIntBits, j8);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b() {
        long jB = this.a;
        if ((9223372034707292159L & jB) == 9205357640488583168L) {
            jB = iia.b(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dop
    public final jbf c() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r13.a(r14, r0) == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0118, code lost:
    
        if (r14 != r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dop
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dke dkeVar;
        float fE;
        float fE2;
        long jC;
        if (fcxyVar instanceof dke) {
            dkeVar = (dke) fcxyVar;
            int i = dkeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dkeVar.d = i - Integer.MIN_VALUE;
            } else {
                dkeVar = new dke(this, fcxyVar);
            }
        }
        Object objA = dkeVar.b;
        Object obj = fcyl.a;
        int i2 = dkeVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(objA);
                return fctx.a;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jC = dkeVar.a;
            fctl.b(objA);
            long jC2 = kjo.c(jC, ((kjo) objA).a);
            this.f = false;
            if (kjo.a(jC2) > 0.0f) {
                dma.b(this.e.c(), fdcu.b(kjo.a(jC2)));
            } else if (kjo.a(jC2) < 0.0f) {
                dma.b(this.e.e(), -fdcu.b(kjo.a(jC2)));
            }
            if (kjo.b(jC2) > 0.0f) {
                dma.b(this.e.g(), fdcu.b(kjo.b(jC2)));
            } else if (kjo.b(jC2) < 0.0f) {
                dma.b(this.e.a(), -fdcu.b(kjo.b(jC2)));
            }
            l();
            return fctx.a;
        }
        fctl.b(objA);
        if (ihz.g(this.g)) {
            Object kjoVar = new kjo(j);
            dkeVar.d = 1;
        } else {
            dmc dmcVar = this.e;
            if (dmcVar.n() && kjo.a(j) < 0.0f) {
                fE = dma.e(dmcVar.c(), kjo.a(j), Float.intBitsToFloat((int) (this.g >> 32)), this.d);
            } else if (!dmcVar.q() || kjo.a(j) <= 0.0f) {
                fE = 0.0f;
            } else {
                fE = -dma.e(dmcVar.e(), -kjo.a(j), Float.intBitsToFloat((int) (this.g >> 32)), this.d);
            }
            if (dmcVar.t() && kjo.b(j) < 0.0f) {
                fE2 = dma.e(dmcVar.g(), kjo.b(j), Float.intBitsToFloat((int) (4294967295L & this.g)), this.d);
            } else if (!dmcVar.k() || kjo.b(j) <= 0.0f) {
                fE2 = 0.0f;
            } else {
                fE2 = -dma.e(dmcVar.a(), -kjo.b(j), Float.intBitsToFloat((int) (4294967295L & this.g)), this.d);
            }
            long jA = kjp.a(fE, fE2);
            if (!kjo.h(jA)) {
                e();
            }
            jC = kjo.c(j, jA);
            Object kjoVar2 = new kjo(jC);
            dkeVar.a = jC;
            dkeVar.d = 2;
            objA = fdatVar.a(kjoVar2, dkeVar);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.b.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(long j) {
        long j2 = this.g;
        boolean zF = ihz.f(j2, 0L);
        boolean zF2 = ihz.f(j, j2);
        this.g = j;
        if (!zF2) {
            dmc dmcVar = this.e;
            long jB = (fdcu.b(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (fdcu.b(Float.intBitsToFloat((int) (j >> 32))) << 32);
            dmcVar.a = jB;
            EdgeEffect edgeEffect = dmcVar.b;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect2 = dmcVar.c;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect3 = dmcVar.d;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect4 = dmcVar.e;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect5 = dmcVar.f;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect6 = dmcVar.g;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect7 = dmcVar.h;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect8 = dmcVar.i;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
        }
        if (zF || zF2) {
            return;
        }
        l();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dop
    public final boolean g() {
        dmc dmcVar = this.e;
        EdgeEffect edgeEffect = dmcVar.b;
        if (edgeEffect != null && dma.a(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = dmcVar.c;
        if (edgeEffect2 != null && dma.a(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = dmcVar.d;
        if (edgeEffect3 != null && dma.a(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = dmcVar.e;
        return (edgeEffect4 == null || dma.a(edgeEffect4) == 0.0f) ? false : true;
    }
}
