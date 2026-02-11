package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bree extends dqpd implements dqpf {
    public long a;
    public long b;
    public long c;
    public String d;
    public String e;
    public String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bree() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ModifiedByTable [_id: %s,\n  am_version_code: %s,\n  stack_trace_hash: %s,\n  source: %s,\n  tiktok_trace: %s,\n  stack_trace: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        contentValues.put("am_version_code", Long.valueOf(this.b));
        contentValues.put("stack_trace_hash", Long.valueOf(this.c));
        dqru.v(contentValues, "source", this.d);
        dqru.v(contentValues, "tiktok_trace", this.e);
        dqru.v(contentValues, "stack_trace", this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        brfd brfdVar = (brfd) ((brew) dqqjVar);
        aC();
        this.cN = brfdVar.cV();
        if (brfdVar.dj(0)) {
            this.a = brfdVar.e();
            fN(0);
        }
        if (brfdVar.dj(1)) {
            this.b = brfdVar.c();
            fN(1);
        }
        if (brfdVar.dj(2)) {
            this.c = brfdVar.f();
            fN(2);
        }
        if (brfdVar.dj(3)) {
            this.d = brfdVar.g();
            fN(3);
        }
        if (brfdVar.dj(4)) {
            this.e = brfdVar.i();
            fN(4);
        }
        if (brfdVar.dj(5)) {
            this.f = brfdVar.h();
            fN(5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bree)) {
            return false;
        }
        bree breeVar = (bree) obj;
        return super.aE(breeVar.cN) && this.a == breeVar.a && this.b == breeVar.b && this.c == breeVar.c && Objects.equals(this.d, breeVar.d) && Objects.equals(this.e, breeVar.e) && Objects.equals(this.f, breeVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "modified_by", dqru.m(new String[]{"am_version_code", "stack_trace_hash", "source", "tiktok_trace", "stack_trace"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "modified_by";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.d, this.e, this.f, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {Long.valueOf(this.b), Long.valueOf(this.c), this.d, this.e, this.f};
        sb.append('(');
        for (int i = 0; i < 5; i++) {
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ModifiedByTable -- REDACTED") : a();
    }
}
