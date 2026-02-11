package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edtp extends edtu {
    private final edtt a;
    private final edtm b;
    private final boolean c;
    private final eygg d;
    private final int e;
    private final int f;
    private final edts g;
    private final ejwi h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edtp(edtt edttVar, edtm edtmVar, boolean z, eygg eyggVar, int i, int i2, edts edtsVar, ejwi ejwiVar) {
        this.a = edttVar;
        this.b = edtmVar;
        this.c = z;
        this.d = eyggVar;
        this.e = i;
        this.f = i2;
        this.g = edtsVar;
        this.h = ejwiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final int b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final edtm c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final edts d() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final edtt e() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof edtu) {
            edtu edtuVar = (edtu) obj;
            if (this.a.equals(edtuVar.e()) && this.b.equals(edtuVar.c()) && this.c == edtuVar.h() && this.d.equals(edtuVar.g()) && this.e == edtuVar.a() && this.f == edtuVar.b() && this.g.equals(edtuVar.d()) && this.h.equals(edtuVar.f())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final ejwi f() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final eygg g() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edtu
    public final boolean h() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ (true != this.c ? 1237 : 1231)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwi ejwiVar = this.h;
        edts edtsVar = this.g;
        eygg eyggVar = this.d;
        edtm edtmVar = this.b;
        return "SuggestionTab{kind=" + this.a.toString() + ", fragmentStartMode=" + edtmVar.toString() + ", enabled=" + this.c + ", fragmentLazy=" + eyggVar.toString() + ", tabNameRes=" + this.e + ", visualElementId=" + this.f + ", iconApplier=" + edtsVar.toString() + ", onTabSelected=" + String.valueOf(ejwiVar) + "}";
    }
}
