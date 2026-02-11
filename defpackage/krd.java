package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float a(krj krjVar, float f) {
        return krjVar.l.a(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static kre b(String str) {
        char c;
        kre kreVarA = kre.a(0);
        switch (str.hashCode()) {
            case -1460244870:
                if (!str.equals("preferWrap")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -995424086:
                if (str.equals("parent")) {
                    c = 3;
                    break;
                }
                break;
            case -895684237:
                if (str.equals("spread")) {
                    c = 2;
                    break;
                }
                break;
            case 3657802:
                if (str.equals("wrap")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c == 0) {
            return new kre(kre.b);
        }
        if (c == 1) {
            return kre.c(kre.b);
        }
        if (c == 2) {
            return kre.c(kre.c);
        }
        if (c == 3) {
            return new kre(kre.d);
        }
        if (str.endsWith("%")) {
            float f = Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f;
            kre kreVar = new kre(kre.e);
            kreVar.i = f;
            kreVar.m = true;
            kreVar.h = 0;
            return kreVar;
        }
        if (!str.contains(":")) {
            return kreVarA;
        }
        kre kreVar2 = new kre(kre.f);
        kreVar2.k = str;
        kreVar2.f(kre.c);
        return kreVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void c(krj krjVar, krb krbVar, kqx kqxVar, kqt kqtVar, String str) throws NumberFormatException, kqu {
        char c;
        char c2;
        int i;
        long j;
        char c3;
        c = 3;
        c2 = 65535;
        switch (str) {
            case "width":
                kqxVar.ad = k(kqtVar, str, krjVar, krjVar.l);
                break;
            case "height":
                kqxVar.ae = k(kqtVar, str, krjVar, krjVar.l);
                break;
            case "center":
                String strN = kqtVar.n(str);
                kqx kqxVarB = strN.equals("parent") ? krjVar.b(krj.c) : krjVar.b(strN);
                kqxVar.t(kqxVarB);
                kqxVar.l(kqxVarB);
                kqxVar.v(kqxVarB);
                kqxVar.i(kqxVarB);
                break;
            case "centerHorizontally":
                String strN2 = kqtVar.n(str);
                boolean zEquals = strN2.equals("parent");
                Object obj = strN2;
                if (zEquals) {
                    obj = krj.c;
                }
                kqx kqxVarB2 = krjVar.b(obj);
                kqxVar.t(kqxVarB2);
                kqxVar.l(kqxVarB2);
                break;
            case "centerVertically":
                String strN3 = kqtVar.n(str);
                boolean zEquals2 = strN3.equals("parent");
                Object obj2 = strN3;
                if (zEquals2) {
                    obj2 = krj.c;
                }
                kqx kqxVarB3 = krjVar.b(obj2);
                kqxVar.v(kqxVarB3);
                kqxVar.i(kqxVarB3);
                break;
            case "alpha":
                kqxVar.F = krbVar.a(kqtVar.i(str));
                break;
            case "scaleX":
                kqxVar.G = krbVar.a(kqtVar.i(str));
                break;
            case "scaleY":
                kqxVar.H = krbVar.a(kqtVar.i(str));
                break;
            case "translationX":
                kqxVar.C = a(krjVar, krbVar.a(kqtVar.i(str)));
                break;
            case "translationY":
                kqxVar.D = a(krjVar, krbVar.a(kqtVar.i(str)));
                break;
            case "translationZ":
                kqxVar.E = a(krjVar, krbVar.a(kqtVar.i(str)));
                break;
            case "pivotX":
                kqxVar.x = krbVar.a(kqtVar.i(str));
                break;
            case "pivotY":
                kqxVar.y = krbVar.a(kqtVar.i(str));
                break;
            case "rotationX":
                kqxVar.z = krbVar.a(kqtVar.i(str));
                break;
            case "rotationY":
                kqxVar.A = krbVar.a(kqtVar.i(str));
                break;
            case "rotationZ":
                kqxVar.B = krbVar.a(kqtVar.i(str));
                break;
            case "visibility":
                String strN4 = kqtVar.n(str);
                int iHashCode = strN4.hashCode();
                if (iHashCode != -1901805651) {
                    if (iHashCode != 3178655) {
                        if (iHashCode == 466743410 && strN4.equals("visible")) {
                            c2 = 0;
                        }
                    } else if (strN4.equals("gone")) {
                        c2 = 2;
                    }
                } else if (strN4.equals("invisible")) {
                    c2 = 1;
                }
                if (c2 == 0) {
                    kqxVar.I = 0;
                    break;
                } else if (c2 == 1) {
                    kqxVar.I = 4;
                    kqxVar.F = 0.0f;
                    break;
                } else if (c2 == 2) {
                    kqxVar.I = 8;
                    break;
                }
                break;
            case "vBias":
                kqxVar.i = krbVar.a(kqtVar.i(str));
                break;
            case "hRtlBias":
                float fA = krbVar.a(kqtVar.i(str));
                if (krjVar.f()) {
                    fA = 1.0f - fA;
                }
                kqxVar.h = fA;
                break;
            case "hBias":
                kqxVar.h = krbVar.a(kqtVar.i(str));
                break;
            case "vWeight":
                kqxVar.g = krbVar.a(kqtVar.i(str));
                break;
            case "hWeight":
                kqxVar.f = krbVar.a(kqtVar.i(str));
                break;
            case "custom":
                kqt kqtVarL = kqtVar.l(str);
                if (kqtVarL != null) {
                    ArrayList arrayListP = kqtVarL.p();
                    int size = arrayListP.size();
                    for (i = 0; i < size; i++) {
                        String str2 = (String) arrayListP.get(i);
                        kqp kqpVarI = kqtVarL.i(str2);
                        if (kqpVarI instanceof kqr) {
                            float fT = kqpVarI.t();
                            if (kqxVar.ai == null) {
                                kqxVar.ai = new HashMap();
                            }
                            kqxVar.ai.put(str2, Float.valueOf(fT));
                        } else if (kqpVarI instanceof kqv) {
                            String strV = kqpVarI.v();
                            if (strV.startsWith("#")) {
                                String strSubstring = strV.substring(1);
                                if (strSubstring.length() == 6) {
                                    strSubstring = "FF".concat(String.valueOf(strSubstring));
                                }
                                j = Long.parseLong(strSubstring, 16);
                            } else {
                                j = -1;
                            }
                            if (j != -1) {
                                kqxVar.ah.put(str2, Integer.valueOf((int) j));
                            }
                        }
                    }
                    break;
                }
                break;
            case "motion":
                kqp kqpVarI2 = kqtVar.i(str);
                if (kqpVarI2 instanceof kqt) {
                    kqt kqtVar2 = (kqt) kqpVarI2;
                    kqm kqmVar = new kqm();
                    ArrayList arrayListP2 = kqtVar2.p();
                    int size2 = arrayListP2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        String str3 = (String) arrayListP2.get(i2);
                        switch (str3.hashCode()) {
                            case -1897525331:
                                if (str3.equals("stagger")) {
                                    c3 = c;
                                    break;
                                } else {
                                    c3 = 65535;
                                    break;
                                }
                            case -1310311125:
                                if (str3.equals("easing")) {
                                    c3 = 2;
                                    break;
                                }
                                break;
                            case -1285003983:
                                if (str3.equals("quantize")) {
                                    c3 = 4;
                                    break;
                                }
                                break;
                            case -791482387:
                                if (str3.equals("pathArc")) {
                                    c3 = 0;
                                    break;
                                }
                                break;
                            case -236944793:
                                if (str3.equals("relativeTo")) {
                                    c3 = 1;
                                    break;
                                }
                                break;
                        }
                        if (c3 == 0) {
                            String strN5 = kqtVar2.n(str3);
                            String[] strArr = {"none", "startVertical", "startHorizontal", "flip", "below", "above"};
                            int i3 = 0;
                            while (true) {
                                if (i3 >= 6) {
                                    i3 = -1;
                                } else if (!strArr[i3].equals(strN5)) {
                                    i3++;
                                }
                            }
                            if (i3 == -1) {
                                System.err.println(a.a(strN5, "0 pathArc = '", "'"));
                            } else {
                                kqmVar.b(607, i3);
                            }
                        } else if (c3 == 1) {
                            kqmVar.c(605, kqtVar2.n(str3));
                        } else if (c3 == 2) {
                            kqmVar.c(603, kqtVar2.n(str3));
                        } else if (c3 == c) {
                            kqmVar.a(600, kqtVar2.b(str3));
                        } else if (c3 == 4) {
                            kqp kqpVarI3 = kqtVar2.i(str3);
                            if (kqpVarI3 instanceof kqn) {
                                kqn kqnVar = (kqn) kqpVarI3;
                                int iD = kqnVar.d();
                                if (iD > 0) {
                                    kqmVar.b(610, kqnVar.c(0));
                                    if (iD > 1) {
                                        kqmVar.c(611, kqnVar.m(1));
                                        if (iD > 2) {
                                            kqmVar.a(602, kqnVar.a(2));
                                        }
                                    }
                                }
                            } else {
                                kqp kqpVarI4 = kqtVar2.i(str3);
                                kqpVarI4.getClass();
                                kqmVar.b(610, kqpVarI4.u());
                            }
                        }
                        i2++;
                        c = 3;
                    }
                    kqxVar.aj = kqmVar;
                    break;
                }
                break;
            default:
                e(krjVar, krbVar, kqtVar, kqxVar, str);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(int i, krj krjVar, krb krbVar, kqn kqnVar) {
        String strV;
        char c;
        krm krmVarC = i == 0 ? krjVar.c() : krjVar.d();
        kqp kqpVarH = kqnVar.h(1);
        if (kqpVarH instanceof kqn) {
            kqn kqnVar2 = (kqn) kqpVarH;
            if (kqnVar2.d() > 0) {
                for (int i2 = 0; i2 < kqnVar2.d(); i2++) {
                    krmVarC.z(kqnVar2.m(i2));
                }
                if (kqnVar.d() > 2) {
                    kqp kqpVarH2 = kqnVar.h(2);
                    if (kqpVarH2 instanceof kqt) {
                        kqt kqtVar = (kqt) kqpVarH2;
                        ArrayList arrayListP = kqtVar.p();
                        int size = arrayListP.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            String str = (String) arrayListP.get(i3);
                            if (str.hashCode() == 109780401 && str.equals("style")) {
                                kqp kqpVarI = kqtVar.i(str);
                                if (kqpVarI instanceof kqn) {
                                    kqn kqnVar3 = (kqn) kqpVarI;
                                    if (kqnVar3.d() > 1) {
                                        strV = kqnVar3.m(0);
                                        krmVarC.ao = kqnVar3.a(1);
                                    } else {
                                        strV = kqpVarI.v();
                                    }
                                    int iHashCode = strV.hashCode();
                                    if (iHashCode != -995865480) {
                                        c = (iHashCode == 1311368264 && strV.equals("spread_inside")) ? (char) 1 : (char) 65535;
                                        if (c != 0) {
                                            krmVarC.as = krh.PACKED;
                                        } else if (c != 1) {
                                            krmVarC.as = krh.SPREAD;
                                        } else {
                                            krmVarC.as = krh.SPREAD_INSIDE;
                                        }
                                    } else {
                                        if (strV.equals("packed")) {
                                            c = 0;
                                        }
                                        if (c != 0) {
                                        }
                                    }
                                }
                            } else {
                                e(krjVar, krbVar, kqtVar, krmVarC, str);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(krj krjVar, krb krbVar, kqt kqtVar, kqx kqxVar, String str) {
        char c;
        String strV;
        kqx kqxVarB;
        char c2;
        char c3;
        char c4;
        boolean z;
        boolean z2;
        char c5;
        int i;
        boolean z3;
        boolean zF = krjVar.f();
        boolean z4 = !zF;
        kqn kqnVarE = kqtVar.e(str);
        if (kqnVarE == null || kqnVarE.d() <= 1) {
            String strO = kqtVar.o(str);
            if (strO != null) {
                kqx kqxVarB2 = strO.equals("parent") ? krjVar.b(krj.c) : krjVar.b(strO);
                switch (str.hashCode()) {
                    case -1720785339:
                        if (!str.equals("baseline")) {
                            c = 65535;
                            break;
                        } else {
                            c = 4;
                            break;
                        }
                    case -1383228885:
                        if (str.equals("bottom")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 100571:
                        if (str.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 109757538:
                        if (str.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                            c = 0;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    if (zF) {
                        kqxVar.r(kqxVarB2);
                        return;
                    } else {
                        kqxVar.n(kqxVarB2);
                        return;
                    }
                }
                if (c == 1) {
                    if (zF) {
                        kqxVar.n(kqxVarB2);
                        return;
                    } else {
                        kqxVar.r(kqxVarB2);
                        return;
                    }
                }
                if (c == 2) {
                    kqxVar.v(kqxVarB2);
                    return;
                }
                if (c == 3) {
                    kqxVar.i(kqxVarB2);
                    return;
                } else {
                    if (c != 4) {
                        return;
                    }
                    krjVar.e(kqxVar.a);
                    krjVar.e(kqxVarB2.a);
                    kqxVar.h(kqxVarB2);
                    return;
                }
            }
            return;
        }
        String strM = kqnVarE.m(0);
        kqp kqpVarJ = kqnVarE.j(1);
        strV = kqpVarJ instanceof kqv ? kqpVarJ.v() : null;
        float fA = kqnVarE.d() > 2 ? a(krjVar, krbVar.a(kqnVarE.j(2))) : 0.0f;
        float fA2 = kqnVarE.d() > 3 ? a(krjVar, krbVar.a(kqnVarE.j(3))) : 0.0f;
        kqxVarB = strM.equals("parent") ? krjVar.b(krj.c) : krjVar.b(strM);
        float f = fA2;
        switch (str) {
            case "circular":
                float fA3 = krbVar.a(kqnVarE.h(1));
                float fA4 = kqnVarE.d() > 2 ? a(krjVar, krbVar.a(kqnVarE.j(2))) : 0.0f;
                kqxVar.aa = kqxVar.c(kqxVarB);
                kqxVar.ab = fA3;
                kqxVar.ac = fA4;
                kqxVar.ak = 20;
                z = false;
                z2 = true;
                break;
            case "top":
                int iHashCode = strV.hashCode();
                if (iHashCode == -1720785339) {
                    if (strV.equals("baseline")) {
                        c2 = 2;
                    }
                    if (c2 == 0) {
                    }
                    z = false;
                    z2 = true;
                } else if (iHashCode != -1383228885) {
                    c2 = (iHashCode == 115029 && strV.equals("top")) ? (char) 0 : (char) 65535;
                    if (c2 == 0) {
                        kqxVar.v(kqxVarB);
                    } else if (c2 == 1) {
                        kqxVar.u(kqxVarB);
                    } else if (c2 == 2) {
                        krjVar.e(kqxVarB.a);
                        kqxVar.ak = 11;
                        kqxVar.T = kqxVarB;
                    }
                    z = false;
                    z2 = true;
                    break;
                } else {
                    if (strV.equals("bottom")) {
                        c2 = 1;
                    }
                    if (c2 == 0) {
                    }
                    z = false;
                    z2 = true;
                }
                break;
            case "bottom":
                int iHashCode2 = strV.hashCode();
                if (iHashCode2 == -1720785339) {
                    if (strV.equals("baseline")) {
                        c3 = 2;
                    }
                    if (c3 == 0) {
                    }
                    z = false;
                    z2 = true;
                } else if (iHashCode2 != -1383228885) {
                    c3 = (iHashCode2 == 115029 && strV.equals("top")) ? (char) 0 : (char) 65535;
                    if (c3 == 0) {
                        kqxVar.j(kqxVarB);
                    } else if (c3 == 1) {
                        kqxVar.i(kqxVarB);
                    } else if (c3 == 2) {
                        krjVar.e(kqxVarB.a);
                        kqxVar.ak = 14;
                        kqxVar.W = kqxVarB;
                    }
                    z = false;
                    z2 = true;
                    break;
                } else {
                    if (strV.equals("bottom")) {
                        c3 = 1;
                    }
                    if (c3 == 0) {
                    }
                    z = false;
                    z2 = true;
                }
                break;
            case "baseline":
                int iHashCode3 = strV.hashCode();
                if (iHashCode3 == -1720785339) {
                    if (strV.equals("baseline")) {
                        c4 = 0;
                    }
                    if (c4 == 0) {
                    }
                    z = false;
                    z2 = true;
                } else if (iHashCode3 != -1383228885) {
                    c4 = (iHashCode3 == 115029 && strV.equals("top")) ? (char) 1 : (char) 65535;
                    if (c4 == 0) {
                        krjVar.e(kqxVar.a);
                        krjVar.e(kqxVarB.a);
                        kqxVar.h(kqxVarB);
                    } else if (c4 == 1) {
                        krjVar.e(kqxVar.a);
                        kqxVar.ak = 16;
                        kqxVar.Y = kqxVarB;
                    } else if (c4 == 2) {
                        krjVar.e(kqxVar.a);
                        kqxVar.ak = 17;
                        kqxVar.Z = kqxVarB;
                    }
                    z = false;
                    z2 = true;
                    break;
                } else {
                    if (strV.equals("bottom")) {
                        c4 = 2;
                    }
                    if (c4 == 0) {
                    }
                    z = false;
                    z2 = true;
                }
                break;
            case "left":
                z = true;
                z2 = true;
                break;
            case "right":
                z = true;
                z2 = false;
                break;
            case "start":
                z2 = z4;
                z = true;
                break;
            case "end":
                z2 = zF;
                z = true;
                break;
            default:
                z = false;
                z2 = true;
                break;
        }
        if (z) {
            switch (strV.hashCode()) {
                case 100571:
                    if (!strV.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                        c5 = 65535;
                        break;
                    } else {
                        c5 = 3;
                        break;
                    }
                case 3317767:
                    if (strV.equals("left")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case 108511772:
                    if (strV.equals("right")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case 109757538:
                    if (strV.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                        c5 = 2;
                        break;
                    }
                    break;
            }
            if (c5 != 0) {
                if (c5 != 1) {
                    i = 2;
                    if (c5 == 2) {
                        z3 = z4;
                    } else if (c5 == 3) {
                        z3 = zF;
                    }
                } else {
                    i = 2;
                    z3 = false;
                }
                if (z2) {
                    if (z3) {
                        kqxVar.ak = 3;
                        kqxVar.L = kqxVarB;
                    } else {
                        kqxVar.r(kqxVarB);
                    }
                } else if (z3) {
                    kqxVar.n(kqxVarB);
                } else {
                    kqxVar.ak = i;
                    kqxVar.K = kqxVarB;
                }
            } else {
                i = 2;
            }
            z3 = true;
            if (z2) {
            }
        }
        kqxVar.w(Float.valueOf(fA));
        kqxVar.q(Float.valueOf(f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(String str, krj krjVar, String str2, krb krbVar, kqt kqtVar) {
        int i;
        int i2;
        int i3;
        float fA;
        float fA2;
        float f;
        float fA3;
        float fU;
        float fC;
        float fC2;
        float fC3;
        Float fValueOf;
        Float f2;
        Float fValueOf2;
        Float f3;
        String strV;
        String strM;
        String strM2;
        String strV2;
        String strM3;
        String strM4;
        int i4 = 0;
        char cCharAt = str.charAt(0);
        kqx kqxVarB = krjVar.b(str2);
        krn krnVar = kqxVarB.c;
        int i5 = 8;
        int i6 = 7;
        if (krnVar == null || !(krnVar instanceof kro)) {
            kqxVarB.g(cCharAt == 'v' ? new kro(krjVar, 8) : new kro(krjVar, 7));
        }
        kro kroVar = (kro) kqxVarB.c;
        ArrayList arrayListP = kqtVar.p();
        int size = arrayListP.size();
        int i7 = 0;
        while (i7 < size) {
            String str3 = (String) arrayListP.get(i7);
            switch (str3.hashCode()) {
                case -1254185091:
                    if (!str3.equals("hAlign")) {
                        i = -1;
                        break;
                    } else {
                        i = i5;
                        break;
                    }
                case -1237307863:
                    if (str3.equals("hStyle")) {
                        i = 12;
                        break;
                    }
                    break;
                case -1198076529:
                    if (str3.equals("hFlowBias")) {
                        i = 10;
                        break;
                    }
                    break;
                case -853376977:
                    if (str3.equals("vAlign")) {
                        i = i6;
                        break;
                    }
                    break;
                case -836499749:
                    if (str3.equals("vStyle")) {
                        i = 11;
                        break;
                    }
                    break;
                case -806339567:
                    if (str3.equals("padding")) {
                        i = 6;
                        break;
                    }
                    break;
                case -732635235:
                    if (str3.equals("vFlowBias")) {
                        i = 9;
                        break;
                    }
                    break;
                case -567445985:
                    if (str3.equals("contains")) {
                        i = i4;
                        break;
                    }
                    break;
                case -488900360:
                    if (str3.equals("maxElement")) {
                        i = 5;
                        break;
                    }
                    break;
                case 3169614:
                    if (str3.equals("hGap")) {
                        i = 4;
                        break;
                    }
                    break;
                case 3575610:
                    if (str3.equals(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE)) {
                        i = 1;
                        break;
                    }
                    break;
                case 3586688:
                    if (str3.equals("vGap")) {
                        i = 3;
                        break;
                    }
                    break;
                case 3657802:
                    if (str3.equals("wrap")) {
                        i = 2;
                        break;
                    }
                    break;
            }
            switch (i) {
                case 0:
                    kqp kqpVarI = kqtVar.i(str3);
                    if (kqpVarI instanceof kqn) {
                        kqn kqnVar = (kqn) kqpVarI;
                        if (kqnVar.d() > 0) {
                            int i8 = i4;
                            while (i8 < kqnVar.d()) {
                                kqp kqpVarH = kqnVar.h(i8);
                                if (kqpVarH instanceof kqn) {
                                    kqn kqnVar2 = (kqn) kqpVarH;
                                    if (kqnVar2.d() > 0) {
                                        String strV3 = kqnVar2.h(i4).v();
                                        i3 = i4;
                                        int iD = kqnVar2.d();
                                        if (iD != 2) {
                                            if (iD == 3) {
                                                fA3 = kqnVar2.a(1);
                                                fA2 = a(krjVar, kqnVar2.a(2));
                                                f = fA2;
                                            } else if (iD != 4) {
                                                fA = Float.NaN;
                                                fA2 = Float.NaN;
                                            } else {
                                                fA3 = kqnVar2.a(1);
                                                float fA4 = a(krjVar, kqnVar2.a(2));
                                                fA2 = a(krjVar, kqnVar2.a(3));
                                                f = fA4;
                                            }
                                            fA = fA3;
                                            kroVar.A(strV3, fA, f, fA2);
                                        } else {
                                            fA = kqnVar2.a(1);
                                            fA2 = Float.NaN;
                                        }
                                        f = fA2;
                                        kroVar.A(strV3, fA, f, fA2);
                                    } else {
                                        i3 = i4;
                                    }
                                } else {
                                    i3 = i4;
                                    Object[] objArr = new Object[1];
                                    objArr[i3] = kqpVarH.v();
                                    kroVar.z(objArr);
                                }
                                i8++;
                                i4 = i3;
                            }
                            i2 = i4;
                            continue;
                            i7++;
                            i4 = i2;
                            i5 = 8;
                            i6 = 7;
                        }
                    }
                    System.err.println(str2 + " contains should be an array \"" + kqpVarI.v() + "\"");
                    return;
                case 1:
                    if (!kqtVar.i(str3).v().equals("hFlow")) {
                        kroVar.aI = 1;
                        break;
                    } else {
                        kroVar.aI = i4;
                        break;
                    }
                case 2:
                    String strV4 = kqtVar.i(str3).v();
                    Map map = kri.e;
                    kroVar.as = map.containsKey(strV4) ? ((Integer) map.get(strV4)).intValue() : -1;
                    break;
                case 3:
                    kroVar.aB = kqtVar.i(str3).u();
                    break;
                case 4:
                    kroVar.aC = kqtVar.i(str3).u();
                    break;
                case 5:
                    kroVar.aH = kqtVar.i(str3).u();
                    break;
                case 6:
                    kqp kqpVarI2 = kqtVar.i(str3);
                    if (kqpVarI2 instanceof kqn) {
                        kqn kqnVar3 = (kqn) kqpVarI2;
                        if (kqnVar3.d() > 1) {
                            fU = kqnVar3.c(i4);
                            fC2 = kqnVar3.c(1);
                            if (kqnVar3.d() > 2) {
                                fC3 = kqnVar3.c(2);
                                try {
                                    fC = kqnVar3.c(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    fC = 0.0f;
                                }
                            } else {
                                fC3 = fU;
                                fC = fC2;
                            }
                        } else {
                            fU = kqpVarI2.u();
                            fC = fU;
                            fC2 = fC;
                            fC3 = fC2;
                        }
                        kroVar.aD = Math.round(a(krjVar, fU));
                        kroVar.aF = Math.round(a(krjVar, fC2));
                        kroVar.aE = Math.round(a(krjVar, fC3));
                        kroVar.aG = Math.round(a(krjVar, fC));
                        break;
                    }
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
                case 7:
                    String strV5 = kqtVar.i(str3).v();
                    int iHashCode = strV5.hashCode();
                    if (iHashCode != -1720785339) {
                        if (iHashCode != -1383228885) {
                            if (iHashCode == 115029 && strV5.equals("top")) {
                                i = i4;
                            }
                        } else if (strV5.equals("bottom")) {
                            i = 1;
                        }
                    } else if (strV5.equals("baseline")) {
                        i = 2;
                    }
                    if (i == 0) {
                        kroVar.az = i4;
                        break;
                    } else if (i == 1) {
                        kroVar.az = 1;
                        break;
                    } else if (i == 2) {
                        kroVar.az = 3;
                        break;
                    } else {
                        kroVar.az = 2;
                        break;
                    }
                case 8:
                    String strV6 = kqtVar.i(str3).v();
                    int iHashCode2 = strV6.hashCode();
                    if (iHashCode2 != 100571) {
                        if (iHashCode2 == 109757538 && strV6.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                            i = i4;
                        }
                    } else if (strV6.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                        i = 1;
                    }
                    if (i == 0) {
                        kroVar.aA = i4;
                        break;
                    } else if (i == 1) {
                        kroVar.aA = 1;
                        break;
                    } else {
                        kroVar.aA = 2;
                        break;
                    }
                    break;
                case 9:
                    kqp kqpVarI3 = kqtVar.i(str3);
                    Float fValueOf3 = Float.valueOf(0.5f);
                    if (kqpVarI3 instanceof kqn) {
                        kqn kqnVar4 = (kqn) kqpVarI3;
                        if (kqnVar4.d() > 1) {
                            Float fValueOf4 = Float.valueOf(kqnVar4.a(i4));
                            fValueOf = Float.valueOf(kqnVar4.a(1));
                            if (kqnVar4.d() > 2) {
                                fValueOf3 = Float.valueOf(kqnVar4.a(2));
                            }
                            Float f4 = fValueOf3;
                            fValueOf3 = fValueOf4;
                            f2 = f4;
                        } else {
                            fValueOf = Float.valueOf(kqpVarI3.t());
                            f2 = fValueOf3;
                        }
                        kroVar.i = fValueOf.floatValue();
                        if (fValueOf3.floatValue() != 0.5f) {
                            kroVar.aJ = fValueOf3.floatValue();
                        }
                        if (f2.floatValue() != 0.5f) {
                            kroVar.aK = f2.floatValue();
                            break;
                        }
                    }
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
                    break;
                case 10:
                    kqp kqpVarI4 = kqtVar.i(str3);
                    Float fValueOf5 = Float.valueOf(0.5f);
                    if (kqpVarI4 instanceof kqn) {
                        kqn kqnVar5 = (kqn) kqpVarI4;
                        if (kqnVar5.d() > 1) {
                            Float fValueOf6 = Float.valueOf(kqnVar5.a(i4));
                            fValueOf2 = Float.valueOf(kqnVar5.a(1));
                            if (kqnVar5.d() > 2) {
                                fValueOf5 = Float.valueOf(kqnVar5.a(2));
                            }
                            Float f5 = fValueOf5;
                            fValueOf5 = fValueOf6;
                            f3 = f5;
                        } else {
                            fValueOf2 = Float.valueOf(kqpVarI4.t());
                            f3 = fValueOf5;
                        }
                        try {
                            kroVar.h = fValueOf2.floatValue();
                            if (fValueOf5.floatValue() != 0.5f) {
                                kroVar.aL = fValueOf5.floatValue();
                            }
                            if (f3.floatValue() != 0.5f) {
                                kroVar.aM = f3.floatValue();
                                break;
                            }
                        } catch (NumberFormatException unused2) {
                            break;
                        }
                    }
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
                    break;
                case 11:
                    kqp kqpVarI5 = kqtVar.i(str3);
                    if (kqpVarI5 instanceof kqn) {
                        kqn kqnVar6 = (kqn) kqpVarI5;
                        if (kqnVar6.d() > 1) {
                            strM = kqnVar6.m(i4);
                            strV = kqnVar6.m(1);
                            strM2 = kqnVar6.d() > 2 ? kqnVar6.m(2) : "";
                        } else {
                            strV = kqpVarI5.v();
                            strM = "";
                            strM2 = strM;
                        }
                        if (!strV.equals("")) {
                            kroVar.at = krh.a(strV);
                        }
                        if (!strM.equals("")) {
                            kroVar.au = krh.a(strM);
                        }
                        if (!strM2.equals("")) {
                            kroVar.av = krh.a(strM2);
                            break;
                        }
                    }
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
                    break;
                case 12:
                    kqp kqpVarI6 = kqtVar.i(str3);
                    if (kqpVarI6 instanceof kqn) {
                        kqn kqnVar7 = (kqn) kqpVarI6;
                        if (kqnVar7.d() > 1) {
                            strM3 = kqnVar7.m(i4);
                            strV2 = kqnVar7.m(1);
                            strM4 = kqnVar7.d() > 2 ? kqnVar7.m(2) : "";
                        } else {
                            strV2 = kqpVarI6.v();
                            strM3 = "";
                            strM4 = strM3;
                        }
                        if (!strV2.equals("")) {
                            kroVar.aw = krh.a(strV2);
                        }
                        if (!strM3.equals("")) {
                            kroVar.ax = krh.a(strM3);
                        }
                        if (!strM4.equals("")) {
                            kroVar.ay = krh.a(strM4);
                            break;
                        }
                    }
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
                    break;
                default:
                    i2 = i4;
                    c(krjVar, krbVar, krjVar.b(str2), kqtVar, str3);
                    continue;
                    i7++;
                    i4 = i2;
                    i5 = 8;
                    i6 = 7;
            }
            i2 = i4;
            i7++;
            i4 = i2;
            i5 = 8;
            i6 = 7;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(String str, krj krjVar, String str2, krb krbVar, kqt kqtVar) {
        String str3;
        float fU;
        float fC;
        float fC2;
        float fC3;
        int iU;
        char c;
        int i;
        kqp kqpVarI;
        kqx kqxVarB = krjVar.b(str2);
        krn krnVar = kqxVarB.c;
        if (krnVar == null || !(krnVar instanceof krp)) {
            kqxVarB.g(new krp(krjVar, str.charAt(0) == 'r' ? 10 : str.charAt(0) == 'c' ? 11 : 9));
        }
        krp krpVar = (krp) kqxVarB.c;
        ArrayList arrayListP = kqtVar.p();
        int size = arrayListP.size();
        for (int i2 = 0; i2 < size; i2++) {
            str3 = (String) arrayListP.get(i2);
            switch (str3) {
                case "contains":
                    kqn kqnVarE = kqtVar.e(str3);
                    if (kqnVarE != null) {
                        for (int i3 = 0; i3 < kqnVarE.d(); i3++) {
                            krpVar.z(krjVar.b(kqnVarE.h(i3).v()));
                        }
                    }
                    break;
                case "orientation":
                    krpVar.as = kqtVar.i(str3).u();
                    break;
                case "rows":
                    int iU2 = kqtVar.i(str3).u();
                    if (iU2 > 0 && krpVar.an != 11) {
                        krpVar.at = iU2;
                    }
                    break;
                case "columns":
                    int iU3 = kqtVar.i(str3).u();
                    if (iU3 > 0 && krpVar.an != 10) {
                        krpVar.au = iU3;
                    }
                    break;
                case "hGap":
                    krpVar.av = a(krjVar, kqtVar.i(str3).t());
                    break;
                case "vGap":
                    krpVar.aw = a(krjVar, kqtVar.i(str3).t());
                    break;
                case "spans":
                    String strV = kqtVar.i(str3).v();
                    if (strV != null && strV.contains(":")) {
                        krpVar.az = strV;
                    }
                    break;
                case "skips":
                    String strV2 = kqtVar.i(str3).v();
                    if (strV2 != null && strV2.contains(":")) {
                        krpVar.aA = strV2;
                    }
                    break;
                case "rowWeights":
                    String strV3 = kqtVar.i(str3).v();
                    if (strV3 != null && strV3.contains(",")) {
                        krpVar.ax = strV3;
                    }
                    break;
                case "columnWeights":
                    String strV4 = kqtVar.i(str3).v();
                    if (strV4 != null && strV4.contains(",")) {
                        krpVar.ay = strV4;
                    }
                    break;
                case "padding":
                    kqp kqpVarI2 = kqtVar.i(str3);
                    if (kqpVarI2 instanceof kqn) {
                        kqn kqnVar = (kqn) kqpVarI2;
                        if (kqnVar.d() > 1) {
                            fU = kqnVar.c(0);
                            fC2 = kqnVar.c(1);
                            if (kqnVar.d() > 2) {
                                fC3 = kqnVar.c(2);
                                try {
                                    fC = kqnVar.c(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    fC = 0.0f;
                                }
                            } else {
                                fC3 = fU;
                                fC = fC2;
                            }
                        } else {
                            fU = kqpVarI2.u();
                            fC = fU;
                            fC2 = fC;
                            fC3 = fC2;
                        }
                        krpVar.ao = Math.round(a(krjVar, fU));
                        krpVar.aq = Math.round(a(krjVar, fC2));
                        krpVar.ap = Math.round(a(krjVar, fC3));
                        krpVar.ar = Math.round(a(krjVar, fC));
                        break;
                    }
                case "flags":
                    String strV5 = "";
                    try {
                        kqpVarI = kqtVar.i(str3);
                    } catch (Exception e) {
                        PrintStream printStream = System.err;
                        e.toString();
                        printStream.println("Error parsing grid flags ".concat(e.toString()));
                    }
                    if (kqpVarI instanceof kqr) {
                        iU = kqpVarI.u();
                        if (strV5 != null || strV5.isEmpty()) {
                            krpVar.aB = iU;
                        } else if (!strV5.isEmpty()) {
                            String[] strArrSplit = strV5.split("\\|");
                            krpVar.aB = 0;
                            for (String str4 : strArrSplit) {
                                String lowerCase = str4.toLowerCase();
                                int iHashCode = lowerCase.hashCode();
                                if (iHashCode != -578405641) {
                                    c = (iHashCode == 2144989229 && lowerCase.equals("spansrespectwidgetorder")) ? (char) 1 : (char) 65535;
                                } else if (lowerCase.equals("subgridbycolrow")) {
                                    c = 0;
                                }
                                if (c == 0) {
                                    i = krpVar.aB | 1;
                                } else if (c == 1) {
                                    i = krpVar.aB | 2;
                                }
                                krpVar.aB = i;
                            }
                        }
                        break;
                    } else {
                        strV5 = kqpVarI.v();
                        iU = 0;
                        if (strV5 != null) {
                            krpVar.aB = iU;
                        }
                    }
                    break;
                default:
                    c(krjVar, krbVar, krjVar.b(str2), kqtVar, str3);
                    break;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(int i, krj krjVar, kqn kqnVar) {
        kqt kqtVar;
        String strO;
        kqp kqpVarH = kqnVar.h(1);
        if ((kqpVarH instanceof kqt) && (strO = (kqtVar = (kqt) kqpVarH).o("id")) != null) {
            i(i, krjVar, strO, kqtVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void i(int i, krj krjVar, String str, kqt kqtVar) {
        char c;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        char c2;
        ArrayList arrayListP = kqtVar.p();
        kqx kqxVarB = krjVar.b(str);
        if (i == 0) {
            krjVar.g(str, 0);
        } else {
            krjVar.g(str, 1);
        }
        boolean z3 = !krjVar.f() || i == 0;
        krq krqVar = (krq) kqxVarB.c;
        int size = arrayListP.size();
        int i2 = 0;
        boolean z4 = false;
        boolean z5 = true;
        float fA = 0.0f;
        while (i2 < size) {
            String str2 = (String) arrayListP.get(i2);
            boolean z6 = z3;
            switch (str2.hashCode()) {
                case -678927291:
                    if (!str2.equals("percent")) {
                        c = 65535;
                        break;
                    } else {
                        c = 4;
                        break;
                    }
                case 100571:
                    if (str2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                        c = 3;
                        break;
                    }
                    break;
                case 3317767:
                    if (str2.equals("left")) {
                        c = 0;
                        break;
                    }
                    break;
                case 108511772:
                    if (str2.equals("right")) {
                        c = 1;
                        break;
                    }
                    break;
                case 109757538:
                    if (str2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                arrayList = arrayListP;
                z = true;
                if (c != 1) {
                    if (c == 2) {
                        z2 = false;
                        fA = a(krjVar, kqtVar.b(str2));
                    } else if (c == 3) {
                        z2 = false;
                        z5 = !z6;
                        fA = a(krjVar, kqtVar.b(str2));
                    } else if (c == 4) {
                        kqn kqnVarE = kqtVar.e(str2);
                        if (kqnVarE == null) {
                            fA = kqtVar.b(str2);
                            z4 = true;
                            z5 = true;
                            z2 = false;
                        } else {
                            if (kqnVarE.d() > 1) {
                                z2 = false;
                                String strM = kqnVarE.m(0);
                                fA = kqnVarE.a(1);
                                switch (strM.hashCode()) {
                                    case 100571:
                                        if (!strM.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                            c2 = 65535;
                                            break;
                                        } else {
                                            c2 = 3;
                                            break;
                                        }
                                    case 3317767:
                                        if (strM.equals("left")) {
                                            c2 = 0;
                                            break;
                                        }
                                        break;
                                    case 108511772:
                                        if (strM.equals("right")) {
                                            c2 = 1;
                                            break;
                                        }
                                        break;
                                    case 109757538:
                                        if (strM.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                                            c2 = 2;
                                            break;
                                        }
                                        break;
                                }
                                z = true;
                                if (c2 == 0) {
                                    z4 = true;
                                    z5 = true;
                                } else if (c2 == 1) {
                                    z4 = true;
                                } else if (c2 == 2) {
                                    z4 = true;
                                } else if (c2 == 3) {
                                    z5 = !z6;
                                }
                            } else {
                                z2 = false;
                            }
                            z4 = z;
                        }
                    } else {
                        z2 = false;
                    }
                    z5 = z6;
                } else {
                    z2 = false;
                    fA = a(krjVar, kqtVar.b(str2));
                }
                z5 = z2;
            } else {
                arrayList = arrayListP;
                z = true;
                z2 = false;
                fA = a(krjVar, kqtVar.b(str2));
                z5 = true;
            }
            i2++;
            z3 = z6;
            arrayListP = arrayList;
        }
        if (z4) {
            if (z5) {
                krqVar.c(fA);
                return;
            } else {
                krqVar.c(1.0f - fA);
                return;
            }
        }
        if (z5) {
            krqVar.c = krqVar.a.a(Float.valueOf(fA));
            krqVar.d = -1;
            krqVar.e = 0.0f;
        } else {
            Float fValueOf = Float.valueOf(fA);
            krqVar.c = -1;
            krqVar.d = krqVar.a.a(fValueOf);
            krqVar.e = 0.0f;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void j(krj krjVar, krb krbVar, String str, kqt kqtVar) {
        kqx kqxVarB = krjVar.b(str);
        if (kqxVarB.ad == null) {
            kqxVarB.ad = new kre(kre.b);
        }
        if (kqxVarB.ae == null) {
            kqxVarB.ae = new kre(kre.b);
        }
        ArrayList arrayListP = kqtVar.p();
        int size = arrayListP.size();
        for (int i = 0; i < size; i++) {
            c(krjVar, krbVar, kqxVarB, kqtVar, (String) arrayListP.get(i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static kre k(kqt kqtVar, String str, krj krjVar, kpx kpxVar) throws kqu {
        kqp kqpVarI = kqtVar.i(str);
        boolean z = kqpVarI instanceof kqv;
        kre kreVarA = kre.a(0);
        if (z) {
            return b(kqpVarI.v());
        }
        if (kqpVarI instanceof kqr) {
            return kre.a(krjVar.a(Float.valueOf(kpxVar.a(kqtVar.b(str)))));
        }
        if (kqpVarI instanceof kqt) {
            kqt kqtVar2 = (kqt) kqpVarI;
            String strO = kqtVar2.o(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE);
            if (strO != null) {
                kreVarA = b(strO);
            }
            kqp kqpVarK = kqtVar2.k("min");
            if (kqpVarK != null) {
                if (kqpVarK instanceof kqr) {
                    kreVarA.e(krjVar.a(Float.valueOf(kpxVar.a(((kqr) kqpVarK).t()))));
                } else if (kqpVarK instanceof kqv) {
                    kreVarA.g = -2;
                }
            }
            kqp kqpVarK2 = kqtVar2.k("max");
            if (kqpVarK2 != null) {
                if (kqpVarK2 instanceof kqr) {
                    int iA = krjVar.a(Float.valueOf(kpxVar.a(((kqr) kqpVarK2).t())));
                    if (kreVarA.h >= 0) {
                        kreVarA.h = iA;
                        return kreVarA;
                    }
                } else if (kqpVarK2 instanceof kqv) {
                    Object obj = kre.b;
                    if (kreVarA.m) {
                        kreVarA.l = obj;
                        kreVarA.h = Alert.DURATION_SHOW_INDEFINITELY;
                    }
                }
            }
        }
        return kreVarA;
    }
}
