package defpackage;

import android.database.Cursor;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxtv extends bxut {
    public final Cursor a;
    public final ekhx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxtv(Cursor cursor, ekhx ekhxVar) {
        this.a = cursor;
        if (ekhxVar == null) {
            throw new NullPointerException("Null conversationsWithNoMatchingParts");
        }
        this.b = ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxut
    public final Cursor a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxut
    public final ekhx b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bxut) {
            bxut bxutVar = (bxut) obj;
            if (this.a.equals(bxutVar.a()) && this.b.equals(bxutVar.b())) {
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
        ekhx ekhxVar = this.b;
        return "ConversationSearchResults{cursor=" + this.a.toString() + ", conversationsWithNoMatchingParts=" + ekhxVar.toString() + "}";
    }
}
