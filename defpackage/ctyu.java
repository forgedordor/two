package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctyu implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctzg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctyu(fdpm fdpmVar, ctzg ctzgVar) {
        this.a = fdpmVar;
        this.b = ctzgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctyt ctytVar;
        if (fcxyVar instanceof ctyt) {
            ctytVar = (ctyt) fcxyVar;
            int i = ctytVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctytVar.b = i - Integer.MIN_VALUE;
            } else {
                ctytVar = new ctyt(this, fcxyVar);
            }
        }
        Object obj2 = ctytVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctytVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = (String) obj;
            ctzg ctzgVar = this.b;
            Pattern patternCompile = null;
            if (str.length() != 0) {
                Locale localeC = craf.c(ctzgVar.b);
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
            cubm cubmVar = new cubm(str, patternCompile);
            ctytVar.b = 1;
            if (fdpmVar.fO(cubmVar, ctytVar) == fcylVar) {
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
