package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ykf {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ykf(boolean z, boolean z2, boolean z3, fdae fdaeVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykf)) {
            return false;
        }
        ykf ykfVar = (ykf) obj;
        return this.a == ykfVar.a && this.b == ykfVar.b && this.c == ykfVar.c && fdbq.f(this.d, ykfVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iA = ykd.a(this.a);
        fdae fdaeVar = this.d;
        return (((((iA * 31) + ykd.a(this.b)) * 31) + ykd.a(this.c)) * 31) + fdaeVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AnimateParameters(includeMetatextPadding=" + this.a + ", isGroupedWithMessage=" + this.b + ", isExpressiveAnimationOriginStartAligned=" + this.c + ", onAnimationFinished=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ykf() {
        this(true, false, false, new fdae() { // from class: yke
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
