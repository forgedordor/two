package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class brlo extends dqpd implements dqpf {
    public String a;
    public ezgi d;
    public MessageIdType b = bary.a;
    public long c = 0;
    public ezan e = ezan.UNKNOWN_SUGGESTION_TYPE;
    public ezai f = ezai.UNKNOWN_STATUS;
    public ezaj g = ezaj.UNCONSUMED;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected brlo() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "P2pSuggestionsTable [_id: %s,\n  target_message_id: %s,\n  generated_timestamp: %s,\n  suggestion: %s,\n  smart_suggestion_type: %s,\n  suggestion_status: %s,\n  consumption_state: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = brnk.c().intValue();
        MessageIdType messageIdType = this.b;
        if (messageIdType == null || messageIdType.equals(bary.a)) {
            contentValues.putNull("target_message_id");
        } else {
            contentValues.put("target_message_id", Long.valueOf(bary.a(this.b)));
        }
        contentValues.put("generated_timestamp", Long.valueOf(this.c));
        ezgi ezgiVar = this.d;
        contentValues.put("suggestion", ezgiVar == null ? null : ezgiVar.toByteArray());
        ezan ezanVar = this.e;
        if (ezanVar == null) {
            contentValues.putNull("smart_suggestion_type");
        } else {
            contentValues.put("smart_suggestion_type", Integer.valueOf(ezanVar.a()));
        }
        ezai ezaiVar = this.f;
        if (ezaiVar == null) {
            contentValues.putNull("suggestion_status");
        } else {
            contentValues.put("suggestion_status", Integer.valueOf(ezaiVar.a()));
        }
        if (iIntValue >= 53080) {
            ezaj ezajVar = this.g;
            if (ezajVar == null) {
                contentValues.putNull("consumption_state");
            } else {
                contentValues.put("consumption_state", Integer.valueOf(ezajVar.a()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        brmt brmtVar = (brmt) ((brml) dqqjVar);
        aC();
        this.cN = brmtVar.cV();
        if (brmtVar.dj(0)) {
            this.a = brmtVar.j();
            fN(0);
        }
        if (brmtVar.dj(1)) {
            this.b = brmtVar.e();
            fN(1);
        }
        if (brmtVar.dj(2)) {
            this.c = brmtVar.c();
            fN(2);
        }
        if (brmtVar.dj(3)) {
            this.d = brmtVar.i();
            fN(3);
        }
        if (brmtVar.dj(4)) {
            this.e = brmtVar.h();
            fN(4);
        }
        if (brmtVar.dj(5)) {
            this.f = brmtVar.f();
            fN(5);
        }
        if (brmtVar.dj(6)) {
            this.g = brmtVar.g();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof brlo)) {
            return false;
        }
        brlo brloVar = (brlo) obj;
        return super.aE(brloVar.cN) && Objects.equals(this.a, brloVar.a) && Objects.equals(this.b, brloVar.b) && this.c == brloVar.c && Objects.equals(this.d, brloVar.d) && this.e == brloVar.e && this.f == brloVar.f && this.g == brloVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "p2p_suggestions", dqru.m(new String[]{"target_message_id", "generated_timestamp", "suggestion", "smart_suggestion_type", "suggestion_status", "consumption_state"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "p2p_suggestions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, Long.valueOf(this.c), this.d, this.e, this.f, this.g, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new brln(this).get();
        Long lValueOf = Long.valueOf(this.c);
        ezgi ezgiVar = this.d;
        byte[] byteArray = ezgiVar == null ? null : ezgiVar.toByteArray();
        ezan ezanVar = this.e;
        Object objValueOf = ezanVar == null ? 0 : String.valueOf(ezanVar.a());
        ezai ezaiVar = this.f;
        Object objValueOf2 = ezaiVar == null ? 0 : String.valueOf(ezaiVar.a());
        ezaj ezajVar = this.g;
        Object[] objArr = {obj, lValueOf, byteArray, objValueOf, objValueOf2, ezajVar == null ? 0 : String.valueOf(ezajVar.a())};
        sb.append('(');
        for (int i = 0; i < 6; i++) {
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
    public final MessageIdType k() {
        aA(1, "target_message_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezai m() {
        aA(5, "suggestion_status");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezaj n() {
        aA(6, "consumption_state");
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezan o() {
        aA(4, "smart_suggestion_type");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezgi p() {
        aA(3, "suggestion");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String q() {
        aA(0, "_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "P2pSuggestionsTable -- REDACTED") : a();
    }
}
