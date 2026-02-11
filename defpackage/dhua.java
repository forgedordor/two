package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhua {
    private static final ekrg a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/logging/LoggingHelper");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(sep sepVar) {
        if ((sepVar.b & 4) == 0) {
            return 0;
        }
        sdt sdtVar = sepVar.e;
        if (sdtVar == null) {
            sdtVar = sdt.a;
        }
        return !sdtVar.c ? 2 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029 A[PHI: r4
      0x0029: PHI (r4v1 int) = (r4v0 int), (r4v4 int) binds: [B:8:0x001f, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[Catch: NumberFormatException -> 0x007a, PHI: r7
      0x0052: PHI (r7v2 long) = (r7v1 long), (r7v4 long) binds: [B:20:0x0040, B:24:0x004f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {NumberFormatException -> 0x007a, blocks: (B:4:0x000c, B:32:0x0069, B:34:0x006c, B:35:0x0079, B:7:0x0014, B:16:0x0031, B:19:0x003c, B:23:0x0046, B:26:0x0052, B:29:0x005e, B:30:0x0062), top: B:40:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long b(dhnv dhnvVar) {
        String str = dhnvVar.b;
        long j = 0;
        if (fdbq.f(str, "")) {
            return 0L;
        }
        try {
            int length = str.length();
            fcts fctsVar = null;
            if (length != 0) {
                int i = 0;
                char cCharAt = str.charAt(0);
                if (fdbq.a(cCharAt, 48) < 0) {
                    i = 1;
                    if (length != 1 && cCharAt == '+') {
                        long j2 = 512409557603043100L;
                        while (true) {
                            if (i < length) {
                                int iB = fdfv.b(str.charAt(i));
                                if (iB < 0) {
                                    break;
                                }
                                if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) > 0) {
                                    if (j2 != 512409557603043100L) {
                                        break;
                                    }
                                    j2 = 1844674407370955161L;
                                    if (Long.compare(j ^ Long.MIN_VALUE, 1844674407370955161L ^ Long.MIN_VALUE) > 0) {
                                        break;
                                    }
                                } else {
                                    long j3 = j * 10;
                                    long j4 = iB + j3;
                                    if (Long.compare(j4 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0) {
                                        break;
                                    }
                                    i++;
                                    j = j4;
                                }
                            } else {
                                fctsVar = new fcts(j);
                                break;
                            }
                        }
                    }
                }
            }
            if (fctsVar != null) {
                return fctsVar.a;
            }
            throw new NumberFormatException(a.a(str, "Invalid number format: '", "'"));
        } catch (NumberFormatException e) {
            ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/logging/LoggingHelper", "clientRoleForLogging", 83, "LoggingHelper.kt")).q("ClientId.role is not a number.");
            return -1L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int c(dhuo dhuoVar) {
        int iOrdinal = dhuoVar.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? 1 : 3;
        }
        return 2;
    }
}
