package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.time.Instant;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class cckv extends dqpd implements dqpf {
    public String a;
    public String c;
    public byte[] d;
    public ccnk e;
    public basd b = basd.a;
    public Instant f = Instant.EPOCH;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cckv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        Locale locale = Locale.US;
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        byte[] bArr = this.d;
        return String.format(locale, "MlsProcessedResultsTable [self_identity: %s,\n  rcs_message_id: %s,\n  remote_user_id: %s,\n  raw_content: %s,\n  stage: %s,\n  sort_timestamp: %s\n]\n", strValueOf, strValueOf2, strValueOf3, "BLOB".concat(String.valueOf(bArr != null ? String.valueOf(bArr.length) : "NULL")), String.valueOf(this.e), String.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "self_identity", this.a);
        basd basdVar = this.b;
        if (basdVar == null) {
            contentValues.putNull("rcs_message_id");
        } else {
            contentValues.put("rcs_message_id", basd.d(basdVar));
        }
        dqru.v(contentValues, "remote_user_id", this.c);
        contentValues.put("raw_content", this.d);
        ccnk ccnkVar = this.e;
        if (ccnkVar == null) {
            contentValues.putNull("stage");
        } else {
            contentValues.put("stage", Integer.valueOf(ccnkVar.ordinal()));
        }
        Instant instant = this.f;
        if (instant == null) {
            contentValues.putNull("sort_timestamp");
        } else {
            contentValues.put("sort_timestamp", Long.valueOf(bart.a(instant)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        cclw cclwVar = (cclw) ((cclp) dqqjVar);
        aC();
        this.cN = cclwVar.cV();
        if (cclwVar.dj(0)) {
            this.a = cclwVar.i();
            fN(0);
        }
        if (cclwVar.dj(1)) {
            this.b = cclwVar.e();
            fN(1);
        }
        if (cclwVar.dj(2)) {
            this.c = cclwVar.h();
            fN(2);
        }
        if (cclwVar.dj(3)) {
            this.d = cclwVar.j();
            fN(3);
        }
        if (cclwVar.dj(4)) {
            this.e = cclwVar.f();
            fN(4);
        }
        if (cclwVar.dj(5)) {
            this.f = cclwVar.g();
            fN(5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cckv)) {
            return false;
        }
        cckv cckvVar = (cckv) obj;
        return super.aE(cckvVar.cN) && Objects.equals(this.a, cckvVar.a) && Objects.equals(this.b, cckvVar.b) && Objects.equals(this.c, cckvVar.c) && Arrays.equals(this.d, cckvVar.d) && this.e == cckvVar.e && Objects.equals(this.f, cckvVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "mls_processed_results", dqru.m(new String[]{"self_identity", "rcs_message_id", "remote_user_id", "raw_content", "stage", "sort_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "mls_processed_results";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        String str = this.a;
        basd basdVar = this.b;
        String str2 = this.c;
        Integer numValueOf = Integer.valueOf(Arrays.hashCode(this.d));
        ccnk ccnkVar = this.e;
        return Objects.hash(dqqeVar2, str, basdVar, str2, numValueOf, Integer.valueOf(ccnkVar == null ? 0 : ccnkVar.ordinal()), this.f, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String str = this.a;
        String strD = basd.d(this.b);
        String str2 = this.c;
        byte[] bArr = this.d;
        ccnk ccnkVar = this.e;
        Object[] objArr = {str, strD, str2, bArr, ccnkVar == null ? 0 : String.valueOf(ccnkVar.ordinal()), Long.valueOf(bart.a(this.f))};
        sb.append('(');
        for (int i = 0; i < 6; i++) {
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MlsProcessedResultsTable -- REDACTED") : a();
    }
}
