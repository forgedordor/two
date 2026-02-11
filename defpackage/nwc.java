package defpackage;

import java.util.ArrayDeque;

/* compiled from: PG */
/* loaded from: classes.dex */
abstract class nwc implements nvb {
    private final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public long c;
    private final ArrayDeque d;
    private nwa e;
    private long f;
    private long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nwc() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new nwa());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            this.b.add(new nwb(new nvz(this)));
        }
        this.d = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(nwa nwaVar) {
        nwaVar.eP();
        this.a.add(nwaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.miu
    public final /* bridge */ /* synthetic */ Object a() {
        mee.c(this.e == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        nwa nwaVar = (nwa) arrayDeque.pollFirst();
        this.e = nwaVar;
        return nwaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.miu
    public void c() {
        this.f = 0L;
        this.c = 0L;
        while (true) {
            ArrayDeque arrayDeque = this.d;
            if (arrayDeque.isEmpty()) {
                break;
            }
            nwa nwaVar = (nwa) arrayDeque.poll();
            String str = mgb.a;
            k(nwaVar);
        }
        nwa nwaVar2 = this.e;
        if (nwaVar2 != null) {
            k(nwaVar2);
            this.e = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    @Override // defpackage.miu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void d(Object obj) {
        mee.a(obj == this.e);
        nwa nwaVar = (nwa) obj;
        if (!nwaVar.eS()) {
            long j = nwaVar.f;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 == -9223372036854775807L || j >= j2) {
                    long j3 = this.f;
                    this.f = 1 + j3;
                    nwaVar.i = j3;
                    this.d.add(nwaVar);
                } else {
                    k(nwaVar);
                }
            }
        }
        this.e = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.miu
    public final void f(long j) {
        this.g = j;
    }

    protected abstract nva g();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/lang/Object; */
    @Override // defpackage.miu
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public nvh b() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.d;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            nwa nwaVar = (nwa) arrayDeque2.peek();
            String str = mgb.a;
            if (nwaVar.f > this.c) {
                return null;
            }
            nwa nwaVar2 = (nwa) arrayDeque2.poll();
            if (nwaVar2.eS()) {
                nvh nvhVar = (nvh) arrayDeque.pollFirst();
                nvhVar.eQ(4);
                k(nwaVar2);
                return nvhVar;
            }
            i(nwaVar2);
            if (j()) {
                nva nvaVarG = g();
                nvh nvhVar2 = (nvh) arrayDeque.pollFirst();
                nvhVar2.i(nwaVar2.f, nvaVarG, Long.MAX_VALUE);
                k(nwaVar2);
                return nvhVar2;
            }
            k(nwaVar2);
        }
    }

    protected abstract void i(nvg nvgVar);

    protected abstract boolean j();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvb
    public final void q(long j) {
        this.c = j;
    }

    @Override // defpackage.miu
    public void e() {
    }
}
