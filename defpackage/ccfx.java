package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccfx {
    public final List a;
    public final ccfw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccfx(List list, ccfw ccfwVar) {
        this.a = list;
        this.b = ccfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccfx)) {
            return false;
        }
        ccfx ccfxVar = (ccfx) obj;
        return fdbq.f(this.a, ccfxVar.a) && fdbq.f(this.b, ccfxVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MlsKeyPackageList(claimableKeyPackages=" + this.a + ", lastResortKeyPackage=" + this.b + ")";
    }
}
