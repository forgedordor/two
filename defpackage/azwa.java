package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azwa {
    public final dqpo a;
    public final dqpo b;
    public final azwc c;
    public final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azwa(dqpo dqpoVar, dqpo dqpoVar2, azwc azwcVar, boolean z) {
        azwcVar.getClass();
        this.a = dqpoVar;
        this.b = dqpoVar2;
        this.c = azwcVar;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azwa)) {
            return false;
        }
        azwa azwaVar = (azwa) obj;
        return fdbq.f(this.a, azwaVar.a) && fdbq.f(this.b, azwaVar.b) && fdbq.f(this.c, azwaVar.c) && this.d == azwaVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + (true != this.d ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ForeignKeySpec(backupFkColumn=" + this.a + ", bugleFkColumn=" + this.b + ", referencedTable=" + this.c + ", nullable=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 dqpo), (r3v0 dqpo), (r4v0 azwc), false A[MD:(dqpo, dqpo, azwc, boolean):void (m)] (LINE:2) call: azwa.<init>(dqpo, dqpo, azwc, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ azwa(dqpo dqpoVar, dqpo dqpoVar2, azwc azwcVar) {
        this(dqpoVar, dqpoVar2, azwcVar, false);
    }
}
