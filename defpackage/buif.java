package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class buif extends dqpd implements dqpf {
    public long a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public int g = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected buif() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "StickersTable [_id: %s,\n  sticker_set_id: %s,\n  sticker_id: %s,\n  icon_uri_static: %s,\n  icon_uri_animated: %s,\n  display_name: %s,\n  display_order: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "sticker_set_id", this.b);
        dqru.v(contentValues, "sticker_id", this.c);
        dqru.v(contentValues, "icon_uri_static", this.d);
        dqru.v(contentValues, "icon_uri_animated", this.e);
        dqru.v(contentValues, "display_name", this.f);
        contentValues.put("display_order", Integer.valueOf(this.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        buji bujiVar = (buji) ((buja) dqqjVar);
        aC();
        this.cN = bujiVar.cV();
        if (bujiVar.dj(0)) {
            this.a = bujiVar.e();
            fN(0);
        }
        if (bujiVar.dj(1)) {
            this.b = bujiVar.j();
            fN(1);
        }
        if (bujiVar.dj(2)) {
            this.c = bujiVar.i();
            fN(2);
        }
        if (bujiVar.dj(3)) {
            this.d = bujiVar.h();
            fN(3);
        }
        if (bujiVar.dj(4)) {
            this.e = bujiVar.g();
            fN(4);
        }
        if (bujiVar.dj(5)) {
            this.f = bujiVar.f();
            fN(5);
        }
        if (bujiVar.dj(6)) {
            this.g = bujiVar.c();
            fN(6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof buif)) {
            return false;
        }
        buif buifVar = (buif) obj;
        return super.aE(buifVar.cN) && this.a == buifVar.a && Objects.equals(this.b, buifVar.b) && Objects.equals(this.c, buifVar.c) && Objects.equals(this.d, buifVar.d) && Objects.equals(this.e, buifVar.e) && Objects.equals(this.f, buifVar.f) && this.g == buifVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "stickers", dqru.m(new String[]{"sticker_set_id", "sticker_id", "icon_uri_static", "icon_uri_animated", "display_name", "display_order"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "stickers";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, this.c, this.d, this.e, this.f, Integer.valueOf(this.g), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {this.b, this.c, this.d, this.e, this.f, Integer.valueOf(this.g)};
        sb.append('(');
        for (int i = 0; i < 6; i++) {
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
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "StickersTable -- REDACTED") : a();
    }
}
