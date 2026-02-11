package j$.time.temporal;

import j$.time.DayOfWeek;

/* loaded from: classes9.dex */
public final class TemporalAdjusters {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TemporalAdjuster next(DayOfWeek dayOfWeek) {
        return new j(dayOfWeek.getValue(), 0);
    }
}
