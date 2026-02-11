package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import java.text.BreakIterator;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axjx {
    private static Pattern d;
    private final Context h;
    private static final cqce b = cqce.g("BugleDataModel", "SearchUtils");
    public static final ThreadLocal a = new ThreadLocal();
    private static String[] c = new String[0];
    private static final HashSet e = new HashSet();
    private static final BreakIterator f = BreakIterator.getWordInstance();
    private static float[] g = new float[100];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axjx(Context context) {
        this.h = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Matcher a(String[] strArr, CharSequence charSequence, StringBuilder sb, HashSet hashSet) {
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append("|");
            }
            sb.append("(\\b\\Q");
            sb.append(str);
            sb.append("\\E");
            hashSet.add(str);
            sb.append(")");
        }
        Matcher matcher = Pattern.compile(sb.toString()).matcher(charSequence.toString().toLowerCase(craf.c(this.h)));
        for (int iEnd = 0; matcher.find(iEnd) && !hashSet.isEmpty(); iEnd = matcher.end()) {
            hashSet.remove(matcher.group());
        }
        return matcher;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] b(String str) {
        String[] strArrSplit = str.toLowerCase(craf.c(this.h)).split("\\W+");
        int i = 0;
        for (String str2 : strArrSplit) {
            if (TextUtils.isEmpty(str2)) {
                i++;
            }
        }
        if (i == 0) {
            return strArrSplit;
        }
        String[] strArr = new String[strArrSplit.length - i];
        int i2 = 0;
        for (String str3 : strArrSplit) {
            if (!TextUtils.isEmpty(str3)) {
                strArr[i2] = str3;
                i2++;
            }
        }
        return strArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01b9 -> B:85:0x01bb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence c(CharSequence charSequence, CharSequence charSequence2, String str, TextView textView) {
        String[] strArrB;
        int length;
        CharSequence charSequenceConcat;
        CharSequence charSequence3;
        Pattern patternCompile;
        Matcher matcher;
        int i;
        int i2;
        int i3;
        CharSequence charSequenceConcat2 = charSequence2;
        int i4 = 1;
        int i5 = 0;
        if (!TextUtils.isEmpty(str) && (length = (strArrB = b(str)).length) != 0) {
            if (charSequenceConcat2 == null) {
                charSequenceConcat2 = null;
            } else if (textView != null) {
                int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                TextPaint paint = textView.getPaint();
                cqaz.g();
                if (charSequence != null) {
                    charSequenceConcat = TextUtils.concat(charSequence, charSequenceConcat2);
                    charSequence3 = charSequence;
                } else {
                    charSequenceConcat = charSequenceConcat2;
                    charSequence3 = null;
                }
                if (paint == null) {
                    charSequenceConcat2 = charSequenceConcat;
                } else {
                    float f2 = width;
                    if (paint.measureText(charSequenceConcat, 0, charSequenceConcat.length()) >= f2) {
                        if (length != c.length) {
                            if (strArrB.length != 1) {
                                patternCompile = Pattern.compile("\\b" + Pattern.quote(strArrB[0]) + ".*?\\b");
                            } else {
                                StringBuilder sb = new StringBuilder("\\b(");
                                for (int i6 = 0; i6 < strArrB.length; i6++) {
                                    if (i6 > 0) {
                                        sb.append("|");
                                    }
                                    sb.append(Pattern.quote(strArrB[i6]));
                                }
                                sb.append(").*?\\b");
                                patternCompile = Pattern.compile(sb.toString());
                            }
                            d = patternCompile;
                            c = strArrB;
                            matcher = patternCompile.matcher(charSequenceConcat2.toString().toLowerCase(craf.c(this.h)));
                            if (matcher.find(0)) {
                                int iStart = matcher.start();
                                int iEnd = matcher.end();
                                float fMeasureText = paint.measureText("…", 0, 1);
                                float fMeasureText2 = f2 - (fMeasureText + fMeasureText);
                                if (charSequence3 != null) {
                                    fMeasureText2 -= paint.measureText(charSequence3, 0, charSequence3.length());
                                } else {
                                    charSequence3 = null;
                                }
                                BreakIterator breakIterator = f;
                                breakIterator.setText(charSequenceConcat2.toString());
                                while (true) {
                                    i = i4;
                                    if (breakIterator.next() == -1) {
                                        break;
                                    }
                                    e.add(Integer.valueOf(breakIterator.current()));
                                    i4 = i;
                                }
                                HashSet hashSet = e;
                                hashSet.clear();
                                int length2 = charSequenceConcat2.length();
                                if (length2 > g.length) {
                                    g = new float[length2];
                                }
                                paint.getTextWidths(charSequenceConcat2, 0, length2, g);
                                float fMeasureText3 = paint.measureText(charSequenceConcat2, iStart, iEnd);
                                float f3 = 0.0f;
                                float f4 = 0.0f;
                                while (true) {
                                    int i7 = i5;
                                    int i8 = iStart;
                                    float f5 = f3;
                                    float f6 = fMeasureText3;
                                    i2 = i8;
                                    while (true) {
                                        if (i2 <= 0) {
                                            i3 = i5;
                                            break;
                                        }
                                        i2--;
                                        i3 = i5;
                                        if (charSequenceConcat2.charAt(i2) == '\n') {
                                            break;
                                        }
                                        fMeasureText3 += g[i2];
                                        if (fMeasureText3 >= fMeasureText2) {
                                            break;
                                        }
                                        if (hashSet.contains(Integer.valueOf(i2))) {
                                            f5 += fMeasureText3 - f6;
                                            f6 = fMeasureText3;
                                            if (f5 > f4) {
                                                break;
                                            }
                                            i8 = i2;
                                            i7 = i;
                                        }
                                        i5 = i3;
                                    }
                                    i2 = i8;
                                    if (iEnd >= length2 - 1) {
                                        int i9 = iEnd + 1;
                                        if (charSequenceConcat2.charAt(i9) != '\n') {
                                            fMeasureText3 = g[i9] + f6;
                                            if (fMeasureText3 < fMeasureText2) {
                                                f4 += fMeasureText3 - f6;
                                                if (f4 > f5) {
                                                    iEnd = i9;
                                                    i7 = i;
                                                } else {
                                                    iEnd = i9;
                                                    f6 = fMeasureText3;
                                                    i7 = i;
                                                    if (iEnd >= length2 - 1) {
                                                        fMeasureText3 = f6;
                                                    }
                                                }
                                            }
                                            if (i7 == 0) {
                                                break;
                                            }
                                            iStart = i2;
                                            f3 = f5;
                                            i5 = 0;
                                        }
                                    }
                                }
                                if (charSequence3 == null) {
                                    charSequence3 = "";
                                }
                                if (i2 != 0) {
                                    if (i2 != 0) {
                                        CharSequence[] charSequenceArr = new CharSequence[3];
                                        charSequenceArr[i3] = charSequence3;
                                        charSequenceArr[i] = charSequenceConcat2.subSequence(i3, iEnd);
                                        charSequenceArr[2] = "…";
                                        charSequenceConcat2 = TextUtils.concat(charSequenceArr);
                                    } else {
                                        CharSequence[] charSequenceArr2 = new CharSequence[4];
                                        charSequenceArr2[i3] = charSequence3;
                                        charSequenceArr2[i] = "…";
                                        charSequenceArr2[2] = charSequenceConcat2.subSequence(i2, iEnd);
                                        charSequenceArr2[3] = "…";
                                        charSequenceConcat2 = TextUtils.concat(charSequenceArr2);
                                    }
                                } else if (iEnd == length2) {
                                    CharSequence[] charSequenceArr3 = new CharSequence[2];
                                    charSequenceArr3[i3] = charSequence3;
                                    charSequenceArr3[i] = charSequenceConcat2;
                                    charSequenceConcat2 = TextUtils.concat(charSequenceArr3);
                                } else {
                                    i2 = i3;
                                    if (i2 != 0) {
                                    }
                                }
                            } else if (charSequence3 != null) {
                                charSequenceConcat2 = TextUtils.concat(charSequence3, charSequenceConcat2);
                            }
                        } else {
                            for (int i10 = 0; i10 < strArrB.length; i10++) {
                                if (!strArrB[i10].equals(c[i10])) {
                                    if (strArrB.length != 1) {
                                    }
                                    d = patternCompile;
                                    c = strArrB;
                                    matcher = patternCompile.matcher(charSequenceConcat2.toString().toLowerCase(craf.c(this.h)));
                                    if (matcher.find(0)) {
                                    }
                                }
                            }
                            patternCompile = d;
                            matcher = patternCompile.matcher(charSequenceConcat2.toString().toLowerCase(craf.c(this.h)));
                            if (matcher.find(0)) {
                            }
                        }
                    }
                }
            } else if (charSequence != null) {
                charSequenceConcat2 = TextUtils.concat(charSequence, charSequenceConcat2);
            }
            if (charSequenceConcat2 == null) {
                charSequenceConcat2 = null;
            } else {
                axjw axjwVarA = axjw.a();
                StringBuilder sb2 = axjwVarA.a;
                HashSet hashSet2 = axjwVarA.b;
                Matcher matcherA = a(strArrB, charSequenceConcat2, sb2, hashSet2);
                if (hashSet2.isEmpty()) {
                    SpannableString spannableString = charSequenceConcat2 instanceof SpannableString ? (SpannableString) charSequenceConcat2 : null;
                    int iEnd2 = 0;
                    while (matcherA.find(iEnd2)) {
                        int iStart2 = matcherA.start();
                        iEnd2 = matcherA.end();
                        if (spannableString == null) {
                            spannableString = new SpannableString(charSequenceConcat2);
                        }
                        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(-1579458);
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-14273992);
                        spannableString.setSpan(backgroundColorSpan, iStart2, iEnd2, 18);
                        spannableString.setSpan(foregroundColorSpan, iStart2, iEnd2, 18);
                    }
                    if (spannableString == null) {
                        cqbd cqbdVarE = b.e();
                        cqbdVarE.I("applying search markup didn't find any match in source.");
                        cqbdVarE.M("search", sb2.toString());
                        cqbdVarE.A("source", charSequenceConcat2);
                        cqbdVarE.r();
                    } else {
                        charSequenceConcat2 = spannableString;
                    }
                }
            }
        } else if (charSequence != null) {
            charSequenceConcat2 = TextUtils.concat(charSequence, charSequenceConcat2);
        }
        return charSequenceConcat2 != null ? charSequenceConcat2 : "";
    }
}
