package defpackage;

import com.android.vcard.VCardConfig;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzrn {
    private final fcsu i;
    private static final ekhx d = ekhx.t("googleapis.com", "adwords.google.com", "m.google.com", "sandbox.google.com");
    private static final Pattern e = Pattern.compile("(?:[^\\/]*\\/)([^;]*)");
    public static final Pattern a = Pattern.compile("([^\\?]+)(\\?+)");
    private static final Pattern f = Pattern.compile("((?:https?:\\/\\/|)[a-zA-Z0-9-_\\.]+(?::\\d+)?)(.*)?");
    public static final Pattern b = Pattern.compile("(.*)(?<!https?:\\/)(?:\\/[\\w]+$)");
    public static final Pattern c = Pattern.compile("(.*)(?<!https?:\\/)(?:\\/[\\w]+\\.[\\w]*$)");
    private static final Pattern g = Pattern.compile("([a-zA-Z0-9-_]+)");
    private static final Pattern h = Pattern.compile("\\b([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})(:\\d{1,5})?\\b");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzrn(fcsu fcsuVar) {
        this.i = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String a(String str) {
        Matcher matcher = f.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = h.matcher(str);
        return matcher.find() ? matcher.replaceFirst("<ip>") : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String d(String str, boolean z) {
        boolean z2;
        if (ejwk.c(str)) {
            return null;
        }
        if (z) {
            z2 = true;
        } else {
            String strA = a(str);
            if (strA != null) {
                str = strA;
                z2 = true;
            } else {
                z2 = false;
            }
        }
        Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            str = matcher.group(1);
            z2 = true;
        }
        String strB = b(str);
        if (strB != null && !strB.equals(str)) {
            z2 = true;
        }
        if (strB != null) {
            Matcher matcher2 = h.matcher(strB);
            if (matcher2.find()) {
                strB = matcher2.replaceFirst("<ip>");
                z2 = true;
            }
        }
        if (strB == null || z2) {
            return strB;
        }
        Matcher matcher3 = g.matcher(strB);
        if (matcher3.find()) {
            return matcher3.group(1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c4, code lost:
    
        r9 = d(r11, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c8, code lost:
    
        if (r9 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ca, code lost:
    
        r9 = defpackage.dzrn.f.matcher(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d4, code lost:
    
        if (r9.matches() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d6, code lost:
    
        r9 = r9.group(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01db, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01dc, code lost:
    
        if (r9 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01de, code lost:
    
        r3.copyOnWrite();
        r11 = (defpackage.feez) r3.instance;
        r11.b |= 524288;
        r11.u = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final feix c(Iterable iterable) {
        String str;
        String strB;
        String strD;
        int i;
        String strGroup;
        fefa fefaVar = (fefa) fefb.a.createBuilder();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            dzrm dzrmVar = (dzrm) it.next();
            feew feewVar = (feew) feez.a.createBuilder();
            int i2 = dzrmVar.e;
            if (i2 > 0) {
                feewVar.copyOnWrite();
                feez feezVar = (feez) feewVar.instance;
                feezVar.b |= 128;
                feezVar.j = i2;
            }
            int i3 = dzrmVar.d;
            if (i3 > 0) {
                feewVar.copyOnWrite();
                feez feezVar2 = (feez) feewVar.instance;
                feezVar2.b |= 64;
                feezVar2.i = i3;
            }
            long j = dzrmVar.c;
            int i4 = 8;
            if (j > 0) {
                feewVar.copyOnWrite();
                feez feezVar3 = (feez) feewVar.instance;
                feezVar3.b |= 8;
                feezVar3.f = (int) j;
            }
            long j2 = dzrmVar.b;
            if (j2 > 0) {
                feewVar.copyOnWrite();
                feez feezVar4 = (feez) feewVar.instance;
                feezVar4.b |= 16;
                feezVar4.g = (int) j2;
            }
            int i5 = dzrmVar.j;
            feewVar.copyOnWrite();
            feez feezVar5 = (feez) feewVar.instance;
            feezVar5.b |= 32;
            feezVar5.h = i5;
            if (dzrmVar.s >= 0) {
                fefh fefhVar = (fefh) fefi.a.createBuilder();
                int i6 = dzrmVar.s;
                fefhVar.copyOnWrite();
                fefi fefiVar = (fefi) fefhVar.instance;
                fefiVar.b |= 1;
                fefiVar.c = i6;
                fefi fefiVar2 = (fefi) fefhVar.build();
                feewVar.copyOnWrite();
                feez feezVar6 = (feez) feewVar.instance;
                fefiVar2.getClass();
                feezVar6.x = fefiVar2;
                feezVar6.b |= 4194304;
            }
            String str2 = dzrmVar.k;
            if (str2 != null) {
                if (ejwk.c(str2)) {
                    strGroup = null;
                    if (strGroup != null) {
                        feewVar.copyOnWrite();
                        feez feezVar7 = (feez) feewVar.instance;
                        feezVar7.b |= 1;
                        feezVar7.c = strGroup;
                    }
                } else {
                    Matcher matcher = e.matcher(str2);
                    if (matcher.find()) {
                        strGroup = matcher.group(0);
                        if (strGroup != null) {
                        }
                    } else {
                        ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/metrics/network/NetworkMetricCollector", "extractContentType", 396, "NetworkMetricCollector.java")).t("contentType extraction failed for %s, skipping logging path", str2);
                        strGroup = null;
                        if (strGroup != null) {
                        }
                    }
                }
            }
            String str3 = dzrmVar.i;
            if (!ejwk.c(str3)) {
                if (str3.equals("http/1.1")) {
                    i4 = 2;
                } else if (str3.equals("spdy/2")) {
                    i4 = 3;
                } else if (str3.equals("spdy/3")) {
                    i4 = 4;
                } else if (str3.equals("spdy/3.1")) {
                    i4 = 5;
                } else if (str3.startsWith("h2")) {
                    i4 = 6;
                } else if (str3.equals("quic/1+spdy/3")) {
                    i4 = 7;
                } else if (!str3.equals("http/2+quic/43")) {
                    i4 = 1;
                }
            }
            feewVar.copyOnWrite();
            feez feezVar8 = (feez) feewVar.instance;
            feezVar8.k = i4 - 1;
            feezVar8.b |= 256;
            fcsu fcsuVar = this.i;
            ((dzrl) fcsuVar.b()).h();
            String str4 = dzrmVar.f;
            if (str4 == null) {
                str = null;
            } else if (dzrmVar.h) {
                str = dzrmVar.g;
                feewVar.copyOnWrite();
                feez feezVar9 = (feez) feewVar.instance;
                feezVar9.b = 4 | feezVar9.b;
                feezVar9.e = str4;
            } else {
                String strA = a(str4);
                if (((dzrl) fcsuVar.b()).f()) {
                    ekqg ekqgVarListIterator = d.listIterator();
                    while (true) {
                        if (!ekqgVarListIterator.hasNext()) {
                            int i7 = dzrmVar.v;
                            if (i7 != 0 && (i7 - 1 == 1 || i == 2)) {
                                break;
                            }
                            str = strA;
                        } else if (str4.contains((String) ekqgVarListIterator.next())) {
                            break;
                        }
                    }
                    strD = d(str4, false);
                    if (strD != null) {
                        feewVar.copyOnWrite();
                        feez feezVar10 = (feez) feewVar.instance;
                        feezVar10.b |= 2;
                        feezVar10.d = strD;
                    }
                    str = strA;
                } else {
                    strD = d(str4, false);
                    if (strD != null) {
                    }
                    str = strA;
                }
            }
            if (str != null && (strB = b(str)) != null) {
                feewVar.copyOnWrite();
                feez feezVar11 = (feez) feewVar.instance;
                feezVar11.b |= 2097152;
                feezVar11.w = strB;
            }
            fegz fegzVar = dzrmVar.l;
            if (fegzVar != null) {
                feewVar.copyOnWrite();
                feez feezVar12 = (feez) feewVar.instance;
                feezVar12.l = fegzVar;
                feezVar12.b |= 512;
            }
            feey feeyVar = (feey) ejwi.i(feey.b(dzrmVar.m)).e(feey.UNKNOWN);
            feewVar.copyOnWrite();
            feez feezVar13 = (feez) feewVar.instance;
            feezVar13.m = feeyVar.c;
            feezVar13.b |= 1024;
            fees feesVar = (fees) feev.a.createBuilder();
            int i8 = dzrmVar.u;
            if (i8 != 0) {
                feesVar.copyOnWrite();
                feev feevVar = (feev) feesVar.instance;
                feevVar.c = i8 - 2;
                feevVar.b |= 1;
            }
            feewVar.copyOnWrite();
            feez feezVar14 = (feez) feewVar.instance;
            feev feevVar2 = (feev) feesVar.build();
            feevVar2.getClass();
            feezVar14.n = feevVar2;
            feezVar14.b |= 2048;
            int i9 = dzrmVar.v;
            if (i9 != 0) {
                feewVar.copyOnWrite();
                feez feezVar15 = (feez) feewVar.instance;
                feezVar15.o = i9 - 1;
                feezVar15.b |= 4096;
            }
            feeg feegVar = dzrmVar.n;
            long j3 = dzrmVar.a;
            if (j3 > 0) {
                feewVar.copyOnWrite();
                feez feezVar16 = (feez) feewVar.instance;
                feezVar16.b |= 16384;
                feezVar16.p = j3;
            }
            if (dzrmVar.q > 0) {
                feeq feeqVar = (feeq) feer.a.createBuilder();
                int i10 = dzrmVar.q;
                feeqVar.copyOnWrite();
                feer feerVar = (feer) feeqVar.instance;
                feerVar.b |= 1;
                feerVar.c = i10;
                if (dzrmVar.r > 0) {
                    feeqVar.copyOnWrite();
                    feer feerVar2 = (feer) feeqVar.instance;
                    feerVar2.b |= 2;
                    feerVar2.d = 1;
                }
                feer feerVar3 = (feer) feeqVar.build();
                feewVar.copyOnWrite();
                feez feezVar17 = (feez) feewVar.instance;
                feerVar3.getClass();
                feezVar17.y = feerVar3;
                feezVar17.b |= VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
            }
            ejwi ejwiVar = dzrmVar.t;
            if (ejwiVar.g()) {
                long jLongValue = ((Long) ejwiVar.c()).longValue();
                feewVar.copyOnWrite();
                feez feezVar18 = (feez) feewVar.instance;
                feezVar18.b |= 16777216;
                feezVar18.z = jLongValue;
            }
            int i11 = dzrmVar.w;
            feewVar.copyOnWrite();
            feez feezVar19 = (feez) feewVar.instance;
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            feezVar19.q = i12;
            feezVar19.b |= 32768;
            int iA = fefe.a(dzrmVar.o);
            feewVar.copyOnWrite();
            feez feezVar20 = (feez) feewVar.instance;
            int i13 = iA - 1;
            if (iA == 0) {
                throw null;
            }
            feezVar20.r = i13;
            feezVar20.b |= 65536;
            int i14 = dzrmVar.p;
            feewVar.copyOnWrite();
            feez feezVar21 = (feez) feewVar.instance;
            feezVar21.b |= 131072;
            feezVar21.s = i14;
            feewVar.copyOnWrite();
            feez feezVar22 = (feez) feewVar.instance;
            feezVar22.b |= 262144;
            feezVar22.t = 0;
            fefaVar.copyOnWrite();
            fefb fefbVar = (fefb) fefaVar.instance;
            feez feezVar23 = (feez) feewVar.build();
            feezVar23.getClass();
            fefbVar.a();
            fefbVar.b.add(feezVar23);
        }
        feiw feiwVar = (feiw) feix.a.createBuilder();
        feiwVar.copyOnWrite();
        feix feixVar = (feix) feiwVar.instance;
        fefb fefbVar2 = (fefb) fefaVar.build();
        fefbVar2.getClass();
        feixVar.h = fefbVar2;
        feixVar.b |= 32;
        return (feix) feiwVar.build();
    }
}
