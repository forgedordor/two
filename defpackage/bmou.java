package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bmou extends dqpd implements dqpf {
    public String a;
    public String b;
    public bmra c;
    public bmqz d;
    public byiv h;
    public int i;
    public emcn e = emcn.b(0);
    public int f = -1;
    public String g = "-1";
    public int j = -1;
    public String k = "-1";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bmou() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "CmsDeadLetterQueueTable [_id: %s,\n  cms_id: %s,\n  cms_data_type: %s,\n  abandoned_action: %s,\n  failure_reason: %s,\n  bugle_table_type: %s,\n  bugle_id: %s,\n  cms_backup_parameters: %s,\n  backup_flags: %s,\n  backup_dependency_table_type: %s,\n  backup_dependency_bugle_id: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i), String.valueOf(this.j), String.valueOf(this.k));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bmqy.c().intValue();
        dqru.v(contentValues, "cms_id", this.b);
        bmra bmraVar = this.c;
        if (bmraVar == null) {
            contentValues.putNull("cms_data_type");
        } else {
            contentValues.put("cms_data_type", Integer.valueOf(bmraVar.ordinal()));
        }
        bmqz bmqzVar = this.d;
        if (bmqzVar == null) {
            contentValues.putNull("abandoned_action");
        } else {
            contentValues.put("abandoned_action", Integer.valueOf(bmqzVar.ordinal()));
        }
        emcn emcnVar = this.e;
        if (emcnVar == null) {
            contentValues.putNull("failure_reason");
        } else {
            contentValues.put("failure_reason", Integer.valueOf(emcnVar.bs));
        }
        if (iIntValue >= 57090) {
            contentValues.put("bugle_table_type", Integer.valueOf(this.f));
        }
        if (iIntValue >= 57090) {
            dqru.v(contentValues, "bugle_id", this.g);
        }
        if (iIntValue >= 57090) {
            byiv byivVar = this.h;
            if (byivVar == null) {
                contentValues.putNull("cms_backup_parameters");
            } else {
                contentValues.put("cms_backup_parameters", byivVar.toByteArray());
            }
        }
        if (iIntValue >= 57090) {
            contentValues.put("backup_flags", Integer.valueOf(this.i));
        }
        if (iIntValue >= 57090) {
            contentValues.put("backup_dependency_table_type", Integer.valueOf(this.j));
        }
        if (iIntValue >= 57090) {
            dqru.v(contentValues, "backup_dependency_bugle_id", this.k);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bmqk bmqkVar = (bmqk) ((bmpy) dqqjVar);
        aC();
        this.cN = bmqkVar.cV();
        if (bmqkVar.dj(0)) {
            this.a = bmqkVar.n();
            super.fN(0);
        }
        if (bmqkVar.dj(1)) {
            this.b = bmqkVar.m();
            super.fN(1);
        }
        if (bmqkVar.dj(2)) {
            this.c = bmqkVar.h();
            super.fN(2);
        }
        if (bmqkVar.dj(3)) {
            this.d = bmqkVar.g();
            super.fN(3);
        }
        if (bmqkVar.dj(4)) {
            this.e = bmqkVar.j();
            super.fN(4);
        }
        if (bmqkVar.dj(5)) {
            this.f = bmqkVar.f();
            super.fN(5);
        }
        if (bmqkVar.dj(6)) {
            this.g = bmqkVar.l();
            super.fN(6);
        }
        if (bmqkVar.dj(7)) {
            this.h = bmqkVar.i();
            super.fN(7);
        }
        if (bmqkVar.dj(8)) {
            this.i = bmqkVar.e();
            super.fN(8);
        }
        if (bmqkVar.dj(9)) {
            this.j = bmqkVar.c();
            super.fN(9);
        }
        if (bmqkVar.dj(10)) {
            this.k = bmqkVar.k();
            super.fN(10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bmou)) {
            return false;
        }
        bmou bmouVar = (bmou) obj;
        return super.aE(bmouVar.cN) && Objects.equals(this.a, bmouVar.a) && Objects.equals(this.b, bmouVar.b) && this.c == bmouVar.c && this.d == bmouVar.d && this.e == bmouVar.e && this.f == bmouVar.f && Objects.equals(this.g, bmouVar.g) && Objects.equals(this.h, bmouVar.h) && this.i == bmouVar.i && this.j == bmouVar.j && Objects.equals(this.k, bmouVar.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "cms_dead_letter_queue", dqru.m(new String[]{"cms_id", "cms_data_type", "abandoned_action", "failure_reason", "bugle_table_type", "bugle_id", "cms_backup_parameters", "backup_flags", "backup_dependency_table_type", "backup_dependency_bugle_id"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void fN(int i) {
        super.fN(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "cms_dead_letter_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        String str = this.a;
        String str2 = this.b;
        bmra bmraVar = this.c;
        Integer numValueOf = Integer.valueOf(bmraVar == null ? 0 : bmraVar.ordinal());
        bmqz bmqzVar = this.d;
        return Objects.hash(dqqeVar2, str, str2, numValueOf, Integer.valueOf(bmqzVar == null ? 0 : bmqzVar.ordinal()), this.e, Integer.valueOf(this.f), this.g, this.h, Integer.valueOf(this.i), Integer.valueOf(this.j), this.k, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String str = this.b;
        bmra bmraVar = this.c;
        Object objValueOf = bmraVar == null ? objValueOf : String.valueOf(bmraVar.ordinal());
        bmqz bmqzVar = this.d;
        Object objValueOf2 = bmqzVar == null ? objValueOf : String.valueOf(bmqzVar.ordinal());
        emcn emcnVar = this.e;
        objValueOf = emcnVar != null ? String.valueOf(emcnVar.bs) : 0;
        Integer numValueOf = Integer.valueOf(this.f);
        String str2 = this.g;
        byiv byivVar = this.h;
        Object[] objArr = {str, objValueOf, objValueOf2, objValueOf, numValueOf, str2, byivVar == null ? null : byivVar.toByteArray(), Integer.valueOf(this.i), Integer.valueOf(this.j), this.k};
        sb.append('(');
        for (int i = 0; i < 10; i++) {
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
    public final /* synthetic */ void k(Long l) {
        if (l.longValue() >= 0) {
            this.a = String.valueOf(l);
            super.fN(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "CmsDeadLetterQueueTable -- REDACTED") : a();
    }
}
