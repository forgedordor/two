package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class axdh extends dqpd implements dqpf {
    public int a;
    public String b;
    public String c;
    public axcm d = null;
    public axcm e = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected axdh() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "SubscriptionsTable [sub_id: %s,\n  sim_serial_number: %s,\n  telephony_phone_number: %s,\n  my_identity_token: %s,\n  my_identity_token_with_foreign_key: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = axer.c().intValue();
        contentValues.put("sub_id", Integer.valueOf(this.a));
        dqru.v(contentValues, "sim_serial_number", this.b);
        dqru.v(contentValues, "telephony_phone_number", this.c);
        if (iIntValue >= 59450) {
            axcm axcmVar = this.d;
            if (axcmVar == null) {
                contentValues.putNull("my_identity_token");
            } else {
                contentValues.put("my_identity_token", axcn.b(axcmVar));
            }
        }
        if (iIntValue >= 60160) {
            axcm axcmVar2 = this.e;
            if (axcmVar2 == null || axcmVar2.equals(null)) {
                contentValues.putNull("my_identity_token_with_foreign_key");
            } else {
                contentValues.put("my_identity_token_with_foreign_key", axcn.b(this.e));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        axeg axegVar = (axeg) ((axea) dqqjVar);
        aC();
        this.cN = axegVar.cV();
        if (axegVar.dj(0)) {
            this.a = axegVar.e();
            fN(0);
        }
        if (axegVar.dj(1)) {
            this.b = axegVar.h();
            fN(1);
        }
        if (axegVar.dj(2)) {
            this.c = axegVar.i();
            fN(2);
        }
        if (axegVar.dj(3)) {
            this.d = axegVar.f();
            fN(3);
        }
        if (axegVar.dj(4)) {
            this.e = axegVar.g();
            fN(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        aA(0, "sub_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcm e() {
        aA(3, "my_identity_token");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof axdh)) {
            return false;
        }
        axdh axdhVar = (axdh) obj;
        return super.aE(axdhVar.cN) && this.a == axdhVar.a && Objects.equals(this.b, axdhVar.b) && Objects.equals(this.c, axdhVar.c) && Objects.equals(this.d, axdhVar.d) && Objects.equals(this.e, axdhVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "subscriptions", dqru.m(new String[]{"sub_id", "sim_serial_number", "telephony_phone_number", "my_identity_token", "my_identity_token_with_foreign_key"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "subscriptions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Integer.valueOf(this.a), this.b, this.c, this.d, this.e, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {Integer.valueOf(this.a), this.b, this.c, axcn.b(this.d), new axdg(this).get()};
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
    public final String k() {
        aA(2, "telephony_phone_number");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "SubscriptionsTable -- REDACTED") : a();
    }
}
