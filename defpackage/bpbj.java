package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpbj extends dqpd implements dqpf {
    public String b;
    public wry c;
    public String d;
    public String f;
    public ConversationIdType a = barn.a;
    public boolean e = false;
    public boolean g = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bpbj() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "DraftsTable [conversation_id: %s,\n  text: %s,\n  attachments: %s,\n  subject: %s,\n  is_urgent: %s,\n  replied_to_message_id: %s,\n  is_encrypted: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bpcy.c().intValue();
        ConversationIdType conversationIdType = this.a;
        if (conversationIdType == null || conversationIdType.equals(barn.a)) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(this.a)));
        }
        dqru.v(contentValues, ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, this.b);
        if (iIntValue >= 59420) {
            wry wryVar = this.c;
            if (wryVar == null) {
                contentValues.putNull("attachments");
            } else {
                contentValues.put("attachments", wryVar.toByteArray());
            }
        }
        if (iIntValue >= 59170) {
            dqru.v(contentValues, "subject", this.d);
        }
        if (iIntValue >= 59170) {
            contentValues.put("is_urgent", Boolean.valueOf(this.e));
        }
        if (iIntValue >= 59540) {
            dqru.v(contentValues, "replied_to_message_id", this.f);
        }
        if (iIntValue >= 59720) {
            contentValues.put("is_encrypted", Boolean.valueOf(this.g));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bpcm bpcmVar = (bpcm) ((bpce) dqqjVar);
        aC();
        this.cN = bpcmVar.cV();
        if (bpcmVar.dj(0)) {
            this.a = bpcmVar.e();
            fN(0);
        }
        if (bpcmVar.dj(1)) {
            this.b = bpcmVar.h();
            fN(1);
        }
        if (bpcmVar.dj(2)) {
            this.c = bpcmVar.c();
            fN(2);
        }
        if (bpcmVar.dj(3)) {
            this.d = bpcmVar.g();
            fN(3);
        }
        if (bpcmVar.dj(4)) {
            this.e = bpcmVar.j();
            fN(4);
        }
        if (bpcmVar.dj(5)) {
            this.f = bpcmVar.f();
            fN(5);
        }
        if (bpcmVar.dj(6)) {
            this.g = bpcmVar.i();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bpbj)) {
            return false;
        }
        bpbj bpbjVar = (bpbj) obj;
        return super.aE(bpbjVar.cN) && Objects.equals(this.a, bpbjVar.a) && Objects.equals(this.b, bpbjVar.b) && Objects.equals(this.c, bpbjVar.c) && Objects.equals(this.d, bpbjVar.d) && this.e == bpbjVar.e && Objects.equals(this.f, bpbjVar.f) && this.g == bpbjVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "drafts", dqru.m(new String[]{"conversation_id", ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, "attachments", "subject", "is_urgent", "replied_to_message_id", "is_encrypted"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "drafts";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, this.d, Boolean.valueOf(this.e), this.f, Boolean.valueOf(this.g), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bpbi(this).get();
        String str = this.b;
        wry wryVar = this.c;
        Object[] objArr = {obj, str, wryVar == null ? null : wryVar.toByteArray(), this.d, Integer.valueOf(this.e ? 1 : 0), this.f, Integer.valueOf(this.g ? 1 : 0)};
        sb.append('(');
        for (int i = 0; i < 7; i++) {
            Object obj2 = objArr[i];
            if (obj2 instanceof Number) {
                sb.append(String.valueOf(obj2));
            } else if (obj2 instanceof String) {
                String str2 = (String) obj2;
                if (str2.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str2));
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
        return k(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Long k(final int i) {
        final dqsy dqsyVarB = bpcy.b();
        return Long.valueOf(dqru.b(bpcy.b(), "drafts", this, new Function() { // from class: bpbe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(dqsyVarB.Q("drafts", (dqst) obj, i));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Consumer() { // from class: bpbf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ eiju m() {
        return eijx.g(new Callable() { // from class: dqpe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.j();
            }
        }, (Executor) ((dqoj) dqru.c).h.get());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "DraftsTable -- REDACTED") : a();
    }
}
