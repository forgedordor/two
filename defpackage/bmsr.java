package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmsr extends dqpd implements dqpf {
    public long a;
    public long b;
    public long c;
    public String d;
    public long e;
    public long f;
    public long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmsr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "CmsIncrementalEventsTable [_id: %s,\n  table_type: %s,\n  operation: %s,\n  bugle_id: %s,\n  attempt_count: %s,\n  create_timestamp: %s,\n  last_attempt_timestamp: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        contentValues.put("table_type", Long.valueOf(this.b));
        contentValues.put("operation", Long.valueOf(this.c));
        dqru.v(contentValues, "bugle_id", this.d);
        contentValues.put("attempt_count", Long.valueOf(this.e));
        contentValues.put("create_timestamp", Long.valueOf(this.f));
        contentValues.put("last_attempt_timestamp", Long.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmtt bmttVar = (bmtt) ((bmtl) dqqjVar);
        aC();
        this.cN = bmttVar.cV();
        if (bmttVar.dj(0)) {
            this.a = bmttVar.f();
            fN(0);
        }
        if (bmttVar.dj(1)) {
            this.b = bmttVar.i();
            fN(1);
        }
        if (bmttVar.dj(2)) {
            this.c = bmttVar.h();
            fN(2);
        }
        if (bmttVar.dj(3)) {
            this.d = bmttVar.j();
            fN(3);
        }
        if (bmttVar.dj(4)) {
            this.e = bmttVar.c();
            fN(4);
        }
        if (bmttVar.dj(5)) {
            this.f = bmttVar.e();
            fN(5);
        }
        if (bmttVar.dj(6)) {
            this.g = bmttVar.g();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmsr)) {
            return false;
        }
        bmsr bmsrVar = (bmsr) obj;
        return super.aE(bmsrVar.cN) && this.a == bmsrVar.a && this.b == bmsrVar.b && this.c == bmsrVar.c && Objects.equals(this.d, bmsrVar.d) && this.e == bmsrVar.e && this.f == bmsrVar.f && this.g == bmsrVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "cms_incremental_events", dqru.m(new String[]{"table_type", "operation", "bugle_id", "attempt_count", "create_timestamp", "last_attempt_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "cms_incremental_events";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.d, Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {Long.valueOf(this.b), Long.valueOf(this.c), this.d, Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g)};
        sb.append('(');
        for (int i = 0; i < 6; i++) {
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "CmsIncrementalEventsTable -- REDACTED") : a();
    }
}
