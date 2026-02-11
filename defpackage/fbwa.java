package defpackage;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbwa {
    final InputStream a = null;
    final byte[] b;
    final int c;
    final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbwa(byte[] bArr, int i, boolean z) {
        this.b = bArr;
        this.c = i;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("TransactionData[");
        sb.append(this.c);
        sb.append("b array");
        sb.append(true != this.d ? "]" : "(last)]");
        return sb.toString();
    }
}
