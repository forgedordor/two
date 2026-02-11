package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes9.dex */
public final class e4 extends AbstractC0055b {
    public final AbstractC0050a j;
    public final IntFunction k;
    public final boolean l;
    public long m;
    public boolean n;
    public volatile boolean o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e4(AbstractC0050a abstractC0050a, AbstractC0050a abstractC0050a2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC0050a2, spliterator);
        this.j = abstractC0050a;
        this.k = intFunction;
        this.l = EnumC0094i3.ORDERED.x(abstractC0050a2.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0065d
    public final Object a() {
        InterfaceC0170y0 interfaceC0170y0E = this.a.E(-1L, this.k);
        InterfaceC0128p2 interfaceC0128p2I = this.j.I(this.a.f, interfaceC0170y0E);
        AbstractC0050a abstractC0050a = this.a;
        boolean zI = abstractC0050a.i(this.b, abstractC0050a.N(interfaceC0128p2I));
        this.n = zI;
        if (zI) {
            g();
        }
        G0 g0Build = interfaceC0170y0E.build();
        this.m = g0Build.count();
        return g0Build;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0065d
    public final AbstractC0065d c(Spliterator spliterator) {
        return new e4(this, spliterator);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0055b
    public final void f() {
        this.i = true;
        if (this.l && this.o) {
            d(AbstractC0171y1.E(this.j.D()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0055b
    public final Object h() {
        return AbstractC0171y1.E(this.j.D());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // j$.util.stream.AbstractC0065d, java.util.concurrent.CountedCompleter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(CountedCompleter countedCompleter) {
        Object objC;
        AbstractC0065d abstractC0065d = this.d;
        if (abstractC0065d != null) {
            this.n = ((e4) abstractC0065d).n | ((e4) this.e).n;
            if (this.l && this.i) {
                this.m = 0L;
                objC = AbstractC0171y1.E(this.j.D());
            } else if (this.l) {
                e4 e4Var = (e4) this.d;
                if (e4Var.n) {
                    this.m = e4Var.m;
                    objC = (G0) e4Var.i();
                } else {
                    e4 e4Var2 = (e4) this.d;
                    long j = e4Var2.m;
                    e4 e4Var3 = (e4) this.e;
                    this.m = j + e4Var3.m;
                    objC = e4Var2.m == 0 ? (G0) e4Var3.i() : e4Var3.m == 0 ? (G0) e4Var2.i() : AbstractC0171y1.C(this.j.D(), (G0) ((e4) this.d).i(), (G0) ((e4) this.e).i());
                }
            }
            d(objC);
        }
        this.o = true;
        super.onCompletion(countedCompleter);
    }

    public e4(e4 e4Var, Spliterator spliterator) {
        super(e4Var, spliterator);
        this.j = e4Var.j;
        this.k = e4Var.k;
        this.l = e4Var.l;
    }
}
