package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmre extends dqpd implements dqpf {
    public long a;
    public long b;
    public long c;
    public bmsp d = bmsp.a;
    public long e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmre() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "CmsDeletedMessagesBufferTable [_id: %s,\n  message_id: %s,\n  conversation_id: %s,\n  message_deletion_reason: %s,\n  deletion_timestamp: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        contentValues.put("message_id", Long.valueOf(this.b));
        contentValues.put("conversation_id", Long.valueOf(this.c));
        bmsp bmspVar = this.d;
        if (bmspVar == null) {
            contentValues.putNull("message_deletion_reason");
        } else {
            contentValues.put("message_deletion_reason", Integer.valueOf(bmspVar.ordinal()));
        }
        contentValues.put("deletion_timestamp", Long.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmsc bmscVar = (bmsc) ((bmrw) dqqjVar);
        aC();
        this.cN = bmscVar.cV();
        if (bmscVar.dj(0)) {
            this.a = bmscVar.g();
            fN(0);
        }
        if (bmscVar.dj(1)) {
            this.b = bmscVar.h();
            fN(1);
        }
        if (bmscVar.dj(2)) {
            this.c = bmscVar.e();
            fN(2);
        }
        if (bmscVar.dj(3)) {
            this.d = bmscVar.i();
            fN(3);
        }
        if (bmscVar.dj(4)) {
            this.e = bmscVar.f();
            fN(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmre)) {
            return false;
        }
        bmre bmreVar = (bmre) obj;
        return super.aE(bmreVar.cN) && this.a == bmreVar.a && this.b == bmreVar.b && this.c == bmreVar.c && this.d == bmreVar.d && this.e == bmreVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "cms_deleted_messages_buffer", dqru.m(new String[]{"message_id", "conversation_id", "message_deletion_reason", "deletion_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "cms_deleted_messages_buffer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        Long lValueOf2 = Long.valueOf(this.b);
        Long lValueOf3 = Long.valueOf(this.c);
        bmsp bmspVar = this.d;
        return Objects.hash(dqqeVar2, lValueOf, lValueOf2, lValueOf3, Integer.valueOf(bmspVar == null ? 0 : bmspVar.ordinal()), Long.valueOf(this.e), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(this.b);
        Long lValueOf2 = Long.valueOf(this.c);
        bmsp bmspVar = this.d;
        Object[] objArr = {lValueOf, lValueOf2, bmspVar == null ? 0 : String.valueOf(bmspVar.ordinal()), Long.valueOf(this.e)};
        sb.append('(');
        for (int i = 0; i < 4; i++) {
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
    public final long k() {
        aA(4, "deletion_timestamp");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bmsp m() {
        aA(3, "message_deletion_reason");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "CmsDeletedMessagesBufferTable -- REDACTED") : a();
    }
}
