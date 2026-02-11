package defpackage;

import android.database.Cursor;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cqjb {
    public static final cqjb a;
    public static final String[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cqin cqinVar = new cqin();
        cqinVar.b(0L);
        a = cqinVar.a();
        b = new String[]{"_id", "displayName"};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cqjb c(Cursor cursor) {
        long j = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
        String string = cursor.getString(cursor.getColumnIndexOrThrow("displayName"));
        cqin cqinVar = new cqin();
        cqinVar.b(j);
        cqinVar.a = string;
        return cqinVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cqjb d() {
        cqin cqinVar = new cqin();
        cqinVar.b(1000000000L);
        return cqinVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgb e() {
        return ekgb.u(0L, 1L, 1000000000L, 1000000001L);
    }

    public abstract long a();

    public abstract String b();
}
