package defpackage;

import android.text.SpannableStringBuilder;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aavb extends aavd {
    public final SpannableStringBuilder a;
    public final aarx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aavb(SpannableStringBuilder spannableStringBuilder, aarx aarxVar) {
        this.a = spannableStringBuilder;
        this.b = aarxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aavd
    public final SpannableStringBuilder a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aavd
    public final aarx b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aavd) {
            aavd aavdVar = (aavd) obj;
            if (this.a.equals(aavdVar.a()) && this.b.equals(aavdVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        aarx aarxVar = this.b;
        return "RedactedEditResult{editedText=" + this.a.toString() + ", editDistance=" + aarxVar.toString() + "}";
    }
}
