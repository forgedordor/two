package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bqfr extends dqpd implements dqpf {
    public String a;
    public int c;
    public bqhg d;
    public bqhh e;
    public MessageIdType b = bary.a;
    public String f = "";
    public String g = "";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bqfr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "MessageLabelsTable [_id: %s,\n  message_id: %s,\n  label: %s,\n  confidence: %s,\n  source: %s,\n  intent: %s,\n  model_id: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bqhf.c().intValue();
        MessageIdType messageIdType = this.b;
        if (messageIdType == null || messageIdType.equals(bary.a)) {
            contentValues.putNull("message_id");
        } else {
            contentValues.put("message_id", Long.valueOf(bary.a(this.b)));
        }
        contentValues.put(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, Integer.valueOf(this.c));
        if (iIntValue >= 53060) {
            bqhg bqhgVar = this.d;
            if (bqhgVar == null) {
                contentValues.putNull("confidence");
            } else {
                contentValues.put("confidence", Integer.valueOf(bqhgVar.ordinal()));
            }
        }
        bqhh bqhhVar = this.e;
        if (bqhhVar == null) {
            contentValues.putNull("source");
        } else {
            contentValues.put("source", Integer.valueOf(bqhhVar.ordinal()));
        }
        if (iIntValue >= 58590) {
            dqru.v(contentValues, "intent", this.f);
        }
        dqru.v(contentValues, "model_id", this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bqgv bqgvVar = (bqgv) ((bqgn) dqqjVar);
        aC();
        this.cN = bqgvVar.cV();
        if (bqgvVar.dj(0)) {
            this.a = bqgvVar.i();
            fN(0);
        }
        if (bqgvVar.dj(1)) {
            this.b = bqgvVar.f();
            fN(1);
        }
        if (bqgvVar.dj(2)) {
            this.c = bqgvVar.e();
            fN(2);
        }
        if (bqgvVar.dj(3)) {
            this.d = bqgvVar.g();
            fN(3);
        }
        if (bqgvVar.dj(4)) {
            this.e = bqgvVar.h();
            fN(4);
        }
        if (bqgvVar.dj(5)) {
            this.f = bqgvVar.j();
            fN(5);
        }
        if (bqgvVar.dj(6)) {
            this.g = bqgvVar.k();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqfr)) {
            return false;
        }
        bqfr bqfrVar = (bqfr) obj;
        return super.aE(bqfrVar.cN) && Objects.equals(this.a, bqfrVar.a) && Objects.equals(this.b, bqfrVar.b) && this.c == bqfrVar.c && this.d == bqfrVar.d && this.e == bqfrVar.e && Objects.equals(this.f, bqfrVar.f) && Objects.equals(this.g, bqfrVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "message_labels", dqru.m(new String[]{"message_id", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, "confidence", "source", "intent", "model_id"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "message_labels";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        String str = this.a;
        MessageIdType messageIdType = this.b;
        Integer numValueOf = Integer.valueOf(this.c);
        bqhg bqhgVar = this.d;
        Integer numValueOf2 = Integer.valueOf(bqhgVar == null ? 0 : bqhgVar.ordinal());
        bqhh bqhhVar = this.e;
        return Objects.hash(dqqeVar2, str, messageIdType, numValueOf, numValueOf2, Integer.valueOf(bqhhVar == null ? 0 : bqhhVar.ordinal()), this.f, this.g, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bqfq(this).get();
        Integer numValueOf = Integer.valueOf(this.c);
        bqhg bqhgVar = this.d;
        Object objValueOf = bqhgVar == null ? obj : String.valueOf(bqhgVar.ordinal());
        bqhh bqhhVar = this.e;
        Object[] objArr = {obj, numValueOf, objValueOf, bqhhVar != null ? String.valueOf(bqhhVar.ordinal()) : 0, this.f, this.g};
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
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MessageLabelsTable -- REDACTED") : a();
    }
}
