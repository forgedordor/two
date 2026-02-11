package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bqcs extends dqpd implements dqpf {
    public long a;
    public UUID b = base.b();
    public bvds c;
    public String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bqcs() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "MessageDestinationsTable [_id: %s,\n  message_send_receive_attempt_id: %s,\n  message_destination_type: %s,\n  message_destination_raw: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        UUID uuid = this.b;
        if (uuid == null || uuid.equals(base.b())) {
            contentValues.putNull("message_send_receive_attempt_id");
        } else {
            contentValues.put("message_send_receive_attempt_id", base.a(this.b));
        }
        bvds bvdsVar = this.c;
        if (bvdsVar == null) {
            contentValues.putNull("message_destination_type");
        } else {
            contentValues.put("message_destination_type", Integer.valueOf(bvdsVar.ordinal()));
        }
        dqru.v(contentValues, "message_destination_raw", this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bqdo bqdoVar = (bqdo) ((bqdj) dqqjVar);
        aC();
        this.cN = bqdoVar.cV();
        if (bqdoVar.dj(0)) {
            this.a = bqdoVar.c();
            fN(0);
        }
        if (bqdoVar.dj(1)) {
            this.b = bqdoVar.g();
            fN(1);
        }
        if (bqdoVar.dj(2)) {
            this.c = bqdoVar.e();
            fN(2);
        }
        if (bqdoVar.dj(3)) {
            this.d = bqdoVar.f();
            fN(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqcs)) {
            return false;
        }
        bqcs bqcsVar = (bqcs) obj;
        return super.aE(bqcsVar.cN) && this.a == bqcsVar.a && Objects.equals(this.b, bqcsVar.b) && this.c == bqcsVar.c && Objects.equals(this.d, bqcsVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "message_destinations", dqru.m(new String[]{"message_send_receive_attempt_id", "message_destination_type", "message_destination_raw"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "message_destinations";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        UUID uuid = this.b;
        bvds bvdsVar = this.c;
        return Objects.hash(dqqeVar2, lValueOf, uuid, Integer.valueOf(bvdsVar == null ? 0 : bvdsVar.ordinal()), this.d, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bqcr(this).get();
        bvds bvdsVar = this.c;
        Object[] objArr = {obj, bvdsVar == null ? 0 : String.valueOf(bvdsVar.ordinal()), this.d};
        sb.append('(');
        for (int i = 0; i < 3; i++) {
            Object obj2 = objArr[i];
            if (obj2 instanceof Number) {
                sb.append(String.valueOf(obj2));
            } else if (obj2 instanceof String) {
                String str = (String) obj2;
                if (str.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str));
                } else {
                    list.add(obj2);
                    sb.append('?');
                }
            }
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        sb.append(')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final /* bridge */ /* synthetic */ Object j() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MessageDestinationsTable -- REDACTED") : a();
    }
}
