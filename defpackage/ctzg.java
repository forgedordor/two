package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctzg implements ctyf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl");
    private final fdvc A;
    private final fdvc B;
    private final fdvc C;
    private final fdvc D;
    public final Context b;
    public final cucf c;
    public final fcsu d;
    public final ctuu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final asgz i;
    public final aquo j;
    public final ardr k;
    public final ctma l;
    public final ctye m;
    private final fdjx n;
    private final ajoy o;
    private final cudy p;
    private final fcsu q;
    private final fcsu r;
    private final ctpr s;
    private final fdvc t;
    private final fdvc u;
    private final fdvc v;
    private final fdpl w;
    private final fdpl x;
    private final fdpl y;
    private final fdvc z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r14v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public ctzg(fdjx fdjxVar, Context context, cucf cucfVar, ajoy ajoyVar, cudy cudyVar, fcsu fcsuVar, ctuu ctuuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, asgz asgzVar, ctpr ctprVar, aquo aquoVar, ardr ardrVar, ctma ctmaVar) {
        fdvc auxsVar;
        fdjxVar.getClass();
        context.getClass();
        cucfVar.getClass();
        ajoyVar.getClass();
        cudyVar.getClass();
        ctuuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        ctprVar.getClass();
        aquoVar.getClass();
        ardrVar.getClass();
        ctmaVar.getClass();
        this.n = fdjxVar;
        this.b = context;
        this.c = cucfVar;
        this.o = ajoyVar;
        this.p = cudyVar;
        this.d = fcsuVar;
        this.e = ctuuVar;
        this.q = fcsuVar2;
        this.r = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.i = asgzVar;
        this.s = ctprVar;
        this.j = aquoVar;
        this.k = ardrVar;
        this.l = ctmaVar;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        ctye ctyeVar = new ctye((String) null, (List) null, (fdae) null, (String) null, (ctyd) null, (fdae) null, 127);
        this.m = ctyeVar;
        fdvc fdvcVarB = fdtg.b(new ctyv(cucfVar.b(), this), fdjxVar, fdur.a(0L, 3), new cubm(null));
        this.t = fdvcVarB;
        fdvc fdvcVarA = ((cubb) fcsuVar2.b()).a();
        this.u = fdvcVarA;
        fdvc fdvcVarA2 = ((cual) fcsuVar3.b()).a();
        this.v = fdvcVarA2;
        fdpl ctyyVar = new ctyy(fdvcVarB, this);
        ctyyVar = ardrVar.a() ? fdtg.b(ctyyVar, fdjxVar, fdur.a(0L, 3), new cuaz(objArr3 == true ? 1 : 0)) : ctyyVar;
        this.w = ctyyVar;
        fdpl ctzbVar = new ctzb(fdvcVarB, this);
        ctzbVar = ardrVar.a() ? fdtg.b(ctzbVar, fdjxVar, fdur.a(0L, 3), new ctxy(objArr2 == true ? 1 : 0)) : ctzbVar;
        this.x = ctzbVar;
        fdpl ctzeVar = new ctze(fdvcVarB, this);
        ctzeVar = ardrVar.a() ? fdtg.b(ctzeVar, fdjxVar, fdur.a(0L, 3), new ctxy(objArr == true ? 1 : 0)) : ctzeVar;
        this.y = ctzeVar;
        if (ardrVar.a()) {
            fdpl fdplVarA = fdud.a(ctyyVar, ctzbVar, ctzeVar, new ctyr(null));
            ctys ctysVar = new ctys(null, this);
            int i = fdsn.a;
            auxsVar = fdtg.b(new fdwg(ctysVar, fdplVarA), fdjxVar, fdur.a(0L, 3), fcvp.a);
        } else {
            auxsVar = new auxs(new fdae() { // from class: ctyg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return fcvp.a;
                }
            });
        }
        this.z = auxsVar;
        fdvc fdvcVarB2 = fdtg.b(fdud.a(ctyyVar, cudyVar.a(), auxsVar, new ctyn(this)), fdjxVar, fdur.a(0L, 3), ctyeVar);
        this.A = fdvcVarB2;
        fdpl fdplVarA2 = fdud.a(ctzbVar, cudyVar.a(), auxsVar, new ctzf(this, null));
        fdus fdusVarA = fdur.a(0L, 3);
        fcvo fcvoVar = fcvo.a;
        fdvc fdvcVarB3 = fdtg.b(fdplVarA2, fdjxVar, fdusVarA, fcvoVar);
        this.B = fdvcVarB3;
        fdvc fdvcVarB4 = fdtg.b(fdud.a(ctzeVar, cudyVar.a(), auxsVar, new ctyl(this, null)), fdjxVar, fdur.a(0L, 3), fcvoVar);
        this.C = fdvcVarB4;
        this.D = fdtg.b(auyf.a(fdvcVarA, fdvcVarB2, fdvcVarB3, fdvcVarB4, fdvcVarA2, ctprVar.a(), new ctym(this)), fdjxVar, fdur.a(0L, 3), ctyeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctyf
    public final /* synthetic */ fdpl a() {
        return this.D;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ctzh b() {
        String string = this.b.getString(R.string.group_directory_header);
        string.getClass();
        return new ctzh("group_header", new djyp(string));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        ctyo ctyoVar;
        if (fcxyVar instanceof ctyo) {
            ctyoVar = (ctyo) fcxyVar;
            int i = ctyoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctyoVar.c = i - Integer.MIN_VALUE;
            } else {
                ctyoVar = new ctyo(this, fcxyVar);
            }
        }
        Object objC = ctyoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctyoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (str.length() == 0) {
                return new ctxy(null);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleContacts");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.I, str);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryCorp", 248, "ContactSuggestionsAdapterImpl.kt")).q("searching corp contacts");
            eiju eijuVarA = this.o.b().a(str);
            eijuVarA.getClass();
            ctyoVar.d = str;
            ctyoVar.e = pattern;
            ctyoVar.c = 1;
            objC = fdxs.c(eijuVarA, ctyoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pattern = ctyoVar.e;
            str = ctyoVar.d;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleContacts");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(cqnc.I, str);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryCorp", 251, "ContactSuggestionsAdapterImpl.kt")).q("finished searching corp contacts");
        ekgbVar.getClass();
        return new ctxy(str, ekgbVar, pattern);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        ctyp ctypVar;
        dzub dzubVarD;
        Object objC;
        if (fcxyVar instanceof ctyp) {
            ctypVar = (ctyp) fcxyVar;
            int i = ctypVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctypVar.c = i - Integer.MIN_VALUE;
            } else {
                ctypVar = new ctyp(this, fcxyVar);
            }
        }
        Object obj = ctypVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctypVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (str.length() == 0) {
                return new cuaz(null);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleContacts");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.I, str);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryPersonal", 225, "ContactSuggestionsAdapterImpl.kt")).q("searching personal contacts");
            dzubVarD = ((dzuc) this.d.b()).d();
            eiju eijuVarB = this.o.b().b(str);
            eijuVarB.getClass();
            ctypVar.d = str;
            ctypVar.e = pattern;
            ctypVar.f = dzubVarD;
            ctypVar.c = 1;
            objC = fdxs.c(eijuVarB, ctypVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzub dzubVar = ctypVar.f;
            pattern = ctypVar.e;
            String str2 = ctypVar.d;
            fctl.b(obj);
            dzubVarD = dzubVar;
            str = str2;
            objC = obj;
        }
        ekgb ekgbVar = (ekgb) objC;
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleContacts");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(cqnc.I, str);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryPersonal", 229, "ContactSuggestionsAdapterImpl.kt")).q("finished searching personal contacts");
        ekgbVar.getClass();
        return new cuaz(str, ekgbVar, pattern, dzubVarD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, Pattern pattern, fcxy fcxyVar) throws Throwable {
        ctyq ctyqVar;
        if (fcxyVar instanceof ctyq) {
            ctyqVar = (ctyq) fcxyVar;
            int i = ctyqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctyqVar.c = i - Integer.MIN_VALUE;
            } else {
                ctyqVar = new ctyq(this, fcxyVar);
            }
        }
        Object objC = ctyqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctyqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (str.length() == 0) {
                return new ctxy(null);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleContacts");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.I, str);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryWork", 237, "ContactSuggestionsAdapterImpl.kt")).q("searching work contacts");
            eiju eijuVarC = this.o.b().c(str);
            eijuVarC.getClass();
            ctyqVar.d = str;
            ctyqVar.e = pattern;
            ctyqVar.c = 1;
            objC = fdxs.c(eijuVarC, ctyqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pattern = ctyqVar.e;
            str = ctyqVar.d;
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleContacts");
        ekrd ekrdVar2 = (ekrd) ekrwVarE2;
        ekrdVar2.X(cqnc.I, str);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/startchat/suggestion/ContactSuggestionsAdapterImpl", "queryWork", 240, "ContactSuggestionsAdapterImpl.kt")).q("finished searching work contacts");
        ekgbVar.getClass();
        return new ctxy(str, ekgbVar, pattern);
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
        while (true) {
            int i4 = 2;
            if (!matcher.find(i3)) {
                break;
            }
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (true == this.k.a()) {
                i4 = 1;
            }
            arrayList.add(new djwf(i4, i, iStart + i2, iEnd + i2));
            i3 = iEnd;
        }
        if (i == 2) {
            arrayList.add(new djwf(3, 2, i2, str.length() + i2));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cuaq g(final ajpq ajpqVar, final String str, final cudx cudxVar, final Pattern pattern, final int i) {
        return new cuaq(str, new fdae() { // from class: ctyj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                djyu djysVar;
                ctzg ctzgVar = this;
                Pattern pattern2 = pattern;
                ajpq ajpqVar2 = ajpqVar;
                cudx cudxVar2 = cudxVar;
                ardr ardrVar = ctzgVar.k;
                String strC = ajpqVar2.c();
                if (ardrVar.a()) {
                    int i2 = i;
                    dkri dkriVarD = uds.d((uds) ctzgVar.g.b(), ajpqVar2);
                    String strE = ajpqVar2.e();
                    String str2 = ajpqVar2.d() + " · " + ajpqVar2.c();
                    boolean zB = cudxVar2.b(ajpqVar2.b());
                    List listAh = fcva.ah(ctzgVar.f(pattern2, ajpqVar2.e(), 1, 0), ctzgVar.f(pattern2, ajpqVar2.d(), 2, 0));
                    int i3 = i2 - 1;
                    djysVar = new djym(dkriVarD, strE, str2, i2 == 2 ? ctzgVar.b.getString(R.string.contact_list_item_rich_tertiary_text) : null, zB, listAh, i3 != 0 ? i3 != 1 ? djyi.a : djyi.b : djyi.c, ((cuar) ctzgVar.f.b()).c(ajpqVar2, cudxVar2), new djyo(ctzgVar.i.a()), 16);
                } else {
                    String strConcat = strC.concat(" ");
                    djysVar = cudxVar2.d.e() ? new djys(uds.d((uds) ctzgVar.g.b(), ajpqVar2), ajpqVar2.e(), strConcat.concat(ajpqVar2.d()), cudxVar2.b(ajpqVar2.b()), fcva.ah(ctzgVar.f(pattern2, ajpqVar2.e(), 1, 0), ctzgVar.f(pattern2, ajpqVar2.d(), 2, strConcat.length())), ((cuar) ctzgVar.f.b()).c(ajpqVar2, cudxVar2), new djyo(ctzgVar.i.a())) : new djyl(uds.d((uds) ctzgVar.g.b(), ajpqVar2), ajpqVar2.e(), strConcat.concat(ajpqVar2.d()), fcva.ah(ctzgVar.f(pattern2, ajpqVar2.e(), 1, 0), ctzgVar.f(pattern2, ajpqVar2.d(), 2, strConcat.length())), ((cuar) ctzgVar.f.b()).c(ajpqVar2, cudxVar2), new djyo(ctzgVar.i.a()), 8);
                }
                return new ctzh(str, djysVar);
            }
        });
    }
}
