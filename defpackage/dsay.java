package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsay implements dsah {
    private static final eksp a = eksp.c("GnpSdk");
    private final dxgg b;
    private final String c;
    private final Context d;
    private final eygg e;
    private final dxgy f;
    private final ejwi g;
    private final fcsu h;
    private final eygg i;
    private final eygg j;
    private final dxpd k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsay(dxgg dxggVar, String str, Context context, eygg eyggVar, dxgy dxgyVar, ejwi ejwiVar, fcsu fcsuVar, eygg eyggVar2, eygg eyggVar3, dxpd dxpdVar) {
        dxggVar.getClass();
        str.getClass();
        context.getClass();
        eyggVar.getClass();
        fcsuVar.getClass();
        eyggVar2.getClass();
        eyggVar3.getClass();
        this.b = dxggVar;
        this.c = str;
        this.d = context;
        this.e = eyggVar;
        this.f = dxgyVar;
        this.g = ejwiVar;
        this.h = fcsuVar;
        this.i = eyggVar2;
        this.j = eyggVar3;
        this.k = dxpdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final etjo s(dsbi dsbiVar) {
        etju etjuVarA = etjt.a((etiu) etjo.c.createBuilder());
        etht ethtVar = dsbiVar.c().c;
        if (ethtVar == null) {
            ethtVar = etht.a;
        }
        ethtVar.getClass();
        etiu etiuVar = etjuVarA.a;
        int i = ethtVar.b;
        etiuVar.copyOnWrite();
        etjo etjoVar = (etjo) etiuVar.instance;
        etjoVar.d |= 1;
        etjoVar.f = i;
        DesugarCollections.unmodifiableList(etjoVar.e).getClass();
        evsx evsxVar = ethtVar.c;
        evsxVar.getClass();
        etiuVar.copyOnWrite();
        etjo etjoVar2 = (etjo) etiuVar.instance;
        evsx evsxVar2 = etjoVar2.e;
        if (!evsxVar2.c()) {
            etjoVar2.e = evsn.mutableCopy(evsxVar2);
        }
        evpz.addAll(evsxVar, etjoVar2.e);
        etgf etgfVar = dsbiVar.c().h;
        if (etgfVar == null) {
            etgfVar = etgf.a;
        }
        String str = etgfVar.c == 4 ? (String) etgfVar.d : "";
        str.getClass();
        if (str.length() > 0) {
            etiuVar.copyOnWrite();
            etjo etjoVar3 = (etjo) etiuVar.instance;
            etjoVar3.d |= 8192;
            etjoVar3.r = str;
        }
        evhv evhvVarD = dsbiVar.d();
        if (evhvVarD != null && evhvVarD.e != 0) {
            String str2 = evhvVarD.c;
            str2.getClass();
            etiuVar.copyOnWrite();
            etjo etjoVar4 = (etjo) etiuVar.instance;
            etjoVar4.d |= 16;
            etjoVar4.h = str2;
            long j = evhvVarD.e;
            etiuVar.copyOnWrite();
            etjo etjoVar5 = (etjo) etiuVar.instance;
            etjoVar5.d |= 32;
            etjoVar5.i = j;
            int iX = x();
            etiuVar.copyOnWrite();
            etjo etjoVar6 = (etjo) etiuVar.instance;
            etjoVar6.v = iX - 1;
            etjoVar6.d |= 262144;
            evqs evqsVar = evhvVarD.f;
            evqsVar.getClass();
            etiuVar.copyOnWrite();
            etjo etjoVar7 = (etjo) etiuVar.instance;
            etjoVar7.d |= 4;
            etjoVar7.g = evqsVar;
        }
        String str3 = ((dxgw) this.f).a;
        if (str3.length() != 0) {
            etjuVarA.b(str3);
        }
        etjuVarA.e(t(dsbiVar));
        return etjuVarA.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eveg t(dsbi dsbiVar) {
        return u(dsbiVar.e(), dsbiVar.f());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [dxnh, java.lang.Object] */
    private final eveg u(String str, String str2) {
        boolean z = false;
        if (str != null && str.length() != 0 && (fbdm.a.get().a() || str2 == null || str2.length() == 0)) {
            z = true;
        }
        evef evefVar = (evef) eveg.a.createBuilder();
        evefVar.getClass();
        eveh.d(evefVar);
        dxft dxftVarB = ((ejwt) this.g).a.b(z);
        if (dxftVarB instanceof dxfo) {
            ((eksl) ((eksl) a.j()).g(((dxfo) dxftVarB).a())).q("Failed creating the delivery address log for this event, leaving it empty");
        }
        if (dxftVarB instanceof dxfx) {
            eveh.b((evcx) ((dxfx) dxftVarB).a, evefVar);
        }
        if (str2 != null) {
            eveh.c(str2, evefVar);
        }
        return eveh.a(evefVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v(dsbi dsbiVar, etim etimVar, etin etinVar) {
        w(dsbiVar.e(), etimVar, etinVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void w(String str, etim etimVar, etin etinVar) {
        Context context = this.d;
        String strA = dsbe.a(context);
        if (strA == null) {
            strA = "";
        }
        etjq etjqVarA = etjp.a((etil) etinVar.toBuilder());
        etil etilVar = etjqVarA.a;
        etilVar.copyOnWrite();
        etin etinVar2 = (etin) etilVar.instance;
        etinVar2.b |= 1;
        String str2 = this.c;
        etinVar2.c = str2;
        etilVar.copyOnWrite();
        etin etinVar3 = (etin) etilVar.instance;
        etinVar3.b |= 4;
        etinVar3.d = 757365213;
        etilVar.copyOnWrite();
        etin etinVar4 = (etin) etilVar.instance;
        etinVar4.b |= 8;
        etinVar4.e = strA;
        etin etinVarA = etjqVarA.a();
        int i = 0;
        ((ecoe) ((dxtx) this.e.b()).r.get()).a(str2, dxuz.a(str), etimVar.name());
        dbyk dbykVarK = ((dbyl) this.b.a(str)).k(etinVarA, dqnz.b(context, new etjr()));
        dbykVarK.j(etimVar.bQ);
        dbykVarK.c();
        eksp ekspVar = a;
        ekspVar.o().D("Logged %s for %s", etimVar, str);
        ekspVar.getClass();
        ekspVar.o().t("Dumping proto %s", etinVarA);
        String strA2 = dxgh.a(etinVarA);
        int iCeil = (int) Math.ceil(strA2.length() / 3500.0d);
        while (i < iCeil) {
            int i2 = i * 3500;
            i++;
            String strSubstring = strA2.substring(i2, Math.min(i * 3500, strA2.length()));
            strSubstring.getClass();
            ekspVar.o().I("(%d/%d) %s", Integer.valueOf(i), Integer.valueOf(iCeil), strSubstring);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int x() {
        int iOrdinal = ((dxlf) this.h.b()).ordinal();
        if (iOrdinal == 0) {
            return 4;
        }
        if (iOrdinal == 1) {
            return 2;
        }
        if (iOrdinal == 2) {
            return 5;
        }
        if (iOrdinal == 3) {
            return 3;
        }
        if (iOrdinal == 4) {
            return 6;
        }
        if (iOrdinal == 5) {
            return 7;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void a(dsbi dsbiVar, boolean z, etgd etgdVar) {
        etgdVar.getClass();
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etio etioVar = (etio) etip.a.createBuilder();
        etioVar.getClass();
        int iX = x();
        etioVar.copyOnWrite();
        etip etipVar = (etip) etioVar.instance;
        etipVar.e = iX - 1;
        etipVar.b |= 8;
        etiq etiqVar = (etiq) etir.a.createBuilder();
        etiqVar.getClass();
        etjs.b(z ? etgb.ANDROID_PERMISSION_STATE_AUTHORIZED : etgb.ANDROID_PERMISSION_STATE_DENIED, etiqVar);
        etjs.c(etgdVar, etiqVar);
        etir etirVarA = etjs.a(etiqVar);
        etioVar.copyOnWrite();
        etip etipVar2 = (etip) etioVar.instance;
        etipVar2.c = etirVarA;
        etipVar2.b |= 2;
        evhv evhvVarD = dsbiVar.d();
        if (evhvVarD != null) {
            String str = evhvVarD.c;
            str.getClass();
            etioVar.copyOnWrite();
            etip etipVar3 = (etip) etioVar.instance;
            etipVar3.b |= 64;
            etipVar3.h = str;
            long j = evhvVarD.e;
            etioVar.copyOnWrite();
            etip etipVar4 = (etip) etioVar.instance;
            etipVar4.b |= 4;
            etipVar4.d = j;
            evqs evqsVar = evhvVarD.f;
            evqsVar.getClass();
            etioVar.copyOnWrite();
            etip etipVar5 = (etip) etioVar.instance;
            etipVar5.b |= 128;
            etipVar5.i = evqsVar;
        }
        String str2 = ((dxgw) this.f).a;
        if (str2.length() != 0) {
            etioVar.copyOnWrite();
            etip etipVar6 = (etip) etioVar.instance;
            etipVar6.b |= 32;
            etipVar6.g = str2;
        }
        eveg evegVarT = t(dsbiVar);
        etioVar.copyOnWrite();
        etip etipVar7 = (etip) etioVar.instance;
        etipVar7.f = evegVarT;
        etipVar7.b |= 16;
        evsn evsnVarBuild = etioVar.build();
        evsnVarBuild.getClass();
        etil etilVar = etjqVarA.a;
        etilVar.copyOnWrite();
        etin etinVar = (etin) etilVar.instance;
        etinVar.g = (etip) evsnVarBuild;
        etinVar.b |= 16777216;
        v(dsbiVar, z ? etim.USER_AUTHORIZED_PERMISSION : etim.USER_DENIED_PERMISSION, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void b(Map map, List list, String str) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etij etijVar = (etij) etik.a.createBuilder();
        etijVar.getClass();
        DesugarCollections.unmodifiableList(((etik) etijVar.instance).c).getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            etiq etiqVar = (etiq) etir.a.createBuilder();
            etiqVar.getClass();
            etjs.c((etgd) entry.getKey(), etiqVar);
            etjs.b((etgb) entry.getValue(), etiqVar);
            arrayList.add(etjs.a(etiqVar));
        }
        etijVar.copyOnWrite();
        etik etikVar = (etik) etijVar.instance;
        evtg evtgVar = etikVar.c;
        if (!evtgVar.c()) {
            etikVar.c = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(arrayList, etikVar.c);
        if (str.length() > 0) {
            etijVar.copyOnWrite();
            etik etikVar2 = (etik) etijVar.instance;
            etikVar2.b |= 16;
            etikVar2.d = str;
        }
        evsn evsnVarBuild = etijVar.build();
        evsnVarBuild.getClass();
        etil etilVar = etjqVarA.a;
        etilVar.copyOnWrite();
        etin etinVar = (etin) etilVar.instance;
        etinVar.f = (etik) evsnVarBuild;
        etinVar.b |= 512;
        etin etinVarA = etjqVarA.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w((String) it.next(), etim.PERIODIC_APPLICATION_STATE, etinVarA);
        }
        w(null, etim.PERIODIC_APPLICATION_STATE, etinVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void c(dsbi dsbiVar, List list) {
        etiw etiwVar;
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etiu etiuVar = etjuVarA.a;
        new evsz(((etjo) etiuVar.instance).n, etjo.b);
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dsdz dsdzVar = (dsdz) it.next();
            dsdzVar.getClass();
            switch (dsdzVar) {
                case UNKNOWN:
                    etiwVar = etiw.CONDITION_UNKNOWN;
                    break;
                case BATTERY:
                    etiwVar = etiw.CONDITION_BATTERY;
                    break;
                case INSTALLED_APPS:
                    etiwVar = etiw.CONDITION_INSTALLED_APP;
                    break;
                case NETWORK:
                    etiwVar = etiw.CONDITION_NETWORK;
                    break;
                case LANGUAGE:
                    etiwVar = etiw.CONDITION_LOCALE;
                    break;
                case TIME_CONSTRAINT:
                    etiwVar = etiw.CONDITION_TIME_CONSTRAINT;
                    break;
                case DISPLAY_WITHOUT_NEW_SYNC:
                    etiwVar = etiw.CONDITION_SYNC_REQUIRED;
                    break;
                case VALID_INTENT:
                    etiwVar = etiw.CONDITION_VALID_INTENT;
                    break;
                case DASHER_FILTER:
                    etiwVar = etiw.CONDITION_DASHER;
                    break;
                case MINOR_FILTER:
                    etiwVar = etiw.CONDITION_MINOR;
                    break;
                default:
                    throw new fctg();
            }
            arrayList.add(etiwVar);
        }
        etiuVar.copyOnWrite();
        etjo etjoVar = (etjo) etiuVar.instance;
        evsx evsxVar = etjoVar.n;
        if (!evsxVar.c()) {
            etjoVar.n = evsn.mutableCopy(evsxVar);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            etjoVar.n.h(((etiw) it2.next()).o);
        }
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_CONDITIONS_EVALUATED, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void d(dsbi dsbiVar) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etjqVarA.b(s(dsbiVar));
        v(dsbiVar, etim.PROMO_EXPIRED, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void e(dsbi dsbiVar, evok evokVar) {
        dsbiVar.getClass();
        evokVar.getClass();
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        Object objFM = dsao.a.fM(evokVar);
        if (objFM == null) {
            throw new IllegalStateException("Required value was null.");
        }
        etjuVarA.d((etjg) objFM);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_NOT_SHOWN, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void f(dsbi dsbiVar, dsbj dsbjVar) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        dsak dsakVar = dsao.d;
        evoc evocVarC = dsbjVar.c();
        if (evocVarC == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object objFM = dsakVar.fM(evocVarC);
        if (objFM == null) {
            throw new IllegalStateException("Required value was null.");
        }
        etjuVarA.c((etjd) objFM);
        etjuVarA.d(etjg.PROMO_NOT_SHOWN_CONTROL_GROUP);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_NOT_SHOWN, etjqVarA.a());
        ((dxtx) this.e.b()).g(this.c, "CONTROL_NOT_SEEN");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void g(dsbi dsbiVar) {
        dsbiVar.getClass();
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etjqVarA.b(s(dsbiVar));
        v(dsbiVar, etim.PROMO_NOT_SHOWN_DEVICE_CAPPED, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void h(dsbi dsbiVar, dsoo dsooVar) {
        etjg etjgVar;
        dsooVar.getClass();
        if (dsoo.SUCCESS == dsooVar) {
            return;
        }
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        switch (dsooVar.ordinal()) {
            case 1:
                etjgVar = etjg.PROMO_NOT_SHOWN_RENDERER_INTERNAL_ERROR;
                break;
            case 2:
                etjgVar = etjg.PROMO_NOT_SHOWN_INTERNAL_ERROR;
                break;
            case 3:
                etjgVar = etjg.PROMO_NOT_SHOWN_UNSUPPORTED_PROMO_UI;
                break;
            case 4:
                etjgVar = etjg.PROMO_NOT_SHOWN_UNSUPPORTED_CUSTOM_UI_TYPE;
                break;
            case 5:
                etjgVar = etjg.PROMO_NOT_SHOWN_THEME_NOT_FOUND;
                break;
            case 6:
                etjgVar = etjg.PROMO_NOT_SHOWN_APPLICATION_IN_BACKGROUND;
                break;
            case 7:
                etjgVar = etjg.PROMO_NOT_SHOWN_VIEW_NOT_IN_SCREEN;
                break;
            case 8:
                etjgVar = etjg.PROMO_NOT_SHOWN_VIEW_MOSTLY_HIDDEN;
                break;
            case 9:
                etjgVar = etjg.PROMO_NOT_SHOWN_MISSING_ASSETS;
                break;
            case 10:
                etjgVar = etjg.PROMO_NOT_SHOWN_INVALID_PROMOTION;
                break;
            case 11:
                etjgVar = etjg.PROMO_NOT_SHOWN_INVALID_CUSTOM_UI_PROTO;
                break;
            case 12:
                etjgVar = etjg.PROMO_NOT_SHOWN_PERMISSION_GRANTED;
                break;
            default:
                etjgVar = etjg.PROMO_NOT_SHOWN_RENDERER_INTERNAL_ERROR;
                break;
        }
        etjuVarA.d(etjgVar);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_NOT_SHOWN, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void i(dsbi dsbiVar) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etjqVarA.b(s(dsbiVar));
        v(dsbiVar, etim.PROMO_SENT_FOR_RENDERING, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void j(dsbi dsbiVar, dsbj dsbjVar) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        dsak dsakVar = dsao.d;
        evoc evocVarC = dsbjVar.c();
        if (evocVarC == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object objFM = dsakVar.fM(evocVarC);
        if (objFM == null) {
            throw new IllegalStateException("Required value was null.");
        }
        etjuVarA.c((etjd) objFM);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_SHOWN, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void k(dsbi dsbiVar, boolean z, Set set) {
        set.getClass();
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etiu etiuVar = etjuVarA.a;
        etiuVar.copyOnWrite();
        etjo etjoVar = (etjo) etiuVar.instance;
        etjoVar.d |= 256;
        etjoVar.l = z;
        if (z && !set.isEmpty()) {
            new evsz(((etjo) etiuVar.instance).m, etjo.a);
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                etjl etjlVar = (etjl) dsao.c.fM((evon) it.next());
                if (etjlVar != null) {
                    arrayList.add(etjlVar);
                }
            }
            etiuVar.copyOnWrite();
            etjo etjoVar2 = (etjo) etiuVar.instance;
            evsx evsxVar = etjoVar2.m;
            if (!evsxVar.c()) {
                etjoVar2.m = evsn.mutableCopy(evsxVar);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                etjoVar2.m.h(((etjl) it2.next()).n);
            }
        }
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_TARGETING_EVALUATED, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void l(dsbi dsbiVar, int i) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etiu etiuVar = etjuVarA.a;
        etiuVar.copyOnWrite();
        etjo etjoVar = (etjo) etiuVar.instance;
        etjoVar.d |= 128;
        etjoVar.k = i;
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_TRIGGERED, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void m(dsbi dsbiVar, evoo evooVar) {
        evooVar.getClass();
        Object objFM = dsao.b.fM(evooVar);
        if (objFM == null) {
            throw new IllegalStateException("Required value was null.");
        }
        etjn etjnVar = (etjn) objFM;
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etjuVarA.f(etjnVar);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_USER_ACTION, etjqVarA.a());
        ((dxtx) this.e.b()).g(this.c, etjnVar.name());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void n(dsbi dsbiVar) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etjuVarA.f(etjn.ACTION_DISMISS);
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_USER_DISMISSED, etjqVarA.a());
        ((dxtx) this.e.b()).g(this.c, "DISMISSED");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsah
    public final void o(dsbi dsbiVar, int i) {
        etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
        etju etjuVarA = etjt.a((etiu) s(dsbiVar).toBuilder());
        etjuVarA.d(etjg.PROMO_NOT_SHOWN_CLIENT_BLOCK);
        int i2 = i + (-1) == 1 ? 2 : 1;
        etiu etiuVar = etjuVarA.a;
        etiuVar.copyOnWrite();
        etjo etjoVar = (etjo) etiuVar.instance;
        etjoVar.p = i2 - 1;
        etjoVar.d |= 1024;
        etjqVarA.b(etjuVarA.a());
        v(dsbiVar, etim.PROMO_NOT_SHOWN, etjqVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dsah
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(String str, int i, boolean z, String str2, String str3, List list, fcxy fcxyVar) throws Throwable {
        dsaw dsawVar;
        fdci fdciVar;
        etjq etjqVar;
        etjq etjqVar2;
        etju etjuVar;
        etju etjuVar2;
        Object obj;
        etju etjuVar3;
        etjq etjqVar3;
        etju etjuVar4;
        Object obj2;
        StringBuilder sb;
        String str4;
        boolean z2;
        StringBuilder sb2;
        String str5;
        dxft dxftVar;
        if (fcxyVar instanceof dsaw) {
            dsawVar = (dsaw) fcxyVar;
            int i2 = dsawVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dsawVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dsawVar = new dsaw(this, fcxyVar);
            }
        }
        Object obj3 = dsawVar.c;
        Object obj4 = fcyl.a;
        int i3 = dsawVar.e;
        if (i3 == 0) {
            fctl.b(obj3);
            etjq etjqVarA = etjp.a((etil) etin.a.createBuilder());
            etju etjuVarA = etjt.a((etiu) etjo.c.createBuilder());
            if (i == 0) {
                throw null;
            }
            etiu etiuVar = etjuVarA.a;
            etiuVar.copyOnWrite();
            etjo etjoVar = (etjo) etiuVar.instance;
            etjoVar.s = i - 1;
            etjoVar.d |= 32768;
            if (!z && str2 != null) {
                etiuVar.copyOnWrite();
                etjo etjoVar2 = (etjo) etiuVar.instance;
                etjoVar2.d |= 1048576;
                etjoVar2.x = str2;
                if (str3 != null) {
                    etiuVar.copyOnWrite();
                    etjo etjoVar3 = (etjo) etiuVar.instance;
                    etjoVar3.d |= 2097152;
                    etjoVar3.y = str3;
                }
            }
            DesugarCollections.unmodifiableList(((etjo) etiuVar.instance).z).getClass();
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str6 = (String) it.next();
                etji etjiVar = (etji) etjj.a.createBuilder();
                etjiVar.getClass();
                str6.getClass();
                etjiVar.copyOnWrite();
                etjj etjjVar = (etjj) etjiVar.instance;
                etjjVar.b |= 1;
                etjjVar.c = str6;
                evsn evsnVarBuild = etjiVar.build();
                evsnVarBuild.getClass();
                arrayList.add((etjj) evsnVarBuild);
            }
            etiuVar.copyOnWrite();
            etjo etjoVar4 = (etjo) etiuVar.instance;
            evtg evtgVar = etjoVar4.z;
            if (!evtgVar.c()) {
                etjoVar4.z = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(arrayList, etjoVar4.z);
            dxvi dxviVarA = dxvj.a(str);
            fdci fdciVar2 = new fdci();
            dsawVar.f = str;
            dsawVar.g = etjqVarA;
            dsawVar.h = etjuVarA;
            dsawVar.i = etjuVarA;
            dsawVar.j = etjqVarA;
            dsawVar.k = fdciVar2;
            dsawVar.b = z;
            dsawVar.e = 1;
            Object objQ = q(dxviVarA, dsawVar);
            if (objQ != obj4) {
                fdciVar = fdciVar2;
                etjqVar = etjqVarA;
                etjqVar2 = etjqVar;
                etjuVar = etjuVarA;
                obj3 = objQ;
                etjuVar2 = etjuVar;
            }
            return obj4;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = dsawVar.b;
            etjuVar2 = dsawVar.n;
            sb2 = dsawVar.m;
            sb = dsawVar.l;
            Object obj5 = dsawVar.a;
            fdciVar = dsawVar.k;
            etjqVar3 = dsawVar.j;
            etjuVar3 = dsawVar.i;
            etjuVar4 = dsawVar.h;
            etjqVar2 = dsawVar.g;
            str4 = dsawVar.f;
            fctl.b(obj3);
            obj2 = obj5;
            dxftVar = (dxft) obj3;
            if (dxftVar instanceof dxfx) {
                sb2.append(((Boolean) ((dxfx) dxftVar).a).booleanValue());
            }
            if (dxftVar instanceof dxfo) {
                ((eksl) ((eksl) a.j()).g(((dxfo) dxftVar).a())).q("Failed to fetch GnpAccount, setting storageContainsMultipleEntriesPerAccount to unknown");
                sb2.append("unknown");
            }
            String string = sb.toString();
            string.getClass();
            etiu etiuVar2 = etjuVar2.a;
            etiuVar2.copyOnWrite();
            etjo etjoVar5 = (etjo) etiuVar2.instance;
            evsy evsyVar = etjo.a;
            etjoVar5.d |= 524288;
            etjoVar5.w = string;
            z = z2;
            obj = obj2;
            str = str4;
            etjqVar = etjqVar3;
            etjuVar2 = etjuVar3;
            etjuVar = etjuVar4;
            if (obj instanceof dxfo) {
                ((eksl) ((eksl) a.j()).g(((dxfo) obj).a())).q("Couldn't fetch GnpAccount, not setting RTID or checking for multiple entries");
            }
            str5 = ((dxgw) this.f).a;
            if (str5.length() != 0) {
                etjuVar2.b(str5);
            }
            etjuVar2.e(u(str, (String) fdciVar.a));
            etjqVar.b(etjuVar.a());
            w(str, !z ? etim.PROMO_SYNC_SUCCESS : etim.PROMO_SYNC_ERROR, etjqVar2.a());
            return fctx.a;
        }
        z = dsawVar.b;
        fdci fdciVar3 = dsawVar.k;
        etjq etjqVar4 = dsawVar.j;
        etju etjuVar5 = dsawVar.i;
        etjuVar = dsawVar.h;
        etjq etjqVar5 = dsawVar.g;
        String str7 = dsawVar.f;
        fctl.b(obj3);
        etjqVar = etjqVar4;
        etjuVar2 = etjuVar5;
        etjqVar2 = etjqVar5;
        fdciVar = fdciVar3;
        str = str7;
        obj = (dxft) obj3;
        if (obj instanceof dxfx) {
            dxhe dxheVar = (dxhe) ((dxfx) obj).a;
            fdciVar.a = dxheVar.p();
            String strN = dxheVar.n();
            if (strN != null && strN.length() != 0 && strN.length() > 4) {
                StringBuilder sb3 = new StringBuilder();
                String strSubstring = strN.substring(strN.length() - 4);
                strSubstring.getClass();
                sb3.append(strSubstring);
                sb3.append(";DB_Multiple_Entries:");
                dsawVar.f = str;
                dsawVar.g = etjqVar2;
                dsawVar.h = etjuVar;
                dsawVar.i = etjuVar2;
                dsawVar.j = etjqVar;
                dsawVar.k = fdciVar;
                dsawVar.a = obj;
                dsawVar.l = sb3;
                dsawVar.m = sb3;
                dsawVar.n = etjuVar2;
                dsawVar.b = z;
                dsawVar.e = 2;
                Object objR = r(dsawVar);
                if (objR != obj4) {
                    etjuVar3 = etjuVar2;
                    etjqVar3 = etjqVar;
                    etjuVar4 = etjuVar;
                    obj2 = obj;
                    obj3 = objR;
                    sb = sb3;
                    str4 = str;
                    z2 = z;
                    sb2 = sb;
                    dxftVar = (dxft) obj3;
                    if (dxftVar instanceof dxfx) {
                    }
                    if (dxftVar instanceof dxfo) {
                    }
                    String string2 = sb.toString();
                    string2.getClass();
                    etiu etiuVar22 = etjuVar2.a;
                    etiuVar22.copyOnWrite();
                    etjo etjoVar52 = (etjo) etiuVar22.instance;
                    evsy evsyVar2 = etjo.a;
                    etjoVar52.d |= 524288;
                    etjoVar52.w = string2;
                    z = z2;
                    obj = obj2;
                    str = str4;
                    etjqVar = etjqVar3;
                    etjuVar2 = etjuVar3;
                    etjuVar = etjuVar4;
                }
                return obj4;
            }
        }
        if (obj instanceof dxfo) {
        }
        str5 = ((dxgw) this.f).a;
        if (str5.length() != 0) {
        }
        etjuVar2.e(u(str, (String) fdciVar.a));
        etjqVar.b(etjuVar.a());
        w(str, !z ? etim.PROMO_SYNC_SUCCESS : etim.PROMO_SYNC_ERROR, etjqVar2.a());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(dxvi dxviVar, fcxy fcxyVar) throws Throwable {
        dsav dsavVar;
        if (fcxyVar instanceof dsav) {
            dsavVar = (dsav) fcxyVar;
            int i = dsavVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsavVar.c = i - Integer.MIN_VALUE;
            } else {
                dsavVar = new dsav(this, fcxyVar);
            }
        }
        Object objB = dsavVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsavVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dxrk dxrkVar = this.k.e() ? (dxrk) this.j.b() : (dxrk) this.i.b();
            dxrkVar.getClass();
            dsavVar.c = 1;
            objB = dxrkVar.b(dxviVar, dsavVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        dxft dxftVar = (dxft) objB;
        if (dxftVar instanceof dxfx) {
            dxhe dxheVar = (dxhe) ((dxfx) dxftVar).a;
            return dxheVar == null ? new dxfp("Account not in storage", 18) : new dxfx(dxheVar);
        }
        if (dxftVar instanceof dxfo) {
            return (dxfo) dxftVar;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(fcxy fcxyVar) throws Throwable {
        dsax dsaxVar;
        if (fcxyVar instanceof dsax) {
            dsaxVar = (dsax) fcxyVar;
            int i = dsaxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsaxVar.c = i - Integer.MIN_VALUE;
            } else {
                dsaxVar = new dsax(this, fcxyVar);
            }
        }
        Object objC = dsaxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsaxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            dxrk dxrkVar = this.k.e() ? (dxrk) this.j.b() : (dxrk) this.i.b();
            dxrkVar.getClass();
            dsaxVar.c = 1;
            objC = dxrkVar.c(dsaxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        dxft dxftVar = (dxft) objC;
        if (!(dxftVar instanceof dxfx)) {
            if (dxftVar instanceof dxfo) {
                return (dxfo) dxftVar;
            }
            throw new fctg();
        }
        List list = (List) ((dxfx) dxftVar).a;
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((dxhe) it.next()).s().a());
        }
        return new dxfx(Boolean.valueOf(list.size() > fcva.ab(arrayList).size()));
    }
}
