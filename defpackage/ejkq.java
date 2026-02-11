package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejkq {
    public static final Pattern a = Pattern.compile("hello");
    public ekgd b;
    public ekgd c;
    public final boolean d;
    public int e;
    private final int f;
    private Random g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ejkq(ejha ejhaVar, ejly ejlyVar, String str, int i) throws IOException {
        boolean z;
        Boolean bool = false;
        if (!ejhaVar.equals(ejha.a)) {
            try {
                InputStream inputStreamF = ejlyVar.f(ejhaVar);
                if (inputStreamF != null) {
                    try {
                        ejjm ejjmVar = (ejjm) evsn.parseFrom(ejjm.a, inputStreamF);
                        ekgc ekgcVar = new ekgc();
                        ekgc ekgcVar2 = new ekgc();
                        for (ejjq ejjqVar : ejjmVar.b) {
                            if (ejjqVar.h.isEmpty() || ejjqVar.h.contains(str)) {
                                z = ejjqVar.i.isEmpty() || !ejjqVar.i.contains(str);
                            }
                            Boolean.valueOf(z).getClass();
                            if (z) {
                                if (ejjqVar.g) {
                                    ekgcVar.b(Pattern.compile(ejjqVar.b), ejjqVar);
                                } else {
                                    ekgcVar2.b(ejjqVar.b, ejjqVar);
                                }
                            }
                        }
                        this.c = ekgcVar.a();
                        this.b = ekgcVar2.a();
                        inputStreamF.close();
                        bool = true;
                    } finally {
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.d = !bool.booleanValue();
        this.f = i;
        this.g = new Random();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List b(ezgi ezgiVar, Pattern pattern, ejjq ejjqVar) {
        int iA;
        String strReplaceAll;
        int i = ejjqVar.d;
        int iA2 = ejjp.a(i);
        if ((iA2 == 0 || iA2 != 5) && ((iA = ejjp.a(i)) == 0 || iA != 2)) {
            return ekgb.r(ezgiVar);
        }
        ezgg ezggVar = ezgiVar.e;
        if (ezggVar == null) {
            ezggVar = ezgg.b;
        }
        ezgf ezgfVar = (ezgf) ezggVar.toBuilder();
        ezal ezalVar = ezal.REWRITER;
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).g = ezalVar.a();
        ezan ezanVarB = ezan.b(ejjqVar.f);
        if (ezanVarB == null) {
            ezanVarB = ezan.UNKNOWN_SUGGESTION_TYPE;
        }
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).l = ezanVarB.a();
        ezgg ezggVar2 = (ezgg) ezgfVar.build();
        if (ejjqVar.g) {
            strReplaceAll = pattern.matcher((ezgiVar.c == 2 ? (ezgk) ezgiVar.d : ezgk.a).c).replaceAll(ejjqVar.c);
        } else {
            strReplaceAll = ejjqVar.c;
        }
        ezgi ezgiVar2 = ezgi.a;
        ezgh ezghVar = (ezgh) ezgiVar2.createBuilder(ezgiVar);
        ezghVar.copyOnWrite();
        ezgi ezgiVar3 = (ezgi) ezghVar.instance;
        ezggVar2.getClass();
        ezgiVar3.e = ezggVar2;
        ezgiVar3.b |= 1;
        ezghVar.copyOnWrite();
        ((ezgi) ezghVar.instance).f = ezaf.a(3);
        int i2 = ejjqVar.f;
        ezan ezanVarB2 = ezan.b(i2);
        if (ezanVarB2 == null) {
            ezanVarB2 = ezan.UNKNOWN_SUGGESTION_TYPE;
        }
        if (ezanVarB2 == ezan.GIF) {
            ezdb ezdbVar = (ezdb) ezdc.a.createBuilder();
            ezdbVar.copyOnWrite();
            ezdc ezdcVar = (ezdc) ezdbVar.instance;
            strReplaceAll.getClass();
            ezdcVar.b = strReplaceAll;
            ezghVar.copyOnWrite();
            ezgi ezgiVar4 = (ezgi) ezghVar.instance;
            ezdc ezdcVar2 = (ezdc) ezdbVar.build();
            ezdcVar2.getClass();
            ezgiVar4.d = ezdcVar2;
            ezgiVar4.c = 5;
        } else {
            ezan ezanVarB3 = ezan.b(i2);
            if (ezanVarB3 == null) {
                ezanVarB3 = ezan.UNKNOWN_SUGGESTION_TYPE;
            }
            if (ezanVarB3 == ezan.FULL_MESSAGE) {
                ezgj ezgjVar = (ezgj) ezgk.a.createBuilder();
                ezgjVar.copyOnWrite();
                ezgk ezgkVar = (ezgk) ezgjVar.instance;
                strReplaceAll.getClass();
                ezgkVar.c = strReplaceAll;
                ezghVar.copyOnWrite();
                ezgi ezgiVar5 = (ezgi) ezghVar.instance;
                ezgk ezgkVar2 = (ezgk) ezgjVar.build();
                ezgkVar2.getClass();
                ezgiVar5.d = ezgkVar2;
                ezgiVar5.c = 2;
            }
        }
        int iA3 = ejjp.a(ejjqVar.d);
        if (iA3 == 0 || iA3 != 2) {
            return ekgb.r((ezgi) ezghVar.build());
        }
        ezgh ezghVar2 = (ezgh) ezgiVar2.createBuilder(ezgiVar);
        ezghVar2.copyOnWrite();
        ((ezgi) ezghVar2.instance).f = ezaf.a(4);
        return ekgb.s((ezgi) ezghVar2.build(), (ezgi) ezghVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(float f) {
        return this.e < this.f && this.g.nextFloat() <= f;
    }
}
