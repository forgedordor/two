package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class azqr extends dqpd implements dqpf {
    public axcm a = null;
    public awxl b;
    public String c;
    public String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected azqr() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "BackupMyIdentitiesTable [token: %s,\n  address_type: %s,\n  phone_number: %s,\n  display_name: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        axcm axcmVar = this.a;
        if (axcmVar == null) {
            contentValues.putNull("token");
        } else {
            contentValues.put("token", axcn.b(axcmVar));
        }
        awxl awxlVar = this.b;
        if (awxlVar == null) {
            contentValues.putNull("address_type");
        } else {
            contentValues.put("address_type", Integer.valueOf(awxlVar.ordinal()));
        }
        dqru.v(contentValues, "phone_number", this.c);
        dqru.v(contentValues, "display_name", this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        azrk azrkVar = (azrk) ((azrf) dqqjVar);
        aC();
        this.cN = azrkVar.cV();
        if (azrkVar.dj(0)) {
            this.a = azrkVar.e();
            fN(0);
        }
        if (azrkVar.dj(1)) {
            this.b = azrkVar.c();
            fN(1);
        }
        if (azrkVar.dj(2)) {
            this.c = azrkVar.f();
            fN(2);
        }
        if (azrkVar.dj(3)) {
            this.d = azrkVar.g();
            fN(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof azqr)) {
            return false;
        }
        azqr azqrVar = (azqr) obj;
        return super.aE(azqrVar.cN) && Objects.equals(this.a, azqrVar.a) && this.b == azqrVar.b && Objects.equals(this.c, azqrVar.c) && Objects.equals(this.d, azqrVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "my_identities_backup", dqru.m(new String[]{"token", "address_type", "phone_number", "display_name"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "my_identities_backup";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        axcm axcmVar = this.a;
        awxl awxlVar = this.b;
        return Objects.hash(dqqeVar2, axcmVar, Integer.valueOf(awxlVar == null ? 0 : awxlVar.ordinal()), this.c, this.d, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String strB = axcn.b(this.a);
        awxl awxlVar = this.b;
        Object[] objArr = {strB, awxlVar == null ? 0 : String.valueOf(awxlVar.ordinal()), this.c, this.d};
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "BackupMyIdentitiesTable -- REDACTED") : a();
    }
}
