package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dzwa extends dzwd {
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzwa(fehf fehfVar, boolean z) {
        super(fehfVar);
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fehf f() {
        return this.b ? this.a : e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzwd
    public final long a(String str) {
        fehf fehfVarF = f();
        if (fehfVarF.equals(fehf.a)) {
            return 1000L;
        }
        return fehfVarF.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzwd
    public final fehf b(Long l) {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzwd
    public final fehf c(Long l) {
        return f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzwd
    public final boolean d() {
        return this.b;
    }
}
