package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pjn implements pjv {
    private final String a;
    private final Object[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pjn(String str, Object[] objArr) {
        this.a = str;
        this.b = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjv
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjv
    public final void h(pju pjuVar) {
        pjm.a(pjuVar, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public pjn(String str) {
        this(str, null);
    }
}
