package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmxf extends dqpd implements dqpf {
    public long a;
    public long b;
    public String c;
    public String d;
    public epjl e = epjl.CMS_DATA_PROVIDER_UNSPECIFIED;
    public byte[] f;
    public long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmxf() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        Locale locale = Locale.US;
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        String strValueOf5 = String.valueOf(this.e);
        byte[] bArr = this.f;
        return String.format(locale, "CmsRestoreDependencyCacheTable [_id: %s,\n  dependent_id: %s,\n  dependent_cms_id: %s,\n  dependency_cms_id: %s,\n  cms_data_provider_type: %s,\n  payload: %s,\n  inserted_at_timestamp: %s\n]\n", strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, "BLOB".concat(String.valueOf(bArr != null ? String.valueOf(bArr.length) : "NULL")), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bmyr.c().intValue();
        contentValues.put("dependent_id", Long.valueOf(this.b));
        dqru.v(contentValues, "dependent_cms_id", this.c);
        dqru.v(contentValues, "dependency_cms_id", this.d);
        if (iIntValue >= 59660) {
            epjl epjlVar = this.e;
            if (epjlVar == null) {
                contentValues.putNull("cms_data_provider_type");
            } else {
                contentValues.put("cms_data_provider_type", Integer.valueOf(epjlVar.a()));
            }
        }
        contentValues.put("payload", this.f);
        contentValues.put("inserted_at_timestamp", Long.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmyh bmyhVar = (bmyh) ((bmxz) dqqjVar);
        aC();
        this.cN = bmyhVar.cV();
        if (bmyhVar.dj(0)) {
            this.a = bmyhVar.e();
            fN(0);
        }
        if (bmyhVar.dj(1)) {
            this.b = bmyhVar.c();
            fN(1);
        }
        if (bmyhVar.dj(2)) {
            this.c = bmyhVar.i();
            fN(2);
        }
        if (bmyhVar.dj(3)) {
            this.d = bmyhVar.h();
            fN(3);
        }
        if (bmyhVar.dj(4)) {
            this.e = bmyhVar.g();
            fN(4);
        }
        if (bmyhVar.dj(5)) {
            this.f = bmyhVar.j();
            fN(5);
        }
        if (bmyhVar.dj(6)) {
            this.g = bmyhVar.f();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmxf)) {
            return false;
        }
        bmxf bmxfVar = (bmxf) obj;
        return super.aE(bmxfVar.cN) && this.a == bmxfVar.a && this.b == bmxfVar.b && Objects.equals(this.c, bmxfVar.c) && Objects.equals(this.d, bmxfVar.d) && this.e == bmxfVar.e && Arrays.equals(this.f, bmxfVar.f) && this.g == bmxfVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "cms_restore_dependency_cache_table", dqru.m(new String[]{"dependent_id", "dependent_cms_id", "dependency_cms_id", "cms_data_provider_type", "payload", "inserted_at_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "cms_restore_dependency_cache_table";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, this.e, Integer.valueOf(Arrays.hashCode(this.f)), Long.valueOf(this.g), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(this.b);
        String str = this.c;
        String str2 = this.d;
        epjl epjlVar = this.e;
        Object[] objArr = {lValueOf, str, str2, epjlVar == null ? 0 : String.valueOf(epjlVar.a()), this.f, Long.valueOf(this.g)};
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
    public final long k() {
        aA(1, "dependent_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epjl m() {
        aA(4, "cms_data_provider_type");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String n() {
        aA(2, "dependent_cms_id");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] o() {
        aA(5, "payload");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "CmsRestoreDependencyCacheTable -- REDACTED") : a();
    }
}
