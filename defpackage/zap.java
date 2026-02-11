package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zap {
    public final fdap a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zap() {
        this(new fdap() { // from class: zao
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((dkkn) obj).getClass();
                return fctx.a;
            }
        }, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zap)) {
            return false;
        }
        zap zapVar = (zap) obj;
        return fdbq.f(this.a, zapVar.a) && fdbq.f(this.b, zapVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DoubleTapUiData(onDoubleTap=" + this.a + ", label=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public zap(fdap fdapVar, String str) {
        fdapVar.getClass();
        str.getClass();
        this.a = fdapVar;
        this.b = str;
    }
}
