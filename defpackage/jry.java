package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jry {
    public final fdae a;
    public final fdae b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jry(fdae fdaeVar, fdae fdaeVar2, boolean z) {
        this.a = fdaeVar;
        this.b = fdaeVar2;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.a.invoke()).floatValue() + ", maxValue=" + ((Number) this.b.invoke()).floatValue() + ", reverseScrolling=" + this.c + ')';
    }
}
