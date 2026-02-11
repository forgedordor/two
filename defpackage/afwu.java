package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.multishare.chip.ChipData;
import com.google.android.apps.messaging.multishare.chip.ChipId;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afwu implements afvu {
    public static final cqce a = cqce.g("BugleMultiShare", "SuggestionsAdapterImpl");
    public final Context b;
    public final fcsu c;
    public final fcsu d;
    public final afuc e;
    public final afmz f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final envd j;
    public final asgv k;
    public final fcsu l;
    public final afvt m;
    private final fdjx n;
    private final ajoy o;
    private final fcsu p;
    private final fdvc q;
    private final fdvc r;
    private final fdvc s;
    private final fdvc t;
    private final fdvc u;
    private final fdvc v;

    /* JADX DEBUG: Class process forced to load method for inline: fdur.a(long, int):fdus */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afwu(fdjx fdjxVar, Context context, fcsu fcsuVar, fcsu fcsuVar2, afuc afucVar, ajoy ajoyVar, afmz afmzVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, envd envdVar, asgv asgvVar, fcsu fcsuVar7) {
        fdjxVar.getClass();
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        afucVar.getClass();
        ajoyVar.getClass();
        afmzVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        envdVar.getClass();
        fcsuVar7.getClass();
        this.n = fdjxVar;
        this.b = context;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = afucVar;
        this.o = ajoyVar;
        this.f = afmzVar;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.p = fcsuVar6;
        this.j = envdVar;
        this.k = asgvVar;
        this.l = fcsuVar7;
        afvt afvtVar = new afvt(null);
        this.m = afvtVar;
        fdvc fdvcVarB = fdtg.b(new afwj(afucVar.b(), this), fdjxVar, fdur.a(0L, 3), new afvq(null));
        this.q = fdvcVarB;
        fdvc fdvcVarB2 = fdtg.b(new fdua(new afwm(fdvcVarB, this), afmzVar.b(), new afwd(this)), fdjxVar, fdur.a(0L, 3), afvtVar);
        this.r = fdvcVarB2;
        fdua fduaVar = new fdua(new afwp(fdvcVarB, this), afmzVar.b(), new afwt(this, null));
        fdus fdusVarA = fdur.a(0L, 3);
        fcvo fcvoVar = fcvo.a;
        fdvc fdvcVarB3 = fdtg.b(fduaVar, fdjxVar, fdusVarA, fcvoVar);
        this.s = fdvcVarB3;
        fdvc fdvcVarB4 = fdtg.b(new fdua(new afws(fdvcVarB, this), afmzVar.b(), new afwb(this, null)), fdjxVar, fdur.a(0L, 3), fcvoVar);
        this.t = fdvcVarB4;
        fdvc fdvcVarA = ((afvf) fcsuVar6.b()).a();
        this.u = fdvcVarA;
        this.v = fdtg.b(fdud.b(fdvcVarB2, fdvcVarB3, fdvcVarB4, fdvcVarA, new afwc(this)), fdjxVar, fdur.a(0L, 3), afvtVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afvu
    public final fdvc a() {
        return this.v;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final afvo b(final ajpq ajpqVar, final String str, final afmy afmyVar, final Pattern pattern) {
        return new afvo(str, new fdae() { // from class: afwa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                final afwu afwuVar = this;
                final ajpq ajpqVar2 = ajpqVar;
                String strC = ajpqVar2.c();
                dkri dkriVarD = uds.d((uds) afwuVar.i.b(), ajpqVar2);
                afmy afmyVar2 = afmyVar;
                String strE = ajpqVar2.e();
                String strD = ajpqVar2.d();
                boolean zF = afmyVar2.f(ajpqVar2.b());
                Pattern pattern2 = pattern;
                List listF = afwuVar.f(pattern2, ajpqVar2.e(), 1, 0);
                String strConcat = strC.concat(" ");
                return new afvc(str, new djys(dkriVarD, strE, strConcat.concat(strD), zF, fcva.ah(listF, afwuVar.f(pattern2, ajpqVar2.d(), 2, strConcat.length())), new fdae() { // from class: afvw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        afwu afwuVar2 = afwuVar;
                        afxx.d((afxx) afwuVar2.h.b(), 6, 0, 0, 6);
                        ajpq ajpqVar3 = ajpqVar2;
                        ajpqVar3.getClass();
                        afwuVar2.f.c(new ChipData(new ChipId.Identity(ajpqVar3.b()), ajpqVar3.e(), ajpqVar3.g(), ajpqVar3.a(), false, 16, null));
                        afwuVar2.e.c();
                        return fctx.a;
                    }
                }, new djyo(afwuVar.k.a())));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        afwe afweVar;
        if (fcxyVar instanceof afwe) {
            afweVar = (afwe) fcxyVar;
            int i = afweVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afweVar.c = i - Integer.MIN_VALUE;
            } else {
                afweVar = new afwe(this, fcxyVar);
            }
        }
        Object objC = afweVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afweVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (str.length() == 0) {
                return new afvb(null);
            }
            cqbd cqbdVarA = a.a();
            cqbdVarA.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
            cqbdVarA.I("searching corp contacts");
            cqbdVarA.r();
            eiju eijuVarA = this.o.b().a(str);
            eijuVarA.getClass();
            afweVar.d = str;
            afweVar.e = pattern;
            afweVar.c = 1;
            objC = fdxs.c(eijuVarA, afweVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pattern = afweVar.e;
            str = afweVar.d;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        cqbd cqbdVarA2 = a.a();
        cqbdVarA2.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
        cqbdVarA2.I("finished searching corp contacts");
        cqbdVarA2.r();
        ekgbVar.getClass();
        return new afvb(str, ekgbVar, pattern);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        afwf afwfVar;
        dzub dzubVarD;
        Object objC;
        if (fcxyVar instanceof afwf) {
            afwfVar = (afwf) fcxyVar;
            int i = afwfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afwfVar.c = i - Integer.MIN_VALUE;
            } else {
                afwfVar = new afwf(this, fcxyVar);
            }
        }
        Object obj = afwfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afwfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (str.length() == 0) {
                return new afvp(null);
            }
            cqbd cqbdVarA = a.a();
            cqbdVarA.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
            cqbdVarA.I("searching personal contacts");
            cqbdVarA.r();
            dzubVarD = ((dzuc) this.g.b()).d();
            eiju eijuVarB = this.o.b().b(str);
            eijuVarB.getClass();
            afwfVar.d = str;
            afwfVar.e = pattern;
            afwfVar.f = dzubVarD;
            afwfVar.c = 1;
            objC = fdxs.c(eijuVarB, afwfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzub dzubVar = afwfVar.f;
            pattern = afwfVar.e;
            String str2 = afwfVar.d;
            fctl.b(obj);
            dzubVarD = dzubVar;
            str = str2;
            objC = obj;
        }
        ekgb ekgbVar = (ekgb) objC;
        cqbd cqbdVarA2 = a.a();
        cqbdVarA2.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
        cqbdVarA2.I("finished searching personal contacts");
        cqbdVarA2.r();
        ekgbVar.getClass();
        return new afvp(str, ekgbVar, pattern, dzubVarD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        afwg afwgVar;
        if (fcxyVar instanceof afwg) {
            afwgVar = (afwg) fcxyVar;
            int i = afwgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afwgVar.c = i - Integer.MIN_VALUE;
            } else {
                afwgVar = new afwg(this, fcxyVar);
            }
        }
        Object objC = afwgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afwgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (str.length() == 0) {
                return new afvb(null);
            }
            cqbd cqbdVarA = a.a();
            cqbdVarA.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
            cqbdVarA.I("searching work contacts");
            cqbdVarA.r();
            eiju eijuVarC = this.o.b().c(str);
            eijuVarC.getClass();
            afwgVar.d = str;
            afwgVar.e = pattern;
            afwgVar.c = 1;
            objC = fdxs.c(eijuVarC, afwgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pattern = afwgVar.e;
            str = afwgVar.d;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        cqbd cqbdVarA2 = a.a();
        cqbdVarA2.M(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_QUERY, str);
        cqbdVarA2.I("finished searching work contacts");
        cqbdVarA2.r();
        ekgbVar.getClass();
        return new afvb(str, ekgbVar, pattern);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List f(Pattern pattern, String str, int i, int i2) {
        if (pattern == null) {
            return fcvo.a;
        }
        Locale localeC = craf.c(this.b);
        localeC.getClass();
        String lowerCase = str.toLowerCase(localeC);
        lowerCase.getClass();
        Matcher matcher = pattern.matcher(lowerCase);
        matcher.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (matcher.find(i3)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            arrayList.add(new djwf(2, i, iStart + i2, iEnd + i2));
            i3 = iEnd;
        }
        if (i == 2) {
            arrayList.add(new djwf(3, 2, i2, str.length() + i2));
        }
        return arrayList;
    }
}
