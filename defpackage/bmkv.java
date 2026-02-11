package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmkv extends dqpd implements dqpf {
    public long a;
    public int d;
    public long f;
    public ConversationIdType b = barn.a;
    public aslb c = aslb.b(0);
    public asqe e = asqe.b(0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmkv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "BusinessConversationsMetadataTable [_id: %s,\n  conversation_id: %s,\n  chatbot_directory_conversation_state: %s,\n  conversation_stop_state: %s,\n  conversation_toolstone_state: %s,\n  conversation_toolstone_timestamp_ms: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bmmf.c().intValue();
        ConversationIdType conversationIdType = this.b;
        if (conversationIdType == null || conversationIdType.equals(barn.a)) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(this.b)));
        }
        aslb aslbVar = this.c;
        if (aslbVar == null) {
            contentValues.putNull("chatbot_directory_conversation_state");
        } else {
            contentValues.put("chatbot_directory_conversation_state", Integer.valueOf(aslbVar.a()));
        }
        if (iIntValue >= 59010) {
            contentValues.put("conversation_stop_state", Integer.valueOf(this.d));
        }
        if (iIntValue >= 59050) {
            asqe asqeVar = this.e;
            if (asqeVar == null) {
                contentValues.putNull("conversation_toolstone_state");
            } else {
                contentValues.put("conversation_toolstone_state", Integer.valueOf(asqeVar.a()));
            }
        }
        if (iIntValue >= 59050) {
            contentValues.put("conversation_toolstone_timestamp_ms", Long.valueOf(this.f));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmlv bmlvVar = (bmlv) ((bmlo) dqqjVar);
        aC();
        this.cN = bmlvVar.cV();
        if (bmlvVar.dj(0)) {
            this.a = bmlvVar.f();
            fN(0);
        }
        if (bmlvVar.dj(1)) {
            this.b = bmlvVar.i();
            fN(1);
        }
        if (bmlvVar.dj(2)) {
            this.c = bmlvVar.g();
            fN(2);
        }
        if (bmlvVar.dj(3)) {
            this.d = bmlvVar.c();
            fN(3);
        }
        if (bmlvVar.dj(4)) {
            this.e = bmlvVar.h();
            fN(4);
        }
        if (bmlvVar.dj(5)) {
            this.f = bmlvVar.e();
            fN(5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmkv)) {
            return false;
        }
        bmkv bmkvVar = (bmkv) obj;
        return super.aE(bmkvVar.cN) && this.a == bmkvVar.a && Objects.equals(this.b, bmkvVar.b) && this.c == bmkvVar.c && this.d == bmkvVar.d && this.e == bmkvVar.e && this.f == bmkvVar.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "business_conversations_metadata", dqru.m(new String[]{"conversation_id", "chatbot_directory_conversation_state", "conversation_stop_state", "conversation_toolstone_state", "conversation_toolstone_timestamp_ms"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "business_conversations_metadata";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, this.c, Integer.valueOf(this.d), this.e, Long.valueOf(this.f), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bmku(this).get();
        aslb aslbVar = this.c;
        Object objValueOf = aslbVar == null ? obj : String.valueOf(aslbVar.a());
        Integer numValueOf = Integer.valueOf(this.d);
        asqe asqeVar = this.e;
        Object[] objArr = {obj, objValueOf, numValueOf, asqeVar != null ? String.valueOf(asqeVar.a()) : 0, Long.valueOf(this.f)};
        sb.append('(');
        for (int i = 0; i < 5; i++) {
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
    public final long k() {
        aA(5, "conversation_toolstone_timestamp_ms");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final asqe l() {
        aA(4, "conversation_toolstone_state");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(Function function) {
        String[] strArr = bmmf.a;
        final bmmd bmmdVar = new bmmd((bmme) function.apply(new bmme()));
        final dqsy dqsyVarB = bmmf.b();
        ((Boolean) dqsyVarB.o(new ejxr() { // from class: bmkp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                String[] strArr2 = bmmf.a;
                bmmc bmmcVar = new bmmc();
                final bmkv bmkvVar = this.a;
                bmkvVar.aA(1, "conversation_id");
                ConversationIdType conversationIdType = bmkvVar.b;
                if (conversationIdType == null || conversationIdType.equals(barn.a)) {
                    bmmcVar.a.putNull("conversation_id");
                } else {
                    bmmcVar.a.put("conversation_id", Long.valueOf(barn.a(conversationIdType)));
                }
                bmkvVar.aA(2, "chatbot_directory_conversation_state");
                bmmcVar.c(bmkvVar.c);
                bmkvVar.aA(3, "conversation_stop_state");
                int i = bmkvVar.d;
                int iIntValue = bmmf.c().intValue();
                int iIntValue2 = bmmf.c().intValue();
                if (iIntValue2 < 59010) {
                    dqru.x("conversation_stop_state", iIntValue2);
                }
                if (iIntValue >= 59010) {
                    bmmcVar.a.put("conversation_stop_state", Integer.valueOf(i));
                }
                asqe asqeVarL = bmkvVar.l();
                int iIntValue3 = bmmf.c().intValue();
                int iIntValue4 = bmmf.c().intValue();
                if (iIntValue4 < 59050) {
                    dqru.x("conversation_toolstone_state", iIntValue4);
                }
                if (iIntValue3 >= 59050) {
                    if (asqeVarL == null) {
                        bmmcVar.a.putNull("conversation_toolstone_state");
                    } else {
                        bmmcVar.a.put("conversation_toolstone_state", Integer.valueOf(asqeVarL.a()));
                    }
                }
                long jK = bmkvVar.k();
                int iIntValue5 = bmmf.c().intValue();
                int iIntValue6 = bmmf.c().intValue();
                if (iIntValue6 < 59050) {
                    dqru.x("conversation_toolstone_timestamp_ms", iIntValue6);
                }
                if (iIntValue5 >= 59050) {
                    bmmcVar.a.put("conversation_toolstone_timestamp_ms", Long.valueOf(jK));
                }
                bmmd bmmdVar2 = bmmdVar;
                bmmcVar.al();
                bmmcVar.af(bmmdVar2);
                bmmcVar.an(new dqsb("business_conversations_metadata", "-updateOrInsert-update"));
                if (bmmcVar.a().e() != 0) {
                    return true;
                }
                final dqsy dqsyVar = dqsyVarB;
                return Boolean.valueOf(dqru.b(bmmf.b(), "business_conversations_metadata", bmkvVar, new Function() { // from class: bmks
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVar.O("business_conversations_metadata", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                }, new Consumer() { // from class: bmkt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Long l = (Long) obj;
                        if (l.longValue() >= 0) {
                            bmkv bmkvVar2 = bmkvVar;
                            bmkvVar2.a = l.longValue();
                            bmkvVar2.fN(0);
                        }
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                }) != -1);
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "BusinessConversationsMetadataTable -- REDACTED") : a();
    }
}
