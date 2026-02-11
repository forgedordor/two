package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afvp {
    public final String a;
    public final List b;
    public final Pattern c;
    public final dzub d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvp() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afvp)) {
            return false;
        }
        afvp afvpVar = (afvp) obj;
        return fdbq.f(this.a, afvpVar.a) && fdbq.f(this.b, afvpVar.b) && fdbq.f(this.c, afvpVar.c) && fdbq.f(this.d, afvpVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        Pattern pattern = this.c;
        int iHashCode2 = ((iHashCode * 31) + (pattern == null ? 0 : pattern.hashCode())) * 31;
        dzub dzubVar = this.d;
        return iHashCode2 + (dzubVar != null ? dzubVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PersonalSearchResults(query=" + this.a + ", contacts=" + this.b + ", highlightPattern=" + this.c + ", timer=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afvp(String str, List list, Pattern pattern, dzub dzubVar) {
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = pattern;
        this.d = dzubVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR (""), (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo), (null java.util.regex.Pattern), (null dzub) A[MD:(java.lang.String, java.util.List, java.util.regex.Pattern, dzub):void (m)] (LINE:3) call: afvp.<init>(java.lang.String, java.util.List, java.util.regex.Pattern, dzub):void type: THIS */
    public /* synthetic */ afvp(byte[] bArr) {
        this("", fcvo.a, null, null);
    }
}
