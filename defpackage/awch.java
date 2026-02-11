package defpackage;

import android.util.Log;
import androidx.car.app.model.Alert;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awch {
    private final ekgb d;
    private final ekgb e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final avoi j;
    private final LinkedList k;
    private final HashMap l = new HashMap();
    private static final ekhx b = ekhx.v(' ', '@', '.', ',', ':', '-', '(', ')', '+', '[', ']', '{', '}', '<', '>');
    private static final ekhx c = ekhx.t("ʼWAP_PUSH_SI!ʼ", "ʼUNKNOWN_SENDER!ʼ", "EMERGENCY+SERVICE+PROVIDER", "EMERGENCY+SERVICE+PROVIDER+DEMO");
    static final cczi a = cdag.e(cdag.b, "bcm_number_of_digits_to_anonymize", Alert.DURATION_SHOW_INDEFINITELY);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awch(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, Function function, fcsu fcsuVar4, fcsu fcsuVar5, avoj avojVar, String str) {
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.i = fcsuVar3;
        this.f = fcsuVar4;
        if (((dfld) fcsuVar5.b()).a()) {
            ekhx ekhxVar = b;
            Function functionM178m = aky$$ExternalSyntheticApiModelOutline0.m178m(avojVar.a.b());
            functionM178m.getClass();
            ekhxVar.getClass();
            this.j = new avoi(functionM178m, str, ekhxVar);
            int i = ekgb.d;
            ekgb ekgbVar = ekoe.a;
            this.d = ekgbVar;
            this.k = new LinkedList();
            this.e = ekgbVar;
            return;
        }
        Random random = (Random) function.apply(str);
        this.j = null;
        ArrayList arrayListC = ekjz.c('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K');
        Collections.shuffle(arrayListC, random);
        this.d = ekgb.n(arrayListC);
        ArrayList arrayListC2 = ekjz.c('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'x', 'y', 'z');
        Collections.shuffle(arrayListC2, random);
        this.k = new LinkedList(arrayListC2);
        ArrayList arrayListC3 = ekjz.c('L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V');
        Collections.shuffle(arrayListC3, random);
        this.e = ekgb.n(arrayListC3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Character e() {
        LinkedList linkedList = this.k;
        char cCharValue = '?';
        if (!linkedList.isEmpty()) {
            try {
                Character ch = (Character) linkedList.removeFirst();
                if (ch != null) {
                    cCharValue = ch.charValue();
                }
                return Character.valueOf(cCharValue);
            } catch (NoSuchElementException unused) {
            }
        }
        return '?';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String f(String str) {
        StringBuilder sb = new StringBuilder();
        g(str, sb, 0);
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g(String str, StringBuilder sb, int i) {
        if (str.indexOf(64, i) == -1) {
            int iMax = Math.max(((Integer) a.e()).intValue(), 7);
            int length = str.length() - 1;
            while (length >= i && iMax > 0) {
                char cCharAt = str.charAt(length);
                if (!Character.isWhitespace(cCharAt) && !avoi.b(cCharAt) && !b.contains(Character.valueOf(cCharAt))) {
                    iMax--;
                }
                length--;
            }
            int i2 = length + 1;
            while (i < i2) {
                sb.append(str.charAt(i));
                i++;
            }
        }
        while (i < str.length()) {
            char cCharAt2 = str.charAt(i);
            avoi avoiVar = this.j;
            if (avoiVar != null) {
                sb.append(avoiVar.a(cCharAt2));
            } else if (Character.isDigit(cCharAt2)) {
                sb.append(((cCharAt2 < '0' || cCharAt2 > '9') ? this.e : this.d).get(Character.digit(cCharAt2, 10)));
            } else if (Character.isWhitespace(cCharAt2) || avoi.b(cCharAt2)) {
                sb.append(cCharAt2);
            } else {
                ekhx ekhxVar = b;
                Character chValueOf = Character.valueOf(cCharAt2);
                if (!ekhxVar.contains(chValueOf)) {
                    HashMap map = this.l;
                    if (map.containsKey(chValueOf)) {
                        sb.append(map.get(chValueOf));
                    } else {
                        Character chE = e();
                        map.put(chValueOf, chE);
                        sb.append(chE);
                    }
                }
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final awcf a(String str) {
        ephf ephfVarN;
        ciur ciurVarA;
        String strValueOf;
        int iIndexOf;
        String strB = ((crnb) this.g.b()).b();
        if (str == null) {
            str = "";
        }
        avoh avohVar = null;
        try {
            ephfVarN = ((ephj) this.f.b()).n(str.trim().trim(), strB);
        } catch (ephe unused) {
            ephfVarN = null;
        }
        StringBuilder sb = new StringBuilder();
        boolean zContains = c.contains(str);
        int length = 0;
        if (ephfVarN != null) {
            boolean z = (!ephfVarN.f() || ephfVarN.g() == 1 || ephfVarN.g() == 5) ? false : true;
            if (z && (iIndexOf = str.indexOf((strValueOf = String.valueOf(ephfVarN.a())))) >= 0) {
                sb.append((CharSequence) str, 0, strValueOf.length() + iIndexOf);
                length = iIndexOf + strValueOf.length();
            }
            avohVar = new avoh(ephfVarN.e() ? Optional.of(new crnc(ephfVarN.a())) : Optional.empty(), z ? Optional.of(new crnc(ephfVarN.a())) : Optional.empty(), f(((ephj) this.f.b()).d(ephfVarN)));
        }
        g(str, sb, length);
        fcsu fcsuVar = this.h;
        if (((ciuw) fcsuVar.b()).b(str) && (ciurVarA = ((ciuw) fcsuVar.b()).a(str)) != null) {
            emue emueVar = (emue) emuf.a.createBuilder();
            String strF = f(((ciun) ciurVarA).c);
            emueVar.copyOnWrite();
            emuf emufVar = (emuf) emueVar.instance;
            emufVar.b |= 1;
            emufVar.c = strF;
            return new avog(strB, "", "", null, null, (emuf) emueVar.build());
        }
        fcsu fcsuVar2 = this.i;
        if (((chwl) fcsuVar2.b()).e(str)) {
            cmtu cmtuVarA = ((chwl) fcsuVar2.b()).a(str);
            Optional optionalEmpty = cmtuVarA == null ? Optional.empty() : b(cmtuVarA);
            if (optionalEmpty.isPresent()) {
                return new avog(strB, "", "", null, (emtz) optionalEmpty.get(), null);
            }
        }
        String string = sb.toString();
        if (!zContains) {
            str = f(str);
        }
        return new avog(strB, string, str, avohVar, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional b(cmtu cmtuVar) {
        emty emtyVar = (emty) emtz.a.createBuilder();
        String strF = f(cmtuVar.c);
        emtyVar.copyOnWrite();
        emtz emtzVar = (emtz) emtyVar.instance;
        emtzVar.b |= 1;
        emtzVar.c = strF;
        String str = cmtuVar.a;
        if (str != null) {
            String strF2 = f(str);
            emtyVar.copyOnWrite();
            emtz emtzVar2 = (emtz) emtyVar.instance;
            emtzVar2.b |= 4;
            emtzVar2.e = strF2;
        }
        String str2 = cmtuVar.b;
        if (str2 != null) {
            String strF3 = f(str2);
            emtyVar.copyOnWrite();
            emtz emtzVar3 = (emtz) emtyVar.instance;
            emtzVar3.b |= 2;
            emtzVar3.d = strF3;
        }
        return Optional.of((emtz) emtyVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        g(str, sb, 0);
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String d(String str) {
        return Log.isLoggable("Bugle", 3) ? a.a(str, "raw-pii[", "]") : ((avog) a(str)).a;
    }
}
