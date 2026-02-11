package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpiw extends dqpg {
    public long a;
    public long b;
    public aiwp c;
    public String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpiw() {
        super(bpjz.b());
        this.b = 0L;
        this.c = aiwp.b(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bpis a(Supplier supplier) {
        bpis bpisVar = (bpis) supplier.get();
        bpisVar.aD(aB());
        bpisVar.a = this.a;
        bpisVar.b = this.b;
        bpisVar.c = this.c;
        bpisVar.d = this.d;
        bpisVar.cM = aC();
        return bpisVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        aE(3);
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(aiwp aiwpVar) {
        aE(2);
        this.c = aiwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(long j) {
        aE(1);
        this.b = j;
    }
}
