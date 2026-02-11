package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpru extends dqpd implements dqpf {
    public long a;
    public String c;
    public String d;
    public boolean f;
    public cdpi g;
    public ConversationIdType b = barn.a;
    public boolean e = true;
    public long h = 0;
    public long i = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bpru() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "LighterConversationsTable [_id: %s,\n  conversation_id: %s,\n  business_id: %s,\n  lighter_conversation_id_json: %s,\n  read: %s,\n  is_last_message_outgoing: %s,\n  conversation_status: %s,\n  last_action_timestamp: %s,\n  sync_timestamp_ms: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bpto.c().intValue();
        ConversationIdType conversationIdType = this.b;
        if (conversationIdType == null || conversationIdType.equals(barn.a)) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(this.b)));
        }
        dqru.v(contentValues, "business_id", this.c);
        dqru.v(contentValues, "lighter_conversation_id_json", this.d);
        if (iIntValue >= 58700) {
            contentValues.put("read", Boolean.valueOf(this.e));
        }
        if (iIntValue >= 58810) {
            contentValues.put("is_last_message_outgoing", Boolean.valueOf(this.f));
        }
        if (iIntValue >= 59030) {
            cdpi cdpiVar = this.g;
            if (cdpiVar == null) {
                contentValues.putNull("conversation_status");
            } else {
                contentValues.put("conversation_status", Integer.valueOf(cdpiVar.ordinal()));
            }
        }
        if (iIntValue >= 59040) {
            contentValues.put("last_action_timestamp", Long.valueOf(this.h));
        }
        if (iIntValue >= 59100) {
            contentValues.put("sync_timestamp_ms", Long.valueOf(this.i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bptd bptdVar = (bptd) ((bpst) dqqjVar);
        aC();
        this.cN = bptdVar.cV();
        if (bptdVar.dj(0)) {
            this.a = bptdVar.e();
            fN(0);
        }
        if (bptdVar.dj(1)) {
            this.b = bptdVar.h();
            fN(1);
        }
        if (bptdVar.dj(2)) {
            this.c = bptdVar.j();
            fN(2);
        }
        if (bptdVar.dj(3)) {
            this.d = bptdVar.k();
            fN(3);
        }
        if (bptdVar.dj(4)) {
            this.e = bptdVar.m();
            fN(4);
        }
        if (bptdVar.dj(5)) {
            this.f = bptdVar.l();
            fN(5);
        }
        if (bptdVar.dj(6)) {
            this.g = bptdVar.i();
            fN(6);
        }
        if (bptdVar.dj(7)) {
            this.h = bptdVar.f();
            fN(7);
        }
        if (bptdVar.dj(8)) {
            this.i = bptdVar.g();
            fN(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bpru)) {
            return false;
        }
        bpru bpruVar = (bpru) obj;
        return super.aE(bpruVar.cN) && this.a == bpruVar.a && Objects.equals(this.b, bpruVar.b) && Objects.equals(this.c, bpruVar.c) && Objects.equals(this.d, bpruVar.d) && this.e == bpruVar.e && this.f == bpruVar.f && this.g == bpruVar.g && this.h == bpruVar.h && this.i == bpruVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "lighter_conversations_table", dqru.m(new String[]{"conversation_id", "business_id", "lighter_conversation_id_json", "read", "is_last_message_outgoing", "conversation_status", "last_action_timestamp", "sync_timestamp_ms"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "lighter_conversations_table";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        ConversationIdType conversationIdType = this.b;
        String str = this.c;
        String str2 = this.d;
        Boolean boolValueOf = Boolean.valueOf(this.e);
        Boolean boolValueOf2 = Boolean.valueOf(this.f);
        cdpi cdpiVar = this.g;
        return Objects.hash(dqqeVar2, lValueOf, conversationIdType, str, str2, boolValueOf, boolValueOf2, Integer.valueOf(cdpiVar == null ? 0 : cdpiVar.ordinal()), Long.valueOf(this.h), Long.valueOf(this.i), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bprt(this).get();
        String str = this.c;
        String str2 = this.d;
        Integer numValueOf = Integer.valueOf(this.e ? 1 : 0);
        Integer numValueOf2 = Integer.valueOf(this.f ? 1 : 0);
        cdpi cdpiVar = this.g;
        Object[] objArr = {obj, str, str2, numValueOf, numValueOf2, cdpiVar == null ? 0 : String.valueOf(cdpiVar.ordinal()), Long.valueOf(this.h), Long.valueOf(this.i)};
        sb.append('(');
        for (int i = 0; i < 8; i++) {
            Object obj2 = objArr[i];
            if (obj2 instanceof Number) {
                sb.append(String.valueOf(obj2));
            } else if (obj2 instanceof String) {
                String str3 = (String) obj2;
                if (str3.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str3));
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "LighterConversationsTable -- REDACTED") : a();
    }
}
