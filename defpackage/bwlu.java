package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwlu {
    public final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwlu(fcsu fcsuVar) {
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ((dqsy) this.a.b()).h().endTransaction();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        SQLiteDatabase sQLiteDatabaseH = ((dqsy) this.a.b()).h();
        return sQLiteDatabaseH != null && sQLiteDatabaseH.isOpen();
    }
}
