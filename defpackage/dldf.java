package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dldf implements dlfg {
    public final String a;
    public final Uri b;
    public final fdae c;
    private final boolean d = false;
    private final fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dldf(String str, Uri uri, fdae fdaeVar, fdae fdaeVar2) {
        this.a = str;
        this.b = uri;
        this.c = fdaeVar;
        this.e = fdaeVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR 
      (wrap:java.lang.String:0x0002: IGET (r3v0 dldf) A[WRAPPED] (LINE:3) dldf.a java.lang.String)
      (wrap:android.net.Uri:0x0004: IGET (r3v0 dldf) A[WRAPPED] (LINE:5) dldf.b android.net.Uri)
      (r4v0 fdae)
      (wrap:fdae:0x0006: IGET (r3v0 dldf) A[WRAPPED] (LINE:7) dldf.e fdae)
     A[MD:(java.lang.String, android.net.Uri, fdae, fdae):void (m)] (LINE:9) call: dldf.<init>(java.lang.String, android.net.Uri, fdae, fdae):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ dldf b(dldf dldfVar, fdae fdaeVar) {
        return new dldf(dldfVar.a, dldfVar.b, fdaeVar, dldfVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlfg
    public final fdae a() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dldf)) {
            return false;
        }
        dldf dldfVar = (dldf) obj;
        if (!fdbq.f(this.a, dldfVar.a) || !fdbq.f(this.b, dldfVar.b) || !fdbq.f(this.c, dldfVar.c)) {
            return false;
        }
        boolean z = dldfVar.d;
        return fdbq.f(this.e, dldfVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + 1237) * 31) + this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "StickerSuggestionUiData(contentDescription=" + this.a + ", uri=" + this.b + ", onClick=" + this.c + ", closeable=false, onClose=" + this.e + ")";
    }
}
