package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class sot extends soy {
    private final String a;
    private final int b;
    private final smy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sot(String str, int i, smy smyVar) {
        this.a = str;
        this.b = i;
        this.c = smyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.soy
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.soy
    public final smy b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.soy
    public final String c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof soy) {
            soy soyVar = (soy) obj;
            if (this.a.equals(soyVar.c()) && this.b == soyVar.a()) {
                soyVar.f();
                soyVar.e();
                soyVar.d();
                if (this.c.equals(soyVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1525764945) ^ 1001110;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MagicRewriteRequest{message=" + this.a + ", tone=" + this.b + ", streamingCallback=null, overrideRequestKind=0, maxDecodeSteps=0, userProperties=UserProperties{isMinorUser=false}}";
    }

    @Override // defpackage.soy
    public final void d() {
    }

    @Override // defpackage.soy
    public final void e() {
    }

    @Override // defpackage.soy
    public final void f() {
    }
}
