package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class btrc extends dqpd implements dqpf {
    public long a;
    public long b;
    public aiad c;
    public btsp d;
    public btso e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected btrc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "RestoreWorkflowFilesTable [_id: %s,\n  workflow_execution_id: %s,\n  backup_file: %s,\n  file_type: %s,\n  status: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.u(contentValues, "workflow_execution_id", this.b);
        aiad aiadVar = this.c;
        if (aiadVar == null) {
            contentValues.putNull("backup_file");
        } else {
            contentValues.put("backup_file", aiadVar.toByteArray());
        }
        btsp btspVar = this.d;
        if (btspVar == null) {
            contentValues.putNull("file_type");
        } else {
            contentValues.put("file_type", Integer.valueOf(btspVar.ordinal()));
        }
        btso btsoVar = this.e;
        if (btsoVar == null) {
            contentValues.putNull("status");
        } else {
            contentValues.put("status", Integer.valueOf(btsoVar.ordinal()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        btsb btsbVar = (btsb) ((btrv) dqqjVar);
        aC();
        this.cN = btsbVar.cV();
        if (btsbVar.dj(0)) {
            this.a = btsbVar.c();
            fN(0);
        }
        if (btsbVar.dj(1)) {
            this.b = btsbVar.e();
            fN(1);
        }
        if (btsbVar.dj(2)) {
            this.c = btsbVar.f();
            fN(2);
        }
        if (btsbVar.dj(3)) {
            this.d = btsbVar.h();
            fN(3);
        }
        if (btsbVar.dj(4)) {
            this.e = btsbVar.g();
            fN(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof btrc)) {
            return false;
        }
        btrc btrcVar = (btrc) obj;
        return super.aE(btrcVar.cN) && this.a == btrcVar.a && this.b == btrcVar.b && Objects.equals(this.c, btrcVar.c) && this.d == btrcVar.d && this.e == btrcVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "restore_workflow_files", dqru.m(new String[]{"workflow_execution_id", "backup_file", "file_type", "status"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "restore_workflow_files";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        Long lValueOf = Long.valueOf(this.a);
        Long lValueOf2 = Long.valueOf(this.b);
        aiad aiadVar = this.c;
        btsp btspVar = this.d;
        Integer numValueOf = Integer.valueOf(btspVar == null ? 0 : btspVar.ordinal());
        btso btsoVar = this.e;
        return Objects.hash(dqqeVar2, lValueOf, lValueOf2, aiadVar, numValueOf, Integer.valueOf(btsoVar == null ? 0 : btsoVar.ordinal()), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Long lValueOf = Long.valueOf(this.b);
        aiad aiadVar = this.c;
        byte[] byteArray = aiadVar == null ? null : aiadVar.toByteArray();
        btsp btspVar = this.d;
        Object objValueOf = btspVar == null ? 0 : String.valueOf(btspVar.ordinal());
        btso btsoVar = this.e;
        Object[] objArr = {lValueOf, byteArray, objValueOf, btsoVar == null ? 0 : String.valueOf(btsoVar.ordinal())};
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
    public final long k() {
        aA(0, "_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aiad m() {
        aA(2, "backup_file");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "RestoreWorkflowFilesTable -- REDACTED") : a();
    }
}
