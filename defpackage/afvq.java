package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afvq {
    public final String a;
    public final Pattern b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvq() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afvq)) {
            return false;
        }
        afvq afvqVar = (afvq) obj;
        return fdbq.f(this.a, afvqVar.a) && fdbq.f(this.b, afvqVar.b);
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
    public afvq(String str, Pattern pattern) {
        str.getClass();
        this.a = str;
        this.b = pattern;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (""), (null java.util.regex.Pattern) A[MD:(java.lang.String, java.util.regex.Pattern):void (m)] (LINE:3) call: afvq.<init>(java.lang.String, java.util.regex.Pattern):void type: THIS */
    public /* synthetic */ afvq(byte[] bArr) {
        this("", null);
    }
}
