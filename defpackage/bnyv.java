package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.dqpd;
import j$.time.Instant;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bnyv extends dqpd implements dqpf {
    public String a;
    public long c;
    public String d;
    public long f;
    public boolean g;
    public Instant b = Instant.EPOCH;
    public ConversationIdType e = barn.a;
    public auej h = auej.UNKNOWN_STATE;
    public bbaj i = bbaj.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bnyv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ConversationParticipantsAuditLogTable [_id: %s,\n  operation_datetime: %s,\n  operation_type: %s,\n  conversation_participants_id: %s,\n  conversation_id: %s,\n  participant_id: %s,\n  is_normalized: %s,\n  rcs_group_join_status: %s,\n  last_modified_by_key: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = boal.c().intValue();
        Instant instant = this.b;
        if (instant == null) {
            contentValues.putNull("operation_datetime");
        } else {
            contentValues.put("operation_datetime", Long.valueOf(bart.a(instant)));
        }
        contentValues.put("operation_type", Long.valueOf(this.c));
        dqru.v(contentValues, "conversation_participants_id", this.d);
        ConversationIdType conversationIdType = this.e;
        if (conversationIdType == null) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(conversationIdType)));
        }
        contentValues.put("participant_id", Long.valueOf(this.f));
        contentValues.put("is_normalized", Boolean.valueOf(this.g));
        auej auejVar = this.h;
        if (auejVar == null) {
            contentValues.putNull("rcs_group_join_status");
        } else {
            contentValues.put("rcs_group_join_status", Integer.valueOf(auejVar.e));
        }
        if (iIntValue >= 59440) {
            bbaj bbajVar = this.i;
            if (bbajVar == null) {
                contentValues.putNull("last_modified_by_key");
            } else {
                contentValues.put("last_modified_by_key", bbam.c(bbajVar));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        boad boadVar = (boad) ((bnzt) dqqjVar);
        aC();
        this.cN = boadVar.cV();
        if (boadVar.dj(0)) {
            this.a = boadVar.k();
            fN(0);
        }
        if (boadVar.dj(1)) {
            this.b = boadVar.i();
            fN(1);
        }
        if (boadVar.dj(2)) {
            this.c = boadVar.c();
            fN(2);
        }
        if (boadVar.dj(3)) {
            this.d = boadVar.j();
            fN(3);
        }
        if (boadVar.dj(4)) {
            this.e = boadVar.g();
            fN(4);
        }
        if (boadVar.dj(5)) {
            this.f = boadVar.e();
            fN(5);
        }
        if (boadVar.dj(6)) {
            this.g = boadVar.l();
            fN(6);
        }
        if (boadVar.dj(7)) {
            this.h = boadVar.f();
            fN(7);
        }
        if (boadVar.dj(8)) {
            this.i = boadVar.h();
            fN(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bnyv)) {
            return false;
        }
        bnyv bnyvVar = (bnyv) obj;
        return super.aE(bnyvVar.cN) && Objects.equals(this.a, bnyvVar.a) && Objects.equals(this.b, bnyvVar.b) && this.c == bnyvVar.c && Objects.equals(this.d, bnyvVar.d) && Objects.equals(this.e, bnyvVar.e) && this.f == bnyvVar.f && this.g == bnyvVar.g && this.h == bnyvVar.h && Objects.equals(this.i, bnyvVar.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "conversation_participants_audit_log", dqru.m(new String[]{"operation_datetime", "operation_type", "conversation_participants_id", "conversation_id", "participant_id", "is_normalized", "rcs_group_join_status", "last_modified_by_key"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "conversation_participants_audit_log";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, Long.valueOf(this.c), this.d, this.e, Long.valueOf(this.f), Boolean.valueOf(this.g), this.h, this.i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(bart.a(this.b));
        Long lValueOf2 = Long.valueOf(this.c);
        String str = this.d;
        Long lValueOf3 = Long.valueOf(barn.a(this.e));
        Long lValueOf4 = Long.valueOf(this.f);
        Integer numValueOf = Integer.valueOf(this.g ? 1 : 0);
        auej auejVar = this.h;
        Object[] objArr = {lValueOf, lValueOf2, str, lValueOf3, lValueOf4, numValueOf, auejVar == null ? 0 : String.valueOf(auejVar.e), bbam.c(this.i)};
        sb.append('(');
        for (int i = 0; i < 8; i++) {
            Object obj = objArr[i];
            if (obj instanceof Number) {
                sb.append(String.valueOf(obj));
            } else if (obj instanceof String) {
                String str2 = (String) obj;
                if (str2.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str2));
                } else {
                    list.add(obj);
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
    public final long k() {
        aA(5, "participant_id");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ConversationParticipantsAuditLogTable -- REDACTED") : a();
    }
}
