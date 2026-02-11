package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zqk {
    public final boolean a;
    public final zqx b;
    public final zqy c;
    public final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zqk() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqk)) {
            return false;
        }
        zqk zqkVar = (zqk) obj;
        return this.a == zqkVar.a && this.b == zqkVar.b && fdbq.f(this.c, zqkVar.c) && this.d == zqkVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iA = (zqj.a(this.a) * 31) + this.b.hashCode();
        zqy zqyVar = this.c;
        return (((iA * 31) + (zqyVar == null ? 0 : zqyVar.hashCode())) * 31) + zqj.a(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MessageSelectionData(isSelected=" + this.a + ", selectionMode=" + this.b + ", offset=" + this.c + ", isOnFirstSelection=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public zqk(boolean z, zqx zqxVar, zqy zqyVar, boolean z2) {
        zqxVar.getClass();
        this.a = z;
        this.b = zqxVar;
        this.c = zqyVar;
        this.d = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR false, (wrap:zqx:0x0000: SGET  A[WRAPPED] (LINE:3) zqx.a zqx), (null zqy), false A[MD:(boolean, zqx, zqy, boolean):void (m)] (LINE:3) call: zqk.<init>(boolean, zqx, zqy, boolean):void type: THIS */
    public /* synthetic */ zqk(byte[] bArr) {
        this(false, zqx.a, null, false);
    }
}
