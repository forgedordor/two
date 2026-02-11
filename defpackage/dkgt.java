package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkgt {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    private final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkgt() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkgt)) {
            return false;
        }
        dkgt dkgtVar = (dkgt) obj;
        if (this.a != dkgtVar.a || this.b != dkgtVar.b) {
            return false;
        }
        boolean z = dkgtVar.d;
        return this.c == dkgtVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((dkgs.a(this.a) * 31) + dkgs.a(this.b)) * 31) + dkgs.a(false)) * 31) + dkgs.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(useWidthModifier=" + this.a + ", enableSwipeToShowTimestamps=" + this.b + ", enableLasagna=false, alignShortcutAtCenter=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dkgt(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.d = false;
        this.c = z3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR false, false, false A[MD:(boolean, boolean, boolean):void (m)] (LINE:3) call: dkgt.<init>(boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ dkgt(byte[] bArr) {
        this(false, false, false);
    }
}
