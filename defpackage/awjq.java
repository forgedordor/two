package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class awjq extends dqpd implements dqpf {
    public awjl a = null;
    public String b;
    public awja c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected awjq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "DestinationsTable [token: %s,\n  address: %s,\n  address_type: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        awjl awjlVar = this.a;
        if (awjlVar == null || awjlVar.equals(null)) {
            contentValues.putNull("token");
        } else {
            contentValues.put("token", awjm.b(this.a));
        }
        dqru.v(contentValues, "address", this.b);
        awja awjaVar = this.c;
        if (awjaVar == null) {
            contentValues.putNull("address_type");
        } else {
            contentValues.put("address_type", Integer.valueOf(awjaVar.ordinal()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        awkg awkgVar = (awkg) ((awkc) dqqjVar);
        aC();
        this.cN = awkgVar.cV();
        if (awkgVar.dj(0)) {
            this.a = awkgVar.e();
            fN(0);
        }
        if (awkgVar.dj(1)) {
            this.b = awkgVar.f();
            fN(1);
        }
        if (awkgVar.dj(2)) {
            this.c = awkgVar.c();
            fN(2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof awjq)) {
            return false;
        }
        awjq awjqVar = (awjq) obj;
        return super.aE(awjqVar.cN) && Objects.equals(this.a, awjqVar.a) && Objects.equals(this.b, awjqVar.b) && this.c == awjqVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "destinations", dqru.m(new String[]{"token", "address", "address_type"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "destinations";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        awjl awjlVar = this.a;
        String str = this.b;
        awja awjaVar = this.c;
        return Objects.hash(dqqeVar2, awjlVar, str, Integer.valueOf(awjaVar == null ? 0 : awjaVar.ordinal()), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new awjp(this).get();
        String str = this.b;
        awja awjaVar = this.c;
        Object[] objArr = {obj, str, awjaVar == null ? 0 : String.valueOf(awjaVar.ordinal())};
        sb.append('(');
        for (int i = 0; i < 3; i++) {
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
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "DestinationsTable -- REDACTED") : a();
    }
}
