package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.net.Uri;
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
public class atlg extends dqpd implements dqpf {
    public athh a = null;
    public atmy b;
    public Uri c;
    public aubx d;
    public eyfn e;
    public String f;
    public aucj g;
    public epwc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected atlg() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "FileProcessingTable [processing_id: %s,\n  file_type: %s,\n  file_uri: %s,\n  content_type: %s,\n  encryption_metadata: %s,\n  transfer_handle: %s,\n  upload_result: %s,\n  mls_file_metadata: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = atmx.c().intValue();
        athh athhVar = this.a;
        if (athhVar == null || athhVar.equals(null)) {
            contentValues.putNull("processing_id");
        } else {
            contentValues.put("processing_id", athg.b(this.a));
        }
        atmy atmyVar = this.b;
        if (atmyVar == null) {
            contentValues.putNull("file_type");
        } else {
            contentValues.put("file_type", Integer.valueOf(atmyVar.ordinal()));
        }
        Uri uri = this.c;
        if (uri == null) {
            contentValues.putNull("file_uri");
        } else {
            contentValues.put("file_uri", uri.toString());
        }
        aubx aubxVar = this.d;
        if (aubxVar == null) {
            contentValues.putNull("content_type");
        } else {
            contentValues.put("content_type", aubxVar.toByteArray());
        }
        eyfn eyfnVar = this.e;
        if (eyfnVar == null) {
            contentValues.putNull("encryption_metadata");
        } else {
            contentValues.put("encryption_metadata", eyfnVar.toByteArray());
        }
        dqru.v(contentValues, "transfer_handle", this.f);
        aucj aucjVar = this.g;
        if (aucjVar == null) {
            contentValues.putNull("upload_result");
        } else {
            contentValues.put("upload_result", aucjVar.toByteArray());
        }
        if (iIntValue >= 60700) {
            epwc epwcVar = this.h;
            if (epwcVar == null) {
                contentValues.putNull("mls_file_metadata");
            } else {
                contentValues.put("mls_file_metadata", epwcVar.toByteArray());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        atml atmlVar = (atml) ((atmc) dqqjVar);
        aC();
        this.cN = atmlVar.cV();
        if (atmlVar.dj(0)) {
            this.a = atmlVar.e();
            fN(0);
        }
        if (atmlVar.dj(1)) {
            this.b = atmlVar.f();
            fN(1);
        }
        if (atmlVar.dj(2)) {
            this.c = atmlVar.c();
            fN(2);
        }
        if (atmlVar.dj(3)) {
            this.d = atmlVar.g();
            fN(3);
        }
        if (atmlVar.dj(4)) {
            this.e = atmlVar.j();
            fN(4);
        }
        if (atmlVar.dj(5)) {
            this.f = atmlVar.k();
            fN(5);
        }
        if (atmlVar.dj(6)) {
            this.g = atmlVar.h();
            fN(6);
        }
        if (atmlVar.dj(7)) {
            this.h = atmlVar.i();
            fN(7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri d() {
        aA(2, "file_uri");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final atmy e() {
        aA(1, "file_type");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof atlg)) {
            return false;
        }
        atlg atlgVar = (atlg) obj;
        return super.aE(atlgVar.cN) && Objects.equals(this.a, atlgVar.a) && Objects.equals(this.b, atlgVar.b) && Objects.equals(this.c, atlgVar.c) && Objects.equals(this.d, atlgVar.d) && Objects.equals(this.e, atlgVar.e) && Objects.equals(this.f, atlgVar.f) && Objects.equals(this.g, atlgVar.g) && Objects.equals(this.h, atlgVar.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "file_processing", dqru.m(new String[]{"processing_id", "file_type", "file_uri", "content_type", "encryption_metadata", "transfer_handle", "upload_result", "mls_file_metadata"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "file_processing";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new atlf(this).get();
        atmy atmyVar = this.b;
        Object objValueOf = atmyVar == null ? 0 : String.valueOf(atmyVar.ordinal());
        Uri uri = this.c;
        String string = uri == null ? null : uri.toString();
        aubx aubxVar = this.d;
        byte[] byteArray = aubxVar == null ? null : aubxVar.toByteArray();
        eyfn eyfnVar = this.e;
        byte[] byteArray2 = eyfnVar == null ? null : eyfnVar.toByteArray();
        String str = this.f;
        aucj aucjVar = this.g;
        byte[] byteArray3 = aucjVar == null ? null : aucjVar.toByteArray();
        epwc epwcVar = this.h;
        Object[] objArr = {obj, objValueOf, string, byteArray, byteArray2, str, byteArray3, epwcVar != null ? epwcVar.toByteArray() : null};
        sb.append('(');
        for (int i = 0; i < 8; i++) {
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
    public final aubx k() {
        aA(3, "content_type");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aucj l() {
        aA(6, "upload_result");
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epwc m() {
        aA(7, "mls_file_metadata");
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eyfn n() {
        aA(4, "encryption_metadata");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String o() {
        aA(5, "transfer_handle");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p(Function function) {
        String[] strArr = atmx.a;
        final atmv atmvVar = new atmv((atmw) function.apply(new atmw()));
        final dqsy dqsyVarB = atmx.b();
        return ((Boolean) dqsyVarB.o(new ejxr() { // from class: atle
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                String[] strArr2 = atmx.a;
                atmu atmuVar = new atmu();
                atlg atlgVar = this.a;
                atlgVar.aA(0, "processing_id");
                athh athhVar = atlgVar.a;
                if (athhVar == null || athhVar.equals(null)) {
                    atmuVar.a.putNull("processing_id");
                } else {
                    atmuVar.a.put("processing_id", athg.b(athhVar));
                }
                atmy atmyVarE = atlgVar.e();
                if (atmyVarE == null) {
                    atmuVar.a.putNull("file_type");
                } else {
                    atmuVar.a.put("file_type", Integer.valueOf(atmyVarE.ordinal()));
                }
                atmv atmvVar2 = atmvVar;
                atmuVar.e(atlgVar.d());
                atmuVar.c(atlgVar.k());
                atmuVar.d(atlgVar.n());
                atmuVar.g(atlgVar.o());
                atmuVar.h(atlgVar.l());
                atmuVar.f(atlgVar.m());
                atmuVar.al();
                atmuVar.af(atmvVar2);
                atmuVar.an(new dqsb("file_processing", "-updateOrInsert-update"));
                if (atmuVar.a().e() != 0) {
                    return true;
                }
                final dqsy dqsyVar = dqsyVarB;
                return Boolean.valueOf(dqru.b(atmx.b(), "file_processing", atlgVar, new Function() { // from class: atlc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVar.O("file_processing", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                }, new Consumer() { // from class: atld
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "FileProcessingTable -- REDACTED") : a();
    }
}
