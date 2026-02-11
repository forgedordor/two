package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dzkj {
    private static final ejxk b = ejxk.b('/');
    private static final Pattern c = Pattern.compile("^(\\*[a-z]+\\*).*");
    final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String a(String str) {
        List listI = b.i(str);
        if (listI.size() == 3) {
            return (String) listI.get(0);
        }
        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "sanitizeSyncName", 56, "HashingNameSanitizer.java")).t("malformed sync name: %s", str);
        return "MALFORMED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final fedi b(dzki dzkiVar, fedi fediVar) throws NoSuchAlgorithmException {
        String strGroup;
        Long lA;
        fecy fecyVar = fediVar.e;
        if (fecyVar == null) {
            fecyVar = fecy.a;
        }
        if ((fecyVar.b & 2) == 0) {
            return fediVar;
        }
        fecy fecyVar2 = fediVar.e;
        if (fecyVar2 == null) {
            fecyVar2 = fecy.a;
        }
        fecx fecxVar = (fecx) fecyVar2.toBuilder();
        fedh fedhVar = (fedh) fediVar.toBuilder();
        String str = ((fecy) fecxVar.instance).d;
        Long lA2 = erxf.a(str);
        lA2.getClass();
        ConcurrentHashMap concurrentHashMap = this.a;
        long jLongValue = lA2.longValue();
        if (!concurrentHashMap.containsKey(lA2)) {
            int iOrdinal = dzkiVar.ordinal();
            if (iOrdinal != 0) {
                strGroup = iOrdinal != 1 ? iOrdinal != 2 ? str : "--" : a(str);
                lA = erxf.a(strGroup);
                ekrg ekrgVar = dzfq.a;
                ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 135, "HashingNameSanitizer.java")).I("Sanitized Hash: [%s] %s -> %d", dzkiVar, strGroup, lA);
                ((ekrd) ((ekrd) ekrgVar.g()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 136, "HashingNameSanitizer.java")).I("Raw Hash: [%s] %s -> %d", dzkiVar, str, lA2);
                if (lA != null) {
                    concurrentHashMap.putIfAbsent(lA2, lA);
                }
            } else {
                Matcher matcher = c.matcher(str);
                if (matcher.matches()) {
                    if (str.startsWith("*sync*/")) {
                        strGroup = "*sync*/".concat(String.valueOf(a(str.substring(7))));
                    } else {
                        strGroup = matcher.group(1);
                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "sanitizeWakelockName", 77, "HashingNameSanitizer.java")).t("non-sync system task wakelock: %s", strGroup);
                    }
                    lA = erxf.a(strGroup);
                    ekrg ekrgVar2 = dzfq.a;
                    ((ekrd) ((ekrd) ekrgVar2.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 135, "HashingNameSanitizer.java")).I("Sanitized Hash: [%s] %s -> %d", dzkiVar, strGroup, lA);
                    ((ekrd) ((ekrd) ekrgVar2.g()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 136, "HashingNameSanitizer.java")).I("Raw Hash: [%s] %s -> %d", dzkiVar, str, lA2);
                    if (lA != null) {
                    }
                } else {
                    ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "sanitizeWakelockName", 82, "HashingNameSanitizer.java")).t("wakelock: %s", str);
                    lA = erxf.a(strGroup);
                    ekrg ekrgVar22 = dzfq.a;
                    ((ekrd) ((ekrd) ekrgVar22.e()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 135, "HashingNameSanitizer.java")).I("Sanitized Hash: [%s] %s -> %d", dzkiVar, strGroup, lA);
                    ((ekrd) ((ekrd) ekrgVar22.g()).h("com/google/android/libraries/performance/primes/metrics/battery/HashingNameSanitizer", "rawHashFor", 136, "HashingNameSanitizer.java")).I("Raw Hash: [%s] %s -> %d", dzkiVar, str, lA2);
                    if (lA != null) {
                    }
                }
            }
        }
        fecxVar.copyOnWrite();
        fecy fecyVar3 = (fecy) fecxVar.instance;
        fecyVar3.b |= 1;
        fecyVar3.c = jLongValue;
        fecxVar.copyOnWrite();
        fecy fecyVar4 = (fecy) fecxVar.instance;
        fecyVar4.b &= -3;
        fecyVar4.d = fecy.a.d;
        fedhVar.copyOnWrite();
        fedi fediVar2 = (fedi) fedhVar.instance;
        fecy fecyVar5 = (fecy) fecxVar.build();
        fecyVar5.getClass();
        fediVar2.e = fecyVar5;
        fediVar2.b |= 4;
        return (fedi) fedhVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final fedi c(fedi fediVar) {
        fecy fecyVar = fediVar.e;
        if (fecyVar == null) {
            fecyVar = fecy.a;
        }
        if ((fecyVar.b & 1) == 0) {
            return fediVar;
        }
        fecy fecyVar2 = fediVar.e;
        if (fecyVar2 == null) {
            fecyVar2 = fecy.a;
        }
        fecx fecxVar = (fecx) fecyVar2.toBuilder();
        Long l = (Long) this.a.get(Long.valueOf(((fecy) fecxVar.instance).c));
        l.getClass();
        fedh fedhVar = (fedh) fediVar.toBuilder();
        long jLongValue = l.longValue();
        fecxVar.copyOnWrite();
        fecy fecyVar3 = (fecy) fecxVar.instance;
        fecyVar3.b |= 1;
        fecyVar3.c = jLongValue;
        fedhVar.copyOnWrite();
        fedi fediVar2 = (fedi) fedhVar.instance;
        fecy fecyVar4 = (fecy) fecxVar.build();
        fecyVar4.getClass();
        fediVar2.e = fecyVar4;
        fediVar2.b |= 4;
        return (fedi) fedhVar.build();
    }
}
