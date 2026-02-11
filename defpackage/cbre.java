package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class cbre extends dqpd implements dqpf {
    public String c;
    public ConversationIdType a = barn.a;
    public awjl b = null;
    public int d = 0;
    public cbqz e = cbqz.a;
    public cbqx f = null;
    public Optional g = basb.b(0);
    public Optional h = basb.b(0);
    public Optional i = basb.b(0);
    public long j = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cbre() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ConversationEncryptionTable [conversation_id: %s,\n  destination_token: %s,\n  self_id: %s,\n  conv_type: %s,\n  encryption_protocol: %s,\n  encryption_id: %s,\n  last_updated_timestamp: %s,\n  added_to_mls_group_timestamp: %s,\n  mls_last_unexpected_downgrade_timestamp: %s,\n  mls_reupgrade_after_unexpected_downgrade_attempt_count: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i), String.valueOf(this.j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = cbtb.c().intValue();
        ConversationIdType conversationIdType = this.a;
        if (conversationIdType == null || conversationIdType.equals(barn.a)) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(this.a)));
        }
        if (iIntValue >= 61010) {
            awjl awjlVar = this.b;
            if (awjlVar == null || awjlVar.equals(null)) {
                contentValues.putNull("destination_token");
            } else {
                contentValues.put("destination_token", awjm.b(this.b));
            }
        }
        dqru.v(contentValues, "self_id", this.c);
        if (iIntValue >= 60890) {
            contentValues.put("conv_type", Integer.valueOf(this.d));
        }
        cbqz cbqzVar = this.e;
        if (cbqzVar == null) {
            contentValues.putNull("encryption_protocol");
        } else {
            contentValues.put("encryption_protocol", Long.valueOf(cbqy.a(cbqzVar)));
        }
        cbqx cbqxVar = this.f;
        if (cbqxVar == null) {
            contentValues.putNull("encryption_id");
        } else {
            contentValues.put("encryption_id", cbqx.a(cbqxVar));
        }
        Optional optional = this.g;
        if (optional == null) {
            contentValues.putNull("last_updated_timestamp");
        } else {
            contentValues.put("last_updated_timestamp", Long.valueOf(basb.a(optional)));
        }
        if (iIntValue >= 60920) {
            Optional optional2 = this.h;
            if (optional2 == null) {
                contentValues.putNull("added_to_mls_group_timestamp");
            } else {
                contentValues.put("added_to_mls_group_timestamp", Long.valueOf(basb.a(optional2)));
            }
        }
        if (iIntValue >= 60920) {
            Optional optional3 = this.i;
            if (optional3 == null) {
                contentValues.putNull("mls_last_unexpected_downgrade_timestamp");
            } else {
                contentValues.put("mls_last_unexpected_downgrade_timestamp", Long.valueOf(basb.a(optional3)));
            }
        }
        if (iIntValue >= 60920) {
            contentValues.put("mls_reupgrade_after_unexpected_downgrade_attempt_count", Long.valueOf(this.j));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        cbsr cbsrVar = (cbsr) ((cbsg) dqqjVar);
        aC();
        this.cN = cbsrVar.cV();
        if (cbsrVar.dj(0)) {
            this.a = cbsrVar.h();
            fN(0);
        }
        if (cbsrVar.dj(1)) {
            this.b = cbsrVar.g();
            fN(1);
        }
        if (cbsrVar.dj(2)) {
            this.c = cbsrVar.n();
            fN(2);
        }
        if (cbsrVar.dj(3)) {
            this.d = cbsrVar.e();
            fN(3);
        }
        if (cbsrVar.dj(4)) {
            this.e = cbsrVar.j();
            fN(4);
        }
        if (cbsrVar.dj(5)) {
            this.f = cbsrVar.i();
            fN(5);
        }
        if (cbsrVar.dj(6)) {
            this.g = cbsrVar.l();
            fN(6);
        }
        if (cbsrVar.dj(7)) {
            this.h = cbsrVar.k();
            fN(7);
        }
        if (cbsrVar.dj(8)) {
            this.i = cbsrVar.m();
            fN(8);
        }
        if (cbsrVar.dj(9)) {
            this.j = cbsrVar.f();
            fN(9);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cbre)) {
            return false;
        }
        cbre cbreVar = (cbre) obj;
        return super.aE(cbreVar.cN) && Objects.equals(this.a, cbreVar.a) && Objects.equals(this.b, cbreVar.b) && Objects.equals(this.c, cbreVar.c) && this.d == cbreVar.d && Objects.equals(this.e, cbreVar.e) && Objects.equals(this.f, cbreVar.f) && Objects.equals(this.g, cbreVar.g) && Objects.equals(this.h, cbreVar.h) && Objects.equals(this.i, cbreVar.i) && this.j == cbreVar.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "conversation_encryption", dqru.m(new String[]{"conversation_id", "destination_token", "self_id", "conv_type", "encryption_protocol", "encryption_id", "last_updated_timestamp", "added_to_mls_group_timestamp", "mls_last_unexpected_downgrade_timestamp", "mls_reupgrade_after_unexpected_downgrade_attempt_count"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "conversation_encryption";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, Integer.valueOf(this.d), this.e, this.f, this.g, this.h, this.i, Long.valueOf(this.j), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a0  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new cbrc(this).get();
        Object obj2 = new cbrd(this).get();
        String str = this.c;
        Integer numValueOf = Integer.valueOf(this.d);
        cbqz cbqzVar = this.e;
        cbqz cbqzVar2 = cbqz.a;
        Object[] objArr = {obj, obj2, str, numValueOf, Long.valueOf(cbqy.a(cbqzVar)), cbqx.a(this.f), Long.valueOf(basb.a(this.g)), Long.valueOf(basb.a(this.h)), Long.valueOf(basb.a(this.i)), Long.valueOf(this.j)};
        sb.append('(');
        for (int i = 0; i < 10; i++) {
            Object obj3 = objArr[i];
            if (obj3 instanceof Number) {
                sb.append(String.valueOf(obj3));
            } else if (obj3 instanceof String) {
                String str2 = (String) obj3;
                if (str2.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str2));
                } else {
                    list.add(obj3);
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
    public final cbqx k() {
        aA(5, "encryption_id");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cbqz m() {
        aA(4, "encryption_protocol");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Long n() {
        final dqsy dqsyVarB = cbtb.b();
        return Long.valueOf(dqru.b(cbtb.b(), "conversation_encryption", this, new Function() { // from class: cbra
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(dqsyVarB.P("conversation_encryption", (dqst) obj));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Consumer() { // from class: cbrb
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
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ConversationEncryptionTable -- REDACTED") : a();
    }
}
