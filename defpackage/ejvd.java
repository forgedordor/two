package defpackage;

import java.util.BitSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejvd extends ejvf {
    final ejvf a;
    final ejvf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejvd(ejvf ejvfVar, ejvf ejvfVar2) {
        this.a = ejvfVar;
        ejvfVar2.getClass();
        this.b = ejvfVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final void b(BitSet bitSet) {
        this.a.b(bitSet);
        this.b.b(bitSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final boolean c(char c) {
        return this.a.c(c) || this.b.c(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejvf ejvfVar = this.b;
        return "CharMatcher.or(" + this.a.toString() + ", " + ejvfVar.toString() + ")";
    }
}
