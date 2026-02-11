package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdem {
    public final long a;
    public final SmartSuggestionData b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdem(long j, SmartSuggestionData smartSuggestionData) {
        this.a = j;
        this.b = smartSuggestionData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdem)) {
            return false;
        }
        cdem cdemVar = (cdem) obj;
        return this.a == cdemVar.a && fdbq.f(this.b, cdemVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SmartSuggestionLoggingInfo(timestamp=" + this.a + ", suggestion=" + this.b + ")";
    }
}
