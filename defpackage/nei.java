package defpackage;

import android.util.Pair;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nei extends ngq {
    public neg d;
    private final boolean f;
    private final mck g;
    private final mcj h;
    private nef i;
    private boolean j;
    private boolean k;
    private boolean l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nei(nep nepVar, boolean z) {
        boolean z2;
        super(nepVar);
        if (z) {
            nepVar.s();
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        this.g = new mck();
        this.h = new mcj();
        nepVar.r();
        this.d = neg.s(nepVar.F());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object H(Object obj) {
        neg negVar = this.d;
        Object obj2 = neg.c;
        return (negVar.d == null || !obj.equals(neg.c)) ? obj : this.d.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean I(long j) {
        nef nefVar = this.i;
        int iA = this.d.a(nefVar.a.a);
        if (iA == -1) {
            return false;
        }
        long j2 = this.d.n(iA, this.h).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        nefVar.e = j;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngq
    protected final nen C(nen nenVar) {
        neg negVar = this.d;
        Object obj = neg.c;
        Object obj2 = negVar.d;
        Object obj3 = nenVar.a;
        if (obj2 != null && this.d.d.equals(obj3)) {
            obj3 = neg.c;
        }
        return nenVar.a(obj3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngq
    public final void D() {
        if (this.f) {
            return;
        }
        this.j = true;
        G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: w(Lnen;Lniu;J)Lnel; */
    @Override // defpackage.ngq, defpackage.nep
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final nef w(nen nenVar, niu niuVar, long j) {
        nef nefVar = new nef(nenVar, niuVar, j);
        mee.c(nefVar.c == null);
        nefVar.c = this.e;
        if (this.k) {
            nefVar.m(nenVar.a(H(nenVar.a)));
            return nefVar;
        }
        this.i = nefVar;
        if (!this.j) {
            this.j = true;
            G();
        }
        return nefVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ndq, defpackage.ndd
    public final void n() {
        this.k = false;
        this.j = false;
        super.n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngq, defpackage.ndd, defpackage.nep
    public final void q(mbo mboVar) {
        if (this.l) {
            this.d = this.d.r(new ngm(this.d.b, mboVar));
        } else {
            this.d = neg.s(mboVar);
        }
        this.e.q(mboVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    @Override // defpackage.ngq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void u(mcl mclVar) {
        nen nenVarA = null;
        if (this.k) {
            this.d = this.d.r(mclVar);
            nef nefVar = this.i;
            if (nefVar != null) {
                I(nefVar.e);
            }
        } else if (mclVar.q()) {
            this.d = this.l ? this.d.r(mclVar) : new neg(mclVar, mck.a, neg.c);
        } else {
            mck mckVar = this.g;
            mclVar.p(0, mckVar);
            long j = mckVar.l;
            Object obj = mckVar.b;
            nef nefVar2 = this.i;
            if (nefVar2 != null) {
                neg negVar = this.d;
                mcj mcjVar = this.h;
                negVar.o(nefVar2.a.a, mcjVar);
                long j2 = mcjVar.e + nefVar2.b;
                if (j2 == this.d.p(0, mckVar).l) {
                    j2 = j;
                }
                Pair pairL = mclVar.l(mckVar, this.h, 0, j2);
                Object obj2 = pairL.first;
                long jLongValue = ((Long) pairL.second).longValue();
                this.d = this.l ? this.d.r(mclVar) : new neg(mclVar, obj, obj2);
                nef nefVar3 = this.i;
                if (nefVar3 != null && I(jLongValue)) {
                    nen nenVar = nefVar3.a;
                    nenVarA = nenVar.a(H(nenVar.a));
                }
            }
        }
        this.l = true;
        this.k = true;
        l(this.d);
        if (nenVarA != null) {
            nef nefVar4 = this.i;
            mee.f(nefVar4);
            nefVar4.m(nenVarA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngq, defpackage.nep
    public final void v(nel nelVar) {
        nef nefVar = (nef) nelVar;
        if (nefVar.d != null) {
            nep nepVar = nefVar.c;
            mee.f(nepVar);
            nepVar.v(nefVar.d);
        }
        if (nelVar == this.i) {
            this.i = null;
        }
    }
}
