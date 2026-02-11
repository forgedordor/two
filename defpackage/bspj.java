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
public class bspj extends dqpd implements dqpf {
    public String c;
    public cgzv f;
    public String g;
    public byte[] h;
    public cgzx a = null;
    public cgxy b = cgxy.a;
    public Instant d = Instant.EPOCH;
    public long e = 0;
    public Instant i = Instant.EPOCH;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bspj() {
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
        String strValueOf6 = String.valueOf(this.f);
        String strValueOf7 = String.valueOf(this.g);
        byte[] bArr = this.h;
        return String.format(locale, "PipelineWorkTable [work_id: %s,\n  pipeline_type: %s,\n  sequencing_key: %s,\n  insertion_timestamp: %s,\n  execution_attempt_count: %s,\n  execution_state: %s,\n  client_supplied_id: %s,\n  payload: %s,\n  execute_after_timestamp: %s\n]\n", strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, strValueOf6, strValueOf7, "BLOB".concat(String.valueOf(bArr != null ? String.valueOf(bArr.length) : "NULL")), String.valueOf(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = bsrg.c().intValue();
        cgzx cgzxVar = this.a;
        if (cgzxVar == null || cgzxVar.equals(null)) {
            contentValues.putNull("work_id");
        } else {
            contentValues.put("work_id", chbt.b(this.a));
        }
        cgxy cgxyVar = this.b;
        if (cgxyVar == null) {
            contentValues.putNull("pipeline_type");
        } else {
            contentValues.put("pipeline_type", Long.valueOf(chaj.a(cgxyVar)));
        }
        dqru.v(contentValues, "sequencing_key", this.c);
        Instant instant = this.d;
        if (instant == null) {
            contentValues.putNull("insertion_timestamp");
        } else {
            contentValues.put("insertion_timestamp", Long.valueOf(bart.a(instant)));
        }
        contentValues.put("execution_attempt_count", Long.valueOf(this.e));
        cgzv cgzvVar = this.f;
        if (cgzvVar == null) {
            contentValues.putNull("execution_state");
        } else {
            contentValues.put("execution_state", Integer.valueOf(cgzvVar.ordinal()));
        }
        dqru.v(contentValues, "client_supplied_id", this.g);
        contentValues.put("payload", this.h);
        if (iIntValue >= 60840) {
            Instant instant2 = this.i;
            if (instant2 == null) {
                contentValues.putNull("execute_after_timestamp");
            } else {
                contentValues.put("execute_after_timestamp", Long.valueOf(bart.a(instant2)));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bsqt bsqtVar = (bsqt) ((bsqj) dqqjVar);
        aC();
        this.cN = bsqtVar.cV();
        if (bsqtVar.dj(0)) {
            this.a = bsqtVar.g();
            fN(0);
        }
        if (bsqtVar.dj(1)) {
            this.b = bsqtVar.e();
            fN(1);
        }
        if (bsqtVar.dj(2)) {
            this.c = bsqtVar.k();
            fN(2);
        }
        if (bsqtVar.dj(3)) {
            this.d = bsqtVar.i();
            fN(3);
        }
        if (bsqtVar.dj(4)) {
            this.e = bsqtVar.c();
            fN(4);
        }
        if (bsqtVar.dj(5)) {
            this.f = bsqtVar.f();
            fN(5);
        }
        if (bsqtVar.dj(6)) {
            this.g = bsqtVar.j();
            fN(6);
        }
        if (bsqtVar.dj(7)) {
            this.h = bsqtVar.l();
            fN(7);
        }
        if (bsqtVar.dj(8)) {
            this.i = bsqtVar.h();
            fN(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bspj)) {
            return false;
        }
        bspj bspjVar = (bspj) obj;
        return super.aE(bspjVar.cN) && Objects.equals(this.a, bspjVar.a) && Objects.equals(this.b, bspjVar.b) && Objects.equals(this.c, bspjVar.c) && Objects.equals(this.d, bspjVar.d) && this.e == bspjVar.e && this.f == bspjVar.f && Objects.equals(this.g, bspjVar.g) && Arrays.equals(this.h, bspjVar.h) && Objects.equals(this.i, bspjVar.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "pipeline_work", dqru.m(new String[]{"work_id", "pipeline_type", "sequencing_key", "insertion_timestamp", "execution_attempt_count", "execution_state", "client_supplied_id", "payload", "execute_after_timestamp"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "pipeline_work";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        cgzx cgzxVar = this.a;
        cgxy cgxyVar = this.b;
        String str = this.c;
        Instant instant = this.d;
        Long lValueOf = Long.valueOf(this.e);
        cgzv cgzvVar = this.f;
        return Objects.hash(dqqeVar2, cgzxVar, cgxyVar, str, instant, lValueOf, Integer.valueOf(cgzvVar == null ? 0 : cgzvVar.ordinal()), this.g, Integer.valueOf(Arrays.hashCode(this.h)), this.i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new bspi(this).get();
        Long lValueOf = Long.valueOf(chaj.a(this.b));
        String str = this.c;
        Long lValueOf2 = Long.valueOf(bart.a(this.d));
        Long lValueOf3 = Long.valueOf(this.e);
        cgzv cgzvVar = this.f;
        Object[] objArr = {obj, lValueOf, str, lValueOf2, lValueOf3, cgzvVar == null ? 0 : String.valueOf(cgzvVar.ordinal()), this.g, this.h, Long.valueOf(bart.a(this.i))};
        sb.append('(');
        for (int i = 0; i < 9; i++) {
            Object obj2 = objArr[i];
            if (obj2 instanceof Number) {
                sb.append(String.valueOf(obj2));
            } else if (obj2 instanceof String) {
                String str2 = (String) obj2;
                if (str2.length() < 12) {
                    sb.append(DatabaseUtils.sqlEscapeString(str2));
                } else {
                    list.add(obj2);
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "PipelineWorkTable -- REDACTED") : a();
    }
}
