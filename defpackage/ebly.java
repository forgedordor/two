package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebly extends ebma {
    public eblz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebly() {
        this.e = "tel";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return this.a.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b() {
        return this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma, defpackage.ebmd
    public final String c() {
        return this.e + ":" + this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma, defpackage.ebmd
    public final Object clone() {
        ebly eblyVar = new ebly();
        eblyVar.e = this.e;
        eblz eblzVar = this.a;
        if (eblzVar != null) {
            eblyVar.a = (eblz) eblzVar.clone();
        }
        return eblyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final String d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ebly)) {
            return false;
        }
        ebly eblyVar = (ebly) obj;
        eblz eblzVar = this.a;
        if (eblzVar == null && eblyVar.a != null) {
            return false;
        }
        if (eblzVar == null || eblzVar.equals(eblyVar.a)) {
            return super.equals(obj);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final void h(String str) {
        eblz eblzVar = this.a;
        eblzVar.c.e(new ebmj("method", str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final int hashCode() {
        int iHashCode = super.hashCode();
        eblz eblzVar = this.a;
        return eblzVar != null ? (iHashCode * 37) + eblzVar.hashCode() : iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final boolean l() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebma
    public final String toString() {
        return c();
    }
}
