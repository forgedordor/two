package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebql {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebnn a(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(a.g(i, "bad arg "));
        }
        ebnn ebnnVar = new ebnn();
        ebnnVar.f(str);
        ebnnVar.g(i);
        return ebnnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebno b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null arg callId");
        }
        ebno ebnoVar = new ebno();
        ebnoVar.b(str);
        return ebnoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebnu c(int i) {
        ebnu ebnuVar = new ebnu();
        ebnuVar.b(i);
        return ebnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebnv d(String str, String str2) {
        ebnv ebnvVar = new ebnv();
        ebnvVar.g(str);
        ebnvVar.f(str2);
        return ebnvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebny e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(a.g(i, "bad value "));
        }
        ebny ebnyVar = new ebny();
        ebnyVar.e(i);
        return ebnyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eboa f(eblv eblvVar, String str) {
        eboa eboaVar = new eboa();
        eboaVar.a = eblvVar;
        eboaVar.e(str);
        return eboaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ebob g(String str, String str2) throws ebml {
        String strConcat;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(":");
        stringBuffer.append(str2);
        String string = stringBuffer.toString();
        Class cls = (Class) ebof.a.get(str.toLowerCase(Locale.US));
        if (cls == null) {
            ebnz ebnzVar = new ebnz();
            ebnzVar.c = str;
            ebnzVar.d = str2;
            return ebnzVar;
        }
        if (str2 == null) {
            try {
                ((ebob) cls.newInstance()).c = str;
            } catch (Exception unused) {
                throw new ebml("Problems creating header!");
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            strConcat = string.concat("\n\n");
            if (strConcat.charAt(i) != '\n' && strConcat.charAt(i) != '\t' && strConcat.charAt(i) != ' ') {
                break;
            }
            i++;
        }
        while (i < strConcat.length()) {
            if (i >= strConcat.length() - 1 || strConcat.charAt(i) != '\n') {
                sb.append(strConcat.charAt(i));
            } else {
                int i2 = i + 1;
                if (strConcat.charAt(i2) == '\t' || strConcat.charAt(i2) == ' ') {
                    sb.append(' ');
                    i = i2;
                }
            }
            i++;
        }
        sb.append("\n");
        ebpt ebptVarA = ebpy.a(sb.toString());
        if (ebptVarA == null) {
            throw new ebml("could not create parser");
        }
        ebob ebobVarB = ebptVarA.b();
        if (!(ebobVarB instanceof eboc)) {
            return ebobVarB;
        }
        eboc ebocVar = (eboc) ebobVarB;
        if (ebocVar.b() <= 1) {
            return ebocVar.f();
        }
        throw new ebml("Only singleton allowed !");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebod h(int i) {
        ebod ebodVar = new ebod();
        ebodVar.b(i);
        return ebodVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebos i(eblv eblvVar, String str) {
        ebos ebosVar = new ebos();
        ebosVar.a = eblvVar;
        if (str != null) {
            ebosVar.f(str);
        }
        return ebosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ebov j(String str, int i, String str2, String str3) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("null arg");
        }
        ebov ebovVar = new ebov();
        ebovVar.e(str3);
        ebovVar.b.a = new ebme(str);
        ebovVar.b.b = i;
        ebovVar.p(str2);
        return ebovVar;
    }
}
