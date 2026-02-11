package defpackage;

import androidx.car.app.navigation.model.Maneuver;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import j$.time.DateTimeException;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwth implements cmyf {
    public static final cczi a = cdag.f(cdag.b, "p2p_share_recent_image_suggestion_expiration_age_millis", TimeUnit.MINUTES.toMillis(2));
    private final fcsu b;
    private final eygg c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final crma g;
    private final cogw h;
    private final fcsu i;
    private final cqce j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwth(@apnu fcsu fcsuVar, eygg eyggVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, crma crmaVar, cogw cogwVar, fcsu fcsuVar5) {
        fcsuVar.getClass();
        eyggVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        crmaVar.getClass();
        cogwVar.getClass();
        fcsuVar5.getClass();
        this.b = fcsuVar;
        this.c = eyggVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = crmaVar;
        this.h = cogwVar;
        this.i = fcsuVar5;
        this.j = cqce.g("Bugle", "SmartSuggestionRule");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean g() {
        return ((crlk) this.f.b()).d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h(SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData) {
        ezgi ezgiVar = smartSuggestionItemSuggestionData.c;
        if (ezgiVar.c == 19) {
            ezbn ezbnVar = (ezbn) ezgiVar.d;
            ezbnVar.getClass();
            ezpz ezpzVar = ezbnVar.d;
            if (ezpzVar == null) {
                ezpzVar = ezpz.a;
            }
            eyaz eyazVar = ezpzVar.c;
            if (eyazVar == null) {
                eyazVar = eyaz.a;
            }
            eyazVar.getClass();
            ezpz ezpzVar2 = ezbnVar.d;
            if (ezpzVar2 == null) {
                ezpzVar2 = ezpz.a;
            }
            eybm eybmVar = ezpzVar2.d;
            if (eybmVar == null) {
                eybmVar = eybm.a;
            }
            eybmVar.getClass();
            try {
                LocalDateTime localDateTimeOf = LocalDateTime.of(eyazVar.b, eyazVar.c + 1, eyazVar.d, eybmVar.b, eybmVar.c);
                if (((Boolean) ((cczi) cwtn.a.get()).e()).booleanValue() || ((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                    return true;
                }
                return localDateTimeOf.isAfter(this.h.f().atZone(ZoneId.systemDefault()).toLocalDateTime());
            } catch (DateTimeException unused) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmyf
    public final boolean a(SuggestionData suggestionData) {
        suggestionData.getClass();
        return suggestionData instanceof SmartSuggestionData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmyf
    public final Object b(SuggestionData suggestionData, cmxw cmxwVar, int i, fcxy fcxyVar) {
        if (suggestionData instanceof SmartSuggestionItemSuggestionData) {
            return f((SmartSuggestionItemSuggestionData) suggestionData, cmxwVar, i, fcxyVar);
        }
        this.j.n("Non smart suggestion passed to SmartSuggestionRule");
        throw new IllegalStateException("Non smart suggestion passed to SmartSuggestionRule");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cmxw cmxwVar, SmartSuggestionData smartSuggestionData, fcxy fcxyVar) throws Throwable {
        cwtd cwtdVar;
        if (fcxyVar instanceof cwtd) {
            cwtdVar = (cwtd) fcxyVar;
            int i = cwtdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwtdVar.c = i - Integer.MIN_VALUE;
            } else {
                cwtdVar = new cwtd(this, fcxyVar);
            }
        }
        Object objB = cwtdVar.a;
        Object obj = fcyl.a;
        int i2 = cwtdVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objB);
            if (((ascw) this.i.b()).a()) {
                cwtdVar.d = (SmartSuggestionItemSuggestionData) smartSuggestionData;
                cwtdVar.c = 1;
                objB = cmxwVar.b(cwtdVar);
                if (objB == obj) {
                    return obj;
                }
            }
            if (((crqx) this.c.b()).o() || !((crej) this.e.b()).f()) {
                z = false;
            } else {
                if (((crgr) this.d.b()).a(smartSuggestionData.o(), smartSuggestionData.u()) == null) {
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        smartSuggestionData = cwtdVar.d;
        fctl.b(objB);
        if (((Boolean) objB).booleanValue()) {
            if (((crqx) this.c.b()).o()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cmxw cmxwVar, SmartSuggestionData smartSuggestionData, fcxy fcxyVar) throws Throwable {
        cwtf cwtfVar;
        SmartSuggestionData smartSuggestionData2;
        if (fcxyVar instanceof cwtf) {
            cwtfVar = (cwtf) fcxyVar;
            int i = cwtfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwtfVar.d = i - Integer.MIN_VALUE;
            } else {
                cwtfVar = new cwtf(this, fcxyVar);
            }
        }
        Object objF = cwtfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cwtfVar.d;
        if (i2 == 0) {
            fctl.b(objF);
            if (!((crej) this.e.b()).i() || !this.g.q()) {
                return false;
            }
            cwtfVar.a = cmxwVar;
            cwtfVar.e = (SmartSuggestionItemSuggestionData) smartSuggestionData;
            cwtfVar.d = 1;
            objF = cmxwVar.f(cwtfVar);
            if (objF != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            smartSuggestionData2 = (SmartSuggestionData) cwtfVar.a;
            fctl.b(objF);
            if (!((Boolean) objF).booleanValue()) {
                cqbd cqbdVarA = this.j.a();
                cqbdVarA.I("Non-contact conversation, suppressing share recent photo suggestion");
                cqbdVarA.D("suggestion", smartSuggestionData2.toString());
                cqbdVarA.r();
                return false;
            }
            cogw cogwVar = this.h;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long epochMilli = cogwVar.f().toEpochMilli();
            Object objE = a.e();
            objE.getClass();
            return Boolean.valueOf(smartSuggestionData2.i() >= timeUnit.toSeconds(epochMilli - ((Number) objE).longValue()));
        }
        smartSuggestionData = cwtfVar.e;
        cmxwVar = (cmxw) cwtfVar.a;
        fctl.b(objF);
        if (((Boolean) objF).booleanValue()) {
            cqbd cqbdVarA2 = this.j.a();
            cqbdVarA2.I("Possible short code conversation, suppressing share recent photo suggestion");
            cqbdVarA2.D("suggestion", smartSuggestionData.toString());
            cqbdVarA2.r();
            return false;
        }
        cwtfVar.a = smartSuggestionData;
        cwtfVar.e = null;
        cwtfVar.d = 2;
        objF = cmxwVar.e(cwtfVar);
        if (objF != fcylVar) {
            smartSuggestionData2 = smartSuggestionData;
            if (!((Boolean) objF).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cmxw cmxwVar, fcxy fcxyVar) throws Throwable {
        cwtg cwtgVar;
        cmxw cmxwVar2;
        if (fcxyVar instanceof cwtg) {
            cwtgVar = (cwtg) fcxyVar;
            int i = cwtgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwtgVar.d = i - Integer.MIN_VALUE;
            } else {
                cwtgVar = new cwtg(this, fcxyVar);
            }
        }
        Object objD = cwtgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cwtgVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            cwtgVar.a = cmxwVar;
            cwtgVar.d = 1;
            objD = cmxwVar.d(cwtgVar);
            cmxwVar2 = cmxwVar;
            if (objD != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        Object obj = cwtgVar.a;
        fctl.b(objD);
        cmxwVar2 = obj;
        if (((Boolean) objD).booleanValue()) {
            return false;
        }
        if (!((crej) this.e.b()).e()) {
            this.j.q("Duo suggestions not enabled");
            return false;
        }
        cwtgVar.a = null;
        cwtgVar.d = 2;
        Object objH = cmxwVar2.h(cwtgVar);
        return objH == fcylVar ? fcylVar : objH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v76, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v77, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v28, resolved type: java.lang.Object */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013d, code lost:
    
        if (r13 != r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ae, code lost:
    
        if (r12 < r9.h.f().toEpochMilli()) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ef A[PHI: r6
      0x02ef: PHI (r6v3 boolean) = 
      (r6v0 boolean)
      (r6v4 boolean)
      (r6v5 boolean)
      (r6v6 boolean)
      (r6v9 boolean)
      (r6v10 boolean)
      (r6v11 boolean)
      (r6v0 boolean)
      (r6v0 boolean)
      (r6v0 boolean)
      (r6v0 boolean)
      (r6v12 boolean)
      (r6v13 boolean)
     binds: [B:95:0x01c5, B:142:0x02ee, B:141:0x02e9, B:140:0x02dc, B:130:0x0298, B:128:0x0284, B:125:0x0268, B:123:0x0264, B:116:0x0246, B:107:0x0220, B:102:0x0204, B:98:0x01d8, B:97:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData, cmxw cmxwVar, int i, fcxy fcxyVar) throws Throwable {
        cwte cwteVar;
        cmxw cmxwVar2;
        SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData2;
        cmxw cmxwVar3;
        cmxw cmxwVar4;
        ezgg ezggVar;
        Object objValueOf;
        cmxw cmxwVar5;
        if (fcxyVar instanceof cwte) {
            cwteVar = (cwte) fcxyVar;
            int i2 = cwteVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cwteVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cwteVar = new cwte(this, fcxyVar);
            }
        }
        Object objC = cwteVar.b;
        Object obj = fcyl.a;
        int i3 = cwteVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            if (!((crlk) this.f.b()).b()) {
                this.j.m("Skipping smart suggestion (feature disabled)");
                return false;
            }
            if (((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                if ((i == 2) == (!bbfa.a.contains(smartSuggestionItemSuggestionData.l()))) {
                    return false;
                }
            }
            cwteVar.e = smartSuggestionItemSuggestionData;
            cwteVar.a = cmxwVar;
            cwteVar.d = 1;
            objC = cmxwVar.c(cwteVar);
            cmxwVar2 = cmxwVar;
            if (objC != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                Object obj2 = cwteVar.a;
                smartSuggestionItemSuggestionData2 = cwteVar.e;
                fctl.b(objC);
                cmxwVar3 = obj2;
                if (!((Boolean) objC).booleanValue()) {
                    this.j.m("Skipping Smart suggestion (other participant is spam)");
                    return false;
                }
                cmxwVar4 = cmxwVar3;
                if (bbfa.b.contains(bbfa.b(smartSuggestionItemSuggestionData2))) {
                    ezggVar = smartSuggestionItemSuggestionData2.c.e;
                    if (ezggVar == null) {
                    }
                    if (new evsz(ezggVar.h, ezgg.a).contains(ezar.SUGGESTION_TAG_BIRTHDAY)) {
                    }
                    cwteVar.e = null;
                    cwteVar.a = null;
                    cwteVar.d = 4;
                    switch (smartSuggestionItemSuggestionData2.l().ordinal()) {
                    }
                    if (objValueOf != obj) {
                    }
                } else {
                    cwteVar.e = smartSuggestionItemSuggestionData2;
                    cwteVar.a = cmxwVar3;
                    cwteVar.d = 3;
                    objC = cmxwVar3.f(cwteVar);
                    cmxwVar5 = cmxwVar3;
                }
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            Object obj3 = cwteVar.a;
            smartSuggestionItemSuggestionData2 = cwteVar.e;
            fctl.b(objC);
            cmxwVar5 = obj3;
            cmxwVar4 = cmxwVar5;
            if (((Boolean) objC).booleanValue()) {
                cqbd cqbdVarA = this.j.a();
                cqbdVarA.I("Possible short code conversation, suppressing non OTP/Scripted Reply suggestions");
                cqbdVarA.D("suggestion", smartSuggestionItemSuggestionData2.toString());
                cqbdVarA.r();
                return false;
            }
            ezggVar = smartSuggestionItemSuggestionData2.c.e;
            if (ezggVar == null) {
                ezggVar = ezgg.b;
            }
            if (new evsz(ezggVar.h, ezgg.a).contains(ezar.SUGGESTION_TAG_BIRTHDAY)) {
                if (((Boolean) ((cczi) tet.b.get()).e()).booleanValue()) {
                    ezgg ezggVar2 = smartSuggestionItemSuggestionData2.c.e;
                    if (ezggVar2 == null) {
                        ezggVar2 = ezgg.b;
                    }
                    long j = ezggVar2.p;
                    if (j > 0) {
                    }
                }
                return false;
            }
            cwteVar.e = null;
            cwteVar.a = null;
            cwteVar.d = 4;
            switch (smartSuggestionItemSuggestionData2.l().ordinal()) {
                case 0:
                case 4:
                case 7:
                case 8:
                case 10:
                case 14:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 31:
                case 32:
                case 33:
                case 35:
                case 38:
                case 40:
                default:
                    zG = false;
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 1:
                case 2:
                case 16:
                    zG = g();
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 3:
                    zG = ((crej) this.e.b()).h();
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 5:
                    if (!((crej) this.e.b()).g() || !((Boolean) ccze.c.e()).booleanValue()) {
                        zG = false;
                    } else if (((ascw) this.i.b()).a()) {
                        objValueOf = cmxwVar4.b(cwteVar);
                        break;
                    }
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 6:
                    zG = ((crej) this.e.b()).l(ezan.CONTACT);
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 9:
                    objValueOf = d(cmxwVar4, smartSuggestionItemSuggestionData2, cwteVar);
                    break;
                case 11:
                    zG = ((crej) this.e.b()).l(ezan.REMINDER);
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 12:
                    objValueOf = c(cmxwVar4, smartSuggestionItemSuggestionData2, cwteVar);
                    break;
                case 13:
                    objValueOf = e(cmxwVar4, cwteVar);
                    break;
                case 15:
                    zG = ((crej) this.e.b()).l(ezan.SCRIPTED_REPLY);
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 22:
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 23:
                    if (!((crej) this.e.b()).d() || smartSuggestionItemSuggestionData2.x() == ezaj.CONSUMED || !h(smartSuggestionItemSuggestionData2)) {
                    }
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 30:
                    if (!((crej) this.e.b()).k() || smartSuggestionItemSuggestionData2.x() == ezaj.CONSUMED || smartSuggestionItemSuggestionData2.b.b || smartSuggestionItemSuggestionData2.c.c != 26) {
                    }
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 34:
                    if (!((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() || !g()) {
                    }
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 36:
                    if (!((Boolean) this.b.b()).booleanValue() || !((crej) this.e.b()).l(ezan.SELFIE_GIF)) {
                    }
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case 37:
                    zG = ((crej) this.e.b()).l(ezan.CREATE_PHOTOMOJI);
                    objValueOf = Boolean.valueOf(zG);
                    break;
                case Maneuver.TYPE_DESTINATION /* 39 */:
                    zG = ((crej) this.e.b()).j();
                    objValueOf = Boolean.valueOf(zG);
                    break;
            }
            return objValueOf != obj ? obj : objValueOf;
        }
        Object obj4 = cwteVar.a;
        smartSuggestionItemSuggestionData = cwteVar.e;
        fctl.b(objC);
        cmxwVar2 = obj4;
        if (!((Boolean) objC).booleanValue()) {
            if (!bbfa.c.contains(bbfa.b(smartSuggestionItemSuggestionData))) {
                return false;
            }
        }
        if (cmxwVar2.a().b().isPresent()) {
            return Boolean.valueOf(smartSuggestionItemSuggestionData.c.c == 18);
        }
        cmxwVar2.j();
        if (bbfa.a(bbfa.b(smartSuggestionItemSuggestionData)) == ezan.CATEGORY_ACTION && !((crqx) this.c.b()).m()) {
            return false;
        }
        cwteVar.e = smartSuggestionItemSuggestionData;
        cwteVar.a = cmxwVar2;
        cwteVar.d = 2;
        objC = cmxwVar2.g(cwteVar);
        if (objC != obj) {
            cmxw cmxwVar6 = cmxwVar2;
            smartSuggestionItemSuggestionData2 = smartSuggestionItemSuggestionData;
            cmxwVar3 = cmxwVar6;
            if (!((Boolean) objC).booleanValue()) {
            }
        }
    }
}
