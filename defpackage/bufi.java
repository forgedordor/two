package defpackage;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import defpackage.dqpd;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bufi extends dqpd implements dqpf {
    public long a;
    public String b;
    public String e;
    public String f;
    public String g;
    public String j;
    public int c = -1;
    public int d = 4;
    public long h = -1;
    public int i = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected bufi() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final String a() {
        return String.format(Locale.US, "StickerSetsTable [_id: %s,\n  sticker_set_id: %s,\n  local_version: %s,\n  download_state: %s,\n  icon_uri: %s,\n  display_name: %s,\n  preview_image_uri: %s,\n  requested_timestamp: %s,\n  display_order: %s,\n  author: %s\n]\n", String.valueOf(this.a), String.valueOf(this.b), String.valueOf(this.c), String.valueOf(this.d), String.valueOf(this.e), String.valueOf(this.f), String.valueOf(this.g), String.valueOf(this.h), String.valueOf(this.i), String.valueOf(this.j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    public final void b(ContentValues contentValues) {
        dqru.v(contentValues, "sticker_set_id", this.b);
        contentValues.put("local_version", Integer.valueOf(this.c));
        contentValues.put("download_state", Integer.valueOf(this.d));
        dqru.v(contentValues, "icon_uri", this.e);
        dqru.v(contentValues, "display_name", this.f);
        dqru.v(contentValues, "preview_image_uri", this.g);
        contentValues.put("requested_timestamp", Long.valueOf(this.h));
        contentValues.put("display_order", Integer.valueOf(this.i));
        dqru.v(contentValues, "author", this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpd
    protected final /* bridge */ /* synthetic */ void c(dqqj dqqjVar) {
        bugt bugtVar = (bugt) ((bugi) dqqjVar);
        aC();
        this.cN = bugtVar.cV();
        if (bugtVar.dj(0)) {
            this.a = bugtVar.g();
            fN(0);
        }
        if (bugtVar.dj(1)) {
            this.b = bugtVar.m();
            fN(1);
        }
        if (bugtVar.dj(2)) {
            this.c = bugtVar.f();
            fN(2);
        }
        if (bugtVar.dj(3)) {
            this.d = bugtVar.e();
            fN(3);
        }
        if (bugtVar.dj(4)) {
            this.e = bugtVar.k();
            fN(4);
        }
        if (bugtVar.dj(5)) {
            this.f = bugtVar.j();
            fN(5);
        }
        if (bugtVar.dj(6)) {
            this.g = bugtVar.l();
            fN(6);
        }
        if (bugtVar.dj(7)) {
            this.h = bugtVar.h();
            fN(7);
        }
        if (bugtVar.dj(8)) {
            this.i = bugtVar.c();
            fN(8);
        }
        if (bugtVar.dj(9)) {
            this.j = bugtVar.i();
            fN(9);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bufi)) {
            return false;
        }
        bufi bufiVar = (bufi) obj;
        return super.aE(bufiVar.cN) && this.a == bufiVar.a && Objects.equals(this.b, bufiVar.b) && this.c == bufiVar.c && this.d == bufiVar.d && Objects.equals(this.e, bufiVar.e) && Objects.equals(this.f, bufiVar.f) && Objects.equals(this.g, bufiVar.g) && this.h == bufiVar.h && this.i == bufiVar.i && Objects.equals(this.j, bufiVar.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String f() {
        return String.format(Locale.US, "INTO %s (%s) VALUES ", "sticker_sets", dqru.m(new String[]{"sticker_set_id", "local_version", "download_state", "icon_uri", "display_name", "preview_image_uri", "requested_timestamp", "display_order", "author"}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String g() {
        return "_id";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqpf
    public final String h() {
        return "sticker_sets";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dqqe dqqeVar = this.cN;
        return Objects.hash((dqqeVar == null || dqqeVar.b()) ? null : this.cN, Long.valueOf(this.a), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f, this.g, Long.valueOf(this.h), Integer.valueOf(this.i), this.j, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    @Override // defpackage.dqpf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(StringBuilder sb, List list) {
        Object[] objArr = {this.b, Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f, this.g, Long.valueOf(this.h), Integer.valueOf(this.i), this.j};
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
    public final String toString() {
        return ((dqpd.a) ehli.a(dqru.b, dqpd.a.class)).ix().a() ? String.format(Locale.US, "%s", "StickerSetsTable -- REDACTED") : a();
    }
}
