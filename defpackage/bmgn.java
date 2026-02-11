package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.time.Instant;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmgn extends dqpd implements dqpf {
    public long a;
    public crws b = crws.b(0);
    public Instant c = Instant.EPOCH;
    public crwi d = crwi.b(0);
    public Instant e = Instant.EPOCH;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmgn() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "A2pConversationSubscriptionsTable [participant_id: %s,\n  conversation_toolstone_state: %s,\n  conversation_toolstone_last_dismiss_timestamp: %s,\n  conversation_subscription_state: %s,\n  last_action_timestamp: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bmhw.c().intValue();
        dqru.u(contentValues, "participant_id", this.a);
        crws crwsVar = this.b;
        if (crwsVar == null) {
            contentValues.putNull("conversation_toolstone_state");
        } else {
            contentValues.put("conversation_toolstone_state", Integer.valueOf(crwsVar.a()));
        }
        if (iIntValue >= 61030) {
            Instant instant = this.c;
            if (instant == null) {
                contentValues.putNull("conversation_toolstone_last_dismiss_timestamp");
            } else {
                contentValues.put("conversation_toolstone_last_dismiss_timestamp", Long.valueOf(bart.a(instant)));
            }
        }
        crwi crwiVar = this.d;
        if (crwiVar == null) {
            contentValues.putNull("conversation_subscription_state");
        } else {
            contentValues.put("conversation_subscription_state", Integer.valueOf(crwiVar.a()));
        }
        Instant instant2 = this.e;
        if (instant2 == null) {
            contentValues.putNull("last_action_timestamp");
        } else {
            contentValues.put("last_action_timestamp", Long.valueOf(bart.a(instant2)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmhk bmhkVar = (bmhk) ((bmhe) dqqjVar);
        aC();
        this.cN = bmhkVar.cV();
        if (bmhkVar.dj(0)) {
            this.a = bmhkVar.c();
            fN(0);
        }
        if (bmhkVar.dj(1)) {
            this.b = bmhkVar.f();
            fN(1);
        }
        if (bmhkVar.dj(2)) {
            this.c = bmhkVar.g();
            fN(2);
        }
        if (bmhkVar.dj(3)) {
            this.d = bmhkVar.e();
            fN(3);
        }
        if (bmhkVar.dj(4)) {
            this.e = bmhkVar.h();
            fN(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmgn)) {
            return false;
        }
        bmgn bmgnVar = (bmgn) obj;
        return super.aE(bmgnVar.cN) && this.a == bmgnVar.a && this.b == bmgnVar.b && Objects.equals(this.c, bmgnVar.c) && this.d == bmgnVar.d && Objects.equals(this.e, bmgnVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "a2p_conversation_subscriptions", dqru.m(new String[]{"participant_id", "conversation_toolstone_state", "conversation_toolstone_last_dismiss_timestamp", "conversation_subscription_state", "last_action_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "a2p_conversation_subscriptions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, this.c, this.d, this.e, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(this.a);
        crws crwsVar = this.b;
        Object objValueOf = crwsVar == null ? obj : String.valueOf(crwsVar.a());
        Long lValueOf2 = Long.valueOf(bart.a(this.c));
        crwi crwiVar = this.d;
        Object[] objArr = {lValueOf, objValueOf, lValueOf2, crwiVar != null ? String.valueOf(crwiVar.a()) : 0, Long.valueOf(bart.a(this.e))};
        sb.append('(');
        for (int i = 0; i < 5; i++) {
            Object obj = objArr[i];
            if (obj instanceof Number) {
                sb.append(String.valueOf(obj));
            } else if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str));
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
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "A2pConversationSubscriptionsTable -- REDACTED") : a();
    }
}
