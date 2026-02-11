package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmc {
    private static final ekgb d = ekgb.C("USD", "INR", "SGD", "GBP", "AED", "EUR", "CAD", "HKD", "JPY", "AUD", "CHF", "KRW", "ZAR", "THB");
    public static final Pattern a = Pattern.compile("([0-9]{1,3}[,\\s]?)*[0-9]{1,3}(\\.[0-9]+)?");
    public static final Pattern b = Pattern.compile("(?i)\\(?(\\$|usd|inr|sgd|gbp|aed|eur|cad|hkd|jpy|aud|chf|krw|jye|zar|thb|rs|cr)[\\.:]?\\)?\\s*[\\{\\(]?(<MONEY_[0-9]+>)[\\}\\)]?");
    public static final Pattern c = Pattern.compile("(?i)[\\{\\(]?(<MONEY_[0-9]+>)[\\}\\)]?\\s*(\\$|usd|inr|sgd|gbp|aed|eur|cad|hkd|jpy|aud|chf|krw|jye|zar|thb|rs|cr)");
    private static final Pattern e = Pattern.compile("\\s|,");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6 A[PHI: r5
      0x00e6: PHI (r5v9 java.lang.String) = 
      (r5v8 java.lang.String)
      (r5v8 java.lang.String)
      (r5v8 java.lang.String)
      (r5v10 java.lang.String)
      (r5v10 java.lang.String)
     binds: [B:15:0x00a2, B:17:0x00aa, B:19:0x00b0, B:22:0x00bb, B:24:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(ekfw ekfwVar, Matcher matcher, HashMap map, int i, int i2) {
        ejmb ejmbVar;
        while (matcher.find()) {
            if (matcher.groupCount() >= 2 && (ejmbVar = (ejmb) map.get(matcher.group(i))) != null) {
                try {
                    double d2 = Double.parseDouble(e.matcher(ejmbVar.c).replaceAll("")) * 1000000.0d;
                    ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                    int iStart = matcher.start();
                    int i3 = ejmbVar.a;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).h = iStart - i3;
                    int iEnd = matcher.end() - i3;
                    int i4 = ejmbVar.b;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).i = iEnd - i4;
                    ezdrVar.copyOnWrite();
                    ((ezds) ezdrVar.instance).f = "MONEY";
                    ezeb ezebVar = (ezeb) ezec.a.createBuilder();
                    ezoq ezoqVar = (ezoq) ezor.a.createBuilder();
                    ezoqVar.copyOnWrite();
                    ((ezor) ezoqVar.instance).b = (long) d2;
                    String upperCase = matcher.group(i2).toUpperCase(Locale.US);
                    String str = "USD";
                    if (!upperCase.startsWith("USD") && !upperCase.startsWith("$")) {
                        String str2 = "INR";
                        if (upperCase.startsWith("CR") || upperCase.startsWith("RS") || upperCase.startsWith("INR")) {
                            str = str2;
                        } else {
                            str2 = "JPY";
                            if (!upperCase.startsWith("JYE") && !upperCase.startsWith("JPY")) {
                                ekgb ekgbVar = d;
                                int i5 = ((ekoe) ekgbVar).c;
                                int i6 = 0;
                                while (i6 < i5) {
                                    String str3 = (String) ekgbVar.get(i6);
                                    i6++;
                                    if (upperCase.startsWith(str3)) {
                                        str = str3;
                                    }
                                }
                                throw new IllegalStateException("Money regex matches unknown currency");
                            }
                        }
                    }
                    ezoqVar.copyOnWrite();
                    ezor ezorVar = (ezor) ezoqVar.instance;
                    str.getClass();
                    ezorVar.c = str;
                    ezebVar.copyOnWrite();
                    ezec ezecVar = (ezec) ezebVar.instance;
                    ezor ezorVar2 = (ezor) ezoqVar.build();
                    ezorVar2.getClass();
                    ezecVar.c = ezorVar2;
                    ezecVar.b |= 1;
                    ezdrVar.copyOnWrite();
                    ezds ezdsVar = (ezds) ezdrVar.instance;
                    ezec ezecVar2 = (ezec) ezebVar.build();
                    ezecVar2.getClass();
                    ezdsVar.d = ezecVar2;
                    ezdsVar.c = 11;
                    ekfwVar.h((ezds) ezdrVar.build());
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
    }
}
