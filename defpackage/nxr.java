package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nxr {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map c;
    private static final Map d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        c = DesugarCollections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = DesugarCollections.unmodifiableMap(map2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static SpannedString a(String str, String str2, List list) {
        char c2;
        int i;
        int i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            String strTrim = "";
            if (i4 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    f(str, (nxo) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                f(str, new nxo("", i3, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            int i5 = i4 + 1;
            char cCharAt = str2.charAt(i4);
            int i6 = i3;
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, i5);
                int iIndexOf2 = str2.indexOf(32, i5);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i5, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode == 3309) {
                        if (strSubstring.equals("gt")) {
                            c2 = 1;
                        }
                        if (c2 != 0) {
                        }
                        if (iIndexOf == iIndexOf2) {
                        }
                        i4 = iIndexOf + 1;
                        i3 = 0;
                    } else if (iHashCode == 3464) {
                        if (strSubstring.equals("lt")) {
                            c2 = 0;
                        }
                        if (c2 != 0) {
                        }
                        if (iIndexOf == iIndexOf2) {
                        }
                        i4 = iIndexOf + 1;
                        i3 = 0;
                    } else if (iHashCode != 96708) {
                        c2 = (iHashCode == 3374865 && strSubstring.equals("nbsp")) ? (char) 2 : (char) 65535;
                        if (c2 != 0) {
                            spannableStringBuilder.append('<');
                        } else if (c2 == 1) {
                            spannableStringBuilder.append('>');
                        } else if (c2 == 2) {
                            spannableStringBuilder.append(' ');
                        } else if (c2 != 3) {
                            mff.f("WebvttCueParser", a.a(strSubstring, "ignoring unsupported entity: '&", ";'"));
                        } else {
                            spannableStringBuilder.append('&');
                        }
                        if (iIndexOf == iIndexOf2) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        i4 = iIndexOf + 1;
                        i3 = 0;
                    } else {
                        if (strSubstring.equals("amp")) {
                            c2 = 3;
                        }
                        if (c2 != 0) {
                        }
                        if (iIndexOf == iIndexOf2) {
                        }
                        i4 = iIndexOf + 1;
                        i3 = 0;
                    }
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (i5 < str2.length()) {
                char cCharAt2 = str2.charAt(i5);
                int iIndexOf3 = str2.indexOf(62, i5);
                int length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i7 = length - 2;
                int i8 = str2.charAt(i7) == '/' ? 1 : i6;
                int i9 = i4 + (cCharAt2 == '/' ? 2 : 1);
                if (i8 == 0) {
                    i7 = length - 1;
                }
                String strSubstring2 = str2.substring(i9, i7);
                if (strSubstring2.trim().isEmpty()) {
                    i2 = i6;
                    i4 = length;
                    i3 = i2;
                } else {
                    String strTrim2 = strSubstring2.trim();
                    mee.a(!strTrim2.isEmpty());
                    String str3 = mgb.ai(strTrim2, "[ \\.]")[i6];
                    int iHashCode2 = str3.hashCode();
                    if (iHashCode2 == 98) {
                        if (str3.equals("b")) {
                            i = i6;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 == 99) {
                        if (str3.equals("c")) {
                            i = 1;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 == 105) {
                        if (str3.equals("i")) {
                            i = 2;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 == 3650) {
                        if (str3.equals("rt")) {
                            i = 5;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 == 3314158) {
                        if (str3.equals("lang")) {
                            i = 3;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 == 3511770) {
                        if (str3.equals("ruby")) {
                            i = 4;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    } else if (iHashCode2 != 117) {
                        i = (iHashCode2 == 118 && str3.equals("v")) ? 7 : -1;
                        switch (i) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (cCharAt2 == '/') {
                                    while (!arrayDeque.isEmpty()) {
                                        nxo nxoVar = (nxo) arrayDeque.pop();
                                        f(str, nxoVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new nxn(nxoVar, spannableStringBuilder.length()));
                                        }
                                        if (nxoVar.a.equals(str3)) {
                                        }
                                    }
                                } else if (i8 == 0) {
                                    int length2 = spannableStringBuilder.length();
                                    String strTrim3 = strSubstring2.trim();
                                    mee.a(!strTrim3.isEmpty());
                                    int iIndexOf4 = strTrim3.indexOf(" ");
                                    if (iIndexOf4 == -1) {
                                        i2 = i6;
                                    } else {
                                        strTrim = strTrim3.substring(iIndexOf4).trim();
                                        i2 = i6;
                                        strTrim3 = strTrim3.substring(i2, iIndexOf4);
                                    }
                                    String[] strArrAh = mgb.ah(strTrim3, "\\.");
                                    String str4 = strArrAh[i2];
                                    HashSet hashSet = new HashSet();
                                    for (int i10 = 1; i10 < strArrAh.length; i10++) {
                                        hashSet.add(strArrAh[i10]);
                                    }
                                    arrayDeque.push(new nxo(str4, length2, strTrim, hashSet));
                                    break;
                                }
                        }
                        i4 = length;
                        i3 = i2;
                    } else {
                        if (str3.equals("u")) {
                            i = 6;
                        }
                        switch (i) {
                        }
                        i4 = length;
                        i3 = i2;
                    }
                }
            }
            i4 = i5;
            i3 = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nxl b(String str, Matcher matcher, mfr mfrVar, List list) {
        nxq nxqVar = new nxq();
        try {
            String strGroup = matcher.group(1);
            mee.f(strGroup);
            nxqVar.a = nxt.b(strGroup);
            String strGroup2 = matcher.group(2);
            mee.f(strGroup2);
            nxqVar.b = nxt.b(strGroup2);
            String strGroup3 = matcher.group(3);
            mee.f(strGroup3);
            c(strGroup3, nxqVar);
            StringBuilder sb = new StringBuilder();
            String strU = mfrVar.u();
            while (!TextUtils.isEmpty(strU)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strU.trim());
                strU = mfrVar.u();
            }
            nxqVar.c = a(str, sb.toString(), list);
            return new nxl(nxqVar.a().a(), nxqVar.a, nxqVar.b);
        } catch (IllegalArgumentException unused) {
            mff.f("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void c(String str, nxq nxqVar) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            int i = 1;
            String strGroup = matcher.group(1);
            mee.f(strGroup);
            int i2 = 2;
            String strGroup2 = matcher.group(2);
            mee.f(strGroup2);
            try {
                char c2 = 65535;
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring.hashCode()) {
                            case -1364013995:
                                if (strSubstring.equals("center")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring.equals("middle")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case 100571:
                                if (strSubstring.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                    c2 = 3;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (strSubstring.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                        }
                        if (c2 == 0) {
                            i2 = 0;
                        } else if (c2 == 1 || c2 == 2) {
                            i2 = 1;
                        } else if (c2 != 3) {
                            mff.f("WebvttCueParser", "Invalid anchor value: ".concat(String.valueOf(strSubstring)));
                            i2 = Integer.MIN_VALUE;
                        }
                        nxqVar.g = i2;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        nxqVar.e = nxt.a(strGroup2);
                        nxqVar.f = 0;
                    } else {
                        nxqVar.e = Integer.parseInt(strGroup2);
                        nxqVar.f = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2.hashCode()) {
                        case -1364013995:
                            if (strGroup2.equals("center")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -1074341483:
                            if (strGroup2.equals("middle")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 100571:
                            if (strGroup2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 3317767:
                            if (strGroup2.equals("left")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 108511772:
                            if (strGroup2.equals("right")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case 109757538:
                            if (strGroup2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                c2 = 0;
                                break;
                            }
                            break;
                    }
                    if (c2 != 0) {
                        if (c2 == 1) {
                            i = 4;
                        } else if (c2 == 2 || c2 == 3) {
                            i = 2;
                        } else if (c2 != 4) {
                            i = 5;
                            if (c2 != 5) {
                                mff.f("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                                i = 2;
                            }
                        } else {
                            i = 3;
                        }
                    }
                    nxqVar.d = i;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2.hashCode()) {
                            case -1842484672:
                                if (strSubstring2.equals("line-left")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case -1364013995:
                                if (strSubstring2.equals("center")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case -1276788989:
                                if (strSubstring2.equals("line-right")) {
                                    c2 = 4;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring2.equals("middle")) {
                                    c2 = 3;
                                    break;
                                }
                                break;
                            case 100571:
                                if (strSubstring2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                    c2 = 5;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (strSubstring2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                        }
                        if (c2 == 0 || c2 == 1) {
                            i = 0;
                        } else if (c2 != 2 && c2 != 3) {
                            if (c2 == 4 || c2 == 5) {
                                i = 2;
                            } else {
                                mff.f("WebvttCueParser", "Invalid anchor value: ".concat(String.valueOf(strSubstring2)));
                                i = Integer.MIN_VALUE;
                            }
                        }
                        nxqVar.i = i;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    nxqVar.h = nxt.a(strGroup2);
                } else if ("size".equals(strGroup)) {
                    nxqVar.j = nxt.a(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            c2 = 0;
                        }
                    } else if (strGroup2.equals("lr")) {
                        c2 = 1;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            mff.f("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i = Integer.MIN_VALUE;
                        } else {
                            i = 2;
                        }
                    }
                    nxqVar.k = i;
                } else {
                    mff.f("WebvttCueParser", a.n(strGroup2, strGroup, "Unknown cue setting ", ":"));
                }
            } catch (NumberFormatException unused) {
                mff.f("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int d(List list, String str, nxo nxoVar) {
        List listE = e(list, str, nxoVar);
        for (int i = 0; i < listE.size(); i++) {
            int i2 = ((nxp) listE.get(i)).b.o;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List e(List list, String str, nxo nxoVar) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            nxk nxkVar = (nxk) list.get(i);
            String str2 = nxoVar.a;
            Set set = nxoVar.d;
            String str3 = nxoVar.c;
            if (!nxkVar.a.isEmpty() || !nxkVar.b.isEmpty() || !nxkVar.c.isEmpty() || !nxkVar.d.isEmpty()) {
                int iB = nxk.b(nxk.b(nxk.b(0, nxkVar.a, str, 1073741824), nxkVar.b, str2, 2), nxkVar.d, str3, 4);
                size = (iB == -1 || !set.containsAll(nxkVar.c)) ? 0 : iB + (nxkVar.c.size() * 4);
            } else if (TextUtils.isEmpty(str2)) {
                size = 1;
            }
            if (size > 0) {
                arrayList.add(new nxp(size, nxkVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void f(String str, nxo nxoVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c2;
        int i = nxoVar.b;
        int length = spannableStringBuilder.length();
        String str2 = nxoVar.a;
        int iHashCode = str2.hashCode();
        int i2 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode != 3511770) {
                        if (iHashCode != 98) {
                            if (iHashCode != 99) {
                                if (iHashCode != 117) {
                                    c2 = (iHashCode == 118 && str2.equals("v")) ? (char) 5 : (char) 65535;
                                } else if (str2.equals("u")) {
                                    c2 = 3;
                                }
                            } else if (str2.equals("c")) {
                                c2 = 4;
                            }
                        } else if (str2.equals("b")) {
                            c2 = 0;
                        }
                    } else if (str2.equals("ruby")) {
                        c2 = 2;
                    }
                } else if (str2.equals("lang")) {
                    c2 = 6;
                }
            } else if (str2.equals("i")) {
                c2 = 1;
            }
        } else if (str2.equals("")) {
            c2 = 7;
        }
        switch (c2) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 2:
                int iD = d(list2, str, nxoVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, nxn.a);
                int i3 = i;
                int i4 = 0;
                int length2 = 0;
                while (i4 < arrayList.size()) {
                    if ("rt".equals(((nxn) arrayList.get(i4)).b.a)) {
                        nxn nxnVar = (nxn) arrayList.get(i4);
                        nxo nxoVar2 = nxnVar.b;
                        int iD2 = d(list2, str, nxoVar2);
                        if (iD2 == i2) {
                            iD2 = iD != i2 ? iD : 1;
                        }
                        int i5 = nxoVar2.b - length2;
                        int i6 = nxnVar.c - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i5, i6);
                        spannableStringBuilder.delete(i5, i6);
                        spannableStringBuilder.setSpan(new mea(charSequenceSubSequence.toString(), iD2), i3, i5, 33);
                        length2 += charSequenceSubSequence.length();
                        i3 = i5;
                    }
                    i4++;
                    i2 = -1;
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 4:
                for (String str3 : nxoVar.d) {
                    Map map = c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i, length, 33);
                    } else {
                        Map map2 = d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i, length, 33);
                        }
                    }
                }
                break;
            case 5:
                spannableStringBuilder.setSpan(new med(nxoVar.c), i, length, 33);
                break;
            case 6:
            case 7:
                break;
            default:
                return;
        }
        List listE = e(list2, str, nxoVar);
        for (int i7 = 0; i7 < listE.size(); i7++) {
            nxk nxkVar = ((nxp) listE.get(i7)).b;
            if (nxkVar != null) {
                if (nxkVar.a() != -1) {
                    meb.a(spannableStringBuilder, new StyleSpan(nxkVar.a()), i, length);
                }
                if (nxkVar.j == 1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                }
                if (nxkVar.g) {
                    if (!nxkVar.g) {
                        throw new IllegalStateException("Font color not defined");
                    }
                    meb.a(spannableStringBuilder, new ForegroundColorSpan(nxkVar.f), i, length);
                }
                if (nxkVar.i) {
                    if (!nxkVar.i) {
                        throw new IllegalStateException("Background color not defined.");
                    }
                    meb.a(spannableStringBuilder, new BackgroundColorSpan(nxkVar.h), i, length);
                }
                if (nxkVar.e != null) {
                    meb.a(spannableStringBuilder, new TypefaceSpan(nxkVar.e), i, length);
                }
                int i8 = nxkVar.m;
                if (i8 == 1) {
                    meb.a(spannableStringBuilder, new AbsoluteSizeSpan((int) nxkVar.n, true), i, length);
                } else if (i8 == 2) {
                    meb.a(spannableStringBuilder, new RelativeSizeSpan(nxkVar.n), i, length);
                } else if (i8 == 3) {
                    meb.a(spannableStringBuilder, new RelativeSizeSpan(nxkVar.n / 100.0f), i, length);
                }
                if (nxkVar.p) {
                    spannableStringBuilder.setSpan(new mdy(), i, length, 33);
                }
            }
        }
    }
}
