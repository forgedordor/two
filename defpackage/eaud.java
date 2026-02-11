package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eaud extends eavd {
    public final Integer a;
    public final Integer b;
    public final easz c;
    public final deem d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaud(Integer num, Integer num2, easz easzVar, deem deemVar) {
        this.a = num;
        this.b = num2;
        this.c = easzVar;
        this.d = deemVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eavd, defpackage.eanv
    public final deem a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eavd
    public final easz b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eavd
    public final Integer c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eavd
    public final Integer d() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        deem deemVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof eavd) {
            eavd eavdVar = (eavd) obj;
            Integer num = this.a;
            if (num != null ? num.equals(eavdVar.d()) : eavdVar.d() == null) {
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(eavdVar.c()) : eavdVar.c() == null) {
                    if (this.c.equals(eavdVar.b()) && ((deemVar = this.d) != null ? deemVar.equals(eavdVar.a()) : eavdVar.a() == null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.b;
        int iHashCode2 = ((((iHashCode ^ 1000003) * 1000003) ^ (num2 == null ? 0 : num2.hashCode())) * 1000003) ^ this.c.hashCode();
        deem deemVar = this.d;
        return (iHashCode2 * 1000003) ^ (deemVar != null ? deemVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        deem deemVar = this.d;
        return "FetchResolvedPhotoUriRequest{maxWidth=" + this.a + ", maxHeight=" + this.b + ", photoMetadata=" + this.c.toString() + ", cancellationToken=" + String.valueOf(deemVar) + "}";
    }
}
