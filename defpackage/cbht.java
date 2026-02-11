package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.Optional;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class cbht extends dqpd implements dqpf {
    public String a;
    public Optional b = basg.a;
    public Date c;
    public Date d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cbht() {
        Date date = barp.a;
        this.c = date;
        this.d = date;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "WorkQueueWorkManagerTable [queue: %s,\n  workmanager_id: %s,\n  scheduled_at_time: %s,\n  minimum_start_time: %s,\n  requires_network_type: %s,\n  requires_charging: %s,\n  requires_device_idle: %s,\n  requires_battery_not_low: %s,\n  requires_storage_not_low: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "queue", this.a);
        Optional optional = this.b;
        if (optional == null) {
            contentValues.putNull("workmanager_id");
        } else {
            contentValues.put("workmanager_id", basg.b(optional));
        }
        Date date = this.c;
        if (date == null) {
            contentValues.putNull("scheduled_at_time");
        } else {
            contentValues.put("scheduled_at_time", Long.valueOf(barp.a(date)));
        }
        Date date2 = this.d;
        if (date2 == null) {
            contentValues.putNull("minimum_start_time");
        } else {
            contentValues.put("minimum_start_time", Long.valueOf(barp.a(date2)));
        }
        contentValues.put("requires_network_type", Integer.valueOf(this.e));
        contentValues.put("requires_charging", Boolean.valueOf(this.f));
        contentValues.put("requires_device_idle", Boolean.valueOf(this.g));
        contentValues.put("requires_battery_not_low", Boolean.valueOf(this.h));
        contentValues.put("requires_storage_not_low", Boolean.valueOf(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        cbjd cbjdVar = (cbjd) ((cbit) dqqjVar);
        aC();
        this.cN = cbjdVar.cV();
        if (cbjdVar.dj(0)) {
            this.a = cbjdVar.f();
            fN(0);
        }
        if (cbjdVar.dj(1)) {
            this.b = cbjdVar.e();
            fN(1);
        }
        if (cbjdVar.dj(2)) {
            this.c = cbjdVar.h();
            fN(2);
        }
        if (cbjdVar.dj(3)) {
            this.d = cbjdVar.g();
            fN(3);
        }
        if (cbjdVar.dj(4)) {
            this.e = cbjdVar.c();
            fN(4);
        }
        if (cbjdVar.dj(5)) {
            this.f = cbjdVar.j();
            fN(5);
        }
        if (cbjdVar.dj(6)) {
            this.g = cbjdVar.k();
            fN(6);
        }
        if (cbjdVar.dj(7)) {
            this.h = cbjdVar.i();
            fN(7);
        }
        if (cbjdVar.dj(8)) {
            this.i = cbjdVar.l();
            fN(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cbht)) {
            return false;
        }
        cbht cbhtVar = (cbht) obj;
        return super.aE(cbhtVar.cN) && Objects.equals(this.a, cbhtVar.a) && Objects.equals(this.b, cbhtVar.b) && Objects.equals(this.c, cbhtVar.c) && Objects.equals(this.d, cbhtVar.d) && this.e == cbhtVar.e && this.f == cbhtVar.f && this.g == cbhtVar.g && this.h == cbhtVar.h && this.i == cbhtVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "work_queue_work_manager_ids", dqru.m(new String[]{"queue", "workmanager_id", "scheduled_at_time", "minimum_start_time", "requires_network_type", "requires_charging", "requires_device_idle", "requires_battery_not_low", "requires_storage_not_low"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "work_queue_work_manager_ids";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, this.d, Integer.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.g), Boolean.valueOf(this.h), Boolean.valueOf(this.i), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0086  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {this.a, basg.b(this.b), Long.valueOf(barp.a(this.c)), Long.valueOf(barp.a(this.d)), Integer.valueOf(this.e), Integer.valueOf(this.f ? 1 : 0), Integer.valueOf(this.g ? 1 : 0), Integer.valueOf(this.h ? 1 : 0), Integer.valueOf(this.i ? 1 : 0)};
        sb.append('(');
        for (int i = 0; i < 9; i++) {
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
    public final Optional k() {
        aA(1, "workmanager_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m() {
        aA(0, "queue");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "WorkQueueWorkManagerTable -- REDACTED") : a();
    }
}
