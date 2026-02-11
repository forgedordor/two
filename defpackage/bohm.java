package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.BitSet;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bohm extends dqpd<boie, boip, boiq, bohm, boid> implements dqpf<Long> {
    public long b;
    public ConversationIdType a = barn.a;
    public auej c = auej.UNKNOWN_STATE;
    public bbaj d = bbam.b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bohm() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ConversationToParticipantsTable [conversation_id: %s,\n  participant_id: %s,\n  rcs_group_join_status: %s,\n  last_modified_by_key: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        ConversationIdType conversationIdType = this.a;
        if (conversationIdType == null || conversationIdType.equals(barn.a)) {
            contentValues.putNull("conversation_id");
        } else {
            contentValues.put("conversation_id", Long.valueOf(barn.a(this.a)));
        }
        dqru.u(contentValues, "participant_id", this.b);
        auej auejVar = this.c;
        if (auejVar == null) {
            contentValues.putNull("rcs_group_join_status");
        } else {
            contentValues.put("rcs_group_join_status", Integer.valueOf(auejVar.e));
        }
        bbaj bbajVar = this.d;
        if (bbajVar == null) {
            contentValues.putNull("last_modified_by_key");
        } else {
            contentValues.put("last_modified_by_key", bbam.c(bbajVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        boij boijVar = (boij) ((boie) dqqjVar);
        aC();
        this.cN = boijVar.cV();
        if (boijVar.dj(0)) {
            this.a = boijVar.e();
            fN(0);
        }
        if (boijVar.dj(1)) {
            this.b = boijVar.c();
            fN(1);
        }
        if (boijVar.dj(2)) {
            this.c = boijVar.f();
            fN(2);
        }
        if (boijVar.dj(3)) {
            this.d = boijVar.g();
            fN(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bohm)) {
            return false;
        }
        bohm bohmVar = (bohm) obj;
        return super.aE(bohmVar.cN) && Objects.equals(this.a, bohmVar.a) && this.b == bohmVar.b && this.c == bohmVar.c && Objects.equals(this.d, bohmVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "conversation_to_participants", dqru.m(new String[]{"conversation_id", "participant_id", "rcs_group_join_status", "last_modified_by_key"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "conversation_to_participants";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, Long.valueOf(this.b), this.c, this.d, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bohl(this).get();
        Long lValueOf = Long.valueOf(this.b);
        auej auejVar = this.c;
        Object[] objArr = {obj, lValueOf, auejVar == null ? 0 : String.valueOf(auejVar.e), bbam.c(this.d)};
        sb.append('(');
        for (int i = 0; i < 4; i++) {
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
        aA(1, "participant_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final auej m() {
        aA(2, "rcs_group_join_status");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType n() {
        aA(0, "conversation_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bbaj o() {
        aA(3, "last_modified_by_key");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bohq p() {
        bohr bohrVar = new bohr();
        BitSet bitSet = this.cL;
        bohrVar.az = bitSet == null ? null : (BitSet) bitSet.clone();
        BitSet bitSet2 = bohrVar.az;
        if (bitSet2 == null || bitSet2.get(0)) {
            bohrVar.a = n();
        }
        BitSet bitSet3 = bohrVar.az;
        if (bitSet3 == null || bitSet3.get(1)) {
            bohrVar.b = k();
        }
        BitSet bitSet4 = bohrVar.az;
        if (bitSet4 == null || bitSet4.get(2)) {
            bohrVar.c = m();
        }
        BitSet bitSet5 = bohrVar.az;
        if (bitSet5 != null && !bitSet5.get(3)) {
            return bohrVar;
        }
        bohrVar.d = o();
        return bohrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ConversationToParticipantsTable -- REDACTED") : a();
    }
}
