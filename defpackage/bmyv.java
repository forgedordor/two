package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmyv extends dqpd implements dqpf {
    public long a;
    public long b;
    public String c;
    public String d;
    public long e = 0;
    public avbk f;
    public String g;
    public long h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmyv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "CmsStatusTable [_id: %s,\n  table_type: %s,\n  item_id: %s,\n  cms_id: %s,\n  timestamp: %s,\n  event_type: %s,\n  status: %s,\n  attempt_number: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        contentValues.put("table_type", Long.valueOf(this.b));
        dqru.v(contentValues, "item_id", this.c);
        dqru.v(contentValues, "cms_id", this.d);
        contentValues.put("timestamp", Long.valueOf(this.e));
        avbk avbkVar = this.f;
        if (avbkVar == null) {
            contentValues.putNull("event_type");
        } else {
            contentValues.put("event_type", Integer.valueOf(avbkVar.ordinal()));
        }
        dqru.v(contentValues, "status", this.g);
        contentValues.put("attempt_number", Long.valueOf(this.h));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bnaa bnaaVar = (bnaa) ((bmzr) dqqjVar);
        aC();
        this.cN = bnaaVar.cV();
        if (bnaaVar.dj(0)) {
            this.a = bnaaVar.e();
            fN(0);
        }
        if (bnaaVar.dj(1)) {
            this.b = bnaaVar.f();
            fN(1);
        }
        if (bnaaVar.dj(2)) {
            this.c = bnaaVar.j();
            fN(2);
        }
        if (bnaaVar.dj(3)) {
            this.d = bnaaVar.i();
            fN(3);
        }
        if (bnaaVar.dj(4)) {
            this.e = bnaaVar.g();
            fN(4);
        }
        if (bnaaVar.dj(5)) {
            this.f = bnaaVar.h();
            fN(5);
        }
        if (bnaaVar.dj(6)) {
            this.g = bnaaVar.k();
            fN(6);
        }
        if (bnaaVar.dj(7)) {
            this.h = bnaaVar.c();
            fN(7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmyv)) {
            return false;
        }
        bmyv bmyvVar = (bmyv) obj;
        return super.aE(bmyvVar.cN) && this.a == bmyvVar.a && this.b == bmyvVar.b && Objects.equals(this.c, bmyvVar.c) && Objects.equals(this.d, bmyvVar.d) && this.e == bmyvVar.e && this.f == bmyvVar.f && Objects.equals(this.g, bmyvVar.g) && this.h == bmyvVar.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "cms_status", dqru.m(new String[]{"table_type", "item_id", "cms_id", "timestamp", "event_type", "status", "attempt_number"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "cms_status";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        Long lValueOf2 = Long.valueOf(this.b);
        String str = this.c;
        String str2 = this.d;
        Long lValueOf3 = Long.valueOf(this.e);
        avbk avbkVar = this.f;
        return Objects.hash(dqqeVar2, lValueOf, lValueOf2, str, str2, lValueOf3, Integer.valueOf(avbkVar == null ? 0 : avbkVar.ordinal()), this.g, Long.valueOf(this.h), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(this.b);
        String str = this.c;
        String str2 = this.d;
        Long lValueOf2 = Long.valueOf(this.e);
        avbk avbkVar = this.f;
        Object[] objArr = {lValueOf, str, str2, lValueOf2, avbkVar == null ? 0 : String.valueOf(avbkVar.ordinal()), this.g, Long.valueOf(this.h)};
        sb.append('(');
        for (int i = 0; i < 7; i++) {
            Object obj = objArr[i];
            if (obj instanceof Number) {
                sb.append(String.valueOf(obj));
            } else if (obj instanceof String) {
                String str3 = (String) obj;
                if (str3.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str3));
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "CmsStatusTable -- REDACTED") : a();
    }
}
