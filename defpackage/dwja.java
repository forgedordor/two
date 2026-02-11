package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
class dwja extends dwrn {
    public final ekgb a;
    private final int b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwja(int i, int i2, ekgb ekgbVar) {
        this.b = i;
        this.c = i2;
        this.a = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrn
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrn
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwrn
    public final ekgb c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dwrn) {
            dwrn dwrnVar = (dwrn) obj;
            if (this.b == dwrnVar.b() && this.c == dwrnVar.a() && ekjz.h(this.a, dwrnVar.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.b ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FormattedTextSpan{startIndex=" + this.b + ", endIndex=" + this.c + ", textStyles=" + this.a.toString() + "}";
    }
}
