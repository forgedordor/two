package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import defpackage.dqpd;
import j$.time.Instant;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpei extends dqpd implements dqpf {
    public String a;
    public amrb b;
    public Instant c = Instant.EPOCH;
    public Instant d = Instant.EPOCH;
    public long e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bpei() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "EmergencySessionsTable [emergency_destination: %s,\n  type: %s,\n  start_timestamp: %s,\n  end_timestamp: %s,\n  refill_duration_ms: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "emergency_destination", this.a);
        amrb amrbVar = this.b;
        if (amrbVar == null) {
            contentValues.putNull(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
        } else {
            contentValues.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, Integer.valueOf(amrbVar.ordinal()));
        }
        Instant instant = this.c;
        if (instant == null) {
            contentValues.putNull("start_timestamp");
        } else {
            contentValues.put("start_timestamp", Long.valueOf(bart.a(instant)));
        }
        Instant instant2 = this.d;
        if (instant2 == null) {
            contentValues.putNull("end_timestamp");
        } else {
            contentValues.put("end_timestamp", Long.valueOf(bart.a(instant2)));
        }
        contentValues.put("refill_duration_ms", Long.valueOf(this.e));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bpfe bpfeVar = (bpfe) ((bpey) dqqjVar);
        aC();
        this.cN = bpfeVar.cV();
        if (bpfeVar.dj(0)) {
            this.a = bpfeVar.h();
            fN(0);
        }
        if (bpfeVar.dj(1)) {
            this.b = bpfeVar.e();
            fN(1);
        }
        if (bpfeVar.dj(2)) {
            this.c = bpfeVar.g();
            fN(2);
        }
        if (bpfeVar.dj(3)) {
            this.d = bpfeVar.f();
            fN(3);
        }
        if (bpfeVar.dj(4)) {
            this.e = bpfeVar.c();
            fN(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bpei)) {
            return false;
        }
        bpei bpeiVar = (bpei) obj;
        return super.aE(bpeiVar.cN) && Objects.equals(this.a, bpeiVar.a) && this.b == bpeiVar.b && Objects.equals(this.c, bpeiVar.c) && Objects.equals(this.d, bpeiVar.d) && this.e == bpeiVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "emergency_sessions", dqru.m(new String[]{"emergency_destination", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, "start_timestamp", "end_timestamp", "refill_duration_ms"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "emergency_sessions";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        String str = this.a;
        amrb amrbVar = this.b;
        return Objects.hash(dqqeVar2, str, Integer.valueOf(amrbVar == null ? 0 : amrbVar.ordinal()), this.c, this.d, Long.valueOf(this.e), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String str = this.a;
        amrb amrbVar = this.b;
        Object[] objArr = {str, amrbVar == null ? 0 : String.valueOf(amrbVar.ordinal()), Long.valueOf(bart.a(this.c)), Long.valueOf(bart.a(this.d)), Long.valueOf(this.e)};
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
    public final long k() {
        aA(4, "refill_duration_ms");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final amrb m() {
        aA(1, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Instant n() {
        aA(3, "end_timestamp");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Instant o() {
        aA(2, "start_timestamp");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String p() {
        aA(0, "emergency_destination");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(Function function) {
        String[] strArr = bpfo.a;
        final bpfm bpfmVar = new bpfm((bpfn) function.apply(new bpfn()));
        final dqsy dqsyVarA = bpfo.a();
        ((Boolean) dqsyVarA.o(new ejxr() { // from class: bpeh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                String[] strArr2 = bpfo.a;
                bpfl bpflVar = new bpfl();
                ContentValues contentValues = bpflVar.a;
                bpei bpeiVar = this.a;
                dqru.v(contentValues, "emergency_destination", bpeiVar.p());
                amrb amrbVarM = bpeiVar.m();
                if (amrbVarM == null) {
                    contentValues.putNull(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                } else {
                    contentValues.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, Integer.valueOf(amrbVarM.ordinal()));
                }
                Instant instantO = bpeiVar.o();
                if (instantO == null) {
                    contentValues.putNull("start_timestamp");
                } else {
                    contentValues.put("start_timestamp", Long.valueOf(bart.a(instantO)));
                }
                bpfm bpfmVar2 = bpfmVar;
                bpflVar.c(bpeiVar.n());
                bpflVar.d(bpeiVar.k());
                bpflVar.al();
                bpflVar.af(bpfmVar2);
                bpflVar.an(new dqsb("emergency_sessions", "-updateOrInsert-update"));
                if (bpflVar.a().e() != 0) {
                    return true;
                }
                final dqsy dqsyVar = dqsyVarA;
                return Boolean.valueOf(dqru.b(bpfo.a(), "emergency_sessions", bpeiVar, new Function() { // from class: bpef
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVar.O("emergency_sessions", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                }, new Consumer() { // from class: bpeg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                }) != -1);
            }
        })).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "EmergencySessionsTable -- REDACTED") : a();
    }
}
