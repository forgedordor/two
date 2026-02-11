package defpackage;

/* compiled from: PG */
@Deprecated
/* loaded from: classes.dex */
public class nqt implements mbs {
    public final String a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nqt(String str, String str2) {
        this.a = ejuf.d(str);
        this.b = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mbs
    public final /* synthetic */ mau a() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    @Override // defpackage.mbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(mbq mbqVar) {
        switch (this.a) {
            case "TITLE":
                mbqVar.a = this.b;
                break;
            case "ARTIST":
                mbqVar.b = this.b;
                break;
            case "ALBUM":
                mbqVar.c = this.b;
                break;
            case "ALBUMARTIST":
                mbqVar.d = this.b;
                break;
            case "TRACKNUMBER":
                Integer numG = eonc.g(this.b);
                if (numG != null) {
                    mbqVar.h = numG;
                    break;
                }
                break;
            case "TOTALTRACKS":
                Integer numG2 = eonc.g(this.b);
                if (numG2 != null) {
                    mbqVar.i = numG2;
                    break;
                }
                break;
            case "DISCNUMBER":
                Integer numG3 = eonc.g(this.b);
                if (numG3 != null) {
                    mbqVar.u = numG3;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numG4 = eonc.g(this.b);
                if (numG4 != null) {
                    mbqVar.v = numG4;
                    break;
                }
                break;
            case "GENRE":
                mbqVar.w = this.b;
                break;
            case "DESCRIPTION":
                mbqVar.e = this.b;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mbs
    public final /* synthetic */ byte[] c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nqt nqtVar = (nqt) obj;
            if (this.a.equals(nqtVar.a) && this.b.equals(nqtVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() + 527) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
