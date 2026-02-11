package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amtq extends amuv {
    private final String a;
    private final Uri b;
    private final amyb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amtq(String str, Uri uri, amyb amybVar) {
        this.a = str;
        this.b = uri;
        this.c = amybVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amvr
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amuv, defpackage.amsv
    public final Uri c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amsv
    public final Uri e() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof amuv) {
            amuv amuvVar = (amuv) obj;
            if (this.a.equals(amuvVar.b()) && this.b.equals(amuvVar.e())) {
                amuvVar.c();
                amyb amybVar = this.c;
                if (amybVar != null ? amybVar.equals(amuvVar.fm()) : amuvVar.fm() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amuv, defpackage.amsv
    public final amyb fm() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        amyb amybVar = this.c;
        return (iHashCode * (-721379959)) ^ (amybVar == null ? 0 : amybVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        amyb amybVar = this.c;
        return "BugleUnsupportedAttachmentContent{contentType=" + this.a + ", uri=" + this.b.toString() + ", originalUri=null, progress=" + String.valueOf(amybVar) + "}";
    }
}
