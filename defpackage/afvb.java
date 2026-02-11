package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afvb {
    public final String a;
    public final List b;
    public final Pattern c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvb() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afvb)) {
            return false;
        }
        afvb afvbVar = (afvb) obj;
        return fdbq.f(this.a, afvbVar.a) && fdbq.f(this.b, afvbVar.b) && fdbq.f(this.c, afvbVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        Pattern pattern = this.c;
        return (iHashCode * 31) + (pattern == null ? 0 : pattern.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BasicSearchResults(query=" + this.a + ", contacts=" + this.b + ", highlightPattern=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afvb(String str, List list, Pattern pattern) {
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = pattern;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR (""), (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo), (null java.util.regex.Pattern) A[MD:(java.lang.String, java.util.List, java.util.regex.Pattern):void (m)] (LINE:3) call: afvb.<init>(java.lang.String, java.util.List, java.util.regex.Pattern):void type: THIS */
    public /* synthetic */ afvb(byte[] bArr) {
        this("", fcvo.a, null);
    }
}
