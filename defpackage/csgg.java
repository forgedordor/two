package defpackage;

import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib;
import j$.util.Optional;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csgg implements csfm {
    private static final fdgl a = new fdgl("[0-9]");
    private static final fdgl b = new fdgl("\\p{C}");
    private final cugg c;
    private final eukf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csgg(cugg cuggVar) {
        cuggVar.getClass();
        this.c = cuggVar;
        euke eukeVar = new euke();
        eukeVar.b = fcva.g("email", "url");
        eukeVar.b();
        this.d = eukeVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csfm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        csgf csgfVar;
        String strB;
        if (fcxyVar instanceof csgf) {
            csgfVar = (csgf) fcxyVar;
            int i = csgfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csgfVar.c = i - Integer.MIN_VALUE;
            } else {
                csgfVar = new csgf(this, fcxyVar);
            }
        }
        Object objB = csgfVar.a;
        Object obj = fcyl.a;
        int i2 = csgfVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            strB = b.b(a.b(lowerCase, "0"), "");
            csgfVar.d = strB;
            csgfVar.c = 1;
            objB = b(strB, csgfVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strB = csgfVar.d;
            fctl.b(objB);
        }
        List<csex> list = (List) objB;
        if (list.isEmpty()) {
            return strB;
        }
        Charset charset = fdfy.a;
        byte[] bytes = strB.getBytes(charset);
        bytes.getClass();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (csex csexVar : list) {
            int i4 = csexVar.a;
            int i5 = csexVar.b;
            if (i3 <= i4) {
                sb.append(new String(bytes, i3, i4 - i3, charset));
                String str2 = csexVar.c;
                sb.append(fdbq.f(str2, "URL_BASIC") ? "[url]" : fdbq.f(str2, "EMAIL_ADDRESS") ? "[email]" : "[unk]");
                if (i3 >= i5) {
                    throw new IllegalStateException("Check failed.");
                }
                i3 = i5;
            }
        }
        sb.append(new String(bytes, i3, bytes.length - i3, charset));
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fcxy fcxyVar) throws Throwable {
        csge csgeVar;
        int i;
        if (fcxyVar instanceof csge) {
            csgeVar = (csge) fcxyVar;
            int i2 = csgeVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csgeVar.c = i2 - Integer.MIN_VALUE;
            } else {
                csgeVar = new csge(this, fcxyVar);
            }
        }
        Object objC = csgeVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = csgeVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.c.a();
            csgeVar.d = str;
            csgeVar.c = 1;
            objC = fdxs.c(eijuVarA, csgeVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = csgeVar.d;
            fctl.b(objC);
        }
        objC.getClass();
        TextClassifierLib textClassifierLib = (TextClassifierLib) fdct.b((Optional) objC);
        if (textClassifierLib == null) {
            return fcvo.a;
        }
        ArrayList arrayList = new ArrayList();
        eulo euloVar = new eulo(str);
        euloVar.a = this.d;
        for (eulq eulqVar : textClassifierLib.b(euloVar.a()).d) {
            int iA = eulqVar.a() - 1;
            if (iA >= 0) {
                while (true) {
                    String strB = eulqVar.b(i);
                    strB.getClass();
                    if ((eulqVar.a.a.containsKey(strB) ? ((Float) r4.get(strB)).floatValue() : 0.0f) >= ((Number) crao.a.e()).doubleValue()) {
                        arrayList.add(new csex(eulqVar.b, eulqVar.c, strB));
                    }
                    i = i != iA ? i + 1 : 0;
                }
            }
        }
        return fcva.al(fcva.ao(arrayList), new csgd());
    }
}
