package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.time.Instant;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class cdaq extends dqpd implements dqpf {
    public String b;
    public String c;
    public cdap a = cdap.b(0);
    public Instant d = Instant.EPOCH;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cdaq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "ExternalCapabilitiesTable [external_application: %s,\n  capability_key: %s,\n  capability_value: %s,\n  expiry: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        cdap cdapVar = this.a;
        if (cdapVar == null) {
            contentValues.putNull("external_application");
        } else {
            contentValues.put("external_application", Integer.valueOf(cdapVar.a()));
        }
        dqru.v(contentValues, "capability_key", this.b);
        dqru.v(contentValues, "capability_value", this.c);
        Instant instant = this.d;
        if (instant == null) {
            contentValues.putNull("expiry");
        } else {
            contentValues.put("expiry", Long.valueOf(bart.a(instant)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        cdbj cdbjVar = (cdbj) ((cdbe) dqqjVar);
        aC();
        this.cN = cdbjVar.cV();
        if (cdbjVar.dj(0)) {
            this.a = cdbjVar.c();
            fN(0);
        }
        if (cdbjVar.dj(1)) {
            this.b = cdbjVar.f();
            fN(1);
        }
        if (cdbjVar.dj(2)) {
            this.c = cdbjVar.g();
            fN(2);
        }
        if (cdbjVar.dj(3)) {
            this.d = cdbjVar.e();
            fN(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cdaq)) {
            return false;
        }
        cdaq cdaqVar = (cdaq) obj;
        return super.aE(cdaqVar.cN) && this.a == cdaqVar.a && Objects.equals(this.b, cdaqVar.b) && Objects.equals(this.c, cdaqVar.c) && Objects.equals(this.d, cdaqVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "external_capabilities", dqru.m(new String[]{"external_application", "capability_key", "capability_value", "expiry"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "external_capabilities";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, this.d, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        cdap cdapVar = this.a;
        Object[] objArr = {cdapVar == null ? 0 : String.valueOf(cdapVar.a()), this.b, this.c, Long.valueOf(bart.a(this.d))};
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
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "ExternalCapabilitiesTable -- REDACTED") : a();
    }
}
