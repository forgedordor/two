package defpackage;

import java.util.BitSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejuv extends ejut {
    private final char a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejuv(char c) {
        this.a = c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final void b(BitSet bitSet) {
        bitSet.set(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final boolean c(char c) {
        return c == this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejut, defpackage.ejvf
    public final ejvf f() {
        return new ejux(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final ejvf g(ejvf ejvfVar) {
        return ejvfVar.c(this.a) ? ejvfVar : new ejvd(this, ejvfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvf
    public final String h(CharSequence charSequence, char c) {
        return charSequence.toString().replace(this.a, c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CharMatcher.is('" + ejvf.q(this.a) + "')";
    }
}
