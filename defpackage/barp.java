package defpackage;

import java.util.Date;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class barp {
    public static final Date a = new Date(0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(Date date) {
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Date b(long j) {
        return j == 0 ? a : new Date(j);
    }
}
