package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cubm {
    public final String a;
    public final Pattern b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cubm() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cubm)) {
            return false;
        }
        cubm cubmVar = (cubm) obj;
        return fdbq.f(this.a, cubmVar.a) && fdbq.f(this.b, cubmVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Pattern pattern = this.b;
        return iHashCode + (pattern == null ? 0 : pattern.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "QueryWithHighlightPattern(query=" + this.a + ", highlightPattern=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cubm(String str, Pattern pattern) {
        str.getClass();
        this.a = str;
        this.b = pattern;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (""), (null java.util.regex.Pattern) A[MD:(java.lang.String, java.util.regex.Pattern):void (m)] (LINE:3) call: cubm.<init>(java.lang.String, java.util.regex.Pattern):void type: THIS */
    public /* synthetic */ cubm(byte[] bArr) {
        this("", null);
    }
}
