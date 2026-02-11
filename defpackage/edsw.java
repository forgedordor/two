package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edsw extends edsy {
    private final boolean a;
    private final ekgp b;
    private final ecqt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edsw(ecqt ecqtVar, boolean z, ekgp ekgpVar) {
        this.c = ecqtVar;
        this.a = z;
        this.b = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edsy
    public final ekgp a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edsy
    public final boolean b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edsy
    public final ecqt c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof edsy) {
            edsy edsyVar = (edsy) obj;
            if (this.c.equals(edsyVar.c()) && this.a == edsyVar.b() && ekmi.m(this.b, edsyVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.c.hashCode() ^ 1000003) * 1000003) ^ (true != this.a ? 1237 : 1231)) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HatsSurveyData{surveyData=" + this.c.toString() + ", wasMonogram=" + this.a + ", psd=" + ekmi.g(this.b) + "}";
    }
}
