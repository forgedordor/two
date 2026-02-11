package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bqsq extends dqpd<bqtk, bqtx, bqty, bqsq, bqtj> implements dqpf<Long> {
    public long a;
    public String b;
    public long c = 0;
    public int d = 0;
    public aiwt e;
    public String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bqsq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "MessageStatusTable [_id: %s,\n  message_id: %s,\n  timestamp: %s,\n  status: %s,\n  custom_status: %s,\n  data: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "message_id", this.b);
        contentValues.put("timestamp", Long.valueOf(this.c));
        contentValues.put("status", Integer.valueOf(this.d));
        aiwt aiwtVar = this.e;
        if (aiwtVar == null) {
            contentValues.putNull("custom_status");
        } else {
            contentValues.put("custom_status", Integer.valueOf(aiwtVar.ordinal()));
        }
        dqru.v(contentValues, GroupManagementRequest.DATA_TAG, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bqtr bqtrVar = (bqtr) ((bqtk) dqqjVar);
        aC();
        this.cN = bqtrVar.cV();
        if (bqtrVar.dj(0)) {
            this.a = bqtrVar.i();
            fN(0);
        }
        if (bqtrVar.dj(1)) {
            this.b = bqtrVar.h();
            fN(1);
        }
        if (bqtrVar.dj(2)) {
            this.c = bqtrVar.e();
            fN(2);
        }
        if (bqtrVar.dj(3)) {
            this.d = bqtrVar.c();
            fN(3);
        }
        if (bqtrVar.dj(4)) {
            this.e = bqtrVar.f();
            fN(4);
        }
        if (bqtrVar.dj(5)) {
            this.f = bqtrVar.g();
            fN(5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqsq)) {
            return false;
        }
        bqsq bqsqVar = (bqsq) obj;
        return super.aE(bqsqVar.cN) && this.a == bqsqVar.a && Objects.equals(this.b, bqsqVar.b) && this.c == bqsqVar.c && this.d == bqsqVar.d && this.e == bqsqVar.e && Objects.equals(this.f, bqsqVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "message_status", dqru.m(new String[]{"message_id", "timestamp", "status", "custom_status", GroupManagementRequest.DATA_TAG}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "message_status";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        String str = this.b;
        Long lValueOf2 = Long.valueOf(this.c);
        Integer numValueOf = Integer.valueOf(this.d);
        aiwt aiwtVar = this.e;
        return Objects.hash(dqqeVar2, lValueOf, str, lValueOf2, numValueOf, Integer.valueOf(aiwtVar == null ? 0 : aiwtVar.ordinal()), this.f, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String str = this.b;
        Long lValueOf = Long.valueOf(this.c);
        Integer numValueOf = Integer.valueOf(this.d);
        aiwt aiwtVar = this.e;
        Object[] objArr = {str, lValueOf, numValueOf, aiwtVar == null ? 0 : String.valueOf(aiwtVar.ordinal()), this.f};
        sb.append('(');
        for (int i = 0; i < 5; i++) {
            Object obj = objArr[i];
            if (obj instanceof Number) {
                sb.append(String.valueOf(obj));
            } else if (obj instanceof String) {
                String str2 = (String) obj;
                if (str2.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str2));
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MessageStatusTable -- REDACTED") : a();
    }
}
