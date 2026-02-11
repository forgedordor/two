package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import defpackage.dqpd;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public class cokk extends dqpd implements dqpf {
    public MessageIdType a = bary.a;
    public String b;
    public comc c;
    public aucl d;
    public aucj e;
    public aucj f;
    public String g;
    public byte[] h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected cokk() {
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
        return String.format(locale, "FileTransferTable [message_id: %s,\n  transfer_id: %s,\n  transfer_type: %s,\n  attachment_upload_response: %s,\n  file_information: %s,\n  thumbnail_information: %s,\n  transfer_handle: %s,\n  opaque_data: %s\n]\n", strValueOf, strValueOf2, strValueOf3, strValueOf4, strValueOf5, strValueOf6, strValueOf7, "BLOB".concat(String.valueOf(bArr != null ? String.valueOf(bArr.length) : "NULL")));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        int iIntValue = comb.d().intValue();
        MessageIdType messageIdType = this.a;
        if (messageIdType == null || messageIdType.equals(bary.a)) {
            contentValues.putNull("message_id");
        } else {
            contentValues.put("message_id", Long.valueOf(bary.a(this.a)));
        }
        dqru.v(contentValues, "transfer_id", this.b);
        comc comcVar = this.c;
        if (comcVar == null) {
            contentValues.putNull("transfer_type");
        } else {
            contentValues.put("transfer_type", Integer.valueOf(comcVar.ordinal()));
        }
        aucl auclVar = this.d;
        if (auclVar == null) {
            contentValues.putNull("attachment_upload_response");
        } else {
            contentValues.put("attachment_upload_response", auclVar.toByteArray());
        }
        if (iIntValue >= 55030) {
            aucj aucjVar = this.e;
            if (aucjVar == null) {
                contentValues.putNull("file_information");
            } else {
                contentValues.put("file_information", aucjVar.toByteArray());
            }
        }
        if (iIntValue >= 59910) {
            aucj aucjVar2 = this.f;
            if (aucjVar2 == null) {
                contentValues.putNull("thumbnail_information");
            } else {
                contentValues.put("thumbnail_information", aucjVar2.toByteArray());
            }
        }
        if (iIntValue >= 55030) {
            dqru.v(contentValues, "transfer_handle", this.g);
        }
        if (iIntValue >= 56040) {
            contentValues.put("opaque_data", this.h);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        colq colqVar = (colq) ((colh) dqqjVar);
        aC();
        this.cN = colqVar.cV();
        if (colqVar.dj(0)) {
            this.a = colqVar.h();
            fN(0);
        }
        if (colqVar.dj(1)) {
            this.b = colqVar.k();
            fN(1);
        }
        if (colqVar.dj(2)) {
            this.c = colqVar.i();
            fN(2);
        }
        if (colqVar.dj(3)) {
            this.d = colqVar.g();
            fN(3);
        }
        if (colqVar.dj(4)) {
            this.e = colqVar.e();
            fN(4);
        }
        if (colqVar.dj(5)) {
            this.f = colqVar.f();
            fN(5);
        }
        if (colqVar.dj(6)) {
            this.g = colqVar.j();
            fN(6);
        }
        if (colqVar.dj(7)) {
            this.h = colqVar.l();
            fN(7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cokk)) {
            return false;
        }
        cokk cokkVar = (cokk) obj;
        return super.aE(cokkVar.cN) && Objects.equals(this.a, cokkVar.a) && Objects.equals(this.b, cokkVar.b) && this.c == cokkVar.c && Objects.equals(this.d, cokkVar.d) && Objects.equals(this.e, cokkVar.e) && Objects.equals(this.f, cokkVar.f) && Objects.equals(this.g, cokkVar.g) && Arrays.equals(this.h, cokkVar.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "file_transfer", dqru.m(new String[]{"message_id", "transfer_id", "transfer_type", "attachment_upload_response", "file_information", "thumbnail_information", "transfer_handle", "opaque_data"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "file_transfer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        dqqe dqqeVar2 = (dqqeVar == null || dqqeVar.b()) ? null : this.cN;
        MessageIdType messageIdType = this.a;
        String str = this.b;
        comc comcVar = this.c;
        return Objects.hash(dqqeVar2, messageIdType, str, Integer.valueOf(comcVar == null ? 0 : comcVar.ordinal()), this.d, this.e, this.f, this.g, Integer.valueOf(Arrays.hashCode(this.h)), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object obj = new cokj(this).get();
        String str = this.b;
        comc comcVar = this.c;
        Object objValueOf = comcVar == null ? 0 : String.valueOf(comcVar.ordinal());
        aucl auclVar = this.d;
        byte[] byteArray = auclVar == null ? null : auclVar.toByteArray();
        aucj aucjVar = this.e;
        byte[] byteArray2 = aucjVar == null ? null : aucjVar.toByteArray();
        aucj aucjVar2 = this.f;
        Object[] objArr = {obj, str, objValueOf, byteArray, byteArray2, aucjVar2 != null ? aucjVar2.toByteArray() : null, this.g, this.h};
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
    public final aucj k() {
        aA(4, "file_information");
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aucj m() {
        aA(5, "thumbnail_information");
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aucl n() {
        aA(3, "attachment_upload_response");
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MessageIdType o() {
        aA(0, "message_id");
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final comc p() {
        aA(2, "transfer_type");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String q() {
        aA(6, "transfer_handle");
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String r() {
        aA(1, "transfer_id");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s(final colz colzVar) {
        final dqsy dqsyVarC = comb.c();
        return ((Boolean) dqsyVarC.o(new ejxr() { // from class: cokg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                String[] strArr = comb.a;
                coly colyVar = new coly();
                cokk cokkVar = this.a;
                MessageIdType messageIdTypeO = cokkVar.o();
                if (messageIdTypeO == null || messageIdTypeO.equals(bary.a)) {
                    colyVar.a.putNull("message_id");
                } else {
                    colyVar.a.put("message_id", Long.valueOf(bary.a(messageIdTypeO)));
                }
                String strR = cokkVar.r();
                ContentValues contentValues = colyVar.a;
                dqru.v(contentValues, "transfer_id", strR);
                comc comcVarP = cokkVar.p();
                if (comcVarP == null) {
                    contentValues.putNull("transfer_type");
                } else {
                    contentValues.put("transfer_type", Integer.valueOf(comcVarP.ordinal()));
                }
                colyVar.c(cokkVar.n());
                aucj aucjVarK = cokkVar.k();
                int iIntValue = comb.d().intValue();
                int iIntValue2 = comb.d().intValue();
                if (iIntValue2 < 55030) {
                    dqru.x("file_information", iIntValue2);
                }
                if (iIntValue >= 55030) {
                    if (aucjVarK == null) {
                        contentValues.putNull("file_information");
                    } else {
                        contentValues.put("file_information", aucjVarK.toByteArray());
                    }
                }
                colyVar.d(cokkVar.m());
                colyVar.e(cokkVar.q());
                byte[] bArrT = cokkVar.t();
                int iIntValue3 = comb.d().intValue();
                int iIntValue4 = comb.d().intValue();
                if (iIntValue4 < 56040) {
                    dqru.x("opaque_data", iIntValue4);
                }
                if (iIntValue3 >= 56040) {
                    contentValues.put("opaque_data", bArrT);
                }
                colz colzVar2 = colzVar;
                colyVar.al();
                colyVar.af(colzVar2);
                colyVar.an(new dqsb("file_transfer", "-updateOrInsert-update"));
                if (colyVar.a().e() != 0) {
                    return true;
                }
                final dqsy dqsyVar = dqsyVarC;
                return Boolean.valueOf(dqru.b(comb.c(), "file_transfer", cokkVar, new Function() { // from class: cokh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVar.O("file_transfer", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Consumer() { // from class: coki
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
    public final byte[] t() {
        aA(7, "opaque_data");
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "FileTransferTable -- REDACTED") : a();
    }
}
