package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmk extends ejmo {
    public final String a;
    private final ekgb b;
    private final float c;
    private final String d;
    private final ezal e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejmk(String str, ekgb ekgbVar, float f, String str2, ezal ezalVar) {
        this.a = str;
        this.b = ekgbVar;
        this.c = f;
        this.d = str2;
        this.e = ezalVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmo
    public final float a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmo
    public final ekgb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmo
    public final ezal c() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmo
    public final String d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmo
    public final String e() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ejmo) {
            ejmo ejmoVar = (ejmo) obj;
            if (this.a.equals(ejmoVar.d()) && ekjz.h(this.b, ejmoVar.b()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(ejmoVar.a()) && this.d.equals(ejmoVar.e()) && this.e.equals(ejmoVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ezal ezalVar = this.e;
        return "Interpretation{intent=" + this.a + ", entities=" + this.b.toString() + ", score=" + this.c + ", textPrediction=" + this.d + ", source=" + ezalVar.toString() + "}";
    }
}
