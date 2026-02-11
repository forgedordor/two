package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caxo extends cbcu {
    public final String a;
    public final evuh b;
    public final cbog c;
    private final cohg d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caxo(String str, evuh evuhVar, cbog cbogVar, cohg cohgVar) {
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.a = str;
        if (evuhVar == null) {
            throw new NullPointerException("Null rawData");
        }
        this.b = evuhVar;
        this.c = cbogVar;
        this.d = cohgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcu
    public final cbog a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcu
    public final cohg b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcu
    public final evuh c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcu
    public final String d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cbcu) {
            cbcu cbcuVar = (cbcu) obj;
            if (this.a.equals(cbcuVar.d()) && this.b.equals(cbcuVar.c()) && this.c.equals(cbcuVar.a()) && this.d.equals(cbcuVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        cohg cohgVar = this.d;
        cbog cbogVar = this.c;
        return "WorkQueueRequest{key=" + this.a + ", rawData=" + this.b.toString() + ", extras=" + cbogVar.toString() + ", traceSpanSupplier=" + cohgVar.toString() + "}";
    }
}
