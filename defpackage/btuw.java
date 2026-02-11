package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class btuw extends dqpd implements dqpf {
    public bvde a;
    public String b;
    public long c;
    public long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected btuw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "RestoreWorkflowScratchTimestampsTable [which_database: %s,\n  message_id: %s,\n  timestamp_in_seconds: %s,\n  timestamp_mod_1000: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        bvde bvdeVar = this.a;
        if (bvdeVar == null) {
            contentValues.putNull("which_database");
        } else {
            contentValues.put("which_database", Integer.valueOf(bvdeVar.ordinal()));
        }
        dqru.v(contentValues, "message_id", this.b);
        contentValues.put("timestamp_in_seconds", Long.valueOf(this.c));
        contentValues.put("timestamp_mod_1000", Long.valueOf(this.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        btvp btvpVar = (btvp) ((btvk) dqqjVar);
        aC();
        this.cN = btvpVar.cV();
        if (btvpVar.dj(0)) {
            this.a = btvpVar.f();
            fN(0);
        }
        if (btvpVar.dj(1)) {
            this.b = btvpVar.g();
            fN(1);
        }
        if (btvpVar.dj(2)) {
            this.c = btvpVar.c();
            fN(2);
        }
        if (btvpVar.dj(3)) {
            this.d = btvpVar.e();
            fN(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof btuw)) {
            return false;
        }
        btuw btuwVar = (btuw) obj;
        return super.aE(btuwVar.cN) && this.a == btuwVar.a && Objects.equals(this.b, btuwVar.b) && this.c == btuwVar.c && this.d == btuwVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "restore_workflow_scratch_timestamps", dqru.m(new String[]{"which_database", "message_id", "timestamp_in_seconds", "timestamp_mod_1000"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "restore_workflow_scratch_timestamps";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        bvde bvdeVar = this.a;
        return Objects.hash(dqqeVar2, Integer.valueOf(bvdeVar == null ? 0 : bvdeVar.ordinal()), this.b, Long.valueOf(this.c), Long.valueOf(this.d), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        bvde bvdeVar = this.a;
        Object[] objArr = {bvdeVar == null ? 0 : String.valueOf(bvdeVar.ordinal()), this.b, Long.valueOf(this.c), Long.valueOf(this.d)};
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "RestoreWorkflowScratchTimestampsTable -- REDACTED") : a();
    }
}
