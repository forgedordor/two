package defpackage;

import android.content.ContentValues;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chif extends chil {
    public final long a;
    public final UUID b;
    public final fhaz c;
    public final chia d;
    public final chhu e;
    public final chhz f;
    public final ContentValues g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chif(long j, UUID uuid, fhaz fhazVar, chia chiaVar, chhu chhuVar, chhz chhzVar, ContentValues contentValues) {
        chhuVar.getClass();
        chhzVar.getClass();
        contentValues.getClass();
        this.a = j;
        this.b = uuid;
        this.c = fhazVar;
        this.d = chiaVar;
        this.e = chhuVar;
        this.f = chhzVar;
        this.g = contentValues;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap:long:0x0000: IGET (r9v0 chif) A[WRAPPED] (LINE:1) chif.a long)
      (wrap:java.util.UUID:0x0002: IGET (r9v0 chif) A[WRAPPED] (LINE:3) chif.b java.util.UUID)
      (wrap:fhaz:0x0004: IGET (r9v0 chif) A[WRAPPED] (LINE:5) chif.c fhaz)
      (wrap:chia:0x0006: IGET (r9v0 chif) A[WRAPPED] (LINE:7) chif.d chia)
      (wrap:chhu:0x0008: IGET (r9v0 chif) A[WRAPPED] (LINE:9) chif.e chhu)
      (r10v0 chhz)
      (wrap:android.content.ContentValues:0x000a: IGET (r9v0 chif) A[WRAPPED] (LINE:11) chif.g android.content.ContentValues)
     A[MD:(long, java.util.UUID, fhaz, chia, chhu, chhz, android.content.ContentValues):void (m)] (LINE:16) call: chif.<init>(long, java.util.UUID, fhaz, chia, chhu, chhz, android.content.ContentValues):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ chif a(chif chifVar, chhz chhzVar) {
        return new chif(chifVar.a, chifVar.b, chifVar.c, chifVar.d, chifVar.e, chhzVar, chifVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chif)) {
            return false;
        }
        chif chifVar = (chif) obj;
        return this.a == chifVar.a && fdbq.f(this.b, chifVar.b) && fdbq.f(this.c, chifVar.c) && fdbq.f(this.d, chifVar.d) && fdbq.f(this.e, chifVar.e) && fdbq.f(this.f, chifVar.f) && fdbq.f(this.g, chifVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return (((((((((((((int) (j ^ (j >>> 32))) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BugleData(xMessageId=" + this.a + ", persistenceId=" + this.b + ", traceId=" + this.c + ", parsedSmsData=" + this.d + ", conversationData=" + this.e + ", messageState=" + this.f + ", messageValues=" + this.g + ")";
    }
}
