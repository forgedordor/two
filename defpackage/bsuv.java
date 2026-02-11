package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bsuv extends dqpd implements dqpf {
    public String a;
    public String b;
    public avbl c;
    public String d;
    public String e;
    public String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bsuv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "RbmBusinessInfoPropertiesTable [_id: %s,\n  rbm_bot_id: %s,\n  type: %s,\n  header: %s,\n  subheader: %s,\n  property_value: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        if (bswf.c().intValue() >= 51020) {
            dqru.v(contentValues, "rbm_bot_id", this.b);
        }
        avbl avblVar = this.c;
        if (avblVar == null) {
            contentValues.putNull(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
        } else {
            contentValues.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, Integer.valueOf(avblVar.ordinal()));
        }
        dqru.v(contentValues, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.HEADER, this.d);
        dqru.v(contentValues, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.SUBHEADER, this.e);
        dqru.v(contentValues, "property_value", this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bsvv bsvvVar = (bsvv) ((bsvo) dqqjVar);
        aC();
        this.cN = bsvvVar.cV();
        if (bsvvVar.dj(0)) {
            this.a = bsvvVar.f();
            fN(0);
        }
        if (bsvvVar.dj(1)) {
            this.b = bsvvVar.h();
            fN(1);
        }
        if (bsvvVar.dj(2)) {
            this.c = bsvvVar.c();
            fN(2);
        }
        if (bsvvVar.dj(3)) {
            this.d = bsvvVar.e();
            fN(3);
        }
        if (bsvvVar.dj(4)) {
            this.e = bsvvVar.i();
            fN(4);
        }
        if (bsvvVar.dj(5)) {
            this.f = bsvvVar.g();
            fN(5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bsuv)) {
            return false;
        }
        bsuv bsuvVar = (bsuv) obj;
        return super.aE(bsuvVar.cN) && Objects.equals(this.a, bsuvVar.a) && Objects.equals(this.b, bsuvVar.b) && this.c == bsuvVar.c && Objects.equals(this.d, bsuvVar.d) && Objects.equals(this.e, bsuvVar.e) && Objects.equals(this.f, bsuvVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "rbm_business_info_properties", dqru.m(new String[]{"rbm_bot_id", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.HEADER, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.SUBHEADER, "property_value"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "rbm_business_info_properties";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        String str = this.a;
        String str2 = this.b;
        avbl avblVar = this.c;
        return Objects.hash(dqqeVar2, str, str2, Integer.valueOf(avblVar == null ? 0 : avblVar.ordinal()), this.d, this.e, this.f, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String str = this.b;
        avbl avblVar = this.c;
        Object[] objArr = {str, avblVar == null ? 0 : String.valueOf(avblVar.ordinal()), this.d, this.e, this.f};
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
    public final avbl k() {
        aA(2, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m() {
        aA(3, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.HEADER);
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String n() {
        aA(5, "property_value");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "RbmBusinessInfoPropertiesTable -- REDACTED") : a();
    }
}
