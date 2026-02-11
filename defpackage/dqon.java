package defpackage;

import android.content.ContentValues;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqon extends dqst {
    private final ContentValues a;
    private final Consumer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqon(ContentValues contentValues, Consumer consumer) {
        this.a = contentValues;
        this.b = consumer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqst
    public final ContentValues a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqst
    public final Consumer b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dqst) {
            dqst dqstVar = (dqst) obj;
            if (this.a.equals(dqstVar.a()) && this.b.equals(dqstVar.b())) {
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
        Consumer consumer = this.b;
        return "InsertParams{contentValues=" + this.a.toString() + ", consumer=" + consumer.toString() + "}";
    }
}
