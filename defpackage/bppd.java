package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bppd extends dqpd implements dqpf {
    public String a;
    public int c;
    public String d;
    public String j;
    public int b = 3;
    public int e = -1;
    public boolean f = false;
    public int g = 0;
    public int h = 0;
    public long i = 0;
    public long k = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bppd() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "GenericWorkerQueueTable [_id: %s,\n  worker_type: %s,\n  item_table_type: %s,\n  item_id: %s,\n  account_id: %s,\n  in_flight: %s,\n  retry_count: %s,\n  flags: %s,\n  next_execute_timestamp: %s,\n  trigger_name: %s,\n  enqueued_timestamp: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i), String.valueOf(this.j), String.valueOf(this.k));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bprf.c().intValue();
        contentValues.put("worker_type", Integer.valueOf(this.b));
        contentValues.put("item_table_type", Integer.valueOf(this.c));
        dqru.v(contentValues, "item_id", this.d);
        if (iIntValue >= 39020) {
            contentValues.put("account_id", Integer.valueOf(this.e));
        }
        contentValues.put("in_flight", Boolean.valueOf(this.f));
        contentValues.put("retry_count", Integer.valueOf(this.g));
        if (iIntValue >= 32000) {
            contentValues.put("flags", Integer.valueOf(this.h));
        }
        if (iIntValue >= 34000) {
            contentValues.put("next_execute_timestamp", Long.valueOf(this.i));
        }
        if (iIntValue >= 59700) {
            dqru.v(contentValues, "trigger_name", this.j);
        }
        if (iIntValue >= 59970) {
            contentValues.put("enqueued_timestamp", Long.valueOf(this.k));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bpqr bpqrVar = (bpqr) ((bpqf) dqqjVar);
        aC();
        this.cN = bpqrVar.cV();
        if (bpqrVar.dj(0)) {
            this.a = bpqrVar.k();
            fN(0);
        }
        if (bpqrVar.dj(1)) {
            this.b = bpqrVar.c();
            fN(1);
        }
        if (bpqrVar.dj(2)) {
            this.c = bpqrVar.g();
            fN(2);
        }
        if (bpqrVar.dj(3)) {
            this.d = bpqrVar.l();
            fN(3);
        }
        if (bpqrVar.dj(4)) {
            this.e = bpqrVar.e();
            fN(4);
        }
        if (bpqrVar.dj(5)) {
            this.f = bpqrVar.n();
            fN(5);
        }
        if (bpqrVar.dj(6)) {
            this.g = bpqrVar.h();
            fN(6);
        }
        if (bpqrVar.dj(7)) {
            this.h = bpqrVar.f();
            fN(7);
        }
        if (bpqrVar.dj(8)) {
            this.i = bpqrVar.j();
            fN(8);
        }
        if (bpqrVar.dj(9)) {
            this.j = bpqrVar.m();
            fN(9);
        }
        if (bpqrVar.dj(10)) {
            this.k = bpqrVar.i();
            fN(10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bppd)) {
            return false;
        }
        bppd bppdVar = (bppd) obj;
        return super.aE(bppdVar.cN) && Objects.equals(this.a, bppdVar.a) && this.b == bppdVar.b && this.c == bppdVar.c && Objects.equals(this.d, bppdVar.d) && this.e == bppdVar.e && this.f == bppdVar.f && this.g == bppdVar.g && this.h == bppdVar.h && this.i == bppdVar.i && Objects.equals(this.j, bppdVar.j) && this.k == bppdVar.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "generic_worker_queue", dqru.m(new String[]{"worker_type", "item_table_type", "item_id", "account_id", "in_flight", "retry_count", "flags", "next_execute_timestamp", "trigger_name", "enqueued_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "generic_worker_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), Boolean.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h), Long.valueOf(this.i), this.j, Long.valueOf(this.k), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {Integer.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), Integer.valueOf(this.f ? 1 : 0), Integer.valueOf(this.g), Integer.valueOf(this.h), Long.valueOf(this.i), this.j, Long.valueOf(this.k)};
        sb.append('(');
        for (int i = 0; i < 10; i++) {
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
        aA(7, "flags");
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int m() {
        aA(2, "item_table_type");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int n() {
        aA(6, "retry_count");
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int o() {
        aA(1, "worker_type");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long p() {
        aA(10, "enqueued_timestamp");
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String q() {
        aA(0, "_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String r() {
        aA(3, "item_id");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String s() {
        aA(9, "trigger_name");
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "GenericWorkerQueueTable -- REDACTED") : a();
    }
}
