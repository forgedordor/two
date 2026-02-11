package defpackage;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.util.Xml;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.shared.api.messaging.conversation.rbm.RbmConversationId;
import com.google.android.apps.messaging.shared.conversation.draft.ComposeRowState;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwny extends cwod {
    public static final eksp a = eksp.c("BugleRbmDeepLinking");
    private static final List r = fcva.g("www.google", "search.google.com", "ads.google.com");
    private final fcsu A;
    public final Activity b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    private final cwnu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final fcsu x;
    private final fcsu y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwny(Activity activity, cwnu cwnuVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23) {
        activity.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar17.getClass();
        fcsuVar18.getClass();
        fcsuVar19.getClass();
        fcsuVar20.getClass();
        fcsuVar21.getClass();
        fcsuVar23.getClass();
        this.b = activity;
        this.s = cwnuVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fcsuVar8;
        this.k = fcsuVar9;
        this.l = fcsuVar10;
        this.t = fcsuVar11;
        this.m = fcsuVar12;
        this.u = fcsuVar13;
        this.v = fcsuVar14;
        this.w = fcsuVar15;
        this.x = fcsuVar16;
        this.n = fcsuVar17;
        this.o = fcsuVar18;
        this.p = fcsuVar19;
        this.y = fcsuVar20;
        this.z = fcsuVar21;
        this.A = fcsuVar22;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Uri h(Uri uri) {
        if (uri != null && uri.isHierarchical()) {
            return uri;
        }
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        string.getClass();
        return Uri.parse(fdgn.r(string));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean i(Intent intent) {
        Uri data = intent.getData();
        if (fdbq.f(data != null ? data.getScheme() : null, "sms")) {
            return true;
        }
        Uri data2 = intent.getData();
        return fdbq.f(data2 != null ? data2.getScheme() : null, "smsto");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        cwnz cwnzVar;
        if (fcxyVar instanceof cwnz) {
            cwnzVar = (cwnz) fcxyVar;
            int i = cwnzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwnzVar.c = i - Integer.MIN_VALUE;
            } else {
                cwnzVar = new cwnz(this, fcxyVar);
            }
        }
        Object objC = cwnzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cwnzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarE = ((chtk) this.A.b()).e(barn.b(str));
            cwnzVar.c = 1;
            objC = fdxs.c(eijuVarE, cwnzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return fdct.b((Optional) objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Intent intent, String str, fcxy fcxyVar) throws Throwable {
        cwoc cwocVar;
        Uri uriH;
        String queryParameter;
        Object obj;
        String str2;
        eiju eijuVarE;
        efib efibVar;
        Uri uriH2;
        if (fcxyVar instanceof cwoc) {
            cwocVar = (cwoc) fcxyVar;
            int i = cwocVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwocVar.d = i - Integer.MIN_VALUE;
            } else {
                cwocVar = new cwoc(this, fcxyVar);
            }
        }
        Object obj2 = cwocVar.b;
        Object obj3 = fcyl.a;
        int i2 = cwocVar.d;
        String queryParameter2 = null;
        if (i2 == 0) {
            fctl.b(obj2);
            Uri data = intent.getData();
            queryParameter = (data == null || (uriH = h(data)) == null) ? null : uriH.getQueryParameter("gid");
            String strC = c(intent);
            obj = intent;
            cwocVar.a = obj;
            cwocVar.e = queryParameter;
            cwocVar.f = strC;
            cwocVar.d = 1;
            Object objA = a(str, cwocVar);
            if (objA == obj3) {
                return obj3;
            }
            str2 = strC;
            obj2 = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = cwocVar.f;
            queryParameter = cwocVar.e;
            Object obj4 = cwocVar.a;
            fctl.b(obj2);
            obj = obj4;
        }
        aubq aubqVar = (aubq) obj2;
        Intent intent2 = (Intent) obj;
        String stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER");
        if (stringExtra != null) {
            List list = r;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (fdgn.G(stringExtra, (String) it.next(), false)) {
                        if (((apzz) this.w.b()).a()) {
                            obj.getClass();
                            Uri data2 = intent2.getData();
                            if (data2 != null && (uriH2 = h(data2)) != null) {
                                queryParameter2 = uriH2.getQueryParameter("ctx");
                            }
                        }
                    }
                }
            }
        }
        if (aubqVar != null && str2 != null && (((apzz) this.w.b()).a() || ((aqaa) this.x.b()).a())) {
            cmnp cmnpVar = (cmnp) this.y.b();
            aubq aubqVarB = ((asqx) this.z.b()).b(str2);
            Optional optionalOfNullable = Optional.ofNullable(queryParameter2);
            Optional optionalOfNullable2 = Optional.ofNullable(queryParameter);
            eieu eieuVarK = eiiy.k("ChatApiSender::sendRbmDeepLinkContext");
            try {
                final basd basdVarA = cmnpVar.e.a();
                Optional optionalEmpty = Optional.empty();
                Optional optionalEmpty2 = Optional.empty();
                String str3 = aubqVarB.d;
                if (str3 == null) {
                    throw new NullPointerException("Null agentId");
                }
                if (optionalOfNullable.isPresent()) {
                    optionalEmpty = Optional.of((String) optionalOfNullable.get());
                }
                if (optionalOfNullable2.isPresent()) {
                    optionalEmpty2 = Optional.of((String) optionalOfNullable2.get());
                }
                try {
                    ContentType contentType = efno.a;
                    efibVar = new efib(str3, optionalEmpty, optionalEmpty2);
                } catch (efoc e) {
                    eijuVarE = eijx.e(cmnp.k(e, basdVarA, 10));
                }
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        dhih dhihVar = new dhih();
                        dhihVar.a = stringWriter;
                        dhihVar.startDocument(Xml.Encoding.UTF_8.toString(), true);
                        dhihVar.startTag("", "SR");
                        dhihVar.startTag("", "AgentId");
                        dhihVar.text(efibVar.a);
                        dhihVar.endTag("", "AgentId");
                        Optional optional = efibVar.b;
                        if (optional.isPresent()) {
                            dhihVar.startTag("", "Context");
                            dhihVar.text((String) optional.get());
                            dhihVar.endTag("", "Context");
                        }
                        Optional optional2 = efibVar.c;
                        if (optional2.isPresent()) {
                            dhihVar.startTag("", "GreetingId");
                            dhihVar.text((String) optional2.get());
                            dhihVar.endTag("", "GreetingId");
                        }
                        dhihVar.endTag("", "SR");
                        dhihVar.flush();
                        String string = stringWriter.toString();
                        stringWriter.close();
                        efmx efmxVar = new efmx();
                        efmxVar.c(efno.a);
                        efmxVar.b(evqs.A(string));
                        efnd efndVarA = efmxVar.a();
                        auhe auheVar = (auhe) auhf.a.createBuilder();
                        String strF = basdVarA.f();
                        auheVar.copyOnWrite();
                        auhf auhfVar = (auhf) auheVar.instance;
                        auhfVar.b |= 1;
                        auhfVar.e = strF;
                        auht auhtVar = auht.a;
                        auheVar.copyOnWrite();
                        auhf auhfVar2 = (auhf) auheVar.instance;
                        auhtVar.getClass();
                        auhfVar2.d = auhtVar;
                        auhfVar2.c = 15;
                        atau atauVar = cmnpVar.h;
                        cqdr cqdrVar = cmnpVar.l;
                        auib auibVar = (auib) atauVar.fM(cqdr.a());
                        auheVar.copyOnWrite();
                        auhf auhfVar3 = (auhf) auheVar.instance;
                        auibVar.getClass();
                        auhfVar3.g = auibVar;
                        auhfVar3.b |= 4;
                        auhf auhfVar4 = (auhf) auheVar.build();
                        aubt aubtVar = (aubt) cmnpVar.j.fM(efndVarA);
                        eyga eygaVar = eyga.a;
                        asrg asrgVar = new asrg(aubqVarB);
                        aufs aufsVar = (aufs) aufx.a.createBuilder();
                        aufw aufwVar = aufw.CONTROL;
                        aufsVar.copyOnWrite();
                        aufx aufxVar = (aufx) aufsVar.instance;
                        aufxVar.c = aufwVar.d;
                        aufxVar.b |= 1;
                        aufu aufuVar = aufu.NORMAL;
                        aufsVar.copyOnWrite();
                        aufx aufxVar2 = (aufx) aufsVar.instance;
                        aufxVar2.d = aufuVar.e;
                        aufxVar2.b |= 2;
                        aufsVar.copyOnWrite();
                        aufx aufxVar3 = (aufx) aufsVar.instance;
                        aufxVar3.b |= 8;
                        aufxVar3.f = false;
                        eiju eijuVarE2 = cmnpVar.e(basdVarA, aubtVar, eygaVar, asrgVar, auhfVar4, (aufx) aufsVar.build(), aubqVar);
                        cmnk cmnkVar = new cmnk(cmnpVar);
                        eosc eoscVar = cmnpVar.d;
                        eijuVarE = eijuVarE2.h(cmnkVar, eoscVar).e(IllegalArgumentException.class, new ejvr() { // from class: cmmw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj5) {
                                return cmnp.k((IllegalArgumentException) obj5, basdVarA, 10);
                            }
                        }, eoscVar);
                        eieuVarK.b(eijuVarE);
                        eieuVarK.close();
                    } finally {
                    }
                } catch (IOException | IllegalArgumentException | IllegalStateException e2) {
                    throw new efoc("Error serializing RbmDeepLinkContext.", e2);
                }
            } finally {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        if (!((apsv) this.t.b()).a() || !i(intent)) {
            Uri uriH = h(data);
            if (uriH != null) {
                return uriH.getQueryParameter("bot-id");
            }
            return null;
        }
        Uri uriH2 = h(intent.getData());
        if (uriH2 == null) {
            return null;
        }
        ((eksl) a.h()).t("getBotIdFromSmsUri extracted uri: %s", uriH2);
        String queryParameter = uriH2.getQueryParameter("service_id");
        if (queryParameter != null) {
            return queryParameter;
        }
        String str = (String) fcva.P(d(intent));
        if (str == null) {
            return null;
        }
        cqce cqceVar = cmvy.a;
        if (alwh.i(str)) {
            return str;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List d(Intent intent) {
        Optional optionalB = ((cqti) this.v.b()).b(intent);
        final fdap fdapVar = new fdap() { // from class: cwnv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String[] strArr = (String[]) obj;
                eksp ekspVar = cwny.a;
                strArr.getClass();
                return fcur.M(strArr);
            }
        };
        Object objOrElseGet = optionalB.map(new Function() { // from class: cwnw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = cwny.a;
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElseGet(new Supplier() { // from class: cwnx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                eksp ekspVar = cwny.a;
                return fcvo.a;
            }
        });
        objOrElseGet.getClass();
        return (List) objOrElseGet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Uri uri, String str, String str2, String str3) throws IOException {
        ((eksl) a.h()).D("RBM deep link Url fallback: %s, referer: %s", uri, str3);
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        try {
            eiid.o(this.s.fg(), intent);
            this.b.finish();
        } catch (ActivityNotFoundException e) {
            ((eksl) ((eksl) a.j()).g(e)).t("Activity was not found for intent, %s", intent);
            ((aspz) this.i.b()).m(8, str, str2, str3);
            g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() throws IOException {
        Activity activity = this.b;
        Uri data = activity.getIntent().getData();
        ((eksl) a.h()).t("Short Code not resolved, SMS fallback: %s", cqcv.b(data != null ? data.toString() : null));
        Intent intentPutExtra = new Intent("android.intent.action.VIEW").setClassName((Context) this.u.b(), "com.google.android.apps.messaging.ui.conversation.LaunchConversationActivity").setFlags(VCardConfig.FLAG_APPEND_TYPE_PARAM).setData(data).putExtra("rbm_sms_short_code_fallback", true);
        intentPutExtra.getClass();
        eiid.o(activity, intentPutExtra);
        activity.finish();
        aspz aspzVar = (aspz) this.i.b();
        enew enewVar = (enew) enfa.a.createBuilder();
        enewVar.getClass();
        enwn.d(9, enewVar);
        enwn.c(6, enewVar);
        aspzVar.e(enwn.a(enewVar), "", "sms", null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        ((eksl) a.h()).q("RBM Deep Link Error Page");
        cwoe cwoeVar = new cwoe();
        eyhj.e(cwoeVar);
        cg cgVar = new cg(this.s.fg().a());
        cgVar.D(R.id.content, cwoeVar);
        cgVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i, String str, String str2, boolean z, String str3) {
        aspz aspzVar = (aspz) this.i.b();
        enew enewVar = (enew) enfa.a.createBuilder();
        enewVar.getClass();
        enwn.d(9, enewVar);
        enwn.c(i, enewVar);
        enwn.b(z, enewVar);
        aspzVar.e(enwn.a(enewVar), str, str2, str3);
    }

    /* compiled from: PG */
    final class a implements egzv<asos> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final void a(Throwable th) throws IOException {
            cwny cwnyVar = cwny.this;
            Activity activity = cwnyVar.b;
            Uri data = activity.getIntent().getData();
            ((eksl) ((eksl) cwny.a.j()).g(th)).t("Failed to retrieve bot metadata: %s", cqcv.b(data != null ? data.toString() : null));
            aspz aspzVar = (aspz) cwnyVar.i.b();
            Intent intent = activity.getIntent();
            intent.getClass();
            String strC = cwnyVar.c(intent);
            Uri data2 = activity.getIntent().getData();
            aspzVar.m(10, strC, data2 != null ? data2.getScheme() : null, activity.getIntent().getStringExtra("android.intent.extra.REFERRER"));
            cwoo cwooVar = (cwoo) cwnyVar.m.b();
            Intent intent2 = activity.getIntent();
            intent2.getClass();
            if (cwooVar.b(intent2).isPresent()) {
                cwnyVar.f();
            } else {
                cwnyVar.g();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0303  */
        @Override // defpackage.egzv
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final /* synthetic */ void b(Object obj) throws IOException {
            Uri uriH;
            String queryParameter;
            String str;
            String scheme;
            String scheme2;
            String str2;
            Uri.Builder builderBuildUpon;
            boolean z;
            asos asosVar = (asos) obj;
            asosVar.getClass();
            cwny cwnyVar = cwny.this;
            Intent intent = cwnyVar.b.getIntent();
            intent.getClass();
            aslx aslxVar = asosVar.c;
            if (aslxVar == null) {
                aslxVar = aslx.a;
            }
            String strC = aslxVar.f;
            strC.getClass();
            if (strC.length() == 0) {
                strC = cwnyVar.c(intent);
            }
            String str3 = strC;
            Uri data = intent.getData();
            if (data == null || (uriH = cwny.h(data)) == null || (queryParameter = uriH.getQueryParameter("fallback")) == null) {
                str = null;
            } else {
                try {
                    byte[] bArrDecode = Base64.decode(queryParameter, 0);
                    bArrDecode.getClass();
                    str = new String(bArrDecode, fdfy.a);
                } catch (IllegalArgumentException e) {
                    ((eksl) ((eksl) cwny.a.j()).g(e)).q("Failed to decode fallback url");
                }
            }
            ComposeRowState composeRowStateA = avnr.a(((batn) cwnyVar.h.b()).a(intent), null);
            if (composeRowStateA != null) {
                ((eksl) cwny.a.h()).t("draft: %s", composeRowStateA);
            }
            bato batoVar = new bato(composeRowStateA);
            boolean z2 = asosVar.d;
            Uri data2 = intent.getData();
            if (data2 == null || (scheme = data2.getScheme()) == null) {
                scheme = "";
            }
            Uri data3 = intent.getData();
            String strB = cqcv.b(data3 != null ? data3.toString() : null);
            eksp ekspVar = cwny.a;
            eksl ekslVar = (eksl) ekspVar.h();
            Activity activity = cwnyVar.b;
            ekslVar.D("Bot metadata resolved: %s -> %s", activity.getIntent(), str3);
            fcsu fcsuVar = cwnyVar.n;
            fcsu fcsuVar2 = cwnyVar.i;
            aspz aspzVar = (aspz) fcsuVar2.b();
            enfa enfaVar = enfa.a;
            enew enewVar = (enew) enfaVar.createBuilder();
            enewVar.getClass();
            enwn.d(2, enewVar);
            enwn.b(batp.a(batoVar), enewVar);
            aspzVar.e(enwn.a(enewVar), str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
            ((eksl) ekspVar.h()).E("On bot metadata updated. botId: %s, isRcsEnabled: %b", str3, z2);
            if (str3 != null && z2) {
                if (((aqat) cwnyVar.l.b()).a()) {
                    z = asosVar.f;
                } else {
                    aslx aslxVar2 = asosVar.c;
                    if (aslxVar2 == null) {
                        aslxVar2 = aslx.a;
                    }
                    aslxVar2.getClass();
                    z = aslxVar2.b && aslxVar2.c;
                }
                if (z) {
                    ekgb ekgbVarR = ekgb.r(((anty) cwnyVar.e.b()).h(((alrj) cwnyVar.f.b()).a(str3)));
                    ekgbVarR.getClass();
                    if (ekgbVarR.isEmpty()) {
                        cwnyVar.g();
                        ((eksl) ekspVar.j()).t("Error creating recipients for: %s", str3);
                        ((aspz) fcsuVar2.b()).m(4, str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                        return;
                    }
                    String str4 = asosVar.e;
                    str4.getClass();
                    if (str4.length() == 0) {
                        cwnyVar.g();
                        ((eksl) ekspVar.j()).t("Error creating conversation: %s", str3);
                        ((aspz) fcsuVar2.b()).m(5, str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                        return;
                    }
                    ((eksl) ekspVar.h()).D("Navigating to conversation: %s -> %s...", str3, str4);
                    RbmConversationId rbmConversationId = new RbmConversationId(barn.b(str4));
                    ((avmp) cwnyVar.g.b()).C(activity, rbmConversationId, null, batoVar);
                    Object objB = cwnyVar.d.b();
                    objB.getClass();
                    auvw.k((fdjx) objB, null, null, new cwoa(cwnyVar, intent, str4, null), 3);
                    aspz aspzVar2 = (aspz) fcsuVar2.b();
                    enew enewVar2 = (enew) enfaVar.createBuilder();
                    enewVar2.getClass();
                    enwn.d(3, enewVar2);
                    enwn.b(batp.a(batoVar), enewVar2);
                    aspzVar2.e(enwn.a(enewVar2), str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                    activity.finish();
                    return;
                }
            }
            if (!cwny.i(intent)) {
                aslx aslxVar3 = asosVar.c;
                if (aslxVar3 == null) {
                    aslxVar3 = aslx.a;
                }
                if (aslxVar3 != null && aslxVar3.b && str != null) {
                    if (!z2) {
                        aspz aspzVar3 = (aspz) fcsuVar2.b();
                        enew enewVar3 = (enew) enfaVar.createBuilder();
                        enewVar3.getClass();
                        enwn.d(4, enewVar3);
                        enwn.c(6, enewVar3);
                        aspzVar3.e(enwn.a(enewVar3), str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                    } else if (!((aqat) cwnyVar.l.b()).a() || asosVar.f) {
                        aspz aspzVar4 = (aspz) fcsuVar2.b();
                        enew enewVar4 = (enew) enfaVar.createBuilder();
                        enewVar4.getClass();
                        enwn.d(4, enewVar4);
                        enwn.c(3, enewVar4);
                        aspzVar4.e(enwn.a(enewVar4), str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                    } else {
                        aspz aspzVar5 = (aspz) fcsuVar2.b();
                        enew enewVar5 = (enew) enfaVar.createBuilder();
                        enewVar5.getClass();
                        enwn.d(4, enewVar5);
                        enwn.c(11, enewVar5);
                        aspzVar5.e(enwn.a(enewVar5), str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                    }
                    ((eksl) ekspVar.h()).D("Navigating to URL fallback: %s -> %s", str3, str);
                    Uri uri = Uri.parse(str);
                    uri.getClass();
                    cwnyVar.e(uri, str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
                    return;
                }
            }
            List<String> listD = cwnyVar.d(intent);
            if (cwny.i(intent)) {
                if (!listD.isEmpty()) {
                    for (String str5 : listD) {
                        cqce cqceVar = cmvy.a;
                        if (alwh.i(str5)) {
                            break;
                        }
                    }
                    if (!listD.isEmpty()) {
                    }
                } else if (!listD.isEmpty()) {
                    cwoo cwooVar = (cwoo) cwnyVar.m.b();
                    Intent intent2 = activity.getIntent();
                    intent2.getClass();
                    if (cwooVar.b(intent2).isPresent()) {
                        cwnyVar.f();
                        return;
                    }
                    ((eksl) ekspVar.h()).t("Navigating to SMS fallback (legacy): %s", strB);
                    ((eksl) ekspVar.h()).q("SMS deeplink fallbacks to phone number.");
                    Uri uriH2 = cwny.h(intent.getData());
                    Uri.Builder builderClearQuery = (uriH2 == null || (builderBuildUpon = uriH2.buildUpon()) == null) ? null : builderBuildUpon.clearQuery();
                    if ((uriH2 != null ? uriH2.getQueryParameter("body") : null) != null && builderClearQuery != null) {
                        builderClearQuery.appendQueryParameter("body", uriH2.getQueryParameter("body"));
                    }
                    if ((builderClearQuery != null ? builderClearQuery.build() : null) == null) {
                        ((aspz) fcsuVar2.b()).m(7, str3, uriH2 != null ? uriH2.getScheme() : null, intent.getStringExtra("android.intent.extra.REFERRER"));
                        ((eksl) ekspVar.j()).q("Error retrieving sms fallback url");
                        cwnyVar.g();
                        return;
                    }
                    Uri data4 = intent.getData();
                    if (data4 == null || (scheme2 = data4.getScheme()) == null) {
                        scheme2 = "";
                    }
                    if (z2) {
                        str2 = "android.intent.extra.REFERRER";
                        cwnyVar.j(7, str3, scheme2, batp.a(batoVar), intent.getStringExtra("android.intent.extra.REFERRER"));
                    } else {
                        str2 = "android.intent.extra.REFERRER";
                        cwnyVar.j(6, str3, scheme2, batp.a(batoVar), intent.getStringExtra(str2));
                    }
                    Uri uriBuild = builderClearQuery.build();
                    uriBuild.getClass();
                    cwnyVar.e(uriBuild, str3, uriH2 != null ? uriH2.getScheme() : null, intent.getStringExtra(str2));
                    return;
                }
            }
            ((aspz) fcsuVar2.b()).m(7, str3, scheme, intent.getStringExtra("android.intent.extra.REFERRER"));
            ((eksl) ekspVar.h()).t("All deep link options failed, error page for: %s", strB);
            cwnyVar.g();
        }

        @Override // defpackage.egzv
        public final /* synthetic */ void hn() {
        }
    }
}
