package defpackage;

import java.util.BitSet;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgmn {
    public final BitSet a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgmn(BitSet bitSet) {
        this.a = bitSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(char c) {
        this.a.set(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(char c, char c2) {
        while (c <= c2) {
            a(c);
            c = (char) (c + 1);
        }
    }
}
