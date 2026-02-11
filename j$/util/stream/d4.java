package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

/* loaded from: classes9.dex */
public final class d4 extends AbstractC0065d {
    public final AbstractC0050a h;
    public final IntFunction i;
    public final boolean j;
    public long k;
    public long l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d4(AbstractC0050a abstractC0050a, AbstractC0050a abstractC0050a2, Spliterator spliterator, IntFunction intFunction) {
        super(abstractC0050a2, spliterator);
        this.h = abstractC0050a;
        this.i = intFunction;
        this.j = EnumC0094i3.ORDERED.x(abstractC0050a2.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // j$.util.stream.AbstractC0065d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        long jT;
        boolean zB = b();
        if (zB || !this.j) {
            jT = -1;
        } else {
            EnumC0094i3 enumC0094i3 = EnumC0094i3.SIZED;
            AbstractC0050a abstractC0050a = this.h;
            int i = abstractC0050a.c;
            int i2 = enumC0094i3.e;
            if ((i & i2) == i2) {
                jT = abstractC0050a.t(this.b);
            }
        }
        InterfaceC0170y0 interfaceC0170y0E = this.a.E(jT, this.i);
        c4 c4VarG = ((b4) this.h).g(interfaceC0170y0E, this.j && !zB);
        this.a.M(this.b, c4VarG);
        G0 g0Build = interfaceC0170y0E.build();
        this.k = g0Build.count();
        this.l = c4VarG.s();
        return g0Build;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0065d
    public final AbstractC0065d c(Spliterator spliterator) {
        return new d4(this, spliterator);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.stream.AbstractC0065d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC0065d abstractC0065d = this.d;
        if (abstractC0065d != null) {
            if (this.j) {
                d4 d4Var = (d4) abstractC0065d;
                long j = d4Var.l;
                this.l = j;
                if (j == d4Var.k) {
                    this.l = j + ((d4) this.e).l;
                }
            }
            d4 d4Var2 = (d4) abstractC0065d;
            long j2 = d4Var2.k;
            d4 d4Var3 = (d4) this.e;
            this.k = j2 + d4Var3.k;
            G0 g0C = d4Var2.k == 0 ? (G0) d4Var3.f : d4Var3.k == 0 ? (G0) d4Var2.f : AbstractC0171y1.C(this.h.D(), (G0) ((d4) this.d).f, (G0) ((d4) this.e).f);
            if (b() && this.j) {
                g0C = g0C.e(this.l, g0C.count(), this.i);
            }
            this.f = g0C;
        }
        super.onCompletion(countedCompleter);
    }

    public d4(d4 d4Var, Spliterator spliterator) {
        super(d4Var, spliterator);
        this.h = d4Var.h;
        this.i = d4Var.i;
        this.j = d4Var.j;
    }
}
