package j$.nio.file.attribute;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class w implements Comparable {
    public final long a;
    public Instant b;
    public String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.a = j;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(StringBuilder sb, int i, int i2) {
        while (i > 0) {
            sb.append((char) ((i2 / i) + 48));
            i2 %= i;
            i /= 10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long o(long j, long j2, long j3) {
        if (j > j3) {
            return Long.MAX_VALUE;
        }
        if (j < (-j3)) {
            return Long.MIN_VALUE;
        }
        return j * j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Instant A() {
        long jL;
        if (this.b == null) {
            int i = v.a[TimeUnit.MILLISECONDS.ordinal()];
            long jO = this.a;
            int iT = 0;
            switch (i) {
                case 1:
                    jO = o(this.a, 86400L, 106751991167300L);
                    if (jO > -31557014167219200L) {
                        if (jO < 31556889864403199L) {
                            this.b = Instant.ofEpochSecond(jO, iT);
                            break;
                        } else {
                            this.b = Instant.MAX;
                            break;
                        }
                    } else {
                        this.b = Instant.MIN;
                        break;
                    }
                case 2:
                    jO = o(this.a, 3600L, 2562047788015215L);
                    if (jO > -31557014167219200L) {
                    }
                    break;
                case 3:
                    jO = o(this.a, 60L, 153722867280912930L);
                    if (jO > -31557014167219200L) {
                    }
                    break;
                case 4:
                    if (jO > -31557014167219200L) {
                    }
                    break;
                case 5:
                    jL = j$.desugar.sun.nio.fs.g.L(jO, 1000L);
                    iT = ((int) j$.desugar.sun.nio.fs.g.T(jO, 1000L)) * 1000000;
                    jO = jL;
                    if (jO > -31557014167219200L) {
                    }
                    break;
                case 6:
                    jL = j$.desugar.sun.nio.fs.g.L(jO, 1000000L);
                    iT = ((int) j$.desugar.sun.nio.fs.g.T(jO, 1000000L)) * 1000;
                    jO = jL;
                    if (jO > -31557014167219200L) {
                    }
                    break;
                case 7:
                    jL = j$.desugar.sun.nio.fs.g.L(jO, 1000000000L);
                    iT = (int) j$.desugar.sun.nio.fs.g.T(jO, 1000000000L);
                    jO = jL;
                    if (jO > -31557014167219200L) {
                    }
                    break;
                default:
                    throw new AssertionError("Unit not handled");
            }
        }
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof w) && compareTo((w) obj) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return A().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final int compareTo(w wVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = this.a;
        if (timeUnit != null) {
            wVar.getClass();
            return Long.compare(j, wVar.a);
        }
        long epochSecond = A().getEpochSecond();
        int iCompare = Long.compare(epochSecond, wVar.A().getEpochSecond());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Long.compare(A().getNano(), wVar.A().getNano());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        if (epochSecond != 31556889864403199L && epochSecond != -31557014167219200L) {
            return 0;
        }
        long days = timeUnit != null ? timeUnit.toDays(j) : TimeUnit.SECONDS.toDays(A().getEpochSecond());
        long days2 = timeUnit != null ? timeUnit.toDays(wVar.a) : TimeUnit.SECONDS.toDays(wVar.A().getEpochSecond());
        return days == days2 ? Long.compare(x(days), wVar.x(days2)) : Long.compare(days, days2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        long epochSecond;
        int nano;
        long jL;
        LocalDateTime localDateTimeM;
        int year;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (this.c == null) {
            if (this.b != null || timeUnit.compareTo(TimeUnit.SECONDS) < 0) {
                epochSecond = A().getEpochSecond();
                nano = A().getNano();
            } else {
                epochSecond = timeUnit.toSeconds(this.a);
                nano = 0;
            }
            if (epochSecond >= -62167219200L) {
                long j = epochSecond - 253402300800L;
                jL = j$.desugar.sun.nio.fs.g.L(j, 315569520000L) + 1;
                localDateTimeM = LocalDateTime.M(j$.desugar.sun.nio.fs.g.T(j, 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                year = localDateTimeM.getYear();
            } else {
                long j2 = epochSecond + 62167219200L;
                jL = j2 / 315569520000L;
                localDateTimeM = LocalDateTime.M((j2 % 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                year = localDateTimeM.getYear();
            }
            int i = (((int) jL) * 10000) + year;
            LocalTime localTime = localDateTimeM.b;
            if (i <= 0) {
                i--;
            }
            int i2 = localTime.d;
            StringBuilder sb = new StringBuilder(64);
            sb.append(i < 0 ? "-" : "");
            int iAbs = Math.abs(i);
            if (iAbs < 10000) {
                f(sb, 1000, Math.abs(iAbs));
            } else {
                sb.append(String.valueOf(iAbs));
            }
            sb.append('-');
            f(sb, 10, localDateTimeM.getMonthValue());
            sb.append('-');
            f(sb, 10, localDateTimeM.getDayOfMonth());
            sb.append('T');
            f(sb, 10, localDateTimeM.getHour());
            sb.append(':');
            f(sb, 10, localDateTimeM.getMinute());
            sb.append(':');
            f(sb, 10, localTime.c);
            if (i2 != 0) {
                sb.append('.');
                int i3 = 100000000;
                while (i2 % 10 == 0) {
                    i2 /= 10;
                    i3 /= 10;
                }
                f(sb, i3, i2);
            }
            sb.append('Z');
            this.c = sb.toString();
        }
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long x(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (timeUnit == null) {
            return TimeUnit.SECONDS.toNanos(A().getEpochSecond() - TimeUnit.DAYS.toSeconds(j));
        }
        return timeUnit.toNanos(this.a - timeUnit.convert(j, TimeUnit.DAYS));
    }
}
