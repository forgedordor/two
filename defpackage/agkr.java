package defpackage;

import j$.time.LocalDateTime;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agkr {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/nudge/birthday/provider/BirthdaySuggestionProviderFactory");
    public final fcsu a;
    private final fdjx c;
    private final cogw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agkr(fdjx fdjxVar, fcsu fcsuVar, cogw cogwVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        cogwVar.getClass();
        this.c = fdjxVar;
        this.a = fcsuVar;
        this.d = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094 A[LOOP:0: B:37:0x008e->B:39:0x0094, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        agkn agknVar;
        ejkl ejklVar;
        if (fcxyVar instanceof agkn) {
            agknVar = (agkn) fcxyVar;
            int i = agknVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agknVar.c = i - Integer.MIN_VALUE;
            } else {
                agknVar = new agkn(this, fcxyVar);
            }
        }
        Object objB = agknVar.a;
        Object obj = fcyl.a;
        int i2 = agknVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            agknVar.c = 1;
            objB = b(agknVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ejklVar = agknVar.d;
            fctl.b(objB);
            ezgw ezgwVar = (ezgw) objB;
            int i3 = ejklVar.b;
            int i4 = (i3 & 4) == 0 ? ejklVar.e : ezgwVar.c;
            int iMin = Math.min((i3 & 8) == 0 ? ejklVar.f : ezgwVar.d, i4);
            evtg<ezgu> evtgVar = ezgwVar.b;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
            for (ezgu ezguVar : evtgVar) {
                ezgy ezgyVar = ejor.a;
                arrayList.add(new ejor(new ejoq(ezguVar), LocalDateTime.MIN));
            }
            List listAo = fcva.ao(arrayList);
            cogw cogwVar = this.d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listAo) {
                if (((ejor) obj2).k) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listAo) {
                if (((ejor) obj3).j) {
                    arrayList3.add(obj3);
                }
            }
            return new agkm(cogwVar, arrayList2, arrayList3, i4, iMin);
        }
        fctl.b(objB);
        ejkl ejklVar2 = (ejkl) objB;
        if (ejklVar2 == null) {
            return null;
        }
        ejha ejhaVar = ejklVar2.d;
        if (ejhaVar == null) {
            ejhaVar = ejha.a;
        }
        ejhaVar.getClass();
        agknVar.d = ejklVar2;
        agknVar.c = 2;
        Object objC = c(ejhaVar, agknVar);
        if (objC != obj) {
            ejklVar = ejklVar2;
            objB = objC;
            ezgw ezgwVar2 = (ezgw) objB;
            int i32 = ejklVar.b;
            int i42 = (i32 & 4) == 0 ? ejklVar.e : ezgwVar2.c;
            int iMin2 = Math.min((i32 & 8) == 0 ? ejklVar.f : ezgwVar2.d, i42);
            evtg<ezgu> evtgVar2 = ezgwVar2.b;
            evtgVar2.getClass();
            ArrayList arrayList4 = new ArrayList(fcva.p(evtgVar2, 10));
            while (r11.hasNext()) {
            }
            List listAo2 = fcva.ao(arrayList4);
            cogw cogwVar2 = this.d;
            ArrayList arrayList22 = new ArrayList();
            while (r0.hasNext()) {
            }
            ArrayList arrayList32 = new ArrayList();
            while (r11.hasNext()) {
            }
            return new agkm(cogwVar2, arrayList22, arrayList32, i42, iMin2);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        agko agkoVar;
        Integer num;
        ejha ejhaVar;
        Integer num2;
        if (fcxyVar instanceof agko) {
            agkoVar = (agko) fcxyVar;
            int i = agkoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agkoVar.c = i - Integer.MIN_VALUE;
            } else {
                agkoVar = new agko(this, fcxyVar);
            }
        }
        Object obj = agkoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agkoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            Integer num3 = (Integer) tet.i.e();
            num = (Integer) tet.j.e();
            ekgb ekgbVarJ = cree.j((String) tet.h.e());
            if (ekgbVarJ.isEmpty()) {
                return null;
            }
            ejha ejhaVar2 = (ejha) ekgbVarJ.get(0);
            try {
                fcyh fcyhVarB = auus.b(((ejly) this.a.b()).c(ejhaVar2), this.c);
                agkoVar.d = num3;
                agkoVar.e = num;
                agkoVar.f = ejhaVar2;
                agkoVar.c = 1;
                Object objHJ = ((fdme) fcyhVarB).hJ(agkoVar);
                if (objHJ == fcylVar) {
                    return fcylVar;
                }
                num2 = num3;
                obj = objHJ;
                ejhaVar = ejhaVar2;
            } catch (FileNotFoundException e) {
                e = e;
                ejhaVar = ejhaVar2;
                ekrw ekrwVarI = b.i();
                ekrwVarI.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/nudge/birthday/provider/BirthdaySuggestionProviderFactory", "getBirthdaySuggestionProviderConfig", 109, "BirthdaySuggestionProviderFactory.kt")).t("Could not find TemporalSuggestionProviderConfig file: %s", ejhaVar);
                return null;
            } catch (IOException e2) {
                e = e2;
                ejhaVar = ejhaVar2;
                ekrw ekrwVarI2 = b.i();
                ekrwVarI2.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarI2).g(e).h("com/google/android/apps/messaging/nudge/birthday/provider/BirthdaySuggestionProviderFactory", "getBirthdaySuggestionProviderConfig", 115, "BirthdaySuggestionProviderFactory.kt")).t("Error reading TemporalSuggestionProviderConfig FileSpec: %s", ejhaVar);
                return null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ejhaVar = agkoVar.f;
            num = agkoVar.e;
            num2 = agkoVar.d;
            try {
                fctl.b(obj);
            } catch (FileNotFoundException e3) {
                e = e3;
                ekrw ekrwVarI3 = b.i();
                ekrwVarI3.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarI3).g(e).h("com/google/android/apps/messaging/nudge/birthday/provider/BirthdaySuggestionProviderFactory", "getBirthdaySuggestionProviderConfig", 109, "BirthdaySuggestionProviderFactory.kt")).t("Could not find TemporalSuggestionProviderConfig file: %s", ejhaVar);
                return null;
            } catch (IOException e4) {
                e = e4;
                ekrw ekrwVarI22 = b.i();
                ekrwVarI22.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarI22).g(e).h("com/google/android/apps/messaging/nudge/birthday/provider/BirthdaySuggestionProviderFactory", "getBirthdaySuggestionProviderConfig", 115, "BirthdaySuggestionProviderFactory.kt")).t("Error reading TemporalSuggestionProviderConfig FileSpec: %s", ejhaVar);
                return null;
            }
        }
        ejkl ejklVar = (ejkl) evsn.parseFrom(ejkl.a, (InputStream) obj, evrr.a());
        ejklVar.getClass();
        if (num2 == null || num2.intValue() != -1) {
            ejkk ejkkVar = (ejkk) ejklVar.toBuilder();
            num2.getClass();
            int iIntValue = num2.intValue();
            ejkkVar.copyOnWrite();
            ejkl ejklVar2 = (ejkl) ejkkVar.instance;
            ejklVar2.b |= 4;
            ejklVar2.e = iIntValue;
            evsn evsnVarBuild = ejkkVar.build();
            evsnVarBuild.getClass();
            ejklVar = (ejkl) evsnVarBuild;
        }
        if (num != null && num.intValue() == -1) {
            return ejklVar;
        }
        ejkk ejkkVar2 = (ejkk) ejklVar.toBuilder();
        num.getClass();
        int iIntValue2 = num.intValue();
        ejkkVar2.copyOnWrite();
        ejkl ejklVar3 = (ejkl) ejkkVar2.instance;
        ejklVar3.b |= 8;
        ejklVar3.f = iIntValue2;
        evsn evsnVarBuild2 = ejkkVar2.build();
        evsnVarBuild2.getClass();
        return (ejkl) evsnVarBuild2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ejha ejhaVar, fcxy fcxyVar) throws Throwable {
        agkp agkpVar;
        if (fcxyVar instanceof agkp) {
            agkpVar = (agkp) fcxyVar;
            int i = agkpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agkpVar.c = i - Integer.MIN_VALUE;
            } else {
                agkpVar = new agkp(this, fcxyVar);
            }
        }
        Object objA = agkpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agkpVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                if (fdbq.f(ejhaVar, ejha.a)) {
                    ezgw ezgwVar = ezgw.a;
                    ezgwVar.getClass();
                    return ezgwVar;
                }
                agkq agkqVar = new agkq(this, ejhaVar, null);
                agkpVar.c = 1;
                objA = fdjy.a(agkqVar, agkpVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            return (ezgw) objA;
        } catch (IOException unused) {
            ezgw ezgwVar2 = ezgw.a;
            ezgwVar2.getClass();
            return ezgwVar2;
        }
    }
}
