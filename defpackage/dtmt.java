package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtmt extends dtqe {
    public final String a;
    public final long b;
    public final String c;
    public final ejwi d;
    public final ekgb e;
    public final ekgp f;
    public final ejwi g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtmt(String str, long j, String str2, ejwi ejwiVar, ekgb ekgbVar, ekgp ekgpVar, ejwi ejwiVar2) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = ejwiVar;
        this.e = ekgbVar;
        this.f = ekgpVar;
        this.g = ejwiVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final long a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final ejwi b() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final ejwi c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final ekgb d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final ekgp e() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dtqe) {
            dtqe dtqeVar = (dtqe) obj;
            if (this.a.equals(dtqeVar.f()) && this.b == dtqeVar.a() && this.c.equals(dtqeVar.g()) && this.d.equals(dtqeVar.c()) && ekjz.h(this.e, dtqeVar.d()) && ekmi.m(this.f, dtqeVar.e()) && this.g.equals(dtqeVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final String f() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtqe
    public final String g() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        long j = this.b;
        return (((((((((((iHashCode * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ImportFilesRequest{groupName=" + this.a + ", buildId=" + this.b + ", variantId=" + this.c + ", customPropertyOptional=" + String.valueOf(this.d) + ", updatedDataFileList=" + this.e.toString() + ", inlineFileMap=" + ekmi.g(this.f) + ", accountOptional=" + String.valueOf(this.g) + "}";
    }
}
