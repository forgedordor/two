package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class taa {
    public final int a;
    public final int b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public taa() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof taa)) {
            return false;
        }
        taa taaVar = (taa) obj;
        return this.a == taaVar.a && this.b == taaVar.b && this.c == taaVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BugleDatabaseAssetInfo(messageCount=" + this.a + ", conversationCount=" + this.b + ", attachmentCount=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public taa(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (0 int), (0 int), (0 int) A[MD:(int, int, int):void (m)] (LINE:3) call: taa.<init>(int, int, int):void type: THIS */
    public /* synthetic */ taa(byte[] bArr) {
        this(0, 0, 0);
    }
}
