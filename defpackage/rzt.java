package defpackage;

import j$.util.DesugarCollections;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rzt implements sav {
    public static final byte[] a = {68, 85, 77, 80};
    private final rzu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rzt(rzu rzuVar) {
        this.b = rzuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0244, code lost:
    
        r15 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0295 A[EXC_TOP_SPLITTER, LOOP:5: B:198:0x0295->B:217:0x0295, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0106 A[Catch: RuntimeException -> 0x0369, rzo -> 0x036d, ffgs -> 0x0371, rzs -> 0x037c, TryCatch #2 {rzs -> 0x037c, blocks: (B:4:0x000c, B:5:0x001a, B:7:0x0020, B:8:0x002c, B:9:0x003b, B:11:0x0042, B:12:0x004c, B:14:0x0065, B:16:0x006a, B:17:0x0073, B:20:0x007d, B:22:0x0085, B:44:0x0106, B:45:0x0108, B:47:0x010b, B:49:0x0115, B:24:0x008e, B:26:0x0094, B:28:0x009a, B:30:0x00a0, B:32:0x00aa, B:33:0x00ae, B:35:0x00b8, B:37:0x00c7, B:38:0x00e0, B:40:0x00ec, B:41:0x00fb, B:42:0x00ff, B:50:0x011b, B:51:0x0130, B:53:0x0136, B:129:0x0295, B:131:0x029b, B:133:0x02a7, B:56:0x0147, B:59:0x014e, B:61:0x0154, B:63:0x015c, B:64:0x0162, B:66:0x016a, B:68:0x0178, B:70:0x0187, B:72:0x0196, B:73:0x01a5, B:75:0x01ae, B:77:0x01b4, B:79:0x01c2, B:81:0x01c8, B:113:0x0240, B:115:0x0246, B:124:0x0271, B:121:0x0267, B:122:0x026e, B:118:0x0253, B:69:0x017f, B:125:0x0279, B:126:0x028a, B:127:0x028b, B:135:0x02b2, B:137:0x02bc, B:139:0x02ca, B:141:0x02d0, B:143:0x02da, B:144:0x02e9, B:146:0x02ef, B:147:0x02fd, B:149:0x0307, B:150:0x0313, B:152:0x031b, B:154:0x0326, B:156:0x0337, B:157:0x0341, B:158:0x034e, B:159:0x034f, B:160:0x0356, B:161:0x0357, B:162:0x035b, B:163:0x0362), top: B:192:0x000c, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void b(rzu rzuVar, saa saaVar, String[] strArr) throws ffgu, rzo, ffgo, ffgn, IOException {
        int i;
        int i2;
        ffgt ffgtVar;
        int i3;
        ListIterator listIterator;
        int i4;
        String[] strArr2;
        int i5;
        int i6;
        try {
            InputStream inputStream = saaVar.b;
            PrintStream printStream = saaVar.c;
            PrintStream printStream2 = saaVar.d;
            try {
                try {
                    try {
                        ffgtVar = rzuVar.c;
                        ffgr ffgrVar = rzuVar.b.d;
                        Iterator it = ffgrVar.a().iterator();
                        while (it.hasNext()) {
                            ((ffgp) it.next()).e.clear();
                        }
                        Iterator it2 = new HashSet(ffgrVar.d.values()).iterator();
                        while (it2.hasNext()) {
                            ((ffgq) it2.next()).a(null);
                        }
                        ffgtVar.b = ffgrVar;
                        ffgtVar.c = new ArrayList(DesugarCollections.unmodifiableList(ffgrVar.c));
                        ffgtVar.a = new ffgj();
                        String[] strArr3 = strArr == null ? new String[0] : strArr;
                        ffgr ffgrVar2 = ffgtVar.b;
                        ArrayList arrayList = new ArrayList();
                        int i7 = 0;
                        boolean z = false;
                        while (true) {
                            i3 = 1;
                            if (i7 >= strArr3.length) {
                                break;
                            }
                            try {
                                try {
                                    String str = strArr3[i7];
                                    if ("--".equals(str)) {
                                        arrayList.add("--");
                                        i5 = i7;
                                    } else {
                                        if ("-".equals(str)) {
                                            arrayList.add("-");
                                        } else {
                                            if (str.startsWith("-")) {
                                                String strA = ffgv.a(str);
                                                if (ffgrVar2.c(strA)) {
                                                    arrayList.add(str);
                                                } else {
                                                    i5 = i7;
                                                    if (strA.indexOf(61) != -1 && ffgrVar2.c(strA.substring(0, strA.indexOf(61)))) {
                                                        arrayList.add(str.substring(0, str.indexOf(61)));
                                                        arrayList.add(str.substring(str.indexOf(61) + 1));
                                                    } else if (ffgrVar2.c(str.substring(0, 2))) {
                                                        arrayList.add(str.substring(0, 2));
                                                        arrayList.add(str.substring(2));
                                                    } else {
                                                        arrayList.add(str);
                                                    }
                                                }
                                            } else {
                                                i5 = i7;
                                                arrayList.add(str);
                                            }
                                            if (z) {
                                                i6 = i5 + 1;
                                                while (i6 < strArr3.length) {
                                                    arrayList.add(strArr3[i6]);
                                                    i6++;
                                                }
                                            } else {
                                                i6 = i5;
                                            }
                                            i7 = i6 + 1;
                                        }
                                        i5 = i7;
                                        if (z) {
                                        }
                                        i7 = i6 + 1;
                                    }
                                    z = true;
                                    if (z) {
                                    }
                                    i7 = i6 + 1;
                                } catch (RuntimeException e) {
                                    e = e;
                                    i = i3;
                                    e.printStackTrace(printStream2);
                                    i2 = i;
                                    saaVar.c(i2);
                                }
                            } catch (ffgs e2) {
                                e = e2;
                                i = i3;
                                printStream2.println(e.getMessage());
                                rzuVar.a(printStream2);
                                i2 = i;
                                saaVar.c(i2);
                            } catch (rzo e3) {
                                e = e3;
                                i = i3;
                                printStream2.println(e.getMessage());
                                i2 = i;
                                saaVar.c(i2);
                            }
                        }
                        listIterator = Arrays.asList((String[]) arrayList.toArray(new String[arrayList.size()])).listIterator();
                        i4 = 0;
                    } catch (RuntimeException e4) {
                        e = e4;
                        i = 1;
                    }
                } catch (rzs e5) {
                    throw e5;
                }
            } catch (ffgs e6) {
                e = e6;
                i = 1;
            } catch (rzo e7) {
                e = e7;
                i = 1;
            }
            loop4: while (listIterator.hasNext()) {
                String str2 = (String) listIterator.next();
                if ("--".equals(str2) || "-".equals(str2)) {
                    i4 = i3;
                    i = i4;
                    if (i4 != 0) {
                    }
                    i3 = i;
                } else {
                    if (!str2.startsWith("-")) {
                        i = i3;
                        ffgtVar.a.a(str2);
                        i4 = i;
                    } else if (!ffgtVar.b.c(str2)) {
                        ffgtVar.a.a(str2);
                        i4 = i3;
                        i = i4;
                    } else {
                        if (!ffgtVar.b.c(str2)) {
                            throw new ffgu("Unrecognized option: ".concat(String.valueOf(str2)));
                        }
                        ffgr ffgrVar3 = ffgtVar.b;
                        String strA2 = ffgv.a(str2);
                        Map map = ffgrVar3.a;
                        Object objClone = (map.containsKey(strA2) ? (ffgp) map.get(strA2) : (ffgp) ffgrVar3.b.get(strA2)).clone();
                        if (ffgtVar.b.b((ffgp) objClone) != null) {
                            ffgtVar.b.b((ffgp) objClone).a((ffgp) objClone);
                        }
                        if (((ffgp) objClone).a()) {
                            while (true) {
                                if (!listIterator.hasNext()) {
                                    break;
                                }
                                String strSubstring = (String) listIterator.next();
                                if (ffgtVar.b.c(strSubstring) && strSubstring.startsWith("-")) {
                                    listIterator.previous();
                                    break;
                                }
                                try {
                                    int length = strSubstring.length();
                                    i = i3;
                                    if (length > i) {
                                        try {
                                            if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                                                int i8 = length - 1;
                                                try {
                                                    if (strSubstring.substring(i, i8).indexOf(34) == -1) {
                                                        i = 1;
                                                        strSubstring = strSubstring.substring(1, i8);
                                                    } else {
                                                        i = 1;
                                                    }
                                                } catch (RuntimeException unused) {
                                                    i = 1;
                                                    listIterator.previous();
                                                    if (((ffgp) objClone).e.isEmpty()) {
                                                        strArr2 = null;
                                                    } else {
                                                        List list = ((ffgp) objClone).e;
                                                        strArr2 = (String[]) list.toArray(new String[list.size()]);
                                                    }
                                                    if (strArr2 == null) {
                                                        throw new ffgn((ffgp) objClone);
                                                    }
                                                    ffgtVar.a.b.add(objClone);
                                                    if (i4 != 0) {
                                                    }
                                                    i3 = i;
                                                }
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                    }
                                    if (((ffgp) objClone).d == -1) {
                                        throw new RuntimeException("NO_ARGS_ALLOWED");
                                    }
                                    if (!((ffgp) objClone).a() || (((ffgp) objClone).d > 0 && ((ffgp) objClone).e.size() >= ((ffgp) objClone).d)) {
                                        break loop4;
                                    }
                                    ((ffgp) objClone).e.add(strSubstring);
                                    i3 = i;
                                } catch (RuntimeException unused3) {
                                    i = i3;
                                }
                            }
                            throw new RuntimeException("Cannot add value, list full.");
                        }
                        i = i3;
                        ffgtVar.a.b.add(objClone);
                    }
                    if (i4 != 0) {
                        while (listIterator.hasNext()) {
                            try {
                                try {
                                    String str3 = (String) listIterator.next();
                                    if (!"--".equals(str3)) {
                                        ffgtVar.a.a(str3);
                                    }
                                } catch (RuntimeException e8) {
                                    e = e8;
                                    e.printStackTrace(printStream2);
                                    i2 = i;
                                    saaVar.c(i2);
                                }
                            } catch (ffgs e9) {
                                e = e9;
                                printStream2.println(e.getMessage());
                                rzuVar.a(printStream2);
                                i2 = i;
                                saaVar.c(i2);
                            } catch (rzo e10) {
                                e = e10;
                                printStream2.println(e.getMessage());
                                i2 = i;
                                saaVar.c(i2);
                            }
                        }
                    }
                    i3 = i;
                }
                saaVar.c(i2);
            }
            i = i3;
            if (!ffgtVar.c.isEmpty()) {
                throw new ffgo(ffgtVar.c);
            }
            ffgj ffgjVar = ffgtVar.a;
            sab sabVar = rzuVar.b;
            if (ffgjVar.b(sabVar.a.a)) {
                rzuVar.a(printStream);
            } else {
                if (!ffgjVar.b(sabVar.b.a)) {
                    List list2 = ffgjVar.a;
                    if (list2.isEmpty()) {
                        rzuVar.a(printStream2);
                        i2 = i;
                        saaVar.c(i2);
                    }
                    ArrayList arrayList2 = new ArrayList(list2);
                    if (arrayList2.size() <= 0) {
                        throw new rzo("Expected plugin argument");
                    }
                    String str4 = (String) arrayList2.remove(0);
                    rzw rzwVar = (rzw) rzuVar.a.get(str4);
                    if (rzwVar == null) {
                        throw new rzo(a.a(str4, "No plugin named '", "'"));
                    }
                    rzwVar.b(new rzv(inputStream, printStream, printStream2, arrayList2));
                    i2 = 0;
                    saaVar.c(i2);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = rzuVar.a.values().iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((rzw) it3.next()).a());
                }
                Collections.sort(arrayList3);
                int size = arrayList3.size();
                for (int i9 = 0; i9 < size; i9++) {
                    printStream.println((String) arrayList3.get(i9));
                }
            }
            i2 = 0;
            saaVar.c(i2);
        } catch (rzs unused4) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static IOException c(String str) throws IOException {
        rzl.d(str);
        throw new IOException(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.sav
    public final void a(sau sauVar) throws ffgu, rzo, ffgo, ffgn, IOException {
        String[] strArr;
        DataInputStream dataInputStream = new DataInputStream(sauVar.a());
        byte[] bArr = new byte[4];
        dataInputStream.readFully(bArr);
        if (!Arrays.equals(a, bArr)) {
            throw c("Incompatible protocol, are you using an old dumpapp script?");
        }
        int i = dataInputStream.readInt();
        if (i != 1) {
            throw c(a.g(i, "Expected version=1; got="));
        }
        saa saaVar = new saa(dataInputStream, sauVar.b());
        synchronized (saaVar) {
            byte bA = saaVar.a();
            if (bA != 33) {
                throw new rzp(a.g(bA, "Expected enter frame, got: "));
            }
            int iB = saaVar.b();
            strArr = new String[iB];
            for (int i2 = 0; i2 < iB; i2++) {
                DataInputStream dataInputStream2 = saaVar.a;
                byte[] bArr2 = new byte[dataInputStream2.readUnsignedShort()];
                dataInputStream2.readFully(bArr2);
                strArr[i2] = new String(bArr2, Charset.forName("UTF-8"));
            }
        }
        b(this.b, saaVar, strArr);
    }
}
