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
public class bods extends dqpd implements dqpf {
    public long a;
    public MessageIdType b = bary.a;
    public int c = 0;
    public String d;
    public String e;
    public String f;
    public basd g;
    public basd h;
    public boolean i;
    public long j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bods() {
        basd basdVar = basd.a;
        this.g = basdVar;
        this.h = basdVar;
        this.i = false;
        this.j = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ConversationSuggestionsTable [_id: %s,\n  message_id: %s,\n  conversation_suggestion_type: %s,\n  properties: %s,\n  post_back_data: %s,\n  post_back_encoding: %s,\n  rcs_message_id: %s,\n  target_rcs_message_id: %s,\n  read: %s,\n  received_timestamp: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i), String.valueOf(this.j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bofr.c().intValue();
        MessageIdType messageIdType = this.b;
        if (messageIdType == null || messageIdType.equals(bary.a)) {
            contentValues.putNull("message_id");
        } else {
            contentValues.put("message_id", Long.valueOf(bary.a(this.b)));
        }
        contentValues.put("conversation_suggestion_type", Integer.valueOf(this.c));
        dqru.v(contentValues, "properties", this.d);
        dqru.v(contentValues, "post_back_data", this.e);
        dqru.v(contentValues, "post_back_encoding", this.f);
        if (iIntValue >= 11001) {
            basd basdVar = this.g;
            if (basdVar == null) {
                contentValues.putNull("rcs_message_id");
            } else {
                contentValues.put("rcs_message_id", basd.d(basdVar));
            }
        }
        if (iIntValue >= 12000) {
            basd basdVar2 = this.h;
            if (basdVar2 == null) {
                contentValues.putNull("target_rcs_message_id");
            } else {
                contentValues.put("target_rcs_message_id", basd.d(basdVar2));
            }
        }
        if (iIntValue >= 12000) {
            contentValues.put("read", Boolean.valueOf(this.i));
        }
        if (iIntValue >= 12000) {
            contentValues.put("received_timestamp", Long.valueOf(this.j));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bofe bofeVar = (bofe) ((boet) dqqjVar);
        aC();
        this.cN = bofeVar.cV();
        if (bofeVar.dj(0)) {
            this.a = bofeVar.e();
            fN(0);
        }
        if (bofeVar.dj(1)) {
            this.b = bofeVar.g();
            fN(1);
        }
        if (bofeVar.dj(2)) {
            this.c = bofeVar.c();
            fN(2);
        }
        if (bofeVar.dj(3)) {
            this.d = bofeVar.l();
            fN(3);
        }
        if (bofeVar.dj(4)) {
            this.e = bofeVar.j();
            fN(4);
        }
        if (bofeVar.dj(5)) {
            this.f = bofeVar.k();
            fN(5);
        }
        if (bofeVar.dj(6)) {
            this.g = bofeVar.h();
            fN(6);
        }
        if (bofeVar.dj(7)) {
            this.h = bofeVar.i();
            fN(7);
        }
        if (bofeVar.dj(8)) {
            this.i = bofeVar.m();
            fN(8);
        }
        if (bofeVar.dj(9)) {
            this.j = bofeVar.f();
            fN(9);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bods)) {
            return false;
        }
        bods bodsVar = (bods) obj;
        return super.aE(bodsVar.cN) && this.a == bodsVar.a && Objects.equals(this.b, bodsVar.b) && this.c == bodsVar.c && Objects.equals(this.d, bodsVar.d) && Objects.equals(this.e, bodsVar.e) && Objects.equals(this.f, bodsVar.f) && Objects.equals(this.g, bodsVar.g) && Objects.equals(this.h, bodsVar.h) && this.i == bodsVar.i && this.j == bodsVar.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "conversation_suggestions", dqru.m(new String[]{"message_id", "conversation_suggestion_type", "properties", "post_back_data", "post_back_encoding", "rcs_message_id", "target_rcs_message_id", "read", "received_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "conversation_suggestions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, this.e, this.f, this.g, this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {new bodr(this).get(), Integer.valueOf(this.c), this.d, this.e, this.f, basd.d(this.g), basd.d(this.h), Integer.valueOf(this.i ? 1 : 0), Long.valueOf(this.j)};
        sb.append('(');
        for (int i = 0; i < 9; i++) {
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
    public final int k() {
        aA(2, "conversation_suggestion_type");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageIdType m() {
        aA(1, "message_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final basd n() {
        aA(6, "rcs_message_id");
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final basd o() {
        aA(7, "target_rcs_message_id");
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String p() {
        aA(4, "post_back_data");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String q() {
        aA(5, "post_back_encoding");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String r() {
        aA(3, "properties");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ConversationSuggestionsTable -- REDACTED") : a();
    }
}
