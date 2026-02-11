package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aofr {
    public final String a;
    public final Uri b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aofr() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aofr)) {
            return false;
        }
        aofr aofrVar = (aofr) obj;
        return fdbq.f(this.a, aofrVar.a) && fdbq.f(this.b, aofrVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SelfParticipantProperties(fullName=" + this.a + ", profilePhotoUri=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public aofr(String str, Uri uri) {
        uri.getClass();
        this.a = str;
        this.b = uri;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR (""), (wrap:android.net.Uri:0x0002: SGET  A[WRAPPED] android.net.Uri.EMPTY android.net.Uri) A[MD:(java.lang.String, android.net.Uri):void (m)] (LINE:3) call: aofr.<init>(java.lang.String, android.net.Uri):void type: THIS */
    public /* synthetic */ aofr(byte[] bArr) {
        this("", Uri.EMPTY);
    }
}
