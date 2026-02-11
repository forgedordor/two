package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erdp {
    final erdq a;
    final long[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erdp(erdq erdqVar, long[] jArr) {
        this.a = erdqVar;
        this.b = jArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public erdp() {
        this(new erdq(), new long[10]);
    }

    public erdp(erdp erdpVar) {
        this.a = new erdq(erdpVar.a);
        this.b = Arrays.copyOf(erdpVar.b, 10);
    }
}
