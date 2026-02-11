package defpackage;

import android.database.sqlite.SQLiteException;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecnb extends SQLiteException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecnb(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
