package com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import defpackage.aonp;
import defpackage.bvbz;
import defpackage.bvcb;
import defpackage.bvcc;
import defpackage.bvcm;
import defpackage.bvcn;
import defpackage.bvco;
import defpackage.bvct;
import defpackage.bvcx;
import defpackage.bvcy;
import defpackage.bvdb;
import defpackage.bvdc;
import defpackage.dqpd;
import defpackage.dqpf;
import defpackage.dqqe;
import defpackage.dqqj;
import defpackage.dqru;
import defpackage.dqsi;
import defpackage.dqsy;
import defpackage.dqxa;
import defpackage.ehli;
import defpackage.ekgi;
import defpackage.ekgp;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class VmtTable extends dqsi {
    public static final String[] a = {"vmt.part_id", "vmt.vmt_status", "vmt.text", "vmt.locale"};
    public static final ekgp b = new ekgi().c();
    public static final bvcm c;
    public static final int[] d;

    /* compiled from: PG */
    public static abstract class BindData extends dqpd<bvco, bvcx, bvcy, BindData, bvcn> implements Parcelable, dqpf {
        public static final Parcelable.Creator<BindData> CREATOR = new bvbz();
        public String a;
        public aonp b = aonp.VMT_STATUS_UNKNOWN;
        public String c;
        public String d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        protected BindData() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpd
        public final String a() {
            return String.format(Locale.US, "VmtTable [part_id: %s,\n  vmt_status: %s,\n  text: %s,\n  locale: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpd
        public final void b(ContentValues contentValues) {
            dqru.v(contentValues, "part_id", this.a);
            aonp aonpVar = this.b;
            if (aonpVar == null) {
                contentValues.putNull("vmt_status");
            } else {
                contentValues.put("vmt_status", Integer.valueOf(aonpVar.a()));
            }
            dqru.v(contentValues, ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, this.c);
            dqru.v(contentValues, "locale", this.d);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpd
        protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
            bvct bvctVar = (bvct) ((bvco) dqqjVar);
            aC();
            this.cN = bvctVar.cV();
            if (bvctVar.dj(0)) {
                this.a = bvctVar.c();
                fN(0);
            }
            if (bvctVar.dj(1)) {
                this.b = bvctVar.e();
                fN(1);
            }
            if (bvctVar.dj(2)) {
                this.c = bvctVar.g();
                fN(2);
            }
            if (bvctVar.dj(3)) {
                this.d = bvctVar.f();
                fN(3);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BindData)) {
                return false;
            }
            BindData bindData = (BindData) obj;
            return super.aE(bindData.cN) && Objects.equals(this.a, bindData.a) && this.b == bindData.b && Objects.equals(this.c, bindData.c) && Objects.equals(this.d, bindData.d);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpf
        public final String f() {
            return String.format(Locale.US, "INTO %s (%s) VALUES ", "vmt", dqru.m(new String[]{"part_id", "vmt_status", ConversationSuggestion.SUGGESTION_PROPERTY_TEXT, "locale"}));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpd
        protected final void fD(Parcel parcel) {
            this.a = parcel.readString();
            this.b = aonp.b(parcel.readInt());
            this.c = parcel.readString();
            this.d = parcel.readString();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpd
        protected final void fE(Parcel parcel) {
            parcel.writeString(this.a);
            aonp aonpVar = this.b;
            parcel.writeInt(aonpVar == null ? -1 : aonpVar.a());
            parcel.writeString(this.c);
            parcel.writeString(this.d);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpf
        public final String g() {
            return null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dqpf
        public final String h() {
            return "vmt";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            dqqe dqqeVar = this.cN;
            return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, this.a, this.b, this.c, this.d, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
        @Override // defpackage.dqpf
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void i(StringBuilder sb, List list) {
            String str = this.a;
            aonp aonpVar = this.b;
            Object[] objArr = {str, aonpVar == null ? 0 : String.valueOf(aonpVar.a()), this.c, this.d};
            sb.append('(');
            for (int i = 0; i < 4; i++) {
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
        public final aonp k() {
            aA(1, "vmt_status");
            return this.b;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String m() {
            aA(3, "locale");
            return this.d;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String n() {
            aA(0, "part_id");
            return this.a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String o() {
            aA(2, ConversationSuggestion.SUGGESTION_PROPERTY_TEXT);
            return this.c;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "VmtTable -- REDACTED") : a();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        protected BindData(Parcel parcel) {
            aB(parcel);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i("part_id", "index_vmt_part_id");
        ekgiVar.c();
        c = new bvcm();
        d = new int[]{58990};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BindData a(String str) {
        bvcy bvcyVar = new bvcy(a);
        bvcyVar.A("vmt.queryOnPartId");
        bvcyVar.q();
        bvdc bvdcVar = new bvdc();
        bvdcVar.b(str);
        bvcyVar.k(new bvdb(bvdcVar));
        return (BindData) dqru.c(bvcyVar.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bvcb b() {
        bvcc bvccVar = new bvcc();
        bvccVar.aF();
        return bvccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqsy c() {
        return dqru.e("$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqxa d() {
        return c().M();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(dqsy dqsyVar) {
        StringBuilder sb = new StringBuilder();
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("part_id INTEGER REFERENCES parts(_id) ON DELETE CASCADE ");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("vmt_status INTEGER DEFAULT(0)");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("text TEXT");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("locale TEXT");
        sb.insert(0, "CREATE TABLE vmt (");
        sb.append(");");
        dqsyVar.v(sb.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add("DROP INDEX IF EXISTS index_vmt_part_id");
        arrayList.add("CREATE UNIQUE INDEX index_vmt_part_id ON vmt(part_id);");
        for (String str : (String[]) arrayList.toArray(new String[0])) {
            dqsyVar.v(str);
        }
    }
}
