package defpackage;

import android.database.sqlite.SQLiteException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzdj extends cpyr {
    private final SQLiteException a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzdj(String str, String str2, SQLiteException sQLiteException) {
        super(14, cpyz.NO_RETRY, a.n(str2, str, "Could not set the CMS Id for ", " row "));
        this.a = sQLiteException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        bzdj bzdjVar = obj instanceof bzdj ? (bzdj) obj : null;
        if (bzdjVar == null) {
            return false;
        }
        return fdbq.f(getMessage(), bzdjVar.getMessage());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final /* synthetic */ Throwable getCause() {
        return this.a;
    }
}
