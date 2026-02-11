package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class awvq extends dqpd implements dqpf {
    public String c;
    public awxl e;
    public String f;
    public String g;
    public axcm a = null;
    public axcm b = null;
    public boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected awvq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "MyIdentitiesTable [token: %s,\n  canonical_token: %s,\n  provisioning_id_v2: %s,\n  is_verified_v2: %s,\n  address_type: %s,\n  phone_number: %s,\n  display_name: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = awxh.c().intValue();
        axcm axcmVar = this.a;
        if (axcmVar == null) {
            contentValues.putNull("token");
        } else {
            contentValues.put("token", axcn.b(axcmVar));
        }
        if (iIntValue >= 60530) {
            axcm axcmVar2 = this.b;
            if (axcmVar2 == null || axcmVar2.equals(null)) {
                contentValues.putNull("canonical_token");
            } else {
                contentValues.put("canonical_token", axcn.b(this.b));
            }
        }
        if (iIntValue >= 60810) {
            dqru.v(contentValues, "provisioning_id_v2", this.c);
        }
        if (iIntValue >= 60810) {
            contentValues.put("is_verified_v2", Boolean.valueOf(this.d));
        }
        if (iIntValue >= 59980) {
            awxl awxlVar = this.e;
            if (awxlVar == null) {
                contentValues.putNull("address_type");
            } else {
                contentValues.put("address_type", Integer.valueOf(awxlVar.ordinal()));
            }
        }
        dqru.v(contentValues, "phone_number", this.f);
        if (iIntValue >= 60120) {
            dqru.v(contentValues, "display_name", this.g);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        awwv awwvVar = (awwv) ((awwn) dqqjVar);
        aC();
        this.cN = awwvVar.cV();
        if (awwvVar.dj(0)) {
            this.a = awwvVar.g();
            fN(0);
        }
        if (awwvVar.dj(1)) {
            this.b = awwvVar.f();
            fN(1);
        }
        if (awwvVar.dj(2)) {
            this.c = awwvVar.j();
            fN(2);
        }
        if (awwvVar.dj(3)) {
            this.d = awwvVar.k();
            fN(3);
        }
        if (awwvVar.dj(4)) {
            this.e = awwvVar.e();
            fN(4);
        }
        if (awwvVar.dj(5)) {
            this.f = awwvVar.h();
            fN(5);
        }
        if (awwvVar.dj(6)) {
            this.g = awwvVar.i();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcm d() {
        aA(0, "token");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        aA(5, "phone_number");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof awvq)) {
            return false;
        }
        awvq awvqVar = (awvq) obj;
        return super.aE(awvqVar.cN) && Objects.equals(this.a, awvqVar.a) && Objects.equals(this.b, awvqVar.b) && Objects.equals(this.c, awvqVar.c) && this.d == awvqVar.d && this.e == awvqVar.e && Objects.equals(this.f, awvqVar.f) && Objects.equals(this.g, awvqVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "my_identities", dqru.m(new String[]{"token", "canonical_token", "provisioning_id_v2", "is_verified_v2", "address_type", "phone_number", "display_name"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "my_identities";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        axcm axcmVar = this.a;
        axcm axcmVar2 = this.b;
        String str = this.c;
        Boolean boolValueOf = Boolean.valueOf(this.d);
        awxl awxlVar = this.e;
        return Objects.hash(dqqeVar2, axcmVar, axcmVar2, str, boolValueOf, Integer.valueOf(awxlVar == null ? 0 : awxlVar.ordinal()), this.f, this.g, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        String strB = axcn.b(this.a);
        Object obj = new awvp(this).get();
        String str = this.c;
        Integer numValueOf = Integer.valueOf(this.d ? 1 : 0);
        awxl awxlVar = this.e;
        Object[] objArr = {strB, obj, str, numValueOf, awxlVar == null ? 0 : String.valueOf(awxlVar.ordinal()), this.f, this.g};
        sb.append('(');
        for (int i = 0; i < 7; i++) {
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
    public final void k() {
        final dqsy dqsyVarB = awxh.b();
        dqru.b(awxh.b(), "my_identities", this, new Function() { // from class: awvn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(dqsyVarB.P("my_identities", (dqst) obj));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new Consumer() { // from class: awvo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "MyIdentitiesTable -- REDACTED") : a();
    }
}
