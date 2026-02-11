package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nve implements Comparable {
    public final long a;
    public final byte[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nve(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.a, ((nve) obj).a);
    }
}
