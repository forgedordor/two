package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dzhu implements dzhw {
    private final feji a;
    private final Comparable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzhu(feji fejiVar, Comparable comparable) {
        this.a = fejiVar;
        this.b = comparable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzhw
    public final long a() {
        return this.a.getSerializedSize();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzhw
    public final /* synthetic */ Object c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.b.compareTo(((dzhu) obj).b);
    }
}
