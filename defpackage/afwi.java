package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afwi implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afwu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afwi(fdpm fdpmVar, afwu afwuVar) {
        this.a = fdpmVar;
        this.b = afwuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afwh afwhVar;
        if (fcxyVar instanceof afwh) {
            afwhVar = (afwh) fcxyVar;
            int i = afwhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afwhVar.b = i - Integer.MIN_VALUE;
            } else {
                afwhVar = new afwh(this, fcxyVar);
            }
        }
        Object obj2 = afwhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afwhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = (String) obj;
            afwu afwuVar = this.b;
            Pattern patternCompile = null;
            if (str.length() != 0) {
                Locale localeC = craf.c(afwuVar.b);
                localeC.getClass();
                String lowerCase = str.toLowerCase(localeC);
                lowerCase.getClass();
                List listG = new fdgl("\\W+").g(lowerCase);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listG) {
                    if (((String) obj3).length() > 0) {
                        arrayList.add(obj3);
                    }
                }
                List listAo = fcva.ao(arrayList);
                if (!listAo.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    for (Object obj4 : listAo) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            fcva.m();
                        }
                        String str2 = (String) obj4;
                        if (i3 > 0) {
                            sb.append("|");
                        }
                        sb.append("(\\b\\Q");
                        sb.append(str2);
                        sb.append("\\E)");
                        i3 = i4;
                    }
                    patternCompile = Pattern.compile(sb.toString());
                }
            }
            afvq afvqVar = new afvq(str, patternCompile);
            afwhVar.b = 1;
            if (fdpmVar.fO(afvqVar, afwhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
